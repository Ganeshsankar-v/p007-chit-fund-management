/** Roles and grantable permissions (LLD §2.2). */
export const STAFF_ROLES = ['OWNER', 'MANAGER', 'ACCOUNTANT'] as const;
export type StaffRole = (typeof STAFF_ROLES)[number];
export type Role = StaffRole | 'CUSTOMER';

export const PERMISSIONS = [
  'prize.approve',
  'approval.payment_adjustment',
  'approval.scheme_rule',
  'approval.bank_detail',
  'customer.sensitive.view',
] as const;
export type Permission = (typeof PERMISSIONS)[number];

/** Verified access-token claims (LLD §2.3), attached to the request. */
export interface Principal {
  sub: string;
  typ: 'staff' | 'customer';
  role: Role;
  perms: Permission[];
  sid: string;
  ver: number;
}

export type RequestWithPrincipal = { principal?: Principal };
