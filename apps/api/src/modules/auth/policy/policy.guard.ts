import { CanActivate, ExecutionContext, Injectable } from '@nestjs/common';
import { Reflector } from '@nestjs/core';
import { AppException } from '../../../common/exceptions/app.exception';
import {
  POLICY_PERMISSIONS_KEY,
  POLICY_PUBLIC_KEY,
  POLICY_ROLES_KEY,
} from './policy.decorators';
import { Permission, RequestWithPrincipal, Role } from './policy.types';

/**
 * LLD §2.2 PolicyGuard, run after AccessTokenGuard. Allows the call only when
 * the principal's role is listed in @Roles() and, for a non-OWNER, it holds
 * every @Permissions() permission. Anything else, including a handler with no
 * policy metadata, gets 403 AUTH_PERMISSION_DENIED.
 */
@Injectable()
export class PolicyGuard implements CanActivate {
  constructor(private readonly reflector: Reflector) {}

  canActivate(context: ExecutionContext): boolean {
    const targets = [context.getHandler(), context.getClass()];
    if (this.reflector.getAllAndOverride<boolean>(POLICY_PUBLIC_KEY, targets)) {
      return true;
    }
    const roles =
      this.reflector.getAllAndOverride<Role[]>(POLICY_ROLES_KEY, targets) ?? [];
    const perms =
      this.reflector.getAllAndOverride<Permission[]>(
        POLICY_PERMISSIONS_KEY,
        targets,
      ) ?? [];
    const principal = context
      .switchToHttp()
      .getRequest<RequestWithPrincipal>().principal;
    if (!principal) throw new AppException('AUTH_UNAUTHENTICATED');

    const roleAllowed = roles.includes(principal.role);
    const permsHeld =
      principal.role === 'OWNER' ||
      perms.every((p) => principal.perms.includes(p));
    if (!roleAllowed || !permsHeld) {
      throw new AppException('AUTH_PERMISSION_DENIED');
    }
    return true;
  }
}
