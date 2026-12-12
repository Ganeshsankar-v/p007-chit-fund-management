import { CanActivate, ExecutionContext, Injectable } from '@nestjs/common';
import { Reflector } from '@nestjs/core';
import { JwtService } from '@nestjs/jwt';
import { Request } from 'express';
import { AppException } from '../../../common/exceptions/app.exception';
import { POLICY_PUBLIC_KEY } from './policy.decorators';
import {
  PERMISSIONS,
  Principal,
  RequestWithPrincipal,
  STAFF_ROLES,
} from './policy.types';

/**
 * LLD §2.2 AuthGuard: verifies the ES256 Bearer access token with
 * JWT_PUBLIC_KEY and attaches its claims as `request.principal`. Public
 * handlers pass without a token. A missing, malformed, expired or wrongly
 * signed token gets 401 AUTH_UNAUTHENTICATED. The `ver` vs `token_version`
 * check needs staff data and is added with TASK-008.
 */
@Injectable()
export class AccessTokenGuard implements CanActivate {
  constructor(
    private readonly jwt: JwtService,
    private readonly reflector: Reflector,
  ) {}

  canActivate(context: ExecutionContext): boolean {
    const isPublic = this.reflector.getAllAndOverride<boolean>(
      POLICY_PUBLIC_KEY,
      [context.getHandler(), context.getClass()],
    );
    if (isPublic) return true;

    const req = context
      .switchToHttp()
      .getRequest<Request & RequestWithPrincipal>();
    const token = bearer(req.headers.authorization);
    if (!token) throw new AppException('AUTH_UNAUTHENTICATED');

    let claims: unknown;
    try {
      claims = this.jwt.verify(token, { algorithms: ['ES256'] });
    } catch {
      throw new AppException('AUTH_UNAUTHENTICATED');
    }
    if (!isPrincipal(claims)) throw new AppException('AUTH_UNAUTHENTICATED');
    req.principal = claims;
    return true;
  }
}

function bearer(header: string | undefined): string | undefined {
  const [scheme, value] = header?.split(' ') ?? [];
  return scheme?.toLowerCase() === 'bearer' && value ? value : undefined;
}

/** A customer token carries role CUSTOMER; a staff token carries a staff role. */
function isPrincipal(c: unknown): c is Principal {
  if (typeof c !== 'object' || c === null) return false;
  const p = c as Record<string, unknown>;
  const roleOk =
    p.typ === 'customer'
      ? p.role === 'CUSTOMER'
      : p.typ === 'staff' &&
        (STAFF_ROLES as readonly unknown[]).includes(p.role);
  return (
    roleOk &&
    typeof p.sub === 'string' &&
    typeof p.sid === 'string' &&
    Number.isInteger(p.ver) &&
    Array.isArray(p.perms) &&
    p.perms.every((x) => (PERMISSIONS as readonly unknown[]).includes(x))
  );
}
