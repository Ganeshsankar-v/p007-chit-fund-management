/**
 * Error code catalogue (LLD v2 §9). Only the cross-cutting codes the global
 * exception filter needs live here; module codes are added with their module.
 * Messages are the approved English text; Tamil strings come from
 * packages/i18n-keys once supplied (Q-004 item 3).
 */
export const ERROR_CODES = {
  COMMON_VALIDATION: {
    status: 422,
    message: 'Please correct the highlighted fields.',
  },
  COMMON_NOT_FOUND: {
    status: 404,
    message: 'We could not find that record.',
  },
  COMMON_VERSION_CONFLICT: {
    status: 409,
    message: 'This record was changed by someone else. Reload and try again.',
  },
  COMMON_IDEMPOTENCY_CONFLICT: {
    status: 409,
    message: 'This request was already sent with different details.',
  },
  COMMON_IDEMPOTENCY_KEY_REQUIRED: {
    status: 400,
    message: 'Something went wrong. Please try again.',
  },
  COMMON_RATE_LIMITED: {
    status: 429,
    message: 'Too many attempts. Please wait and try again.',
  },
  COMMON_INTERNAL: {
    status: 500,
    message: 'Something went wrong. Please try again later.',
  },
  AUTH_UNAUTHENTICATED: {
    status: 401,
    message: 'Please sign in again.',
  },
  AUTH_PERMISSION_DENIED: {
    status: 403,
    message: 'You do not have permission to do this.',
  },
} as const satisfies Record<string, { status: number; message: string }>;

export type ErrorCode = keyof typeof ERROR_CODES;

/** One field-level problem in `error.details` (LLD §2.1). */
export interface ErrorDetail {
  field: string;
  code: string;
}

/** The error envelope body (LLD §2.1). */
export interface ErrorEnvelope {
  error: {
    code: string;
    message: string;
    details?: ErrorDetail[];
    requestId: string;
  };
}
