import { Controller, Get, INestApplication, Post } from '@nestjs/common';
import { ConfigModule } from '@nestjs/config';
import { APP_FILTER, APP_GUARD } from '@nestjs/core';
import { JwtService } from '@nestjs/jwt';
import { Test } from '@nestjs/testing';
import { generateKeyPairSync } from 'crypto';
import request from 'supertest';
import { ApiExceptionFilter } from '../../../common/filters/api-exception.filter';
import { AccessTokenGuard } from './access-token.guard';
import { PolicyCoverageCheck } from './policy-coverage.check';
import { Permissions, Public, Roles } from './policy.decorators';
import { PolicyGuard } from './policy.guard';
import { PolicyModule } from './policy.module';
import { Principal } from './policy.types';

/**
 * Stand-in routes carrying the LLD §7 policy of the operations named in
 * TC-001..TC-005. The real controllers come with their own tasks.
 */
@Controller()
class MatrixController {
  @Public() @Post('auth/staff/login') staffLogin() { return {}; }
  @Roles('OWNER') @Get('staff') listStaffUsers() { return {}; }
  @Roles('OWNER') @Post('staff') createStaffUser() { return {}; }
  @Roles('OWNER') @Post('settings/company') updateCompanySettings() { return {}; }
  @Roles('OWNER') @Post('settings/receipt-series') updateReceiptSeries() { return {}; }
  @Roles('OWNER') @Get('reports/dashboard') getOwnerDashboard() { return {}; }
  @Roles('OWNER') @Get('audit/activity') listActivityLog() { return {}; }
  @Roles('OWNER', 'MANAGER') @Get('reports/statements/ticket') getTicketStatement() { return {}; }
  @Roles('OWNER', 'MANAGER', 'ACCOUNTANT') @Get('customers') listCustomers() { return {}; }
  @Roles('OWNER', 'MANAGER', 'ACCOUNTANT') @Get('dues') listDues() { return {}; }
  @Roles('OWNER', 'MANAGER', 'ACCOUNTANT')
  @Permissions('customer.sensitive.view')
  @Post('customers/reveal')
  revealCustomerSensitiveData() { return {}; }
  @Roles('CUSTOMER') @Get('me/tickets') listMyTickets() { return {}; }
  @Roles('CUSTOMER') @Post('me/agreements/accept') acceptMyAgreement() { return {}; }
}

@Controller('uncovered')
class UncoveredController {
  @Get() noPolicy() { return {}; }
}

const keys = () =>
  generateKeyPairSync('ec', {
    namedCurve: 'P-256',
    publicKeyEncoding: { type: 'spki', format: 'pem' },
    privateKeyEncoding: { type: 'pkcs8', format: 'pem' },
  });

