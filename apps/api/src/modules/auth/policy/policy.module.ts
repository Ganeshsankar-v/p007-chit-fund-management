import { Module } from '@nestjs/common';
import { ConfigModule, ConfigService } from '@nestjs/config';
import { DiscoveryModule } from '@nestjs/core';
import { JwtModule } from '@nestjs/jwt';
import { AccessTokenGuard } from './access-token.guard';
import { PolicyCoverageCheck } from './policy-coverage.check';
import { PolicyGuard } from './policy.guard';

/**
 * LLD §2.2 access control: AccessTokenGuard, PolicyGuard and the
 * deny-by-default startup check. Registering the guards globally waits on
 * Q-004 (the template controllers carry no policy metadata).
 */
@Module({
  imports: [
    DiscoveryModule,
    JwtModule.registerAsync({
      imports: [ConfigModule],
      inject: [ConfigService],
      useFactory: (config: ConfigService) => {
        const key = config.get<string>('JWT_PUBLIC_KEY');
        if (!key) throw new Error('JWT_PUBLIC_KEY is required');
        // A PEM in a one-line env value carries escaped newlines.
        return {
          publicKey: key.replace(/\\n/g, '\n'),
          verifyOptions: { algorithms: ['ES256'] },
        };
      },
    }),
  ],
  providers: [AccessTokenGuard, PolicyGuard, PolicyCoverageCheck],
  exports: [AccessTokenGuard, PolicyGuard],
})
export class PolicyModule {}
