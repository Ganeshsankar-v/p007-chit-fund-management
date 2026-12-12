import { SetMetadata } from '@nestjs/common';
import { Permission, Role } from './policy.types';

export const POLICY_PUBLIC_KEY = 'policy:public';
export const POLICY_ROLES_KEY = 'policy:roles';
export const POLICY_PERMISSIONS_KEY = 'policy:permissions';

/**
 * Marks an operation as public (LLD §7: staffLogin, customerRequestOtp,
 * customerVerifyOtp, refreshSession).
 */
export const Public = () => SetMetadata(POLICY_PUBLIC_KEY, true);

/** Roles allowed to call the handler (LLD §7 `Y`). */
export const Roles = (...roles: Role[]) => SetMetadata(POLICY_ROLES_KEY, roles);

/**
 * Permissions a listed non-OWNER role must also hold (LLD §7 `P`).
 * OWNER implicitly holds every permission (LLD §2.2).
 */
export const Permissions = (...perms: Permission[]) =>
  SetMetadata(POLICY_PERMISSIONS_KEY, perms);