describe('Access control (TASK-006, LLD §2.2, §7)', () => {
  const { publicKey, privateKey } = keys();
  const signer = new JwtService({
    privateKey,
    signOptions: { algorithm: 'ES256', expiresIn: 900 },
  });
  let app: INestApplication;

  const token = (claims: Partial<Principal>, opts = {}) =>
    signer.sign(
      { sub: 'u-1', sid: 's-1', ver: 1, perms: [], ...claims },
      opts,
    );
  const staff = (role: Principal['role'], perms: Principal['perms'] = []) =>
    token({ typ: 'staff', role, perms });
  const customer = () => token({ typ: 'customer', role: 'CUSTOMER' });

  const call = (method: 'get' | 'post', path: string, bearer?: string) => {
    const req = request(app.getHttpServer())[method](`/${path}`);
    return bearer ? req.set('Authorization', `Bearer ${bearer}`) : req;
  };
  const expectDenied = async (
    method: 'get' | 'post',
    path: string,
    bearer: string,
  ) => {
    const res = await call(method, path, bearer);
    expect(res.status).toBe(403);
    expect(res.body.error.code).toBe('AUTH_PERMISSION_DENIED');
  };

  beforeAll(async () => {
    const moduleRef = await Test.createTestingModule({
      imports: [
        ConfigModule.forRoot({
          isGlobal: true,
          ignoreEnvFile: true,
          load: [() => ({ JWT_PUBLIC_KEY: publicKey.replace(/\n/g, '\\n') })],
        }),
        PolicyModule,
      ],
      controllers: [MatrixController],
      providers: [
        { provide: APP_GUARD, useExisting: AccessTokenGuard },
        { provide: APP_GUARD, useExisting: PolicyGuard },
        { provide: APP_FILTER, useClass: ApiExceptionFilter },
      ],
    }).compile();
    app = moduleRef.createNestApplication();
    await app.init();
  });

  afterAll(() => app.close());

  it('TC-001: manager is denied owner-only operations', async () => {
    const t = staff('MANAGER');
    await expectDenied('get', 'staff', t);
    await expectDenied('post', 'settings/company', t);
    await expectDenied('get', 'reports/dashboard', t);
    await expectDenied('get', 'audit/activity', t);
  });

  it('TC-002: accountant is denied operations outside its role', async () => {
    const t = staff('ACCOUNTANT');
    await expectDenied('post', 'staff', t);
    await expectDenied('post', 'settings/receipt-series', t);
    await expectDenied('get', 'reports/dashboard', t);
    await expectDenied('get', 'reports/statements/ticket', t);
  });

  it('TC-003: a customer token is denied staff operations', async () => {
    const t = customer();
    await expectDenied('get', 'customers', t);
    await expectDenied('get', 'staff', t);
    await expectDenied('get', 'dues', t);
  });

  it('TC-004: a staff token is denied customer operations', async () => {
    for (const role of ['OWNER', 'MANAGER', 'ACCOUNTANT'] as const) {
      await expectDenied('get', 'me/tickets', staff(role));
      await expectDenied('post', 'me/agreements/accept', staff(role));
    }
  });

  describe('TC-005: no, malformed or expired token gets 401', () => {
    const expect401 = async (bearer?: string) => {
      const res = await call('get', 'customers', bearer);
      expect(res.status).toBe(401);
      expect(res.body.error.code).toBe('AUTH_UNAUTHENTICATED');
    };

    it('no token', () => expect401());
    it('malformed token', () => expect401('not-a-jwt'));
    it('expired token', () =>
      expect401(token({ typ: 'staff', role: 'OWNER' }, { expiresIn: -10 })));
    it('token signed with another key', () =>
      expect401(
        new JwtService({
          privateKey: keys().privateKey,
          signOptions: { algorithm: 'ES256' },
        }).sign({ sub: 'u-1', typ: 'staff', role: 'OWNER', perms: [], sid: 's', ver: 1 }),
      ));
    it('HS256 token is refused', () =>
      expect401(
        new JwtService({ secret: 'x'.repeat(32) }).sign({
          sub: 'u-1', typ: 'staff', role: 'OWNER', perms: [], sid: 's', ver: 1,
        }),
      ));
    it('claims that do not match LLD §2.3', () =>
      expect401(token({ typ: 'customer', role: 'OWNER' })));
  });

  it('allows the roles listed for each operation', async () => {
    expect((await call('get', 'staff', staff('OWNER'))).status).toBe(200);
    expect((await call('get', 'customers', staff('ACCOUNTANT'))).status).toBe(200);
    expect((await call('get', 'reports/statements/ticket', staff('MANAGER'))).status).toBe(200);
    expect((await call('get', 'me/tickets', customer())).status).toBe(200);
  });

  it('public operations need no token', async () => {
    expect((await call('post', 'auth/staff/login')).status).toBe(201);
  });

  it('`P` operations need the permission, except for OWNER', async () => {
    await expectDenied('post', 'customers/reveal', staff('MANAGER'));
    const granted = staff('MANAGER', ['customer.sensitive.view']);
    expect((await call('post', 'customers/reveal', granted)).status).toBe(201);
    expect((await call('post', 'customers/reveal', staff('OWNER'))).status).toBe(201);
  });
});

describe('PolicyCoverageCheck (deny by default)', () => {
  const build = (controllers: (new () => unknown)[]) =>
    Test.createTestingModule({
      imports: [
        ConfigModule.forRoot({
          isGlobal: true,
          ignoreEnvFile: true,
          load: [() => ({ JWT_PUBLIC_KEY: 'unused' })],
        }),
        PolicyModule,
      ],
      controllers,
    }).compile();

  it('fails boot when a handler has no policy metadata', async () => {
    const moduleRef = await build([MatrixController, UncoveredController]);
    const app = moduleRef.createNestApplication();
    await expect(app.init()).rejects.toThrow('UncoveredController.noPolicy');
    expect(moduleRef.get(PolicyCoverageCheck).findUncovered()).toEqual([
      'UncoveredController.noPolicy',
    ]);
  });

  it('boots when every handler is covered', async () => {
    const app = (await build([MatrixController])).createNestApplication();
    await expect(app.init()).resolves.toBeDefined();
    await app.close();
  });
});

describe('PolicyModule', () => {
  it('fails without JWT_PUBLIC_KEY', async () => {
    await expect(
      Test.createTestingModule({
        imports: [ConfigModule.forRoot({ isGlobal: true, ignoreEnvFile: true }), PolicyModule],
      }).compile(),
    ).rejects.toThrow('JWT_PUBLIC_KEY is required');
  });
});
