# Unit test report — TASK-006

| Field | Value |
|---|---|
| Task | TASK-006 (Workspace #9556): Auth guard and RBAC PolicyGuard; deny-by-default startup check |
| Requirements | REQ-FR-001, REQ-NFR-001, AC-001 |
| Design | LLD §2.2, §2.3, §7, §11.1 |
| Test cases | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved 2026-12-12), TC-001 to TC-005 |
| Branch | `feature/TASK-006-auth-policy-guard` (stacked on `feature/TASK-003-api-skeleton`) |
| Author | DEV-API, Mohanraj Sundaram |
| Date | 2026-12-12 |

## Scope

Under `apps/api/src/modules/auth/policy/`:

- **`AccessTokenGuard`:**
  - Verifies the Bearer token as ES256 using `JWT_PUBLIC_KEY`.
  - Checks the claims against LLD §2.3.
  - Attaches the claims as `request.principal`.
- **`PolicyGuard`:** enforces the `@Roles()` and `@Permissions()` metadata.
  - OWNER always holds every permission.
  - No metadata means deny.
- **`@Public()`, `@Roles()`, `@Permissions()`.**
- **`PolicyCoverageCheck`:** the startup check that fails boot for any route handler without `@Public()` or `@Roles()`.
- **`PolicyModule`:** fails at boot if `JWT_PUBLIC_KEY` is missing.

Not in this task:

- **No global registration.** The guards are not registered globally and `PolicyModule` is not imported in `AppModule`. The template controllers have no policy metadata, so wiring waits on Q-004.
- **No `ver` check.** Checking `ver` against `token_version` needs staff data and comes with TASK-008.

## Test-case mapping

The real endpoints are built by later tasks. The spec uses a stand-in controller whose handlers carry the LLD §7 policy for each operation the test cases name. It runs them through the guards and the LLD error filter over HTTP (supertest).

| TC | Expected | Test (`policy.spec.ts`) | Result |
|---|---|---|---|
| TC-001 | Manager gets 403 `AUTH_PERMISSION_DENIED` on listStaffUsers, updateCompanySettings, getOwnerDashboard, listActivityLog | `TC-001: manager is denied owner-only operations` | Pass |
| TC-002 | Accountant gets 403 on createStaffUser, updateReceiptSeries, getOwnerDashboard, getTicketStatement | `TC-002: accountant is denied operations outside its role` | Pass |
| TC-003 | Customer token gets 403 on listCustomers, listStaffUsers, listDues | `TC-003: a customer token is denied staff operations` | Pass |
| TC-004 | Staff token gets 403 on listMyTickets, acceptMyAgreement | `TC-004: a staff token is denied customer operations` (all three staff roles) | Pass |
| TC-005 | No, malformed or expired token gets 401 `AUTH_UNAUTHENTICATED` | `TC-005` group: no token, malformed, expired, wrong key, HS256, claims not matching §2.3 | Pass (6 tests) |

The other tests in the spec:

| Test | Result |
|---|---|
| Allowed roles reach the handler (positive controls) | Pass |
| Public operation needs no token | Pass |
| `P` permission: denied without it, allowed with it, OWNER always allowed | Pass |
| Startup check fails boot and names an uncovered handler | Pass |
| Startup check passes when every handler is covered | Pass |
| `PolicyModule` fails without `JWT_PUBLIC_KEY` | Pass |

TC-006 (portal menus) is web, and belongs to the web tasks.

## Commands and results

All commands were run in `apps/api` on 2026-12-12.

| Command | Result |
|---|---|
| `npx jest src/modules/auth/policy` | 1 suite, 16 tests, 16 passed |
| `npm run typecheck` (`tsc --noEmit`) | exit 0 |
| `npm run lint` | exit 0 |
| `npm run build` | exit 0 |
| `npx jest` (full suite) | 37 suites, 282 tests. 278 passed, 4 failed. All 4 failures are in `src/modules/teams/teams-document-file.service.spec.ts` (template code). They fail the same way with this task's changes stashed, so they existed before this task. They are template code under Q-004 and are not touched here. |

## Coverage of the changed code

`src/modules/auth/policy/`, from `jest --coverage`:

| File | Lines | Branches |
|---|---|---|
| access-token.guard.ts | 100% | 96.15% |
| policy-coverage.check.ts | 96.15% | 80% |
| policy.guard.ts | 100% | 85.71% |
| policy.decorators.ts, policy.module.ts, policy.types.ts | 100% | 100% |
| **All files in `policy/`** | **98.92%** | **90.38%** |

Every file is above the Rule 05 thresholds of 80% lines and 70% branches.

## Assumptions (to confirm)

1. **Role must match token type.** A token whose `role` doesn't match its `typ` is rejected as unauthenticated (401):
   - `customer` tokens must carry `CUSTOMER`;
   - `staff` tokens must carry OWNER, MANAGER or ACCOUNTANT.
2. **Permissions need roles.** `@Permissions()` only applies together with `@Roles()`. A listed non-OWNER role needs every permission named.
3. **PEM format.** `JWT_PUBLIC_KEY` may be a one-line PEM with escaped `\n`.

## New environment variable

- `JWT_PUBLIC_KEY`: ES256 verify key, PEM (LLD §11.1).
  - Added to `.env.example` with a placeholder.
  - Optional in env validation until wiring (Q-004).
