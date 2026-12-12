# Test Cases — Chit Fund Management, Increment 1 (MVP)

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Version | v1.0 (freeze candidate) |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | QA |
| Reviewers (roles) | QA Lead (verification); BA (baseline freeze) — Stage 10 approvers |
| Approval ref | — (recorded by the portal on approval) |
| Supersedes | Test Cases v0.2 (`test-cases.md`, Stage 8) — becomes Superseded only when this version is approved and frozen |
| Change reason | Stage 10 — alignment with the approved UI Design (Stage 9); Q-68 (UX) and Q-69 (BA) open |
| Sources (approved in the portal) | Requirement Register v0.2; Understanding Document v0.1 (J1–J6); HLD v0.1; Scope Document v0.1 (AC-001 – AC-078); Proposal v0.1; LLD v0.2 (§4 rules, §6 operations, §7 roles matrix, §8 validation, §9 error codes); User Stories v0.1 (US-001 – US-005, AC-079 – AC-110); Test Cases v0.2; UI Design v0.1 (`design-specification.md`, Figma file "Chit Fund Management — UI Design": SCR-001 – SCR-009 mobile 390 × 844, SCR-101 – SCR-111 web 1440, each in English and Tamil) |

> Owner: QA · Skills: `ui-test-case-preparation`, `test-case-review` · Stage 10 · Saved as `docs/roles/qa/test-cases/test-cases-frozen.md`. Execution results go in `docs/roles/qa/test-cases/execution/`.

**What changed in v1.0 (Stage 10).** Every English frame of the approved UI design was read in Figma on 2026-12-12 (view only). Then:
- **Kept unchanged:** 208 cases (API cases, notification cases and cases with no designed screen). Their IDs, steps and expected results are as in v0.2.
- **Modified:** 23 Web/Mobile cases now cite their `SCR-###` and follow the designed navigation and states (§3.8 lists each change and its reason).
- **Added:** TC-232 – TC-246 for UI states the design adds (error, loading, empty, refused and pending states, dividend breakdown, Tamil layout).
- **Withdrawn:** none. No ID was renumbered or reused.

**What this version covers.** At the QA's request in this session, every Increment 1 (MVP) acceptance criterion: the 71 Increment 1 ACs in Scope v0.1 §6 (AC-001 – AC-078, less the seven Increment 2 ACs) and the 32 new ACs in User Stories v0.1 (AC-079 – AC-110), **103 ACs** in total. ACs listed in User Stories §8 as "not in this story set" are tested directly from their approved Scope wording and the LLD; they have no `US-###` yet.

**Conventions.** Expected results come only from the approved ACs, LLD v0.2 rules and LLD §9 error codes. Where the design shows a state, the case checks that state (for example a disabled button or an inline error). Labels in quotes are the English labels in the approved frames; Tamil wording is checked for language and layout only, until the Tamil copy is reviewed (design Q-A, Q-69). Amounts and names in the frames are synthetic examples; the cases use their own synthetic datasets (§1.1). **Where the design and the LLD disagree, the LLD/AC result is kept and the conflict is raised** (Q-68); an expected result is never changed to match a frame. `SCR-###` now comes from the UI design. `FLOW-###` is still not assigned (no `application-flow.md`), so cases cite the approved Understanding journey. Cases for functions that have no designed screen read "SCR: not designed" and keep outcome-based steps (§3.7, Q-68, Q-69). Priorities P1–P3 are **proposed** (no project priority criteria exist, S-08): P1 = core happy path, money integrity or access control; P2 = validation, boundary and secondary paths; P3 = UI presentation and low-risk checks. Cases marked **Blocked** keep every defined step and expected result; only results that depend on an open question read "Pending Q-###".

## 1. Scope of testing

| In scope (increments / REQ) | Out of scope | Environments | Devices / browsers |
|---|---|---|---|
| Increment 1 (MVP): REQ-FR-001 – 018, 020 – 026, 028, 029, 030 (WEB), 032 – 054, 056, 058 – 060, 062 – 064; REQ-NFR-001 – 006, 009, 011 – 016, 018, 019 — through AC-001 – AC-031, AC-034 – AC-045, AC-048 – AC-064, AC-066 – AC-072, AC-075 – AC-110 | Increment 2: REQ-FR-019, 027, 030 (MOB), 031, 055, 057, 061 and AC-032, 033, 046, 047, 065, 073, 074. REQ-NFR-007, 008, 010 (no AC: pending Q-47(1), (2)). REQ-NFR-017 (closed, no requirement). SAST/DAST/VAPT and encryption verification (SEC). Exploratory and retesting (execution activities). Scope §13 exclusions | dev and staging (HLD §7.2); never production data. Synthetic data only (LLD §3.3 generator for capacity) | Android and iOS test devices (device/OS list not defined — gap); portal browsers pending **Q-47(4)**. Designed viewports: mobile 390 × 844; web 1440 wide. Narrower web widths are not designed, so they are not tested |

### 1.1 Synthetic test datasets (referenced by the cases)

| Dataset | Content (all synthetic) |
|---|---|
| D-STAFF | OWN-A (OWNER, +919000000101); OWN-B (OWNER, +919000000102); MGR-A (MANAGER, +919000000103, no extra permissions); MGR-B (MANAGER, +919000000104, permissions `prize.approve`, `approval.scheme_rule`, `approval.bank_detail`, `approval.payment_adjustment`); ACC-A (ACCOUNTANT, +919000000105, none); ACC-B (ACCOUNTANT, +919000000106, `prize.approve`, `customer.sensitive.view`). Passwords are synthetic values held in the test-environment configuration, never in this document. |
| D-CUST | CUST-1 … CUST-25: names "Test Customer NN", mobiles +9190000002NN, PAN-format IDs "AAAPT00NNA", bank account "0001234500NN", IFSC "TEST0001234", PIN 636001, one nominee each. All D-CUST mobiles are on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 – CUST-20 APPROVED; CUST-21 – 25 REGISTERED until a case approves them. |
| D-SCH20 | "QA Scheme 20": chit value 100000.00, 20 tickets, MONTHLY, installment 5000.00. Rule set R20/v1: commission 5.00 %, basis AMOUNT, min bid 70000.00, max bid 95000.00, EQUAL_PER_TICKET, CREDIT_AGAINST_INSTALLMENT offset 1, security ["Guarantor letter"], grace 5 days, FLAT 100.00, overdue_ticket_may_bid false, multiple_tickets_per_customer true. |
| D-SCH2 | "QA Scheme 2": chit value 10000.00, 2 tickets, MONTHLY, installment 5000.00. Rules: commission 5.00 %, AMOUNT min 5000.00 max 10000.00, NO_CREDIT, security [], grace 0, FLAT 50.00, overdue_ticket_may_bid true, multiple_tickets_per_customer false. |
| D-SCH3 | "QA Scheme 3": chit value 30000.00, 3 tickets, MONTHLY, installment 10000.00. Rules: commission 5.00 %, AMOUNT min 20000.00 max 30000.00, NO_CREDIT, security [], grace 0, FLAT 50.00, overdue_ticket_may_bid true, multiple_tickets_per_customer false. |
| D-GRP-A | ACTIVE group of D-SCH20, tickets GRP-A/01 – 20 (CUST-1 holds 01 and 02; CUST-3 – CUST-20 hold 03 – 20), all agreements accepted, agreement PDF, regulatory approval (authority "QA Test Authority", reference "QA-REG-0001"), pinned to R20/v1. |
| D-GRP-B | ACTIVE group of D-SCH2 (CUST-13, CUST-14). D-GRP-DRAFT: DRAFT group of D-SCH20 with free tickets and agreement file uploaded. |
| D-SETTINGS | Company "QA Chit Co (Test)", synthetic address and registration number, synthetic logo PNG; receipt series prefix "QA-R-", pad length 6, active. |
| D-FILES | kyc-sample.pdf (100 KB), sample.jpg, sample.png, exact-5MiB.pdf (5,242,880 bytes), over-5MiB.pdf (5,242,881 bytes), sample.gif, sample.docx — all generated, no personal content. |

## 2. Test cases

### TC-001: Manager is refused staff management and business settings

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-001 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A holds a valid staff access token. Staff users and company settings exist. |
| Test data (synthetic) | D-STAFF (MGR-A); company settings seed. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `listStaffUsers` (GET /staff-users). | HTTP 403 `AUTH_PERMISSION_DENIED`; the body contains no staff data. |
| 2 | As MGR-A call `updateCompanySettings` (PUT /settings/company) with a changed company name. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 3 | As OWN-A call `getCompanySettings`. | Company name is unchanged. |
| 4 | As MGR-A call `getOwnerDashboard` and `listActivityLog`. | Both return HTTP 403 `AUTH_PERMISSION_DENIED` with no report or log data. |

### TC-002: Accountant is refused staff management, settings, dashboard and statements

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-001 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-A holds a valid staff access token. |
| Test data (synthetic) | D-STAFF (ACC-A); D-GRP-A ticket GRP-A/01. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `createStaffUser` with a synthetic staff user. | HTTP 403 `AUTH_PERMISSION_DENIED`; no user is created. |
| 2 | As ACC-A call `updateReceiptSeries`. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 3 | As ACC-A call `getOwnerDashboard`. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 4 | As ACC-A call `getTicketStatement` for GRP-A/01. | HTTP 403 `AUTH_PERMISSION_DENIED` (statements are OWNER/MANAGER only, LLD §7). |

### TC-003: Customer token is refused every staff operation

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-001 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 is APPROVED and signed in to the app. |
| Test data (synthetic) | D-CUST (CUST-1). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | With the customer token call `listCustomers` and `listStaffUsers`. | Both return HTTP 403 `AUTH_PERMISSION_DENIED` with no data. |
| 5 | With the customer token call `listDues` (GET /dues). | HTTP 403 `AUTH_PERMISSION_DENIED`. |

### TC-004: Staff token is refused customer self-service operations

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-001 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A holds a valid staff access token. |
| Test data (synthetic) | D-STAFF (OWN-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `listMyTickets` (GET /me/tickets). | HTTP 403 `AUTH_PERMISSION_DENIED`; no ticket data. |
| 2 | As OWN-A call `acceptMyAgreement` for any ticket id. | HTTP 403 `AUTH_PERMISSION_DENIED`; no acceptance is recorded. |

### TC-005: Requests with no token or an expired access token are rejected

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001, REQ-NFR-002 / AC-001 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A access token captured; access-token lifetime 15 min (LLD §2.3, `JWT_ACCESS_TTL_SECONDS`). |
| Test data (synthetic) | D-STAFF (MGR-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `listCustomers` with no Authorization header. | HTTP 401 `AUTH_UNAUTHENTICATED`; no data. |
| 2 | Call `listCustomers` with a malformed bearer token. | HTTP 401 `AUTH_UNAUTHENTICATED`. |
| 3 | Wait until the captured MGR-A access token is older than its lifetime, then call `listCustomers` with it. | HTTP 401 `AUTH_UNAUTHENTICATED`. |

### TC-006: Portal hides menus the role does not allow and refuses direct navigation

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-001 / FLOW-### pending — Understanding journey J6 (owner administration, reports and audit) / SCR-101, SCR-102 (sidebar); staff-management and settings pages: SCR not designed |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j6-admin-and-reports.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Portal deployed in the test environment. |
| Test data (synthetic) | D-STAFF (MGR-A, ACC-A). |
| Change (v1.0) | SCR-101/102 cited; sidebar named. **Design conflict, Q-68:** the Manager and Accountant frames show Dashboard and Settings in the sidebar; LLD §7 makes them OWNER-only. Step 2 keeps the LLD result. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A on the staff sign-in screen (SCR-101). | MGR-A is signed in; the portal opens with the sidebar. |
| 2 | Inspect the sidebar. | No Staff, Settings, Dashboard or Activity log entries are shown (LLD §7 note). |
| 3 | Enter the staff-management page address directly in the browser. | Access is refused (message for `AUTH_PERMISSION_DENIED`) and no staff list is displayed. |
| 4 | Sign out; sign in as ACC-A and enter the business-settings page address directly. | Access is refused and no settings data is displayed. |

### TC-007: Owner creates a staff user who must change the temporary password and gets the role's access

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. Mobile +919000000190 is not used by any staff user. |
| Test data (synthetic) | New staff user "QA Manager New", +919000000190, role MANAGER, synthetic temporary password of 14 characters held in test config. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createStaffUser` with the data above and no permissions. | HTTP 201-class success; `StaffUser` returned with role MANAGER and status ACTIVE. |
| 2 | Call `staffLogin` with the new login ID and temporary password. | Success with `mustChangePassword = true`; the token is limited to `staffChangePassword` only. |
| 3 | With that token call `listCustomers`. | Refused with HTTP 403 `AUTH_PASSWORD_CHANGE_REQUIRED`. |
| 4 | Call `staffChangePassword` with a new synthetic 16-character password. | HTTP 204. |
| 5 | Sign in again with the new password and call `listCustomers`. | Sign-in succeeds with `mustChangePassword = false`; `listCustomers` returns data. |
| 6 | Call `listStaffUsers` as the new user. | HTTP 403 `AUTH_PERMISSION_DENIED`. |

### TC-008: Deactivated staff user can no longer sign in and existing sessions stop working

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. Staff user "QA Manager New" (created through `createStaffUser`, password already changed) is ACTIVE and signed in with a valid access and refresh session. |
| Test data (synthetic) | Staff user "QA Manager New"; reason "QA test deactivation". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `deactivateStaffUser` with the reason. | `StaffUser` returned with status DEACTIVATED. |
| 2 | Using the user's existing access token call `listCustomers`. | Rejected with HTTP 401 (token version is older than the user's `token_version`, LLD §2.3). |
| 3 | Call `refreshSession` with the user's refresh cookie. | HTTP 401 `AUTH_SESSION_REVOKED`. |
| 4 | Call `staffLogin` with the user's correct credentials. | HTTP 403 `AUTH_ACCOUNT_DEACTIVATED`. |

### TC-009: Creating a staff user with an existing mobile number is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. MGR-A exists with mobile +919000000103. |
| Test data (synthetic) | New staff "QA Duplicate", mobile +919000000103, role ACCOUNTANT. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createStaffUser` with the data above. | HTTP 409 `STAFF_MOBILE_EXISTS`. |
| 2 | Call `listStaffUsers`. | No user named "QA Duplicate" exists. |

### TC-010: Staff temporary password length boundaries (11, 12, 128, 129 characters)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002, REQ-NFR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. Password rule 12–128 characters (LLD §8). |
| Test data (synthetic) | Four synthetic random passwords of length 11, 12, 128 and 129 (not on any common list); four unused mobiles +919000000191 – 194. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createStaffUser` with the 11-character password. | HTTP 422 `AUTH_PASSWORD_POLICY`; no user created. |
| 2 | Call `createStaffUser` with the 12-character password. | User created. |
| 3 | Call `createStaffUser` with the 128-character password. | User created. |
| 4 | Call `createStaffUser` with the 129-character password. | HTTP 422 `AUTH_PASSWORD_POLICY`; no user created. |

### TC-011: The last active owner cannot be deactivated

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Test environment where OWN-A is the only ACTIVE OWNER (OWN-B deactivated or not yet created). |
| Test data (synthetic) | D-STAFF (OWN-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `deactivateStaffUser` on OWN-A with a reason. | HTTP 409 `STAFF_LAST_OWNER`. |
| 2 | Call `getStaffUser` on OWN-A. | Status is still ACTIVE. |

### TC-012: Staff account locks after 5 failed sign-ins; 4 failures do not lock

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-002, REQ-FR-002 / AC-002 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-A ACTIVE and not locked. `LOGIN_MAX_FAILURES` 5, `LOGIN_LOCK_MINUTES` 15 (LLD §11). |
| Test data (synthetic) | D-STAFF (ACC-A); a wrong synthetic password. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `staffLogin` for ACC-A with a wrong password 4 times. | Each returns HTTP 401 `AUTH_INVALID_CREDENTIALS`. |
| 2 | Call `staffLogin` with the correct password. | Sign-in succeeds (counter not yet at 5). |
| 3 | Call `staffLogin` with a wrong password 5 times in a row. | Each of the 5 returns `AUTH_INVALID_CREDENTIALS`. |
| 4 | Call `staffLogin` with the correct password. | HTTP 423 `AUTH_ACCOUNT_LOCKED` with `retryAfter`. |
| 5 | Call `staffLogin` with an unknown login ID +919000000199. | HTTP 401 `AUTH_INVALID_CREDENTIALS` (same reply as wrong password). |

### TC-013: Prize approval is refused without the prize.approve permission and allowed once granted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-002, REQ-FR-042 / AC-003 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A prize payment request on D-GRP-A is SUBMITTED (prepared by ACC-A, submitted by MGR-B). MGR-A has no `prize.approve`. |
| Test data (synthetic) | D-STAFF (OWN-A, MGR-A); prize of GRP-A round 1. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `decidePrizePaymentRequest` with `APPROVE`. | HTTP 403 `AUTH_PERMISSION_DENIED`; request stays SUBMITTED. |
| 2 | As OWN-A call `setStaffPermissions` for MGR-A with `["prize.approve"]`. | `StaffUser` shows the permission; MGR-A's old tokens are invalidated (token version incremented). |
| 3 | MGR-A signs in again and calls `decidePrizePaymentRequest` with `APPROVE`. | Request status APPROVED; `decided_by` = MGR-A. |

### TC-014: Issued receipt carries the configured company profile and the next number in the series

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-003, REQ-FR-021 / AC-004 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A has set company profile and receipt series (prefix "QA-R-", next number 1, pad length 6, active). A payment by ACC-A is PENDING_VERIFICATION on D-GRP-A. |
| Test data (synthetic) | D-SETTINGS; payment of 5000.00 CASH on GRP-A/03. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `verifyPayment` with a new Idempotency-Key. | Payment VERIFIED; receipt returned. |
| 2 | Call `getReceipt` for the receipt. | `receipt_number` = "QA-R-000001"; `company_snapshot` shows the configured name, address and registration number. |
| 3 | Call `getReceiptSeries`. | `nextNumber` = 2. |

### TC-015: Receipt series next number cannot move backwards

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-003 / AC-004 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Receipt series active with `nextNumber` = 5. |
| Test data (synthetic) | D-SETTINGS. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `updateReceiptSeries` with `nextNumber` = 4 and the current If-Match version. | HTTP 422 `SETTINGS_RECEIPT_NUMBER_BACKWARDS`. |
| 2 | Call `updateReceiptSeries` with `nextNumber` = 5. | Accepted (not lower than current). |
| 3 | Call `getReceiptSeries`. | `nextNumber` = 5. |

### TC-016: A receipt prefix change applies to the next receipt only

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-003 / AC-004 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Receipt "QA-R-000001" already issued. Two payments by ACC-A are PENDING_VERIFICATION. |
| Test data (synthetic) | D-SETTINGS; new prefix "QA-S-". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `updateReceiptSeries` with prefix "QA-S-". | Series updated. |
| 2 | As ACC-B verify the next pending payment. | New receipt number starts with "QA-S-" and uses the next number. |
| 3 | Call `getReceipt` for "QA-R-000001". | The earlier receipt number and company snapshot are unchanged. |

### TC-017: Approved customer signs in to the app with mobile number and OTP and sees only own tickets

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011, REQ-NFR-002 / AC-005 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-001, SCR-002, SCR-003 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 is APPROVED and holds tickets GRP-A/01 and GRP-A/02; CUST-3 holds GRP-A/03. App installed on the test device. |
| Test data (synthetic) | D-CUST (CUST-1, CUST-3); D-GRP-A. |
| Change (v1.0) | SCR-001/002/003 cited; steps follow the designed screens ("Send OTP", "Verify and sign in", Home "My tickets"). Sign-in story deferred (design Q-B, Q-69). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the sign-in screen (SCR-001) enter CUST-1's mobile number and tap "Send OTP" (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`; the Verify OTP screen (SCR-002) opens, shows the number the OTP was sent to, six OTP boxes and a resend countdown. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP and tap "Verify and sign in" (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued; Home (SCR-003) opens. |
| 4 | Look at the "My tickets" section on Home. | Only GRP-A/01 and GRP-A/02 are listed; the ticket count reads 2; GRP-A/03 is not shown. |

### TC-018: OTP request for an unknown or not-approved number gets the same reply and no SMS

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011, REQ-NFR-002 / AC-005 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). CUST-21 is REGISTERED (not approved). +919000000299 is not a customer. |
| Test data (synthetic) | D-CUST (CUST-21); unknown number +919000000299. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `customerRequestOtp` for CUST-21's number. | HTTP 202 with `resendAfterSeconds`. |
| 2 | Call `customerRequestOtp` for +919000000299. | HTTP 202 with the same body shape as step 1. |
| 3 | Check the SMS sink/handset for both numbers. | No OTP SMS is delivered to either number (HLD §4.2, LLD §4.1 rule 1). |

### TC-019: OTP send limit: a 4th send to one number within 15 minutes is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011, REQ-NFR-002 / AC-005 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-64** (whether the non-prod fixed test OTP still follows the normal OTP validity, attempt and send limits). CUST-2 APPROVED; no OTP sent to the number in the last 15 min. `OTP_SENDS_PER_NUMBER_15M` = 3. |
| Test data (synthetic) | D-CUST (CUST-2). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `customerRequestOtp` for CUST-2 three times within 15 minutes. | Each returns HTTP 202. |
| 2 | Call `customerRequestOtp` a 4th time within the same 15 minutes. | HTTP 429 `AUTH_RATE_LIMITED`. |

### TC-020: Wrong OTP is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011 / AC-006 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | CUST-2 APPROVED; an OTP has just been requested for the number. |
| Test data (synthetic) | D-CUST (CUST-2); a 6-digit value that is not the fixed non-prod test OTP (Q-63). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `customerVerifyOtp` for CUST-2 with that value. | HTTP 401 `AUTH_OTP_INVALID`; no tokens issued. |

### TC-021: Five wrong OTP attempts lock the OTP

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011 / AC-006 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-64** (whether the non-prod fixed test OTP still follows the normal OTP validity, attempt and send limits). A fresh OTP has been requested for CUST-4. `OTP_MAX_ATTEMPTS` = 5. |
| Test data (synthetic) | D-CUST (CUST-4); five distinct 6-digit values, none equal to the fixed non-prod test OTP. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `customerVerifyOtp` with 5 different wrong OTPs. | Each returns HTTP 401 `AUTH_OTP_INVALID`. |
| 2 | Call `customerVerifyOtp` a 6th time with any 6-digit value. | HTTP 401 `AUTH_OTP_LOCKED`; no tokens issued. |

### TC-022: Expired OTP is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011 / AC-006 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-64** (whether the non-prod fixed test OTP still follows the normal OTP validity, attempt and send limits). Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-5 APPROVED. `OTP_TTL_SECONDS` = 300. |
| Test data (synthetic) | D-CUST (CUST-5). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `customerRequestOtp` for CUST-5. | HTTP 202. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Wait more than 5 minutes, then call `customerVerifyOtp` with the correct OTP. | HTTP 401 `AUTH_OTP_EXPIRED`; no tokens issued. |

### TC-023: Portal and receipts show only the one configured company's branding

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-018 / AC-007 / FLOW: N/A — non-functional requirement, no journey step / SCR-101, SCR-102 |
| Type | NFR |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Manual |
| Preconditions | Company profile and logo set by OWN-A. At least one receipt issued. |
| Test data (synthetic) | D-SETTINGS (company "QA Chit Co (Test)", synthetic logo PNG). |
| Change (v1.0) | SCR-101/102 cited: the company name and mark sit in the sign-in side panel and at the top of the sidebar. The frames use "[Company name]" and a placeholder mark (design Q-D); the case uses the configured synthetic profile. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open the staff sign-in screen (SCR-101) and, after sign-in, any portal screen (for example SCR-102). | Only "QA Chit Co (Test)" name and logo are shown (sign-in panel, sidebar header); no other company or tenant selector exists. |
| 2 | Open a receipt (`getReceiptPdf` download). | The receipt shows only the configured company profile. |

### TC-024: Customer app shows only the one configured company's branding

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-018 / AC-007 / FLOW: N/A — non-functional requirement, no journey step / SCR-001, SCR-003, SCR-007 |
| Type | NFR |
| Priority | P3 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). App installed; CUST-1 APPROVED. |
| Test data (synthetic) | D-SETTINGS; D-CUST (CUST-1). |
| Change (v1.0) | SCR-001/003/007 cited. The receipt detail (SCR-007) carries the company name, address and registration number block. Placeholder branding in the frames (design Q-D). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open the app before sign-in (SCR-001). | Only the configured company branding is shown. |
| 2 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 3 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 4 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 5 | Open Home (SCR-003) and a receipt detail (SCR-007). | Only the configured company name and logo appear; the receipt shows the configured company profile; no other company data. |

### TC-025: Manager registers a customer with all required details

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004, REQ-FR-008 / AC-008, AC-012 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. Mobile +919000000230 and the identity number below are not registered. |
| Test data (synthetic) | Customer "Test Customer Thirty", +919000000230, address line 1 "1 Test Street", city "Salem", district "Salem", PIN 636001; ID PAN "AAAPT0030A"; bank holder "Test Customer Thirty", account "000123450030", IFSC "TEST0001234", bank "Test Bank"; nominee "Test Nominee Thirty", relationship "Spouse"; language en. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `createCustomer` (POST /customers) with the data above. | Success; `Customer` returned with status REGISTERED and a `customer_code` matching `CUS-` + 6 digits. |
| 2 | Call `getCustomer` for the new id. | Name, mobile, address, ID type, bank holder, IFSC, bank name and nominee match the request; bank account shows "XXXXXX0030" and ID number shows last 4 only (LLD §2.7). |

### TC-026: Manager registers a customer through the portal form

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-008 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-102, SCR-103, SCR-104 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | MGR-A signed in to the portal. |
| Test data (synthetic) | Customer "Test Customer ThirtyOne", +919000000231, PAN "AAAPT0031A", account "000123450031", IFSC "TEST0001234", PIN 636001, one nominee. |
| Change (v1.0) | SCR-102/103/104 cited; steps follow the designed entry point ("Register customer" on the Customers list) and the form sections. The design has no separate success frame, so the result is checked on the customer detail (SCR-104). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A (D-STAFF) and open Customers (SCR-102). | The customer list is shown with the "Register customer" action. |
| 2 | Choose "Register customer" (SCR-103), fill the Personal and contact, Identity document, Nominee and Bank account sections with the data above, and choose "Register customer". | The customer is saved; the new customer code (CUS-######) is shown. |
| 3 | Search the list by mobile and open the customer (SCR-104). | Status chip reads Registered; details are shown as entered; bank account and ID number are masked (LLD §2.7). |

### TC-027: Registration with a required field missing is not saved

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-008, AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Base payload as the full-registration case with mobile +919000000232; one field removed per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) without `fullName`. | HTTP 422 `COMMON_VALIDATION`, `details[]` names `fullName`; no customer created. |
| 2 | Call `createCustomer` (POST /customers) without `address.pinCode`. | HTTP 422 `COMMON_VALIDATION` naming the PIN code field. |
| 3 | Call `createCustomer` (POST /customers) without `idDocument`. | HTTP 422 `COMMON_VALIDATION` naming the identity document. |
| 4 | Call `createCustomer` (POST /customers) without `bankAccount`. | HTTP 422 `COMMON_VALIDATION` naming the bank account. |
| 5 | Call `listCustomers` with q = +919000000232. | No customer exists. |

### TC-028: Each registered customer gets a unique customer code

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-008 / AC-012 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Three synthetic customers +919000000233 – 235 with distinct PAN numbers AAAPT0033A – AAAPT0035A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) three times with the three customers. | Three customers created. |
| 2 | Compare the three `customer_code` values and search each with `listCustomers`. | All three codes are different, each matches `CUS-` + 6 digits, and each search returns exactly one customer. |

### TC-029: Registration with an already registered mobile number is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-079 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer Thirty" exists with +919000000230. |
| Test data (synthetic) | New payload with mobile +919000000230 and new PAN AAAPT0036A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers). | HTTP 409 `CUST_MOBILE_EXISTS`; no customer created. |

### TC-030: Registration with an already registered identity type and number is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-079 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer with ID type PAN, number AAAPT0030A exists. |
| Test data (synthetic) | Payload A: mobile +919000000237, PAN AAAPT0030A. Payload B: mobile +919000000238, type VOTER_ID, number "AAAPT0030A". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with payload A. | HTTP 409 `CUST_ID_DOC_EXISTS`; no customer created. |
| 2 | Call `createCustomer` (POST /customers) with payload B (same number, different type). | Customer created (uniqueness is per type, LLD §4.2 rule 1). |

### TC-031: Mobile number format boundaries

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. Rule `^\+91[6-9]\d{9}$` (LLD §8). |
| Test data (synthetic) | Otherwise valid payloads, unique PAN per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with mobile +916000000240 (first digit 6). | Customer created. |
| 2 | Call `createCustomer` (POST /customers) with mobile +915000000241 (first digit 5). | HTTP 422 `COMMON_VALIDATION` naming `mobileNumber`. |
| 3 | Call `createCustomer` (POST /customers) with +91900000024 (9 digits after +91). | HTTP 422 `COMMON_VALIDATION` naming `mobileNumber`. |
| 4 | Call `createCustomer` (POST /customers) with +9190000002420 (11 digits). | HTTP 422 `COMMON_VALIDATION` naming `mobileNumber`. |
| 5 | Call `createCustomer` (POST /customers) with 9000000243 (no +91). | HTTP 422 `COMMON_VALIDATION` naming `mobileNumber`. |

### TC-032: IFSC format validation

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. Rule `^[A-Z]{4}0[A-Z0-9]{6}$`. |
| Test data (synthetic) | Valid payloads except IFSC; unique mobile/PAN per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with IFSC "TEST1001234" (5th character not 0). | HTTP 422 `COMMON_VALIDATION` naming `ifsc`. |
| 2 | Call `createCustomer` (POST /customers) with IFSC "test0001234" (lower case). | HTTP 422 `COMMON_VALIDATION` naming `ifsc`. |
| 3 | Call `createCustomer` (POST /customers) with IFSC "TEST000123" (10 characters). | HTTP 422 `COMMON_VALIDATION` naming `ifsc`. |
| 4 | Call `createCustomer` (POST /customers) with IFSC "TEST0ABC123". | Customer created. |

### TC-033: Bank account number length boundaries (8, 9, 18, 19 digits)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. Rule 9–18 digits. |
| Test data (synthetic) | Valid payloads except account number; unique mobile/PAN per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with an 8-digit account "12345678". | HTTP 422 `COMMON_VALIDATION` naming the account number. |
| 2 | Call `createCustomer` (POST /customers) with a 9-digit account "123456789". | Customer created. |
| 3 | Call `createCustomer` (POST /customers) with an 18-digit account. | Customer created. |
| 4 | Call `createCustomer` (POST /customers) with a 19-digit account. | HTTP 422 `COMMON_VALIDATION` naming the account number. |
| 5 | Call `createCustomer` (POST /customers) with "12345678A". | HTTP 422 `COMMON_VALIDATION` naming the account number. |

### TC-034: PIN code boundaries (6 digits, first digit 1–9)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Valid payloads except PIN; unique mobile/PAN per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with PIN "100001". | Customer created. |
| 2 | Call `createCustomer` (POST /customers) with PIN "012345". | HTTP 422 `COMMON_VALIDATION` naming the PIN code. |
| 3 | Call `createCustomer` (POST /customers) with PIN "63600" (5 digits). | HTTP 422 `COMMON_VALIDATION`. |
| 4 | Call `createCustomer` (POST /customers) with PIN "6360011" (7 digits). | HTTP 422 `COMMON_VALIDATION`. |

### TC-035: Customer name length and character boundaries

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004, REQ-NFR-015 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. Names 2–120 characters; Unicode letters (English and Tamil), spaces, `.` `'` `-`. |
| Test data (synthetic) | Valid payloads except name; unique mobile/PAN per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers) with name "A" (1 character). | HTTP 422 `COMMON_VALIDATION` naming `fullName`. |
| 2 | Call `createCustomer` (POST /customers) with name "Ab" (2 characters). | Customer created. |
| 3 | Call `createCustomer` (POST /customers) with a 120-character letters-only name. | Customer created. |
| 4 | Call `createCustomer` (POST /customers) with a 121-character name. | HTTP 422 `COMMON_VALIDATION`. |
| 5 | Call `createCustomer` (POST /customers) with the Tamil-script name "சோதனை வாடிக்கையாளர்". | Customer created; name returned unchanged. |
| 6 | Call `createCustomer` (POST /customers) with name "Test123". | HTTP 422 `COMMON_VALIDATION`. |

### TC-036: Registration with no nominee is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Valid payload with `nominees: []`, mobile +919000000250. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers). | HTTP 422 `COMMON_VALIDATION` naming `nominees`; no customer created. |

### TC-037: Several invalid fields are all reported in one response

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-080 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Payload with mobile "12345", IFSC "BAD", PIN "000000", otherwise valid. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` (POST /customers). | HTTP 422 `COMMON_VALIDATION`; `details[]` contains one entry each for the mobile number, IFSC and PIN code. |

### TC-038: Identity document upload of an allowed type is listed as not verified

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-081 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer Thirty" REGISTERED; MGR-A signed in. |
| Test data (synthetic) | D-FILES: kyc-sample.pdf (100 KB), sample.jpg, sample.png. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createKycUploadUrl` with docType PAN, contentType application/pdf, sizeBytes of kyc-sample.pdf. | `uploadUrl`, `objectKey` and `expiresAt` (≈5 min) returned. |
| 2 | PUT kyc-sample.pdf to the upload URL; call `addKycDocument` with the objectKey. | `KycDocument` returned with `verification_status` NOT_VERIFIED. |
| 3 | Repeat steps 1–2 with sample.jpg (image/jpeg) and sample.png (image/png), docType PHOTO. | Both accepted and NOT_VERIFIED. |
| 4 | Call `listKycDocuments`. | Three documents listed, all NOT_VERIFIED. |

### TC-039: Upload size boundary: exactly 5 MB accepted, 1 byte over refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-081 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer Thirty" REGISTERED; MGR-A signed in. |
| Test data (synthetic) | D-FILES: exact-5MiB.pdf (5,242,880 bytes), over-5MiB.pdf (5,242,881 bytes). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createKycUploadUrl` with sizeBytes 5242880, application/pdf. | Upload URL issued. |
| 2 | Upload exact-5MiB.pdf and call `addKycDocument`. | Document added, NOT_VERIFIED. |
| 3 | Call `createKycUploadUrl` with sizeBytes 5242881. | HTTP 422 `FILE_TOO_LARGE`; no URL issued. |

### TC-040: Upload of a disallowed file type is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-081 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer Thirty" REGISTERED; MGR-A signed in. |
| Test data (synthetic) | D-FILES: sample.gif, sample.docx. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createKycUploadUrl` with contentType image/gif. | HTTP 422 `FILE_TYPE_NOT_ALLOWED`. |
| 2 | Call `createKycUploadUrl` with contentType application/vnd.openxmlformats-officedocument.wordprocessingml.document. | HTTP 422 `FILE_TYPE_NOT_ALLOWED`. |

### TC-041: Registering a KYC document whose upload never completed is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-081 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Error path |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer Thirty" REGISTERED; MGR-A signed in. |
| Test data (synthetic) | An objectKey from `createKycUploadUrl` with no file uploaded. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createKycUploadUrl`, do not upload; call `addKycDocument` with the objectKey. | HTTP 422 `FILE_NOT_UPLOADED`; no document listed. |

### TC-042: Manager marks an identity document verified; unmarked documents stay not verified

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-009 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer has two NOT_VERIFIED documents (PAN and PHOTO). MGR-A signed in. |
| Test data (synthetic) | D-CUST customer "Test Customer Thirty". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `setKycVerification` on the PAN document with status VERIFIED. | `verification_status` VERIFIED; `verified_by` MGR-A; `verified_at` set. |
| 2 | Call `listKycDocuments`. | PAN shows VERIFIED; PHOTO shows NOT_VERIFIED. |

### TC-043: Portal shows verified and not-verified status per KYC document

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005 / AC-009 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-104, SCR-102 |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Customer has one VERIFIED and one NOT_VERIFIED document. |
| Test data (synthetic) | D-CUST customer "Test Customer Thirty". |
| Change (v1.0) | SCR-104 cited: KYC documents card with a status chip and a "Mark verified" action per document and a verified counter; SCR-102 KYC column added as step 4. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A (D-STAFF). | MGR-A is signed in. |
| 2 | Open the customer detail (SCR-104) and look at the KYC documents card. | Each document shows its status; PAN "Verified", PHOTO "Not verified" with a "Mark verified" action; the counter reads 1 of 2 verified. |
| 3 | Choose "Mark verified" on the PHOTO document. | PHOTO now shows verified after refresh; the counter reads 2 of 2 verified. |
| 4 | Open Customers (SCR-102) and find the customer. | The KYC column shows 2 verified. |

### TC-044: Customer approval is refused until an identity document is verified

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-006 / AC-082 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer "Test Customer ThirtyOne" REGISTERED with only NOT_VERIFIED documents. |
| Test data (synthetic) | D-CUST. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `approveCustomer`. | HTTP 422 `CUST_KYC_NOT_VERIFIED`. |
| 2 | Call `getCustomer`. | Status remains REGISTERED. |

### TC-045: Customer with a verified identity document is approved

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-006 / AC-082 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer REGISTERED with a VERIFIED PAN document. |
| Test data (synthetic) | D-CUST. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `approveCustomer`. | Status APPROVED; `approved_by` MGR-A; `approved_at` set. |

### TC-046: Approving an already approved customer is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-006 / AC-082 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer APPROVED. |
| Test data (synthetic) | D-CUST. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `approveCustomer` again. | HTTP 409 `CUST_ALREADY_APPROVED`; `approved_at` unchanged. |

### TC-047: Ticket assignment is refused for a customer who is not approved, and allowed after approval

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-006, REQ-FR-016 / AC-010 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-DRAFT (DRAFT group of D-SCH20 with free tickets). Customer CUST-21 REGISTERED with a VERIFIED PAN. |
| Test data (synthetic) | D-CUST (CUST-21). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` on D-GRP-DRAFT for CUST-21. | HTTP 422 `GROUP_CUSTOMER_NOT_APPROVED`; no ticket created. |
| 2 | As MGR-A call `approveCustomer` for CUST-21. | Status APPROVED. |
| 3 | Call `assignTicket` again. | `Ticket` created with status ACTIVE, prize_status NON_PRIZED. |

### TC-048: Customer accepts the scheme agreement in the app; acceptance recorded with date and time

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007 / AC-011 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-003, SCR-005 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-22 APPROVED, holds a ticket in D-GRP-DRAFT, whose agreement file is uploaded; not yet accepted. |
| Test data (synthetic) | D-CUST (CUST-22); D-GRP-DRAFT. |
| Change (v1.0) | SCR-005 cited (accept and accepted states). The design has no "Agreements" menu: the agreement opens from the ticket. Whether "Accept agreement" is disabled until the checkbox is ticked is open (Q-68), so it is not checked here. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-22's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | From Home open the ticket's scheme agreement (SCR-005). | Group, ticket, chit value and installment are shown with the agreement PDF; the agreement can be downloaded; a note says acceptance is recorded with date and time and cannot be withdrawn. |
| 5 | Tick "I have read the agreement and accept its terms" and tap "Accept agreement". | Accepted state: a success banner "Agreement accepted" with the recorded date and time; the button reads "Accepted" and is disabled. |
| 6 | As MGR-A call `getTicket` for that ticket. | Agreement acceptance present with channel MOBILE and server `accepted_at`, matching the date and time shown in step 5. |

### TC-049: Customer agreement acceptance through the API stores server time

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007 / AC-011 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-23 APPROVED with an unaccepted ticket in D-GRP-DRAFT. |
| Test data (synthetic) | D-CUST (CUST-23). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-23's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Call `listMyAgreements`. | The ticket is listed with `accepted` false. |
| 5 | Call `acceptMyAgreement` with `{ confirm: true }`, noting the time before and after the call. | `AgreementAcceptance` returned; `accepted_at` lies between the two noted times; channel MOBILE. |
| 6 | Call `listMyAgreements`. | `accepted` true with `acceptedAt`. |

### TC-050: Repeat agreement acceptance recorded by staff is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007 / AC-083 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Ticket in D-GRP-DRAFT already has an agreement acceptance. |
| Test data (synthetic) | D-GRP-DRAFT. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `recordAgreementAcceptance` with acceptedOn = today. | HTTP 409 `AGREEMENT_ALREADY_ACCEPTED`; the original acceptance is unchanged. |

### TC-051: Recording acceptance when the group has no agreement file is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007, REQ-FR-017 / AC-083 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group "QA No Agreement" with no agreement file; one ticket assigned to an APPROVED customer. |
| Test data (synthetic) | Synthetic group. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `recordAgreementAcceptance` for that ticket. | HTTP 422 `GROUP_AGREEMENT_MISSING`; no acceptance stored. |

### TC-052: Staff record of a signed paper agreement stores the signed date and server time

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007 / AC-083 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Ticket in D-GRP-DRAFT with agreement file uploaded and no acceptance. |
| Test data (synthetic) | acceptedOn = yesterday's date; note "Paper copy QA-001". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `recordAgreementAcceptance`, noting the time before and after. | `AgreementAcceptance` with channel STAFF_RECORDED, `recorded_by` MGR-A, the signed-copy date = yesterday, and `accepted_at` server time between the noted times. |

### TC-053: Repeat agreement acceptance by the customer in the app is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-007 / AC-083 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-23's ticket agreement already accepted. |
| Test data (synthetic) | D-CUST (CUST-23). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-23's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Call `acceptMyAgreement` again. | HTTP 409 `AGREEMENT_ALREADY_ACCEPTED`. |

### TC-054: Accountant is refused customer registration, KYC verification and approval

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-084 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-A signed in. A REGISTERED customer with a NOT_VERIFIED document exists. |
| Test data (synthetic) | D-STAFF (ACC-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `createCustomer` (POST /customers) with a valid synthetic payload (+919000000260). | HTTP 403 `AUTH_PERMISSION_DENIED`; no customer created. |
| 2 | As ACC-A call `setKycVerification` VERIFIED on the document. | HTTP 403; document stays NOT_VERIFIED. |
| 3 | As ACC-A call `approveCustomer`. | HTTP 403; customer stays REGISTERED. |

### TC-055: Customer token is refused customer registration, KYC verification and approval

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-084 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 APPROVED. A REGISTERED customer exists. |
| Test data (synthetic) | D-CUST (CUST-1). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | With the customer token call `createCustomer` (POST /customers), `setKycVerification` and `approveCustomer`. | Each returns HTTP 403 `AUTH_PERMISSION_DENIED`; nothing changes. |

### TC-056: Bank-detail change applies only after a different authorised user approves

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-006, REQ-FR-004 / AC-013 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer CUST-6 APPROVED with bank account ending 0006. MGR-A (maker); MGR-B holds `approval.bank_detail`. |
| Test data (synthetic) | New bank: holder "Test Customer Six", account "000999991116", IFSC "TEST0009999", bank "Test Bank Two"; reason "Customer changed bank". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `requestBankDetailChange`. | HTTP 202 `ApprovalRequest` status PENDING, type BANK_DETAIL_CHANGE. |
| 2 | Call `getCustomer`. | Bank still shows account ending 0006. |
| 3 | As MGR-B call `decideApprovalRequest` APPROVE. | Request APPROVED. |
| 4 | Call `getCustomer`. | Bank shows "XXXXXX1116", IFSC TEST0009999 and bank "Test Bank Two". |

### TC-057: The maker cannot approve their own bank-detail change

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-006 / AC-013 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer CUST-6 APPROVED with bank account ending 0006. A BANK_DETAIL_CHANGE request made by OWN-A is PENDING. |
| Test data (synthetic) | Request from previous setup. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decideApprovalRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION`. |
| 2 | Call `getCustomer`. | Bank details unchanged. |

### TC-058: A checker without approval.bank_detail cannot approve a bank-detail change

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-006 / AC-013 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer CUST-6 APPROVED with bank account ending 0006. A BANK_DETAIL_CHANGE by MGR-B is PENDING. MGR-A has no `approval.bank_detail`. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `decideApprovalRequest` APPROVE. | HTTP 403 `AUTH_PERMISSION_DENIED`; request stays PENDING. |

### TC-059: A second bank-detail change while one is pending is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-006 / AC-013 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer CUST-6 APPROVED with bank account ending 0006. A BANK_DETAIL_CHANGE is PENDING. |
| Test data (synthetic) | Another synthetic bank account. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `requestBankDetailChange` again. | HTTP 409 `APPROVAL_ALREADY_PENDING`. |

### TC-060: Rejecting a bank-detail change needs a reason and leaves the details unchanged

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-006 / AC-013 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer CUST-6 APPROVED with bank account ending 0006. A BANK_DETAIL_CHANGE by MGR-A is PENDING. |
| Test data (synthetic) | Reason "Document mismatch". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-B call `decideApprovalRequest` REJECT with no reason. | HTTP 422 `APPROVAL_REASON_REQUIRED`. |
| 2 | Call again REJECT with the reason. | Request REJECTED with checker reason stored. |
| 3 | Call `getCustomer`. | Bank details unchanged. |

### TC-061: Users without customer.sensitive.view see masked data and cannot reveal or download KYC

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-003, REQ-NFR-004 / AC-014 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A has no `customer.sensitive.view`. Customer CUST-6 has a KYC document. |
| Test data (synthetic) | D-STAFF (MGR-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `getCustomer` for CUST-6. | Bank account "XXXXXX" + last 4; ID number last 4 only. |
| 2 | As MGR-A call `revealCustomerSensitiveData` for bankAccountNumber. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 3 | As MGR-A call `getKycDownloadUrl`. | HTTP 403 `AUTH_PERMISSION_DENIED`; no URL issued. |

### TC-062: Authorised reveal of bank and ID numbers is logged in the data-access log

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-004 / AC-014 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-B holds `customer.sensitive.view`. Customer CUST-6 exists. |
| Test data (synthetic) | Purpose "QA verification". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `revealCustomerSensitiveData` for bankAccountNumber and idDocumentNumber. | Full synthetic numbers returned. |
| 2 | As OWN-A call `listDataAccessLog` filtered by actor ACC-B and customer CUST-6. | An entry exists with ACC-B, CUST-6 and the server time of step 1. |

### TC-063: KYC download URL issuance is logged and the URL expires

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-004 / AC-014 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-B holds `customer.sensitive.view`. CUST-6 has a KYC PDF. |
| Test data (synthetic) | D-FILES. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `getKycDownloadUrl`. | `downloadUrl` and `expiresAt` ≈ 5 min ahead. |
| 2 | Download the file within 5 minutes. | The uploaded file is returned unchanged. |
| 3 | As OWN-A call `listDataAccessLog` for ACC-B. | An entry exists for the download URL issue. |
| 4 | Try the URL again after it expires. | Download refused by storage. |

### TC-064: Owner creates a scheme type that is available for new groups without a software change

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-012, REQ-NFR-013 / AC-015 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. No scheme type named "QA Scheme 20". |
| Test data (synthetic) | D-SCH20: name "QA Scheme 20", chitValue "100000.00", ticketCount 20, frequency MONTHLY, grossInstallment "5000.00". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createSchemeType`. | `SchemeType` returned, status ACTIVE, values as sent. |
| 2 | Call `listSchemeTypes`. | "QA Scheme 20" is listed. |
| 3 | Call `getSchemeRules` for it. | No rule set is active; `isComplete` false / missing rules listed (no built-in values). |

### TC-065: Owner creates a scheme type through the portal

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-012, REQ-NFR-013 / AC-015 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-105 (scheme detail); create form: SCR not designed |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | OWN-A signed in to the portal. |
| Test data (synthetic) | Name "QA Scheme Quarterly", chit value 60000.00, 12 tickets, QUARTERLY, installment 5000.00. |
| Change (v1.0) | Step 3 added for the designed scheme detail (SCR-105 "Scheme values" card with the installment × tickets check). The create form and list are not designed (Q-68); step 2 stays outcome-based. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as OWN-A (D-STAFF). | OWN-A is signed in. |
| 2 | Open Schemes, create a new scheme type with the data above and save. | Success message; the scheme type appears in the list with frequency Quarterly. |
| 3 | Open the new scheme type (SCR-105 layout). | "Scheme values" shows chit value 60,000, tickets/rounds 12, frequency Quarterly, gross installment 5,000, and the check "5,000 × 12 = 60,000" as met. No rule set is active yet. |

### TC-066: Scheme type whose installment × tickets does not equal the chit value is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-012 / AC-085 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. |
| Test data (synthetic) | Name "QA Inconsistent", chitValue "99999.00", ticketCount 20, grossInstallment "5000.00". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createSchemeType`. | HTTP 422 `SCHEME_VALUES_INCONSISTENT`; not saved. |

### TC-067: Scheme type with a duplicate name is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-012 / AC-085 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | "QA Scheme 20" exists. |
| Test data (synthetic) | Same name, consistent values 10000.00 / 2 / 5000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createSchemeType`. | HTTP 409 `SCHEME_NAME_EXISTS`. |

### TC-068: Scheme type ticket-count boundaries (1, 2, 200, 201)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-012 / AC-085 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-63** (answer: the SA adds new specific error codes in an LLD minor version; code names not yet published). OWN-A signed in. ENT-013 CHECK 2–200. |
| Test data (synthetic) | Consistent values per step: 1×10000.00=10000.00; 2×5000.00; 200×500.00=100000.00; 201×500.00=100500.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createSchemeType` with ticketCount 2. | Created. |
| 2 | Call with ticketCount 200. | Created. |
| 3 | Call with ticketCount 1. | Not saved; error code Pending Q-63. |
| 4 | Call with ticketCount 201. | Not saved; error code Pending Q-63. |

### TC-069: Commission percentage boundaries (0, 0.01, 100, 100.01)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-086 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | OWN-A signed in. "QA Scheme 20" has no pending rule set (reject or approve between steps as needed). |
| Test data (synthetic) | Rule set R20 (D-SCH20) with commission varied. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with commission_pct 0. | HTTP 422 `SCHEME_RULE_INVALID` naming commission_pct. |
| 2 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with 0.01. | HTTP 202; rule set PENDING_APPROVAL (reject it before the next step). |
| 3 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with 100. | HTTP 202 (reject it afterwards). |
| 4 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with 100.01. | HTTP 422 `SCHEME_RULE_INVALID`. |

### TC-070: Minimum bid above maximum bid is refused; equal values accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-086 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | As above. |
| Test data (synthetic) | R20 with basis AMOUNT; min/max varied. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with min 90000.01, max 90000.00. | HTTP 422 `SCHEME_RULE_INVALID` naming the bid limits. |
| 2 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with min 90000.00, max 90000.00. | HTTP 202 PENDING_APPROVAL. |

### TC-071: Maximum bid limit against chit value (AMOUNT) and 100 (PCT_OF_CHIT_VALUE)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-086 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | As above; chit value 100000.00. |
| Test data (synthetic) | R20 with basis and max varied. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with basis AMOUNT, max 100000.00. | Accepted (PENDING_APPROVAL; reject before next step). |
| 2 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with basis AMOUNT, max 100000.01. | HTTP 422 `SCHEME_RULE_INVALID`. |
| 3 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with basis PCT_OF_CHIT_VALUE, min 70, max 100. | Accepted. |
| 4 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with basis PCT_OF_CHIT_VALUE, max 100.01. | HTTP 422 `SCHEME_RULE_INVALID`. |

### TC-072: Negative grace period or penalty value is refused; zero is accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-086 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | As above. |
| Test data (synthetic) | R20 with grace/penalty varied. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with grace_period_days -1. | HTTP 422 `SCHEME_RULE_INVALID` naming grace_period_days. |
| 2 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with late_penalty_value -0.01. | HTTP 422 naming late_penalty_value. |
| 3 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with grace 0 and penalty value 0. | Accepted (PENDING_APPROVAL). |

### TC-073: Several invalid rule values are all named

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-086 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | As above. |
| Test data (synthetic) | commission 0, min > max, grace -1. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `proposeSchemeRules` (POST /scheme-types/{id}/rules). | HTTP 422 `SCHEME_RULE_INVALID`; `details[]` names commission_pct, the bid limits and grace_period_days. |

### TC-074: Scheme rules become active only after a second authorised user approves; previous set superseded

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-NFR-006 / AC-017, AC-087 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | "QA Scheme 20" has active rule set v1 (commission 5.00). OWN-A proposer; MGR-B holds `approval.scheme_rule`. |
| Test data (synthetic) | Rule set v2 = R20 with commission 4.50; changeReason "QA rate change". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `proposeSchemeRules` (POST /scheme-types/{id}/rules) with v2. | HTTP 202; v2 PENDING_APPROVAL; approval request PENDING. |
| 2 | Call `getSchemeType`. | Active rule set is still v1 (commission 5.00); pending change shown. |
| 3 | As MGR-B call `decideApprovalRequest` APPROVE. | Approval APPROVED. |
| 4 | Call `getSchemeRules` for v2 and v1. | v2 ACTIVE (commission 4.50); v1 SUPERSEDED. |

### TC-075: Proposer cannot approve their own rule set

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-NFR-006 / AC-087 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A rule set proposed by OWN-A is PENDING_APPROVAL. |
| Test data (synthetic) | D-SCH20. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decideApprovalRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION`; rule set stays PENDING_APPROVAL. |

### TC-076: A second rule proposal while one is pending is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015 / AC-087 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A rule set is PENDING_APPROVAL. |
| Test data (synthetic) | Any valid R20 variant. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `proposeSchemeRules` (POST /scheme-types/{id}/rules) again. | HTTP 409 `APPROVAL_ALREADY_PENDING`. |

### TC-077: A user without approval.scheme_rule cannot approve a rule set

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-NFR-006 / AC-017 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A rule set proposed by OWN-A is PENDING_APPROVAL. MGR-A lacks `approval.scheme_rule`. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `decideApprovalRequest` APPROVE. | HTTP 403 `AUTH_PERMISSION_DENIED`; still PENDING_APPROVAL. |

### TC-078: An approved rule change does not alter an already active group's pinned rules

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-NFR-006 / AC-017 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, pinned to rule set v1 of "QA Scheme 20". |
| Test data (synthetic) | Rule v2 approved as in the rule-approval case. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After v2 becomes ACTIVE, call `getGroup` for D-GRP-A. | `rule_set_id` is still v1 (LLD §3.2: a group pins the set active at activation). |

### TC-079: Owner creates a group: draft, unique code, values copied from the scheme type

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-013 / AC-018, AC-088 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | "QA Scheme 20" has an ACTIVE complete rule set. |
| Test data (synthetic) | Group "QA Group New", firstDueDate = 1st of next month, auctionDayOffsetDays 5. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createGroup`. | `Group` status DRAFT; `group_code` = `GRP-` + 4 digits; chit value 100000.00, installment 5000.00, duration 20, MONTHLY, member limit 20, first due date and offset as sent; current_cycle 0. |
| 2 | Create a second group the same way and compare codes. | The two group codes differ. |

### TC-080: Group creation under a scheme with no active rule set is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-013 / AC-088 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Scheme type "QA Scheme Quarterly" has no ACTIVE rule set. |
| Test data (synthetic) | Group "QA Group Invalid". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createGroup` under it. | HTTP 422 `SCHEME_NOT_ACTIVE`; no group created. |

### TC-081: Owner creates a group through the portal

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-013 / AC-018 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-105 ("Create group" entry), SCR-106 (group detail); create form: SCR not designed |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | OWN-A signed in; "QA Scheme 20" active. |
| Test data (synthetic) | Group "QA Group Web". |
| Change (v1.0) | Entry point ("Create group" on the scheme, SCR-105) and the result screen (SCR-106 "Group details" card) cited. The create form is not designed (Q-68). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as OWN-A (D-STAFF). | OWN-A is signed in. |
| 2 | Open "QA Scheme 20" (SCR-105), choose "Create group", enter the first due date and auction schedule, and save. | The group detail (SCR-106) opens: a GRP- code with a Draft chip; "Group details" shows the scheme, installment 5,000, duration 20, member limit 20 and the auction schedule; "Tickets (0 of 20)". |

### TC-082: Ticket assignment stops at the member limit

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-016 / AC-020 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Boundary |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group of D-SCH2 (member limit 2) with 1 ticket assigned. CUST-7, CUST-8 APPROVED. |
| Test data (synthetic) | D-SCH2; D-CUST. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` for CUST-7. | Ticket 2 created (2 of 2). |
| 2 | Call `assignTicket` for CUST-8. | HTTP 422 `GROUP_MEMBER_LIMIT_REACHED`. |

### TC-083: Approved customer gets tickets in two different groups

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-009 / AC-021 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Two DRAFT groups with free tickets. CUST-9 APPROVED. |
| Test data (synthetic) | D-CUST (CUST-9). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` in group 1 for CUST-9. | Ticket created. |
| 2 | Call `assignTicket` in group 2 for CUST-9. | Ticket created. |

### TC-084: Second ticket in one group is accepted when the scheme permits it

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-009 / AC-021 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group of D-SCH20 (rule multiple_tickets_per_customer = true). CUST-1 holds one ticket. |
| Test data (synthetic) | D-SCH20. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` for CUST-1 again. | Second ticket created for CUST-1. |

### TC-085: Second ticket in one group is refused when the scheme does not permit it

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-009 / AC-021 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group of D-SCH3 (multiple_tickets_per_customer = false). CUST-10 holds one ticket. |
| Test data (synthetic) | D-SCH3. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` for CUST-10 again. | HTTP 422 `GROUP_MULTIPLE_TICKETS_NOT_ALLOWED`. |

### TC-086: Ticket assignment to an active group is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-016 / AC-089 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE. CUST-11 APPROVED. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` on D-GRP-A. | HTTP 409 `GROUP_NOT_DRAFT`. |

### TC-087: Assigning an already used ticket number is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-016 / AC-089 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group with ticket number 3 assigned. CUST-12 APPROVED. |
| Test data (synthetic) | ticketNumber 3. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `assignTicket` with ticketNumber 3 for CUST-12. | HTTP 409 `GROUP_TICKET_NUMBER_TAKEN`. |

### TC-088: Activation is refused while a scheme rule is not set; no default values are offered

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-NFR-013 / AC-016 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Scheme "QA Scheme Gap" (2 tickets) with an ACTIVE rule set where late_penalty_method and late_penalty_value are null. DRAFT group under it with every other check met. |
| Test data (synthetic) | Synthetic scheme. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getSchemeRules`. | `isComplete` false; `missingRules[]` lists the penalty fields; the null fields carry no value. |
| 2 | Call `getActivationCheck`. | The rule-set check has passed = false. |
| 3 | As OWN-A call `activateGroup`. | HTTP 422 `GROUP_ACTIVATION_BLOCKED` naming the incomplete rule set; group stays DRAFT. |

### TC-089: Activation with every check missing lists every missing item

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-017, REQ-NFR-009 / AC-023 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | New DRAFT group under "QA Scheme Gap" (active rule set incomplete); no tickets, no agreement file, no regulatory approval. |
| Test data (synthetic) | Synthetic group. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getActivationCheck`. | `ready` false; all five checks (rule set, membership, agreement acceptances, regulatory approval, agreement file) passed = false. |
| 2 | As OWN-A call `activateGroup`. | HTTP 422 `GROUP_ACTIVATION_BLOCKED`; `details[]` names all five missing items. |

### TC-090: Activation check clears each item as it is supplied, then activation succeeds

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-017, REQ-NFR-009 / AC-023 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group of D-SCH2 under an ACTIVE complete rule set; no tickets, agreement file, acceptances or regulatory approval. |
| Test data (synthetic) | CUST-13, CUST-14 APPROVED; agreement PDF; authority "QA Test Authority", reference "QA-REG-0002", approval date today. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Assign tickets to CUST-13 and CUST-14; call `activateGroup`. | `GROUP_ACTIVATION_BLOCKED` naming agreement file, acceptances and regulatory approval, not membership. |
| 2 | Upload the agreement (`createGroupDocumentUploadUrl`, `setGroupAgreement`); activate. | Blocked naming acceptances and regulatory approval only. |
| 3 | Record both acceptances (`recordAgreementAcceptance`); activate. | Blocked naming the Tamil Nadu regulatory approval only. |
| 4 | Call `addRegulatoryApproval`; activate. | Group ACTIVE. |

### TC-091: Portal activation check shows each missing item

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-017 / AC-023 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-106 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | DRAFT group missing the regulatory approval only. OWN-A signed in. |
| Test data (synthetic) | Synthetic group. |
| Change (v1.0) | **Expected result changed to the designed behaviour, not to a new rule.** SCR-106 shows the activation check before the owner acts: a "Activation blocked: n checks not met" banner naming the failed checks, a red cross per failed check, and "Activate group" disabled. The server refusal on an activation call is still covered by TC-089. Priority raised to P2 (it is the only UI check of AC-023's "missing item named"). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as OWN-A (D-STAFF). | OWN-A is signed in. |
| 2 | Open the group (SCR-106) and look at "Activation check". | Five checks are listed: active complete rule set; all tickets assigned; agreement accepted for every ticket; Tamil Nadu regulatory approval recorded; group agreement file uploaded. Regulatory approval is marked not met; the other four are marked met. |
| 3 | Look at the banner and the "Activate group" action. | An "Activation blocked" error banner gives the number of checks not met (1) and names the missing regulatory approval; "Activate group" is disabled; status chip stays Draft. |
| 4 | Record the regulatory approval for the group, reopen it and activate it. | All five checks are marked met and the group activates (AC-023). |

### TC-092: Activating a compliant group pins the rules, sets cycle 1 and raises cycle 1 dues

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-017, REQ-FR-018 / AC-090, AC-024 / FLOW-### pending design — Understanding journey J1 (onboarding, scheme and group set-up) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group of D-SCH20 with 20 tickets, all acceptances, agreement file and a regulatory approval; ACTIVE complete rule set v1. |
| Test data (synthetic) | D-GRP-A set-up data. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getActivationCheck`. | `ready` true; five checks, each passed = true. |
| 2 | As OWN-A call `activateGroup`. | Group ACTIVE; `rule_set_id` = v1; `current_cycle` 1; `activated_by` OWN-A. |
| 3 | After the dues job has run, call `listDues` for the group, cycle 1. | 20 dues, one per ticket, gross 5000.00, status PENDING, due date = first due date. |

### TC-093: Activity in one active group does not change another group

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-014 / AC-019 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A and D-GRP-B both ACTIVE with cycle 1 dues. |
| Test data (synthetic) | Payment 5000.00 CASH on GRP-A/04; round scheduled in D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Record `listDues`, `listAuctionRounds` and `getTicketStatement` for every D-GRP-B ticket. | Baseline captured. |
| 2 | In D-GRP-A record and verify the payment; schedule an auction round. | Both succeed in D-GRP-A. |
| 3 | Repeat the D-GRP-B reads. | Identical to the baseline. |

### TC-094: Winning ticket becomes prized and not eligible; the customer's other ticket stays eligible

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-010 / AC-022 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE; CUST-1 holds GRP-A/01 and GRP-A/02. Round 1 open. |
| Test data (synthetic) | Bid 80000.00 on GRP-A/01 as the only bid. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Enter the bid and close the round. | GRP-A/01 wins. |
| 2 | Call `listGroupTickets`. | GRP-A/01: PRIZED, `eligibleToBid` false; GRP-A/02: NON_PRIZED, `eligibleToBid` true. |

### TC-095: Manager is refused scheme, rule, group, activation and regulatory operations

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-091 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. A DRAFT group exists. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `createSchemeType`, `proposeSchemeRules`, `createGroup`, `activateGroup` and `addRegulatoryApproval`. | Each returns HTTP 403 `AUTH_PERMISSION_DENIED`; nothing is created or changed. |

### TC-096: Accountant is refused scheme and group administration, including ticket assignment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-091 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-A signed in. A DRAFT group and an APPROVED customer exist. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `createSchemeType`, `proposeSchemeRules`, `createGroup`, `activateGroup`, `addRegulatoryApproval` and `assignTicket`. | Each returns HTTP 403 `AUTH_PERMISSION_DENIED`. |

### TC-097: Cycle 2 dues include prized tickets

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-018 / AC-024 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). D-GRP-A: round 1 closed, GRP-A/01 PRIZED. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Wait for `GenerateDuesJob` to raise cycle 2 dues. | Pending Q-54 (when cycle 2 dues are raised). |
| 2 | Call `listDues` for D-GRP-A cycle 2. | 20 dues, one per ACTIVE ticket, including prized GRP-A/01. |

### TC-098: Re-running the dues job for the same cycle creates no duplicate dues

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-018 / AC-092 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Error path |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. No on-demand job trigger in test (Q-63): the next scheduled 00:30 run is used. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Count cycle 1 dues with `listDues`. | 20. |
| 2 | Let `GenerateDuesJob` run again (next scheduled 00:30 run; no on-demand trigger in test, Q-63). | Job completes without error. |
| 3 | Count cycle 1 dues again; read `getTicketStatement` for GRP-A/05. | Still 20; GRP-A/05 has exactly one cycle 1 `DUE_RAISED` line. |

### TC-099: Cash payment is saved awaiting verification with no receipt

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-025 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. ACC-A signed in. |
| Test data (synthetic) | GRP-A/03 cycle 1 due; CASH 5000.00, paidOn today. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPayment` (POST /payments, new Idempotency-Key). | HTTP 201; status PENDING_VERIFICATION; `recorded_by` ACC-A; no receipt; `ledger_entry_id` null. |
| 2 | Call `listDues` for GRP-A/03. | paid_amount 0.00; status PENDING. |

### TC-100: Bank-transfer payment with a reference is saved awaiting verification

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-025 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. ACC-A signed in. |
| Test data (synthetic) | GRP-A/04; BANK_TRANSFER 5000.00; bankReference "QAUTR0000001". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPayment` (POST /payments, new Idempotency-Key). | HTTP 201; PENDING_VERIFICATION; mode BANK_TRANSFER; reference stored; no receipt. |

### TC-101: Collection staff records a payment on the portal collection screen

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-025 / FLOW-### pending — Understanding journey J2 (collections) / SCR-107, SCR-108 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j2-collections.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. |
| Test data (synthetic) | GRP-A/05; CASH 5000.00; paid on today. |
| Change (v1.0) | SCR-107/108 cited; steps follow the "Record payment" screen (due card, payment details, "Saved as Pending verification" notice) and the "Pending verification" tab. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as ACC-A (D-STAFF) and open Collections → Record payment (SCR-107). | The Record payment screen is shown. |
| 2 | Search "GRP-A/05" in "Ticket or customer". | The cycle 1 due card shows due date, gross installment 5,000, paid so far 0 and outstanding 5,000, with a Pending chip. |
| 3 | Enter amount 5,000, paid on today, mode Cash; choose "Record payment". | Notice "Saved as Pending verification": no receipt is issued yet and a different accountant must verify it; no receipt number is shown. |
| 4 | Open Collections → Verify payments (SCR-108), "Pending verification" tab. | The payment is listed with amount 5,000, mode Cash and "Recorded by" ACC-A. |

### TC-102: Payment amount boundaries: 0 and negative refused, 0.01 accepted, 3 decimals refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-093 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. |
| Test data (synthetic) | GRP-A/06 CASH. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key) with amount "0.00". | HTTP 422 `COMMON_VALIDATION` naming amount. |
| 2 | Call `recordPayment` (POST /payments, new Idempotency-Key) with "-1.00". | HTTP 422 `COMMON_VALIDATION`. |
| 3 | Call `recordPayment` (POST /payments, new Idempotency-Key) with "1.005". | HTTP 422 `COMMON_VALIDATION` (2 decimals, LLD §8). |
| 4 | Call `recordPayment` (POST /payments, new Idempotency-Key) with "0.01". | HTTP 201 PENDING_VERIFICATION. |

### TC-103: Payment above the outstanding balance is refused; equal to it is accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-093 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. Depends on SA assumption "no overpayment" (LLD §14, pending PM/CLIENT confirmation; not an open Q). |
| Test data (synthetic) | GRP-A/07, outstanding 5000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key) with "5000.01". | HTTP 422 `COLL_AMOUNT_EXCEEDS_OUTSTANDING`. |
| 2 | Call `recordPayment` (POST /payments, new Idempotency-Key) with "5000.00". | HTTP 201 PENDING_VERIFICATION. |

### TC-104: Bank transfer without a reference is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-093 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. |
| Test data (synthetic) | GRP-A/08 BANK_TRANSFER 5000.00, no bankReference. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key). | HTTP 422 `COLL_BANK_REFERENCE_REQUIRED`. |

### TC-105: Paid-on date in the future is refused; today is accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-093 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. Business dates in Asia/Kolkata. |
| Test data (synthetic) | GRP-A/09 CASH 1000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key) with paidOn = tomorrow (IST). | HTTP 422 `COMMON_VALIDATION` naming paidOn. |
| 2 | Call `recordPayment` (POST /payments, new Idempotency-Key) with paidOn = today (IST). | HTTP 201. |

### TC-106: Payment against a fully paid due is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-093 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | GRP-A/10 cycle 1 due PAID. |
| Test data (synthetic) | CASH 100.00 against that due. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key) with dueId of the paid due. | HTTP 422 `COLL_DUE_NOT_OPEN`. |

### TC-107: Resending a payment with the same idempotency key and body posts it once

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-024 / AC-029, AC-094 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. |
| Test data (synthetic) | GRP-A/11 CASH 5000.00; fixed Idempotency-Key K1. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPayment` with K1. | HTTP 201; payment P1. |
| 2 | Call again with K1 and the identical body. | Same response as step 1 (payment id P1). |
| 3 | Call `listPayments` for GRP-A/11. | Exactly one payment. |

### TC-108: Same idempotency key with a different body is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-024 / AC-094 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment recorded with key K2 for GRP-A/12, 2000.00. |
| Test data (synthetic) | Same K2, amount 2500.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` with K2 and the changed body. | HTTP 409 `COMMON_IDEMPOTENCY_CONFLICT`; no new payment. |

### TC-109: Duplicate bank reference among live payments is refused; reusable after rejection

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-024 / AC-094 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A PENDING payment with reference "QAUTR0000001" exists (GRP-A/04). |
| Test data (synthetic) | GRP-A/13 BANK_TRANSFER 5000.00 reference "QAUTR0000001". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` (POST /payments, new Idempotency-Key) for GRP-A/13. | HTTP 409 `COLL_DUPLICATE_BANK_REFERENCE`. |
| 2 | As ACC-B reject the GRP-A/04 payment with reason "Wrong ticket entered". | GRP-A/04 payment REJECTED. |
| 3 | Call `recordPayment` (POST /payments, new Idempotency-Key) for GRP-A/13 again with a new key. | HTTP 201 (rejected payments are excluded from uniqueness). |

### TC-110: Payment without an Idempotency-Key header is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-024 / AC-094 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Error path |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, cycle 1 dues PENDING (5000.00 each). Receipt series active. |
| Test data (synthetic) | GRP-A/14 CASH 5000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayment` with no Idempotency-Key. | HTTP 400 `COMMON_IDEMPOTENCY_KEY_REQUIRED`; nothing saved. |

### TC-111: A different accountant verifies a payment: receipt, ledger entry and due update in one step

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021, REQ-NFR-005 / AC-026, AC-096 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment of 5000.00 on GRP-A/03 recorded by ACC-A, PENDING_VERIFICATION. Series next "QA-R-000010". |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `verifyPayment`. | `payment` VERIFIED (`verified_by` ACC-B); `receipt` number "QA-R-000010". |
| 2 | Call `listDues` for GRP-A/03. | paid_amount 5000.00; status PAID. |
| 3 | Call `getTicketStatement` for GRP-A/03. | A `PAYMENT_RECEIVED` line of -5000.00; running balance 0.00. |
| 4 | Call `getReceiptSeries`. | nextNumber 11. |

### TC-112: Customer views the verified receipt in the app

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021, REQ-FR-049 / AC-026 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-006, SCR-007 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-3 owns GRP-A/03 with a verified payment and receipt. |
| Test data (synthetic) | D-CUST (CUST-3). |
| Change (v1.0) | SCR-006/007 cited; step 4 follows the Payments → Receipts tab and the receipt detail fields; step 5 added for "Download receipt (PDF)". |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-3's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Open Payments (SCR-006), "Receipts" tab, and select the receipt. | The receipt row shows the receipt number, date, mode, ticket, amount and "Verified". The receipt detail (SCR-007) shows the company block, amount received with a Verified chip, receipt no., customer and customer code, ticket, cycle, mode, paid on and verified on; receipt number and amount match the portal receipt. |
| 5 | Choose "Download receipt (PDF)". | The receipt PDF downloads and shows the same receipt number and amount. |

### TC-113: Consecutive verifications issue distinct, consecutive receipt numbers

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021 / AC-026 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Two PENDING payments recorded by ACC-A. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B verify both payments. | Receipt numbers differ and are consecutive in the series. |

### TC-114: The recorder cannot verify their own payment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021 / AC-095 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment recorded by ACC-A PENDING_VERIFICATION. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `verifyPayment`. | HTTP 403 `COLL_SELF_VERIFICATION`; no receipt; payment stays PENDING_VERIFICATION. |

### TC-115: Verifying a payment that is not pending is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021 / AC-095 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | One VERIFIED and one REJECTED payment. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `verifyPayment` on the VERIFIED payment with a new key. | HTTP 409 `COLL_PAYMENT_NOT_PENDING`; no second receipt. |
| 2 | Call `verifyPayment` on the REJECTED payment. | HTTP 409 `COLL_PAYMENT_NOT_PENDING`. |

### TC-116: Verification is refused while no receipt series is active

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021, REQ-FR-003 / AC-095 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Error path |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Fresh environment where the seeded receipt series has `isActive = false`. Payment recorded by ACC-A. |
| Test data (synthetic) | Seed data. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `verifyPayment`. | HTTP 409 `SETTINGS_RECEIPT_SERIES_NOT_SET`; payment stays PENDING_VERIFICATION; no receipt or ledger entry. |

### TC-117: Rejecting a wrong entry needs a 5–255 character reason and posts nothing

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020 / AC-097 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment by ACC-A PENDING_VERIFICATION on GRP-A/15. Depends on SA assumption `rejectPaymentEntry` (LLD §14). |
| Test data (synthetic) | Reasons of length 0, 4, 5, 256. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `rejectPaymentEntry` with an empty reason. | HTTP 422 `COMMON_VALIDATION`. |
| 2 | Call with a 4-character reason. | HTTP 422 `COMMON_VALIDATION`. |
| 3 | Call with a 256-character reason. | HTTP 422 `COMMON_VALIDATION`. |
| 4 | Call with the 5-character reason "Wrong". | Payment REJECTED; rejection_reason stored. |
| 5 | Check `getPayment`, `listDues` and `getTicketStatement` for GRP-A/15. | No receipt; no ledger line; due unchanged. |

### TC-118: Partial then full payment: status, outstanding balance and history

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-022 / AC-027 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | GRP-A/16 cycle 1 due 5000.00 PENDING. |
| Test data (synthetic) | Payment 1: CASH 2000.00; payment 2: CASH 3000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Record payment 1 (ACC-A), verify (ACC-B). | Due PARTIALLY_PAID; outstanding 3000.00. |
| 2 | Record payment 2, verify. | Due PAID; outstanding 0.00. |
| 3 | Call `listPayments` for GRP-A/16. | Both payments listed with receipt numbers. |

### TC-119: Unpaid due past the grace period shows overdue

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-022, REQ-FR-023 / AC-027, AC-028 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group "QA Overdue" of D-SCH2 (grace 0) activated with first due date in the past (yesterday, IST); due unpaid. `OverdueJob` has run since (scheduled 01:00 run; no on-demand trigger in test, Q-63). |
| Test data (synthetic) | D-SCH2. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `listDues` for the group. | The unpaid cycle 1 dues show OVERDUE. |
| 2 | Call `listOverdueDues`. | Each overdue due listed with ticket code, customer name, mobile and days overdue. |

### TC-120: Manager cannot verify or reject a payment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-098 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment by ACC-A PENDING_VERIFICATION. |
| Test data (synthetic) | D-STAFF (MGR-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `verifyPayment`. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 2 | As MGR-A call `rejectPaymentEntry` with a valid reason. | HTTP 403 `AUTH_PERMISSION_DENIED`; still PENDING_VERIFICATION. |

### TC-121: Customer token cannot record a payment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-098 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-3 signed in. |
| Test data (synthetic) | D-CUST (CUST-3). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-3's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | With the customer token call `recordPayment` for GRP-A/03. | HTTP 403 `AUTH_PERMISSION_DENIED`; no payment. |

### TC-122: FLAT late penalty applied once after the grace period

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-023 / AC-028 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group "QA Late" of a 2-ticket scheme activated with first due date in the past; `OverdueJob` runs (scheduled 01:00 run; no on-demand trigger in test, Q-63). Rule: grace 0, FLAT 50.00. |
| Test data (synthetic) | Due 5000.00 unpaid. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After the first `OverdueJob` run past due date + grace, call `listDues`. | Due OVERDUE; penalty_amount 50.00; effective_amount 5050.00. |
| 2 | After a second daily run, call `listDues` and `getTicketStatement`. | penalty_amount still 50.00; exactly one `LATE_PENALTY` line of +50.00. |

### TC-123: PCT_ONCE late penalty applied once as a percentage

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-023 / AC-028 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group "QA Late" of a 2-ticket scheme activated with first due date in the past; `OverdueJob` runs (scheduled 01:00 run; no on-demand trigger in test, Q-63). Rule: grace 0, PCT_ONCE 2.00. |
| Test data (synthetic) | Due 5000.00 unpaid. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After the first run past grace, call `listDues`. | penalty_amount 100.00 (2% of 5000.00); effective 5100.00. |
| 2 | After the next daily run, re-read. | penalty_amount unchanged; one `LATE_PENALTY` line. |

### TC-124: INTEREST_PA_DAILY late interest recomputed daily on the balance

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-023 / AC-028 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Formula per Q-61 answer: daily amount = balance × rate % ÷ 365 (Actual/365), each day's amount rounded down to the paise, accruing from the first day after due date + grace. Group "QA Late" of a 2-ticket scheme activated with first due date in the past; `OverdueJob` runs (scheduled 01:00 run; no on-demand trigger in test, Q-63). Rule: grace 0, INTEREST_PA_DAILY 18.00. |
| Test data (synthetic) | Due 5000.00 unpaid for 4 days after due date (each daily amount is 2.46 whether or not the balance includes earlier interest). |

| Step | Action | Expected result |
|---|---|---|
| 1 | After the first `OverdueJob` run past due date + grace (day 1), call `listDues`. | Due OVERDUE; penalty_amount 2.46 (5000.00 × 18 % ÷ 365 = 2.4657…, rounded down to the paise). |
| 2 | After the 4th daily run, call `listDues`. | penalty_amount 9.84 (4 × 2.46); effective_amount 5009.84. |
| 3 | Call `getTicketStatement`. | `LATE_PENALTY` lines totalling +9.84. |

### TC-125: Grace period boundary: not overdue on the last grace day, overdue the day after

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-023 / AC-028 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group with grace 5 days; due date D. `OverdueJob` rule: overdue when due_date + grace < today (LLD §4.4 rule 6). |
| Test data (synthetic) | Due unpaid. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On date D+5, after the job run, call `listDues`. | Status PENDING; no penalty. |
| 2 | On date D+6, after the job run, call `listDues`. | Status OVERDUE; penalty applied. |

### TC-126: Overdue ticket bid eligibility follows the scheme rule

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-023, REQ-FR-029 / AC-028 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group X rule overdue_ticket_may_bid false; group Y rule true; each has an OVERDUE non-prized ticket and an open round. |
| Test data (synthetic) | Bid within limits for each overdue ticket. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `listGroupTickets` on X. | Overdue ticket `eligibleToBid` false. |
| 2 | In X, `placeBid` for the overdue ticket. | HTTP 422 `AUCTION_TICKET_NOT_ELIGIBLE`; the bid is stored as REJECTED. |
| 3 | Call `listGroupTickets` on Y. | Overdue ticket `eligibleToBid` true. |
| 4 | In Y, `placeBid` for the overdue ticket. | HTTP 201; bid ACCEPTED. |

### TC-127: Reversal of a verified payment applies after approval and keeps the original

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-025, REQ-NFR-006, REQ-NFR-005 / AC-030, AC-072 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment P (5000.00 on GRP-A/17) VERIFIED with receipt R1. ACC-A maker; MGR-B holds `approval.payment_adjustment`. |
| Test data (synthetic) | Reason "Cheque bounced in test". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `requestPaymentAdjustment` kind REVERSAL with reason. | HTTP 202 ApprovalRequest PENDING; payment still VERIFIED. |
| 2 | As MGR-B call `decideApprovalRequest` APPROVE. | APPROVED. |
| 3 | Call `getPayment` P. | Status REVERSED; receipt R1 and reason still visible. |
| 4 | Call `getTicketStatement` GRP-A/17. | Original `PAYMENT_RECEIVED` line unchanged plus a `PAYMENT_REVERSAL` +5000.00 line referencing it. |
| 5 | Call `listDues`. | Due recalculated: paid 0.00, outstanding 5000.00. |

### TC-128: Correction of a verified payment creates a new posted payment and receipt

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-025, REQ-NFR-006 / AC-030, AC-072 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment P (5000.00 on GRP-A/18) VERIFIED with receipt R1. ACC-A maker; MGR-B holds `approval.payment_adjustment`. |
| Test data (synthetic) | Correction: amount 4000.00, CASH, paidOn today; reason "Amount keyed wrongly". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `requestPaymentAdjustment` kind CORRECTION with the corrected values. | HTTP 202 PENDING. |
| 2 | As MGR-B approve. | Original payment REVERSED; a new VERIFIED payment of 4000.00 with `reverses_payment_id` = original and a new receipt number. |
| 3 | Call `getTicketStatement` GRP-A/18. | Original line, reversal line and new `PAYMENT_RECEIVED` -4000.00 line; reason and user shown. |

### TC-129: Adjustment of an unverified payment is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-025 / AC-030 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payment PENDING_VERIFICATION. |
| Test data (synthetic) | kind REVERSAL; reason "Test reason". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `requestPaymentAdjustment`. | HTTP 409 `COLL_PAYMENT_NOT_VERIFIED`. |

### TC-130: The maker cannot approve their own payment adjustment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-025, REQ-NFR-006 / AC-030 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Reversal request by OWN-A PENDING. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decideApprovalRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION`; payment unchanged. |

### TC-131: A checker without approval.payment_adjustment cannot approve an adjustment

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-025, REQ-NFR-006 / AC-030 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Reversal request by ACC-A PENDING. MGR-A lacks the permission. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `decideApprovalRequest` APPROVE. | HTTP 403 `AUTH_PERMISSION_DENIED`; still PENDING. |

### TC-132: Cash settlement preview lists the day's cash and records the settlement

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-026 / AC-031 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | On date T, ACC-A recorded CASH payments 5000.00 and 3000.00 (both PENDING or VERIFIED) and one CASH 1000.00 later REJECTED. |
| Test data (synthetic) | countedCash 8000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `getCashSettlementPreview` for T and ACC-A. | Two payments listed; systemCashTotal 8000.00 (rejected excluded). |
| 2 | Call `createCashSettlement` with countedCash 8000.00. | Settlement recorded; difference 0.00. |

### TC-133: Cash settlement with a difference needs a note

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-026 / AC-031 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | On date T, ACC-B recorded CASH payments 5000.00 and 3000.00 (both PENDING or VERIFIED) and one CASH 1000.00 later REJECTED. |
| Test data (synthetic) | countedCash 7900.00; note "Short by 100 in test". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createCashSettlement` for ACC-B with 7900.00 and no note. | HTTP 422 `COLL_SETTLEMENT_NOTE_REQUIRED`. |
| 2 | Call again with the note. | Recorded; difference -100.00. |

### TC-134: Second cash settlement for the same user and date is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-026 / AC-031 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Settlement for ACC-A on T exists. |
| Test data (synthetic) | countedCash 8000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCashSettlement` for ACC-A, T again. | HTTP 409 `COLL_SETTLEMENT_EXISTS`. |

### TC-135: Manager cannot perform cash settlement

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-026, REQ-NFR-001 / AC-031 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | On date T, ACC-A recorded CASH payments 5000.00 and 3000.00 (both PENDING or VERIFIED) and one CASH 1000.00 later REJECTED. |
| Test data (synthetic) | D-STAFF (MGR-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `getCashSettlementPreview` and `createCashSettlement`. | Both HTTP 403 `AUTH_PERMISSION_DENIED`. |

### TC-136: Manager schedules the round's auction with date and time

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028 / AC-034 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE, no live round. |
| Test data (synthetic) | scheduledStart = now + 10 min, scheduledEnd = now + 70 min. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `scheduleAuctionRound`. | `AuctionRound` SCHEDULED; round_number 1; start/end as sent. |
| 2 | Call `listAuctionRounds`. | The round is listed with its date and time. |

### TC-137: Scheduling on a group that is not active is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028 / AC-099 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | DRAFT group exists. |
| Test data (synthetic) | Valid future window. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `scheduleAuctionRound` on the DRAFT group. | HTTP 409 `GROUP_NOT_ACTIVE`. |

### TC-138: Scheduling while a round is already scheduled or open is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028 / AC-099 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A has a SCHEDULED round. |
| Test data (synthetic) | Another valid window. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `scheduleAuctionRound`. | HTTP 409 `AUCTION_ROUND_EXISTS`. |

### TC-139: Schedule window boundaries: start not in future, end not after start

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028 / AC-099 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-B ACTIVE, no live round. |
| Test data (synthetic) | Windows per step. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call with start = now − 1 min, end = now + 60 min. | HTTP 422 `AUCTION_SCHEDULE_INVALID`. |
| 2 | Call with start = now + 10 min, end = start. | HTTP 422 `AUCTION_SCHEDULE_INVALID`. |
| 3 | Call with start = now + 10 min, end = start + 1 min. | Round SCHEDULED. |

### TC-140: Scheduling with no eligible ticket is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028, REQ-FR-029 / AC-099 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group with overdue_ticket_may_bid false where every NON_PRIZED ticket has an OVERDUE due. |
| Test data (synthetic) | Valid window. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `scheduleAuctionRound`. | HTTP 422 `AUCTION_NO_ELIGIBLE_TICKETS`. |

### TC-141: Round cannot be opened before its scheduled start; opens at or after it

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-028, REQ-NFR-012 / AC-100 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round SCHEDULED, start = now + 2 min. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `openAuctionRound` immediately. | HTTP 409 `AUCTION_NOT_STARTED`; round SCHEDULED. |
| 2 | Wait until server time ≥ start (compare `serverTime` from `getAuctionRound`); call `openAuctionRound`. | Round OPEN; `opened_at` server time; `opened_by` MGR-A. |

### TC-142: Auction screen shows chit value, bid range, timing and current lowest amount

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-030 / AC-036 / FLOW-### pending — Understanding journey J3 (auction and dividend) / SCR-109 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j3-auction.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. One accepted bid of 90000.00. |
| Test data (synthetic) | D-GRP-A. |
| Change (v1.0) | SCR-109 cited: the four summary cards are named. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A (D-STAFF). | MGR-A is signed in. |
| 2 | Open Auctions and round 1 of D-GRP-A (SCR-109). | Status chip Open. Cards: "Chit value" 1,00,000 (20 tickets); "Permitted bid range" 70,000 – 95,000 with the rule set version; "Auction window" scheduled start – end with the current server time; "Current lowest valid" 90,000 with the ticket that bid it. |

### TC-143: Auction round API returns the screen data with the range converted to INR

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-030 / AC-036 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group on a PCT_OF_CHIT_VALUE rule set (min 70, max 95; chit value 100000.00), round OPEN. |
| Test data (synthetic) | Synthetic group. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getAuctionRound`. | `chitValue` "100000.00"; `bidRange` min "70000.00", max "95000.00"; `window`; `serverTime`; `currentLowest` absent; `eligibleTickets[]` lists NON_PRIZED eligible tickets. |

### TC-144: Bid for a prized ticket is rejected with a reason and logged

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-029 / AC-035, AC-039 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 2 OPEN; GRP-A/01 PRIZED in round 1. |
| Test data (synthetic) | Bid 85000.00 on GRP-A/01. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key). | HTTP 422 `AUCTION_TICKET_NOT_ELIGIBLE` with the reason. |
| 2 | Call `listBids`. | The bid is listed REJECTED with rejection_code, server time and entered_by MGR-A. |

### TC-145: Bid for a ticket of another group is rejected

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-029 / AC-035 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. |
| Test data (synthetic) | A D-GRP-B ticket; 85000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) on the D-GRP-A round with the D-GRP-B ticket. | HTTP 422 `AUCTION_TICKET_NOT_ELIGIBLE`. |

### TC-146: Valid bid is accepted with server timestamp and entering user and becomes the current lowest

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-064, REQ-FR-032 / AC-037 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. No bids yet. |
| Test data (synthetic) | GRP-A/05 bids 90000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key). | HTTP 201; bid ACCEPTED; `server_time` set; `entered_by` MGR-A. |
| 2 | Call `getAuctionRound`. | `currentLowest` 90000.00. |

### TC-147: Bid not strictly lower than the current lowest is rejected; 0.01 lower accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-064, REQ-FR-032 / AC-037 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Current lowest 90000.00. |
| Test data (synthetic) | GRP-A/06. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 90000.00. | HTTP 422 `AUCTION_BID_NOT_LOWER`; stored REJECTED. |
| 2 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 90000.01. | HTTP 422 `AUCTION_BID_NOT_LOWER`. |
| 3 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 89999.99. | HTTP 201 ACCEPTED; current lowest 89999.99. |

### TC-148: Bid limits: below minimum and above maximum rejected, limits themselves accepted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-032, REQ-FR-015 / AC-037 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-B-like group on D-SCH20 rules (min 70000.00, max 95000.00), round OPEN, no bids. |
| Test data (synthetic) | Tickets 07, 08. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 95000.01. | HTTP 422 `AUCTION_BID_OUT_OF_RANGE`. |
| 2 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 95000.00. | ACCEPTED. |
| 3 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 69999.99. | HTTP 422 `AUCTION_BID_OUT_OF_RANGE`. |
| 4 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) with 70000.00. | ACCEPTED. |

### TC-149: Portal bid entry shows the rejection reason for an invalid bid

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-064, REQ-FR-032 / AC-037, AC-101 / FLOW-### pending — Understanding journey J3 (auction and dividend) / SCR-109 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j3-auction.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Current lowest 90000.00. |
| Test data (synthetic) | GRP-A/09 bid 91000.00. |
| Change (v1.0) | SCR-109 cited: the rejection shows inline under "Requested prize amount" and as a Rejected row with its reason in the "Bid log" (AC-101 added). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A (D-STAFF). | MGR-A is signed in. |
| 2 | On the auction screen (SCR-109) choose GRP-A/09 in "Bidding ticket", enter 91,000 in "Requested prize amount" and choose "Enter bid". | The field shows an inline error "Rejected: not lower than the current lowest" with the current amount 90,000; "Current lowest valid" still reads 90,000. The "Bid log" gets a row: server time, GRP-A/09, 91,000, Rejected, the not-lower reason, entered by MGR-A. |
| 3 | Enter 89,000 for GRP-A/09 and choose "Enter bid". | Bid accepted; "Current lowest valid" reads 89,000 with GRP-A/09; the "Bid log" gets an Accepted row. |

### TC-150: Bids on a round that is not open, or after its end, are refused and logged

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-032, REQ-FR-036 / AC-101 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round A SCHEDULED (not open). Round B OPEN with scheduledEnd = now + 2 min. |
| Test data (synthetic) | Valid bid amounts. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) on round A. | HTTP 409 `AUCTION_NOT_OPEN`. |
| 2 | Wait until server time > round B end; call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) on round B. | HTTP 422 `AUCTION_WINDOW_CLOSED`. |
| 3 | Call `listBids` on round B. | The refused bid is listed REJECTED with server time and entering user. |

### TC-151: Bid list shows accepted and rejected bids with server time and entering user

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-036 / AC-101 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Bids entered: 90000.00 accepted, 91000.00 rejected, 69000.00 rejected. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `listBids`. | Three entries in server-time order, each with outcome, rejection_code (for rejected), server_time and entered_by. |

### TC-152: Stored bid time is the server's clock

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-012 / AC-045 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | NFR |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Test client clock deliberately set 1 hour ahead. |
| Test data (synthetic) | GRP-A/10 bid 88000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getAuctionRound`; note `serverTime` T1. | T1 returned. |
| 2 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key); then `getAuctionRound` and note T2. | Bid accepted. |
| 3 | Read the bid via `listBids`. | `server_time` is between T1 and T2 and not the client clock time. |

### TC-153: Two simultaneous equal bids: only one is accepted (server-side lock)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-012, REQ-FR-032 / AC-045 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Error path |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Current lowest 90000.00. |
| Test data (synthetic) | GRP-A/11 and GRP-A/12 both bid 85000.00, sent in parallel with no `simultaneousWithBidId`. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Send both `placeBid` requests concurrently. | Exactly one returns 201 ACCEPTED; the other returns 422 `AUCTION_BID_NOT_LOWER`. |
| 2 | Call `listBids`. | One ACCEPTED and one REJECTED entry at 85000.00. |

### TC-154: Closing a round with a single lowest bid selects that ticket automatically

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-033 / AC-038 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. Accepted bids 90000.00 (GRP-A/05) then 80000.00 (GRP-A/06). |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `closeAuctionRound`. | Round CLOSED; `winning_ticket_id` GRP-A/06; `winning_amount` 80000.00; prize returned. |

### TC-155: A ticket that has already won cannot be awarded in a later round

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-034 / AC-039 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 2 HELD (NO_BIDS); GRP-A/06 won round 1. OWN-A signed in. |
| Test data (synthetic) | Decision AWARD GRP-A/06 at 85000.00, reason "QA test award". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `recordAuctionDecision` AWARD for GRP-A/06. | HTTP 422 `AUCTION_TICKET_NOT_ELIGIBLE`; round stays HELD; no second prize for GRP-A/06. |

### TC-156: Winner is marked prized and no prize payment is approved automatically

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-039, REQ-FR-010 / AC-044 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round just closed with winner GRP-A/06. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getTicket` GRP-A/06. | prize_status PRIZED; `prized_round_id` = this round. |
| 2 | Call `listPrizes` for D-GRP-A. | Prize status AWAITING_PAYMENT. |
| 3 | Call `listPrizePaymentRequests`. | No request exists for this prize. |
| 4 | Call `getAuctionMinutes`. | A RESULT entry records the outcome. |

### TC-157: Dividend calculation for the SRC-001 test example

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-037 / AC-042 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A (chit 100000.00, 20 tickets, commission 5%) round OPEN. |
| Test data (synthetic) | Single accepted bid 75000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Close the round. | Response `dividend`: discount 25000.00; commission 5000.00; distributable 20000.00; dividend_per_ticket 1000.00; rounding_remainder 0.00. |
| 2 | Call `getAuctionMinutes`. | Dividend figures as in step 1. |

### TC-158: Dividend per ticket rounds down to the paise and keeps the remainder

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-037 / AC-042 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group of D-SCH3 (chit 30000.00, 3 tickets, commission 5%, min 20000.00, max 30000.00), round OPEN. |
| Test data (synthetic) | Single accepted bid 27000.01. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Close the round. | discount 2999.99; commission 1500.00; distributable 1499.99; dividend_per_ticket 499.99; rounding_remainder 0.02. |

### TC-159: Close refused when the discount is smaller than the commission; equal is allowed

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-037 / AC-102 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Two rounds on groups with rule max bid 100000.00, commission 5% (5000.00). |
| Test data (synthetic) | Round 1 lowest bid 95000.01; round 2 lowest bid 95000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Close round 1. | HTTP 422 `AUCTION_DIVIDEND_NEGATIVE`; round still OPEN; no winner. |
| 2 | Close round 2. | Round CLOSED; discount 5000.00 = commission; dividend_per_ticket 0.00. |

### TC-160: Dividend credited against the next cycle's installment where the scheme allows

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-038 / AC-043 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). D-GRP-A rule CREDIT_AGAINST_INSTALLMENT, offset 1; round 1 closed with dividend 1000.00 per ticket. |
| Test data (synthetic) | Installment 5000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Wait for cycle 2 dues and the `DividendCreditJob` run. | Pending Q-54 (when cycle 2 dues exist). |
| 2 | Call `listDues` for cycle 2. | Each due: gross 5000.00, dividend_credit 1000.00, effective 4000.00; prized ticket included. |
| 3 | Call `getTicketStatement`. | A `DIVIDEND_CREDIT` line of -1000.00. |

### TC-161: No credit is applied where the scheme does not allow crediting

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-038 / AC-043 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). Group on D-SCH2 rule NO_CREDIT; round 1 closed. |
| Test data (synthetic) | Installment 5000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After close, read the round's dividend credits (`getAuctionMinutes` dividend). | Each ticket's credit status NOT_APPLICABLE. |
| 2 | Wait for cycle 2 dues. | Pending Q-54. |
| 3 | Call `listDues` cycle 2. | dividend_credit 0.00; effective 5000.00. |

### TC-162: Customer sees the effective installment after dividend credit in the app

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-038 / AC-043 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-003, SCR-004 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). CUST-5 holds GRP-A/05; cycle 2 due credited 1000.00. |
| Test data (synthetic) | D-CUST (CUST-5). |
| Change (v1.0) | SCR-003/004 cited; step 4 names the Home "Next due" card and the ticket detail "This cycle's installment" card. Still blocked on Q-54. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-5's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | On Home (SCR-003) read the "Next due" card, then open ticket GRP-A/05 (SCR-004). | Home "Next due" shows 4,000 for GRP-A/05 with "Dividend credited 1,000". Ticket detail "This cycle's installment" shows gross installment 5,000, dividend credit − 1,000, effective amount due 4,000, the due date and the status. |

### TC-163: Closed round record shows every bid with timestamp, the result and the minutes

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-036 / AC-041 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round CLOSED with 2 accepted and 1 rejected bid. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `getAuctionMinutes`. | `bids[]` lists all 3 with server time; minutes include OPENED, BID_ACCEPTED ×2, BID_REJECTED, CLOSED and RESULT; dividend present. |

### TC-164: Portal auction record screen shows bids, result and minutes

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-036 / AC-041 / FLOW-### pending — Understanding journey J3 (auction and dividend) / SCR-110, SCR-109 ("View minutes") |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j3-auction.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Round CLOSED with 2 accepted and 1 rejected bid (as TC-163). |
| Test data (synthetic) | D-GRP-A. |
| Change (v1.0) | SCR-110 cited: "Result" card (winning amount, winning ticket, closed at server time, closed by, bid counts) and "Auction minutes" card. The designed closed round shows bid counts, not the bid rows; the bid rows are checked in the "Bid log" through "View minutes". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as ACC-A (D-STAFF). | ACC-A is signed in. |
| 2 | Open the closed round (SCR-110). | Status chip Closed. "Result" shows the winning amount, winning ticket and holder, closed at (server time), closed by, and "3 entered · 2 accepted · 1 rejected". "Auction minutes" describes opening, the bids, the rejections, the lowest valid bid and closing. |
| 3 | Open the round's minutes and bid log. | All 3 bids are listed with server time, ticket, amount, result, reason for the rejected one, and entering user. |

### TC-165: Round with no bids is held, not decided automatically

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round OPEN with no bids. |
| Test data (synthetic) | D-GRP-B. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `closeAuctionRound`. | Round HELD, hold_reason NO_BIDS; no winner; minutes entry HELD. |

### TC-166: Simultaneous equal lowest bids recorded as a tie hold the round

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE (rule set v1: AMOUNT basis, min 70000.00, max 95000.00, commission 5%). Round 1 OPEN within its window. MGR-A signed in. GRP-A/07 accepted at 85000.00 (bid B1). |
| Test data (synthetic) | GRP-A/08 85000.00 with `simultaneousWithBidId` = B1. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `placeBid` (POST /auction-rounds/{id}/bids, new Idempotency-Key) for GRP-A/08 with simultaneousWithBidId. | Bid ACCEPTED with tie_with B1. |
| 2 | Close the round. | Round HELD, hold_reason TIE; no winner. |

### TC-167: Interrupted auction is held with its reason

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round OPEN. |
| Test data (synthetic) | Reason "Power failure at venue". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `markAuctionInterrupted` with no reason. | HTTP 422 `COMMON_VALIDATION`. |
| 2 | Call with the reason. | Round HELD, hold_reason INTERRUPTED; minutes entry INTERRUPTED with reason. |

### TC-168: Owner awards a held round; decision and reason appear in the minutes

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040, AC-041 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round HELD (TIE between GRP-A/07 and GRP-A/08 at 85000.00). |
| Test data (synthetic) | AWARD GRP-A/07, amount 85000.00, reason "Lot drawn in presence of members". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `recordAuctionDecision`. | Round CLOSED; GRP-A/07 PRIZED; prize created; dividend calculated. |
| 2 | Call `getAuctionMinutes`. | OWNER_DECISION entry with decision AWARD and the reason; decision shown. |

### TC-169: Owner reschedules a held round

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round HELD (NO_BIDS). |
| Test data (synthetic) | RESCHEDULE, newStart now+1 day, newEnd +1 h, reason "No bidders present". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `recordAuctionDecision`. | Original round CANCELLED; new round SCHEDULED with `rescheduled_from_round_id` = original. |

### TC-170: Owner decision without a reason is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round HELD. |
| Test data (synthetic) | AWARD with empty reason. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `recordAuctionDecision` with no reason. | HTTP 422 `AUCTION_DECISION_REASON_REQUIRED`; round stays HELD. |

### TC-171: Only the owner can decide a held round

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-035, REQ-NFR-001 / AC-040 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Round HELD. |
| Test data (synthetic) | D-STAFF (MGR-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `recordAuctionDecision` AWARD with a reason. | HTTP 403 `AUTH_PERMISSION_DENIED`; round HELD. |

### TC-172: Accountant cannot run auctions but can view rounds, bids and minutes

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-103 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A with one SCHEDULED round (start passed) and one CLOSED round. |
| Test data (synthetic) | D-STAFF (ACC-A). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `scheduleAuctionRound`, `openAuctionRound`, `placeBid` and `closeAuctionRound`. | Each HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 2 | As ACC-A call `listAuctionRounds`, `listBids` and `getAuctionMinutes`. | Each returns data. |

### TC-173: Prize statement shows winning amount, dividend, adjustments and net payable on the portal

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-040 / AC-048 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `getPrize`. | Chit value 100000.00, winning amount 75000.00, discount 25000.00, commission 5000.00, dividend per ticket 1000.00, adjustments [], net payable 75000.00. |

### TC-174: Portal prize statement screen

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-040 / AC-048 / FLOW-### pending — Understanding journey J4 (prize payment, cycle, closure) / SCR-111 |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j4-prize-payment.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. |
| Test data (synthetic) | D-GRP-A. |
| Change (v1.0) | SCR-111 cited; the "Prize statement" card fields are named (winner, round, chit value, winning amount, adjustments, net payable), as in AC-048. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as ACC-A (D-STAFF). | ACC-A is signed in. |
| 2 | Open Prize payments and select the GRP-A/06 prize (SCR-111). | "Prize statement" shows the winner and customer code, round and close date, chit value 1,00,000, winning amount 75,000, adjustments None and net payable 75,000, equal to `getPrize`. A progress bar shows the prize-payment steps. |

### TC-175: Winner sees the prize statement in the app

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-040 / AC-048 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-003, SCR-009 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. CUST-6 holds GRP-A/06. |
| Test data (synthetic) | D-CUST (CUST-6). |
| Change (v1.0) | Navigation changed: the app has no "Prizes" tab (bottom navigation is Home, Payments, Auctions, Profile); the prize opens from the prized ticket on Home (SCR-003) into SCR-009. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-6's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | On Home (SCR-003) open the prized ticket GRP-A/06, then its prize (SCR-009). | The ticket shows as Prized. The prize screen shows "You won Round 1" with net payable 75,000 paid to the registered bank account; "Prize statement" shows chit value 1,00,000, winning amount 75,000, adjustments 0 and net payable 75,000; "Payment status" shows the steps with none completed yet. |

### TC-176: Pre-payment checks with security documents not matching the scheme requirement are refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-041 / AC-104 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Rule security_requirements ["Guarantor letter"]. CUST-6 has no SECURITY_DOCUMENT uploaded; a PHOTO document exists. |
| Test data (synthetic) | securityDocumentIds = [PHOTO doc id]. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPrePaymentChecks` with all three booleans true and the PHOTO id. | HTTP 422 `PRIZE_SECURITY_DOCS_MISMATCH`; nothing saved. |

### TC-177: Saved pre-payment checks show the system-calculated remaining liability

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-041 / AC-104 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group on a 20-ticket NO_CREDIT rule set, no penalties; round 1 winner's cycle 1 due PAID; 19 future cycles of 5000.00. Winner has a SECURITY_DOCUMENT matching the requirement. |
| Test data (synthetic) | securityDocumentIds = [that doc]. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPrePaymentChecks` with the three booleans true. | `PrePaymentCheck` saved; `remaining_liability_amount` 95000.00 (19 × 5000.00 + current balance 0.00); `checked_by` ACC-A. |

### TC-178: Accountant prepares a payment request for the net payable amount

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-105 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. |
| Test data (synthetic) | No adjustments. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest`. | Request PREPARED; amount 75000.00; `prepared_by` ACC-A. |

### TC-179: A second live payment request for the same prize is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042, REQ-FR-044 / AC-105, AC-053 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. A request is PREPARED. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest` again. | HTTP 409 `PRIZE_REQUEST_EXISTS`. |

### TC-180: Payment request for a prize already paid is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042, REQ-FR-044 / AC-105, AC-053 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | A prize with status PAID (payout COMPLETED). |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest`. | HTTP 409 `PRIZE_ALREADY_PAID`. |

### TC-181: Prize adjustment reduces the net payable

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-040, REQ-FR-042 / AC-105, AC-048 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. |
| Test data (synthetic) | adjustments [{label "Stamp charge", amount "500.00", reason "Agreement stamp duty test"}]. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest` with the adjustment. | Request PREPARED, amount 74500.00. |
| 2 | Call `getPrize`. | Adjustments list the item; net payable 74500.00. |

### TC-182: Submission is refused until all three pre-payment checks are recorded and true

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-041 / AC-049 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request PREPARED by ACC-A; no checks recorded. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-B call `submitPrizePaymentRequest`. | HTTP 422 `PRIZE_CHECKS_INCOMPLETE`; request PREPARED. |
| 2 | Record checks with `liabilityChecked` false; submit again. | HTTP 422 `PRIZE_CHECKS_INCOMPLETE`. |
| 3 | Record checks with all three true; submit again. | Request SUBMITTED; `submitted_by` MGR-B. |

### TC-183: Owner approves a submitted prize payment request

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-050 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Checks recorded and true; request prepared by ACC-A and submitted by MGR-B (SUBMITTED). |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decidePrizePaymentRequest` APPROVE. | Request APPROVED; `decided_by` OWN-A. |

### TC-184: Rejection of a payment request needs a reason

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-050 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Checks recorded and true; request prepared by ACC-A and submitted by MGR-B (SUBMITTED). |
| Test data (synthetic) | Reason "Guarantor letter unsigned". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decidePrizePaymentRequest` REJECT with no reason. | HTTP 422 `APPROVAL_REASON_REQUIRED`; still SUBMITTED. |
| 2 | Call REJECT with the reason. | Request REJECTED; decision_reason stored. |

### TC-185: The preparer cannot approve the request they prepared

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-051 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request prepared by ACC-B (holds `prize.approve`) and submitted by MGR-A. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `decidePrizePaymentRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION`; still SUBMITTED. |

### TC-186: The submitter cannot approve the request they submitted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-051 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Checks recorded and true; request prepared by ACC-A and submitted by MGR-B (SUBMITTED). MGR-B holds `prize.approve`. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-B call `decidePrizePaymentRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION`. |

### TC-187: An owner who submitted a request cannot approve it

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-051 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request prepared by ACC-A and submitted by OWN-A. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `decidePrizePaymentRequest` APPROVE. | HTTP 403 `APPROVAL_SELF_DECISION` (LLD §7 note). |
| 2 | As OWN-B call APPROVE. | Request APPROVED. |

### TC-188: After rejection a new request can be prepared; the rejected one stays final

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042 / AC-106 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request R1 REJECTED. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest`. | New request R2 PREPARED. |
| 2 | Call `getPrizePaymentRequest` R1. | R1 still REJECTED. |

### TC-189: Payment is completed only after the bank reference is recorded and settlement confirmed

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-043, REQ-NFR-011 / AC-052 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request APPROVED for 75000.00. |
| Test data (synthetic) | bankReference "QAPAY0000001", paidOn today, amount 75000.00. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPayoutReference`. | Payout REFERENCE_RECORDED; request still APPROVED; prize AWAITING_PAYMENT. |
| 2 | Call `getPrize`. | Prize not shown as paid. |

### TC-190: Confirming settlement completes the payout and posts the ledger entry

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-043, REQ-NFR-005 / AC-108, AC-052 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payout REFERENCE_RECORDED for the GRP-A/06 prize. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `confirmPayoutSettlement` with a new Idempotency-Key. | Payout COMPLETED; `settlement_confirmed_by` ACC-A. |
| 2 | Call `getPrizePaymentRequest` and `getPrize`. | Request PAID; prize PAID. |
| 3 | Call `getAuctionMinutes`/`getPrize` ledger view or `getTicketStatement`. | A `PRIZE_PAYOUT` ledger entry exists for the payout. |

### TC-191: Payout reference on a request that is not approved is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-043 / AC-107 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Checks recorded and true; request prepared by ACC-A and submitted by MGR-B (SUBMITTED). |
| Test data (synthetic) | bankReference "QAPAY0000002". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `recordPayoutReference`. | HTTP 409 `PRIZE_NOT_APPROVED`. |

### TC-192: Payout amount must equal the approved amount

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-043 / AC-107 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Boundary |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request APPROVED for 75000.00. |
| Test data (synthetic) | Amounts 74999.99 and 75000.01. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayoutReference` with 74999.99. | HTTP 422 `PRIZE_AMOUNT_MISMATCH`. |
| 2 | Call with 75000.01. | HTTP 422 `PRIZE_AMOUNT_MISMATCH`. |
| 3 | Call with 75000.00. | Payout REFERENCE_RECORDED. |

### TC-193: A bank reference already recorded for a payout is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-043 / AC-107 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payout with "QAPAY0000001" exists; another prize request APPROVED. |
| Test data (synthetic) | bankReference "QAPAY0000001". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayoutReference` on the second request. | HTTP 409 `PRIZE_DUPLICATE_BANK_REFERENCE`. |

### TC-194: A second payout while one is in progress is blocked

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-044 / AC-053 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Request APPROVED with payout REFERENCE_RECORDED. |
| Test data (synthetic) | bankReference "QAPAY0000003". |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `recordPayoutReference` again. | HTTP 409 `PRIZE_PAYOUT_IN_PROGRESS`. |

### TC-195: Failed payout: status shown, request stays approved, new reference allowed

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-044 / AC-053 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payout REFERENCE_RECORDED. |
| Test data (synthetic) | Reason "Beneficiary account closed"; new reference "QAPAY0000004". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `markPayoutFailed` with reason. | Payout FAILED with failure_reason. |
| 2 | Call `getPrizePaymentRequest`. | Request APPROVED; payout listed as FAILED. |
| 3 | Call `recordPayoutReference` with the new reference. | New payout REFERENCE_RECORDED. |

### TC-196: Approved payout reversal reopens the prize and posts a compensating entry

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-044, REQ-NFR-006 / AC-053 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Payout COMPLETED. ACC-A maker; MGR-B holds `approval.payment_adjustment`. |
| Test data (synthetic) | Reason "Bank returned funds". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `requestPayoutReversal`. | HTTP 202 ApprovalRequest PENDING. |
| 2 | As MGR-B approve via `decideApprovalRequest`. | Payout REVERSED; request APPROVED; prize AWAITING_PAYMENT. |
| 3 | Read the ticket/prize ledger view. | A `PRIZE_PAYOUT_REVERSAL` entry referencing the original. |

### TC-197: System only records collections and payouts; it never moves money

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-011 / AC-075 / FLOW: N/A — non-functional requirement, no journey step / SCR-107, SCR-108, SCR-111, SCR-009 |
| Type | NFR |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Manual |
| Preconditions | Portal and app builds deployed in test. |
| Test data (synthetic) | D-GRP-A. |
| Change (v1.0) | Screens cited: Record payment (SCR-107), Verify payments (SCR-108), Prize payment with "Payout record" (SCR-111), app prize status (SCR-009). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Walk through payment recording (SCR-107), verification (SCR-108), the prize decision and payout record (SCR-111) and the app prize status (SCR-009). | Each screen only records data entered by staff; there is no action to send, collect or transfer funds or to connect a bank/payment account. |
| 2 | Review the operation catalogue in the deployed API (generated OpenAPI) for payment-provider or bank-transfer operations. | None exists (LLD §4.6 rule 7). |

### TC-198: Next round can be scheduled while the previous prize payment is in progress

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-045 / AC-109 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. Request PREPARED (not paid). |
| Test data (synthetic) | Valid future window. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `scheduleAuctionRound` for round 2. | Round 2 SCHEDULED. |

### TC-199: Group becomes completed after the last prize is paid and the last dues are raised

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-045 / AC-109 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). 2-ticket group on D-SCH2; round 1 prize PAID; round 2 closed. |
| Test data (synthetic) | D-SCH2. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Wait for cycle 2 dues. | Pending Q-54. |
| 2 | Pay round 2's prize through prepare, submit, approve, reference and settlement. | Prize PAID. |
| 3 | Call `getGroup`. | Status COMPLETED. |

### TC-200: Full cycle repeats each period until every ticket has won (2-ticket group)

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-045 / AC-054 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). New 2-ticket group of D-SCH2 activated (CUST-13, CUST-14). |
| Test data (synthetic) | D-SCH2. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Cycle 1: record and verify both dues; run round 1 (bid 9000.00 on ticket 1); pay prize. | Ticket 1 PRIZED; prize PAID. |
| 2 | Wait for cycle 2 dues. | Pending Q-54. |
| 3 | Cycle 2: verify both dues (prized ticket included); run round 2 with ticket 2; pay prize. | Ticket 2 PRIZED; prize PAID. |
| 4 | Call `getGroup` and `listGroupTickets`. | Group COMPLETED; both tickets PRIZED. |

### TC-201: Manager cannot prepare, accountant cannot submit, manager cannot record or confirm payouts

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-001, REQ-NFR-001 / AC-110 / FLOW: N/A — cross-cutting access-control check (REQ-NFR-001), not a journey step |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00 (dividend 1000.00 per ticket); prize AWAITING_PAYMENT. One PREPARED and one APPROVED request; a REFERENCE_RECORDED payout. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `preparePrizePaymentRequest`. | HTTP 403 `AUTH_PERMISSION_DENIED`. |
| 2 | As ACC-A call `submitPrizePaymentRequest`. | HTTP 403. |
| 3 | As MGR-A call `recordPayoutReference` and `confirmPayoutSettlement`. | Both HTTP 403; nothing changes. |

### TC-202: Closure reconciliation on a group that is not completed is refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-046 / AC-055 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A ACTIVE. |
| Test data (synthetic) | Notes "QA reconciliation", "QA recovery". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `recordGroupClosureReconciliation`. | HTTP 409 `GROUP_NOT_COMPLETED`. |

### TC-203: Group closes only after reconciliation, recovery and owner approval

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-046 / AC-055 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). A COMPLETED group (reached through the full-cycle case). |
| Test data (synthetic) | Notes as above. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Reach COMPLETED state. | Pending Q-54. |
| 2 | As OWN-A call `approveGroupClosure` before any reconciliation. | HTTP 422 `GROUP_CLOSURE_INCOMPLETE`. |
| 3 | As ACC-A call `recordGroupClosureReconciliation` with both notes. | `GroupClosure` with outstanding amount. |
| 4 | As OWN-A call `approveGroupClosure`. | Group CLOSED; every ticket CLOSED. |

### TC-204: Installment reminder sent by SMS and push before the due date

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-047 / AC-056, AC-078 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed).  **Blocked — Q-54** (reminder lead time unset; `GenerateDuesJob` raises cycle 2+ dues only within that lead time, LLD §4.4.1). CUST-7 has a PENDING due. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Wait for `DueReminderJob` on the lead-time day before the due date. | Pending Q-54 (lead time). |
| 2 | Check CUST-7's handset and app notifications. | One reminder SMS and one push for the due. |

### TC-205: Overdue notice sent by SMS and push

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-048 / AC-057, AC-078 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). CUST-13's due becomes OVERDUE. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After `OverdueJob` sets OVERDUE, check the handset. | One overdue SMS and one push, once per due. |

### TC-206: Overdue items appear on the staff follow-up list

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-048 / AC-057 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Group "QA Overdue" has OVERDUE dues. |
| Test data (synthetic) | D-SCH2. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `listOverdueDues`. | Each overdue due listed with ticket code, customer name, mobile, amount and days overdue. |

### TC-207: Receipt sent to the customer by SMS and push

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-049 / AC-058, AC-078 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). A payment for CUST-3 is verified. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After verification, check the handset. | One SMS and one push with the receipt number; the receipt is visible in the app. |

### TC-208: Auction scheduling notified to every group member

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-050 / AC-059, AC-078 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). D-GRP-B (2 members) round scheduled. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After scheduling, check both members' handsets. | Each member gets one SMS and one push with the auction date and time. |

### TC-209: Bid confirmation sent to the holder of the bidding ticket

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-051 / AC-060, AC-078 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). A bid is accepted for CUST-5's ticket; another bid for CUST-6 is rejected. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Check CUST-5's handset. | One SMS and one push confirming the bid amount. |
| 2 | Check CUST-6's handset. | No bid confirmation for the rejected bid (only accepted bids enqueue BID_RECORDED, LLD §4.5 rule 3). |

### TC-210: Auction outcome and winner notified to every member

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-052 / AC-061, AC-078 / FLOW-### pending design — Understanding journey J3 (auction and dividend) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). D-GRP-B round closed with a winner. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Check both members' handsets. | Each gets one SMS and one push naming the outcome and winner. |

### TC-211: Winner notified of each prize-payment status change

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-053 / AC-062, AC-078 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). CUST-6's prize moves through PREPARED, SUBMITTED, APPROVED, REFERENCE_RECORDED, COMPLETED. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | After each status change, check CUST-6's handset. | One SMS and one push per change, naming the new status. |

### TC-212: Notification language follows the customer's preference

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-019, REQ-NFR-015 / AC-078 / FLOW-### pending design — Understanding journey J2 (collections) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | **Blocked — Q-50** (SMS provider / DLT and push accounts not yet confirmed, so delivery cannot be observed). CUST-8 preferred language ta; a payment is verified. |
| Test data (synthetic) | D-CUST with test handsets/devices registered for the synthetic numbers. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Check CUST-8's handset. | SMS and push both arrive, in Tamil. |

### TC-213: Signed-in customer sees own agreements, payments, dividends, dues and auction history

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-054 / AC-063 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-003, SCR-004, SCR-005, SCR-006, SCR-008 |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 holds GRP-A/01 (prized) and GRP-A/02 with payments, dividend credits and future dues. |
| Test data (synthetic) | D-CUST (CUST-1). |
| Change (v1.0) | Navigation changed to the designed app: there are no separate Agreements, Dividends or Dues menus. Agreements and dividends are on the ticket detail (SCR-004/005), dues are the Payments "Dues" tab (SCR-006), auctions are the Auctions tab (SCR-008). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | On Home (SCR-003) open each ticket (SCR-004) and its agreement (SCR-005). | Only GRP-A/01 (Prized) and GRP-A/02 are listed; each ticket shows its chit value, cycle, prize and bid-eligibility status, this cycle's installment with any dividend credit, and the agreement acceptance date and time. Values match the portal. |
| 5 | Open Payments (SCR-006), "Receipts" then "Dues" tab. | Only CUST-1's receipts and dues are listed; values match the portal. |
| 6 | Open Auctions (SCR-008). | Only rounds of CUST-1's groups are listed, scheduled rounds with date and time, closed rounds with winning ticket, winning amount and dividend per ticket. |

### TC-214: Customer cannot read another customer's ticket, receipt or prize by id

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-054, REQ-FR-011 / AC-063 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Permission |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 signed in; CUST-3 owns GRP-A/03 and a receipt. |
| Test data (synthetic) | Ids of CUST-3's ticket and receipt. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | As CUST-1 call `getMyTicket` and `getMyReceipt` with CUST-3's ids. | Both HTTP 404 `COMMON_NOT_FOUND` (not 403). |

### TC-215: Portal user switches the interface to Tamil

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-015 / AC-064 / FLOW-### pending — Understanding journey J6 (owner administration, reports and audit) / SCR-101 – SCR-111 (English and Tamil frames) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j6-admin-and-reports.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | MGR-A signed in; language en. |
| Test data (synthetic) | D-STAFF. |
| Change (v1.0) | The designed selector is the "EN / தமிழ்" toggle in the top bar of every portal screen (and on SCR-101). Tamil wording is checked for language only until the copy is reviewed (design Q-A, Q-69). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as MGR-A (D-STAFF). | MGR-A is signed in. |
| 2 | Choose "தமிழ்" in the top-bar language toggle. | Sidebar, page titles, labels and messages are shown in Tamil; `updateMyPreferences` stores ta. |
| 3 | Sign out and in again. | Interface opens in Tamil. |

### TC-216: Customer switches the app to Tamil

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-015 / AC-064 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-001 – SCR-009 (English and Tamil frames) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-2 language en. |
| Test data (synthetic) | D-CUST (CUST-2). |
| Change (v1.0) | The only designed language control is the "English / தமிழ்" toggle on the sign-in screen (SCR-001); the Profile tab is not designed (Q-68). Steps reordered so the language is chosen before sign-in. Tamil wording checked for language only (design Q-A, Q-69). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-2's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Sign out. On the sign-in screen (SCR-001) choose "தமிழ்", then sign in again as in steps 1–3. | The sign-in, OTP and all later app screens (Home, ticket, Payments, Auctions) are shown in Tamil. |

### TC-217: API error messages follow Accept-Language

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-015 / AC-064 / FLOW: N/A — non-functional requirement, no journey step |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | MGR-A signed in. |
| Test data (synthetic) | Duplicate customer mobile +919000000230. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Call `createCustomer` with the duplicate mobile and `Accept-Language: ta`. | HTTP 409 `CUST_MOBILE_EXISTS`; `message` is the Tamil string. |
| 2 | Repeat with `Accept-Language: en`. | `message` "A customer with this mobile number already exists." |

### TC-218: Owner dashboard shows the defined figures for a date range

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-056 / AC-066 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Known seeded state for the range: D-GRP-A, D-GRP-B active; verified payments, overdue dues, prize payments and commission entries recorded. |
| Test data (synthetic) | Range = current month. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `getOwnerDashboard`. | Active schemes, active groups, subscribers, expected collections, actual collections, overdue amount, prize payments by status and commission equal the totals computed from the seeded records (LLD §4.8 rule 1). |

### TC-219: Scheme-wise, customer-wise and ticket-wise statements are produced

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-058 / AC-067 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A data exists. |
| Test data (synthetic) | Scheme "QA Scheme 20"; CUST-1; GRP-A/01. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `getSchemeStatement`. | Groups, collections, prizes and commission for the scheme. |
| 2 | Call `getCustomerStatement` for CUST-1. | Both tickets with dues, payments, dividends and prizes. |
| 3 | Call `getTicketStatement` for GRP-A/01. | Ledger lines with running balance. |

### TC-220: Customer gets only their own ticket statement in the app

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-058 / AC-067 / FLOW-### pending design — Understanding journey J5 (customer app sign-in and self-service) |
| Type | Permission |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-1 signed in. |
| Test data (synthetic) | GRP-A/01 and GRP-A/03 ids. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Call `getMyTicketStatement` for GRP-A/01. | Statement returned. |
| 5 | Call it for GRP-A/03. | HTTP 404 `COMMON_NOT_FOUND`. |

### TC-221: Prized and non-prized members are listed separately

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-059 / AC-068 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | D-GRP-A with GRP-A/01 and GRP-A/06 prized. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As MGR-A call `getGroupMemberLists`. | `prized[]` = GRP-A/01, GRP-A/06; `nonPrized[]` = the other 18. |

### TC-222: Daily collection, cash settlement and outstanding reports for a date

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-060 / AC-069 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | On date T: verified payments by ACC-A/ACC-B in CASH and BANK_TRANSFER; one cash settlement; dues with balance. |
| Test data (synthetic) | Date T. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-B call `getDailyCollectionReport` for T. | Verified payments on T by mode and staff, with totals. |
| 2 | Call `getCashSettlementReport` for T. | The settlement with system total, counted and difference. |
| 3 | Call `getOutstandingReport` as of T. | Dues with balance as of T, with totals. |

### TC-223: Report exported to Excel matches the screen data

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-062 / AC-070 / FLOW-### pending — Understanding journey J6 (owner administration, reports and audit) / SCR: not designed (reports and export, Q-68) |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/j6-admin-and-reports.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Daily collection report for T has rows. |
| Test data (synthetic) | Date T. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in to the portal as OWN-A (D-STAFF). | OWN-A is signed in; the dashboard/home for the role is shown. |
| 2 | Open the daily collection report for T and export to Excel. | Export queued, then downloadable (`getReportExport` READY). |
| 3 | Open the XLSX file. | Rows and totals equal the on-screen report. |

### TC-224: Report exported to PDF matches the screen data

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-062 / AC-070 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | Outstanding report for D-GRP-A has rows. |
| Test data (synthetic) | asOf today. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `createReportExport` (outstanding, PDF). | HTTP 202 QUEUED. |
| 2 | Poll `getReportExport` until READY; download. | PDF rows and totals equal `getOutstandingReport` for the same parameters. |

### TC-225: Staff action appears in the activity log with user and time

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-063, REQ-NFR-005 / AC-071 / FLOW-### pending design — Understanding journey J6 (owner administration, reports and audit) |
| Type | Positive |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | ACC-A records a payment at server time T. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A call `listActivityLog` filtered by actor ACC-A. | An entry with action `recordPayment`, ACC-A, the payment id and time ≈ T; no sensitive values. |

### TC-226: Posted financial entries cannot be edited or deleted

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-005 / AC-072 / FLOW: N/A — non-functional requirement, no journey step |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | VERIFIED payment P with its ledger line. |
| Test data (synthetic) | D-GRP-A. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Send PATCH and DELETE to /payments/{P}. | Neither returns a 2xx response (no such operation in the contract). |
| 2 | Call `getPayment` and `getTicketStatement`. | Payment and ledger line unchanged. |
| 3 | In the portal, open the payment. | No edit or delete action is offered; only the adjustment request. |

### TC-227: In-scope functions work on Android

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-014 / AC-076 / FLOW: N/A — non-functional requirement, no journey step |
| Type | NFR |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). Release build on an Android test device. Device/OS list not defined in approved sources (gap, §5). |
| Test data (synthetic) | D-CUST (CUST-1). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Run the self-service views, agreement acceptance, receipt download and language switch. | Each works as in the functional cases. |

### TC-228: In-scope functions work on iOS

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-014 / AC-076 / FLOW: N/A — non-functional requirement, no journey step |
| Type | NFR |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). Release build on an iOS test device. Device/OS list not defined (gap, §5). |
| Test data (synthetic) | D-CUST (CUST-1). |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the test device open the app and request an OTP for CUST-1's mobile number (`customerRequestOtp`). | HTTP 202 with `resendAfterSeconds`. |
| 2 | Take the fixed non-prod test OTP from the test-environment configuration (Q-63; the value is never written in this document). | — (preparation step) |
| 3 | Enter the OTP (`customerVerifyOtp`). | The customer is signed in; access and refresh tokens are issued. |
| 4 | Run the same views and actions as on Android. | Each works as in the functional cases. |

### TC-229: Portal works in the supported browsers

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-014 / AC-076 / FLOW: N/A — non-functional requirement, no journey step |
| Type | NFR |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — pending draft skeleton `skeleton-drafts/web/nfr-cross-browser.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | **Blocked — Q-47(4)** (supported browsers / response-time target not defined). Portal release build. |
| Test data (synthetic) | D-STAFF. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Run the portal web cases in each supported browser. | Browser list Pending Q-47(4); each case passes in each browser (execution instances, not duplicate cases). |

### TC-230: Capacity: 1,000 customers, 50 active groups, 50 bidders in one auction

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-016 / AC-077 / FLOW: N/A — non-functional requirement, no journey step |
| Type | NFR |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-47(4)** (supported browsers / response-time target not defined). Staging loaded with synthetic data from the LLD §3.3 generator. |
| Test data (synthetic) | 1,000 synthetic customers; 50 active groups; one round with 50 eligible tickets. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Enter 50 successive valid bids in one round and close it. | Every bid processed correctly (accepted/rejected per rules); one winner. |
| 2 | Record and verify one payment per ticket in 5 groups. | All processed; no duplicate receipts. |
| 3 | Measure response times. | Pass mark Pending Q-47(4). |

### TC-231: Prize adjustments larger than the winning amount are refused

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-042, REQ-FR-040 / AC-105 / FLOW-### pending design — Understanding journey J4 (prize payment, cycle, closure) |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | API |
| Automation | API — candidate; skeleton written once DEV selects the API test framework at build (Q-62) |
| Preconditions | **Blocked — Q-63** (answer: the SA adds new specific error codes in an LLD minor version; code names not yet published). D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00; prize AWAITING_PAYMENT; no live request. ENT-026 CHECK net_payable ≥ 0. |
| Test data (synthetic) | adjustments [{label "Test deduction", amount "75000.01", reason "Boundary test deduction"}]; then amount "75000.00". |

| Step | Action | Expected result |
|---|---|---|
| 1 | As ACC-A call `preparePrizePaymentRequest` with the 75000.01 adjustment. | Not saved; no request created; error code Pending Q-63. |
| 2 | Call again with a 75000.00 adjustment. | Request PREPARED with amount 0.00 (net payable ≥ 0 allowed). |

### 2.1 UI cases added at Stage 10 (from the approved UI design)

These cases check states that the approved frames show and that no v0.2 case covered. Each one traces to an approved AC; the frame only decides how the result is shown.

### TC-232: Wrong OTP shows the error state and keeps the customer on the OTP screen

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-011 / AC-006 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-002 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-9 APPROVED. App installed, signed out. |
| Test data (synthetic) | D-CUST (CUST-9); a 6-digit value that is not the fixed non-prod test OTP. |
| Change (v1.0) | New — SCR-002 "wrong OTP" state. |

| Step | Action | Expected result |
|---|---|---|
| 1 | On the sign-in screen (SCR-001) enter CUST-9's mobile number and tap "Send OTP". | The Verify OTP screen (SCR-002) opens with the number, six OTP boxes, "Verify and sign in" and a resend countdown. |
| 2 | Enter the wrong 6-digit value and tap "Verify and sign in". | `customerVerifyOtp` returns HTTP 401 `AUTH_OTP_INVALID`. An error alert "The OTP is incorrect" asks the customer to check the SMS and enter the 6 digits again, and warns that too many wrong tries lock sign-in. The OTP boxes show the error state. |
| 3 | Check where the customer is. | The customer stays on SCR-002 and is not signed in; Home is not reachable. |

### TC-233: Payments screen shows a loading state, then receipts and a payment awaiting verification

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020, REQ-FR-021, REQ-FR-054 / AC-025, AC-026, AC-063 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-006 |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-3 holds GRP-A/03 with one verified payment (receipt issued) and one payment PENDING_VERIFICATION. Test device network throttled so the loading state is visible. |
| Test data (synthetic) | D-CUST (CUST-3); D-GRP-A. |
| Change (v1.0) | New — SCR-006 populated and loading states. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in as CUST-3 (as TC-017 steps 1–3) and tap "Payments" in the bottom navigation. | While data loads, the "Receipts" tab shows placeholder (skeleton) rows and the text "Loading your payments…"; no empty-state or error message is shown. |
| 2 | Wait for loading to finish. | The pending payment is listed first with its ticket, paid-on date, mode, amount and "Awaiting verification", and no receipt number. A notice says a receipt is issued after an accountant verifies the payment. |
| 3 | Look at the verified payment. | It is listed under its month heading with receipt number, date, mode, ticket, amount and "Verified". |
| 4 | Open the "Dues" tab. | CUST-3's dues are listed (only CUST-3's tickets). |

### TC-234: Auctions tab lists the customer's rounds, and shows an empty state when there are none

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-054 / AC-063 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-008 |
| Type | Positive |
| Priority | P3 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobiles on the non-prod fixed-test-OTP allow-list (Q-63). D-GRP-A has round 1 CLOSED (GRP-A/06 won at 75000.00, dividend 1000.00 per ticket) and round 2 SCHEDULED. CUST-24 is APPROVED and holds one ticket in D-GRP-DRAFT, which has no rounds. |
| Test data (synthetic) | D-CUST (CUST-1, CUST-24); D-GRP-A; D-GRP-DRAFT. |
| Change (v1.0) | New — SCR-008 populated and empty states. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in as CUST-1 and open "Auctions". | An information note says auctions are held at the branch, the manager enters each bid and results appear here. Round 2 of D-GRP-A shows a Scheduled chip with its date and time window. Round 1 shows a Closed chip with winning ticket GRP-A/06, winning amount 75,000, dividend per ticket 1,000 and the customer's own bids (None). |
| 2 | Sign out; sign in as CUST-24 and open "Auctions". | Empty state "No auctions yet", explaining that the group's first auction will appear here with its date and time. No rounds of other groups are shown. |

### TC-235: Registration form shows a summary and inline errors and saves nothing

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-004 / AC-079, AC-080 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-103 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | MGR-A signed in. Customer "Test Customer Thirty" (+919000000230) already registered (TC-025). |
| Test data (synthetic) | Base data as TC-026 with mobile +919000000233; invalid IFSC "TEST000123" (10 characters); invalid PIN "036001" (first digit 0). |
| Change (v1.0) | New — SCR-103 validation-error state. The design shows a duplicate-mobile error and an IFSC error together; the API reports a duplicate (409) and field-format errors (422) in separate responses, so they are tested in separate steps. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open Customers → "Register customer" (SCR-103), fill the form with the base data but the invalid IFSC and PIN, and choose "Register customer". | An error summary at the top says "2 fields need attention", names the IFSC and the PIN code, and says nothing was saved. The IFSC and PIN fields show the error state with a message under each. Every entered value is still in the form. |
| 2 | Correct the IFSC to "TEST0001234" and the PIN to "636001", change the mobile to +919000000230 and submit. | The summary names the mobile number; under Mobile number: "A customer with this mobile number already exists." (LLD §9 `CUST_MOBILE_EXISTS`). Nothing is saved. |
| 3 | Open Customers and search +919000000233. | No customer exists with that number. |

### TC-236: Approval refused while no identity document is verified, then allowed

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-005, REQ-FR-006 / AC-082, AC-009, AC-081 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-104 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | MGR-A signed in. CUST-25 REGISTERED with two uploaded documents (PAN and PHOTO), both NOT_VERIFIED; no tickets. |
| Test data (synthetic) | D-CUST (CUST-25); D-FILES. |
| Change (v1.0) | New — SCR-104 refused state. (The design-spec table calls it "self-approval refused"; the frame itself shows the KYC refusal of AC-082, which is what this case tests.) |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open CUST-25's detail (SCR-104). | Status chip Registered; KYC documents card shows both documents "Not verified" with "Mark verified", counter "0 of 2 verified", and an upload area stating PDF, JPEG or PNG up to 5 MB. A tickets card shows "No tickets yet" and asks to approve the customer to assign tickets. |
| 2 | Choose "Approve customer". | An error banner "Approval refused" says at least one identity document must be verified before the customer can be approved and that the customer stays Registered (`CUST_KYC_NOT_VERIFIED`). The status chip still reads Registered. |
| 3 | Choose "Mark verified" on the PAN document, then "Approve customer". | Counter reads 1 of 2 verified; the customer is approved and the status chip reads Approved. |

### TC-237: Rule-set proposer sees the pending state and cannot approve or create a group

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-015, REQ-FR-013, REQ-NFR-006, REQ-NFR-013 / AC-087, AC-088, AC-016 / FLOW-### pending — Understanding journey J1 (onboarding, scheme and group set-up) / SCR-105 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Scheme type "QA Scheme Quarterly" (TC-065) has no rule set. OWN-A signed in. MGR-B holds `approval.scheme_rule`. |
| Test data (synthetic) | Rule set as R20/v1 (D-SCH20) with reason "QA initial rules". |
| Change (v1.0) | New — SCR-105 "pending second approval" state. The checker's screen is not designed, so step 4 is outcome-based. |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A propose the rule set for the scheme and open the scheme (SCR-105). | A warning banner "Waiting for a second approver" says OWN-A proposed the rule set, so cannot approve it, and another user with scheme-rule approval must approve it before groups can be created. |
| 2 | Look at the rule set card and the version list. | "Rule set v1" has a "Pending approval" chip with proposer, date and time and reason; every rule is listed with its value, and the card states that every rule must be set and the system offers no defaults. "Rule set versions" lists v1 as Pending approval. |
| 3 | Look at the actions. | "Approve rule set" and "Reject" are disabled for OWN-A; "Create group" and "Propose rule change" are disabled. |
| 4 | As MGR-B approve the rule set, then reopen the scheme as OWN-A. | The rule set is active; the waiting banner is gone; "Create group" is available. |

### TC-238: Record-payment form guides the amount, date and bank reference

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-020, REQ-FR-024 / AC-093, AC-094, AC-025 / FLOW-### pending — Understanding journey J2 (collections) / SCR-107 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j2-collections.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A ACTIVE; GRP-A/07 cycle 1 due PENDING, outstanding 5000.00. ACC-A signed in. A live (not rejected) bank-transfer payment with reference "QA-UTR-0001" exists on another ticket (set-up). |
| Test data (synthetic) | GRP-A/07; amounts 5000.01 and 5000.00; paid on tomorrow and today; references blank, "QA-UTR-0001", "QA-UTR-0007". |
| Change (v1.0) | New — SCR-107 field hints. The design shows hints, not error frames, so error wording is not checked; the outcome is (nothing saved). |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open Record payment (SCR-107) and select GRP-A/07. | The due card shows outstanding 5,000. Hints: amount "Up to the outstanding" 5,000; paid on "Cannot be a future date". |
| 2 | Enter 5,000.01, today, Cash; choose "Record payment". | Refused (above the outstanding balance, AC-093); nothing saved. |
| 3 | Enter 5,000, tomorrow, Cash; submit. | Refused (future date, AC-093); nothing saved. |
| 4 | Choose "Bank transfer". | A "Bank reference (UTR)" field is shown with the hint that it is required for bank transfer and each reference can be used once. |
| 5 | Enter 5,000, today, Bank transfer with a blank reference; submit. Then with "QA-UTR-0001". | Both refused (reference required; duplicate reference, AC-094); nothing saved. |
| 6 | Enter "QA-UTR-0007"; submit. | Saved: the "Saved as Pending verification" notice; no receipt number. |
| 7 | Choose "Clear". | The payment-details fields are emptied. |

### TC-239: Recorder cannot verify their own payment; reject dialog needs a 5–255 character reason

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-021, REQ-FR-020 / AC-095, AC-097 / FLOW-### pending — Understanding journey J2 (collections) / SCR-108 |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j2-collections.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | Three payments PENDING_VERIFICATION: P1 on GRP-A/08 and P2 on GRP-A/09 recorded by ACC-B; P3 on GRP-A/10 recorded by ACC-A. ACC-A signed in. Depends on SA assumption `rejectPaymentEntry` (LLD §14). |
| Test data (synthetic) | Reasons "Wro" (3 characters) and "Wrong ticket entered". |
| Change (v1.0) | New — SCR-108 self-verification refusal and reject dialog. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open Collections → Verify payments (SCR-108). | "Pending verification (3)" tab lists P1, P2, P3 with ticket, customer, amount, mode and "Recorded by". P3's recorder reads as the signed-in user ("You"); P3's "Verify" is disabled. P1 and P2 have "Verify" and "Reject". |
| 2 | Try to verify P3. | An error banner "You cannot verify this payment" says ACC-A recorded it and another accountant must verify it (`COLL_SELF_VERIFICATION`); P3 stays pending; no receipt. |
| 3 | Choose "Reject" on P1. | A "Reject entry" dialog for GRP-A/08 says to use it only for a wrong entry and that no ledger entry or receipt is created; "Reason (required)". |
| 4 | Enter "Wro" and choose "Reject entry". | The reason field shows "Enter 5 to 255 characters."; P1 is not rejected. |
| 5 | Enter "Wrong ticket entered" and choose "Reject entry". | The dialog closes; P1 moves to the "Rejected" tab; no receipt or ledger entry. |
| 6 | Choose "Verify" on P2. | P2 moves to "Verified" with a receipt number. |

### TC-240: Bid entry offers only eligible tickets of the round's group

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-029, REQ-FR-034, REQ-FR-032 / AC-035, AC-039, AC-101 / FLOW-### pending — Understanding journey J3 (auction and dividend) / SCR-109 |
| Type | Negative |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j3-auction.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A round 2 OPEN; GRP-A/06 is prized (won round 1). D-GRP-B active. MGR-A signed in. |
| Test data (synthetic) | D-GRP-A; D-GRP-B. |
| Change (v1.0) | New — SCR-109 states that only eligible, non-prized tickets are listed. The server checks (TC-144, TC-145) stay as the guard. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open round 2 of D-GRP-A (SCR-109) and open the "Bidding ticket" list. | Only non-prized, eligible tickets of D-GRP-A are listed; GRP-A/06 and every D-GRP-B ticket are absent. A note says only eligible non-prized tickets are listed and every bid is checked on the server with server time. |
| 2 | Look at the "Bid log". | Columns: server time, ticket, amount, result, reason, entered by; rows are newest first. |

### TC-241: Closed round shows the automatic winner and the dividend worked out step by step

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-033, REQ-FR-037, REQ-FR-039, REQ-FR-038 / AC-038, AC-042, AC-044 / FLOW-### pending — Understanding journey J3 (auction and dividend) / SCR-110 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j3-auction.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A round 1 CLOSED with a single lowest bid: GRP-A/06 at 75000.00 (rule set R20/v1: commission 5.00 % of chit value, EQUAL_PER_TICKET, CREDIT_AGAINST_INSTALLMENT offset 1). MGR-A signed in. |
| Test data (synthetic) | D-GRP-A (SRC-001 test example, as TC-157). |
| Change (v1.0) | New — SCR-110 winner banner and "Dividend calculation" card. Values are the approved test example, not new rules. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Open round 1 (SCR-110). | Status chip Closed. A success banner "Winner selected automatically" says GRP-A/06 is now prized and that prize payment needs its own checks and approval (no prize payment approved, AC-044). |
| 2 | Read "Dividend calculation". | Chit value 1,00,000; winning amount − 75,000; discount 25,000; foreman commission (5% of chit value) − 5,000; distributable dividend 20,000; tickets ÷ 20; dividend per ticket 1,000. |
| 3 | Read the credit note under the calculation. | It says the dividend is credited against the next cycle's installment: 5,000 → 4,000 effective due for every ticket. |
| 4 | Look at the page actions. | "Schedule next round" is available. |

### TC-242: Prize approval panel shows who may decide, needs a reason to reject, and holds the payout until approval

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-041, REQ-FR-042, REQ-FR-043 / AC-050, AC-051, AC-052, AC-104, AC-107 / FLOW-### pending — Understanding journey J4 (prize payment, cycle, closure) / SCR-111 |
| Type | Negative |
| Priority | P1 (proposed) |
| Platform | Web |
| Automation | Playwright — candidate; to be added to `skeleton-drafts/web/j4-prize-payment.spec.ts` (`test.fixme`, not implemented) |
| Preconditions | D-GRP-A round 1 CLOSED: GRP-A/06 won at 75000.00; checks recorded and true by ACC-A; request prepared by ACC-A and submitted by MGR-B (SUBMITTED). OWN-A holds `prize.approve` and is neither preparer nor submitter. |
| Test data (synthetic) | D-GRP-A; reason "Guarantor letter unsigned". |
| Change (v1.0) | New — SCR-111 decision panel and payout record. The refused state for a preparer or submitter is not designed; those rules stay covered by TC-185 – TC-187 (API). |

| Step | Action | Expected result |
|---|---|---|
| 1 | As OWN-A open the GRP-A/06 prize (SCR-111). | Status chip Submitted. The progress bar marks checks recorded, prepared (ACC-A) and submitted (MGR-B) as done and Approval as current. "Pre-payment checks" lists winner's bank details confirmed (masked account), security documents match the scheme, and remaining installment liability "calculated by the system", with who recorded them and when. |
| 2 | Read "Your decision". | A note says OWN-A did not prepare or submit the request, so can decide it; amount to approve 75,000; a reason field marked required to reject. |
| 3 | Read "Payout record". | "Bank transaction reference" is disabled with "Available after approval"; "Confirm settlement" is disabled. |
| 4 | Choose "Reject" with the reason empty. | Refused (`APPROVAL_REASON_REQUIRED`), with the message that a rejection without a reason is refused; status stays Submitted. |
| 5 | Choose "Approve payment". | Status Approved. The prize is not marked paid: that happens only after the bank transaction reference is recorded and settlement is confirmed (AC-052, TC-189). |

### TC-243: Winner follows the prize-payment progress in the app

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-040, REQ-FR-054 / AC-048, AC-063 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-009 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). CUST-6 holds GRP-A/06 (won round 1). The prize request is moved by staff through checks recorded → prepared → submitted (TC-183 set-up). |
| Test data (synthetic) | D-CUST (CUST-6); D-GRP-A. |
| Change (v1.0) | New — SCR-009 "Payment status" steps. |

| Step | Action | Expected result |
|---|---|---|
| 1 | With the request SUBMITTED, sign in as CUST-6 and open the prize (SCR-009). | "Payment status" lists Checks recorded, Request prepared, Submitted for approval (each done, with its date), Approved (current, "Waiting") and Paid to bank (not reached). |
| 2 | Staff approve the request (OWN-A); refresh the screen. | Approved shows as done with its date; Paid to bank is still not reached. |

### TC-244: Tamil screens show the same content without clipping or overlap

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-015 / AC-064 / FLOW: N/A — localisation check across journeys / SCR-001 – SCR-009, SCR-101 – SCR-111 (Tamil frames "— TA") |
| Type | NFR |
| Priority | P3 (proposed) |
| Platform | Web and Mobile |
| Automation | Manual |
| Preconditions | Portal and app builds in test; language set to Tamil (TC-215, TC-216). The data states of TC-232 – TC-243 are available. Tamil copy not yet reviewed (design Q-A): wording is out of this check (Q-69). |
| Test data (synthetic) | D-STAFF; D-CUST; D-GRP-A. |
| Change (v1.0) | New — the design has a Tamil twin of every frame; design check notes overflow and clipping in Tamil and in tables. |

| Step | Action | Expected result |
|---|---|---|
| 1 | In Tamil, open each mobile screen SCR-001 – SCR-009 on the 390 × 844 viewport, including the loading, empty, error and accepted states. | Every screen shows the same fields, values and actions as its English twin; no text is clipped, overlaps another element or runs off screen; amounts, dates and status chips are fully visible. |
| 2 | In Tamil, open each portal screen SCR-101 – SCR-111 at 1440 width, including the error, pending, blocked and dialog states. | Same as step 1; sidebar entries, table headers and buttons are fully readable; table rows do not overflow their columns. |
| 3 | Compare amounts and dates with the English screens. | Numbers and dates are identical in both languages. |

### TC-245: App screens fit the designed phone size and navigate back correctly

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-NFR-014 / AC-076 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-001 – SCR-009 |
| Type | NFR |
| Priority | P3 (proposed) |
| Platform | Mobile |
| Automation | Manual |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). Test device or emulator at 390 × 844 (the designed size). Other device sizes follow the device list in the test plan (gap, §5). |
| Test data (synthetic) | D-CUST (CUST-1); D-GRP-A. |
| Change (v1.0) | New — the designed mobile size and the bottom navigation. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in as CUST-1 and open Home, Payments and Auctions from the bottom navigation. | The bottom navigation (Home, Payments, Auctions, Profile) stays visible on these screens and marks the open tab. No screen scrolls sideways; nothing is clipped. |
| 2 | Open a ticket (SCR-004), its agreement (SCR-005), a receipt (SCR-007) and a prize (SCR-009); use the back arrow on each. | Each detail screen has a back arrow in the app bar that returns to the screen it was opened from. |

### TC-246: Ticket detail shows prize and bid-eligibility status after a win

| Field | Value |
|---|---|
| REQ / AC / FLOW | REQ-FR-010 / AC-022 / FLOW-### pending — Understanding journey J5 (customer app sign-in and self-service) / SCR-003, SCR-004 |
| Type | Positive |
| Priority | P2 (proposed) |
| Platform | Mobile |
| Automation | Maestro — candidate; no skeleton written until the pending-flow convention is set (Q-64) |
| Preconditions | Customer mobile on the non-prod fixed-test-OTP allow-list (Q-63). As TC-094: CUST-1 holds GRP-A/01 and GRP-A/02; GRP-A/01 has won a round. |
| Test data (synthetic) | D-CUST (CUST-1); D-GRP-A. |
| Change (v1.0) | New — SCR-003/004 status chips. |

| Step | Action | Expected result |
|---|---|---|
| 1 | Sign in as CUST-1 and look at "My tickets" on Home (SCR-003). | GRP-A/01 is marked Prized; GRP-A/02 is marked "Eligible to bid". |
| 2 | Open GRP-A/02 (SCR-004). | Chips "Non-prized" and "Eligible to bid"; chit value, duration and frequency, and a cycle progress "Cycle n of 20". |
| 3 | Open GRP-A/01. | It shows as Prized and not eligible to bid. |

## 3. Traceability matrix

| REQ | AC | TC(s) |
|---|---|---|
| REQ-FR-001, REQ-NFR-001 | AC-001 | TC-001, TC-002, TC-003, TC-004, TC-005, TC-006 |
| REQ-FR-002 | AC-002 | TC-007, TC-008, TC-009, TC-010, TC-011, TC-012 |
| REQ-FR-002 | AC-003 | TC-013 |
| REQ-FR-003 | AC-004 | TC-014, TC-015, TC-016 |
| REQ-FR-011, REQ-NFR-002 | AC-005 | TC-017, TC-018, TC-019 |
| REQ-FR-011 | AC-006 | TC-020, TC-021, TC-022, TC-232 |
| REQ-NFR-018 | AC-007 | TC-023, TC-024 |
| REQ-FR-004 | AC-008 | TC-025, TC-026, TC-027 |
| REQ-FR-005 | AC-009 | TC-042, TC-043, TC-236 |
| REQ-FR-006 | AC-010 | TC-047 |
| REQ-FR-007 | AC-011 | TC-048, TC-049 |
| REQ-FR-008 | AC-012 | TC-025, TC-028 |
| REQ-NFR-006 | AC-013 | TC-056, TC-057, TC-058, TC-059, TC-060 |
| REQ-NFR-003, REQ-NFR-004 | AC-014 | TC-061, TC-062, TC-063 |
| REQ-FR-012, REQ-NFR-013 | AC-015 | TC-064, TC-065 |
| REQ-FR-015, REQ-NFR-013 | AC-016 | TC-088, TC-237 |
| REQ-FR-015, REQ-NFR-006 | AC-017 | TC-074, TC-077, TC-078 |
| REQ-FR-013 | AC-018 | TC-079, TC-081 |
| REQ-FR-014 | AC-019 | TC-093 |
| REQ-FR-016 | AC-020 | TC-082 |
| REQ-FR-009 | AC-021 | TC-083, TC-084, TC-085 |
| REQ-FR-010 | AC-022 | TC-094, TC-246 |
| REQ-FR-017, REQ-NFR-009 | AC-023 | TC-089, TC-090, TC-091 |
| REQ-FR-018 | AC-024 | TC-092, TC-097 |
| REQ-FR-020 | AC-025 | TC-099, TC-100, TC-101, TC-233, TC-238 |
| REQ-FR-021 | AC-026 | TC-111, TC-112, TC-113, TC-233 |
| REQ-FR-022 | AC-027 | TC-118, TC-119 |
| REQ-FR-023 | AC-028 | TC-119, TC-122, TC-123, TC-124, TC-125, TC-126 |
| REQ-FR-024 | AC-029 | TC-107 |
| REQ-FR-025, REQ-NFR-006 | AC-030 | TC-127, TC-128, TC-129, TC-130, TC-131 |
| REQ-FR-026 | AC-031 | TC-132, TC-133, TC-134, TC-135 |
| REQ-FR-028 | AC-034 | TC-136 |
| REQ-FR-029 | AC-035 | TC-144, TC-145, TC-240 |
| REQ-FR-030 (WEB) | AC-036 | TC-142, TC-143 |
| REQ-FR-064, REQ-FR-032 | AC-037 | TC-146, TC-147, TC-148, TC-149 |
| REQ-FR-033 | AC-038 | TC-154, TC-241 |
| REQ-FR-034 | AC-039 | TC-144, TC-155, TC-240 |
| REQ-FR-035 | AC-040 | TC-165, TC-166, TC-167, TC-168, TC-169, TC-170, TC-171 |
| REQ-FR-036 | AC-041 | TC-163, TC-164, TC-168 |
| REQ-FR-037 | AC-042 | TC-157, TC-158, TC-241 |
| REQ-FR-038 | AC-043 | TC-160, TC-161, TC-162 |
| REQ-FR-039 | AC-044 | TC-156, TC-241 |
| REQ-NFR-012 | AC-045 | TC-152, TC-153 |
| REQ-FR-040 | AC-048 | TC-173, TC-174, TC-175, TC-181, TC-243 |
| REQ-FR-041 | AC-049 | TC-182 |
| REQ-FR-042 | AC-050 | TC-183, TC-184, TC-242 |
| REQ-FR-042 | AC-051 | TC-185, TC-186, TC-187, TC-242 |
| REQ-FR-043 | AC-052 | TC-189, TC-190, TC-242 |
| REQ-FR-044 | AC-053 | TC-179, TC-180, TC-194, TC-195, TC-196 |
| REQ-FR-045 | AC-054 | TC-200 |
| REQ-FR-046 | AC-055 | TC-202, TC-203 |
| REQ-FR-047 | AC-056 | TC-204 |
| REQ-FR-048 | AC-057 | TC-205, TC-206 |
| REQ-FR-049 | AC-058 | TC-207 |
| REQ-FR-050 | AC-059 | TC-208 |
| REQ-FR-051 | AC-060 | TC-209 |
| REQ-FR-052 | AC-061 | TC-210 |
| REQ-FR-053 | AC-062 | TC-211 |
| REQ-FR-054 | AC-063 | TC-213, TC-214, TC-233, TC-234, TC-243 |
| REQ-NFR-015 | AC-064 | TC-215, TC-216, TC-217, TC-244 |
| REQ-FR-056 | AC-066 | TC-218 |
| REQ-FR-058 | AC-067 | TC-219, TC-220 |
| REQ-FR-059 | AC-068 | TC-221 |
| REQ-FR-060 | AC-069 | TC-222 |
| REQ-FR-062 | AC-070 | TC-223, TC-224 |
| REQ-FR-063 | AC-071 | TC-225 |
| REQ-NFR-005 | AC-072 | TC-127, TC-128, TC-226 |
| REQ-NFR-011 | AC-075 | TC-197 |
| REQ-NFR-014 | AC-076 | TC-227, TC-228, TC-229, TC-245 |
| REQ-NFR-016 | AC-077 | TC-230 |
| REQ-NFR-019 | AC-078 | TC-204, TC-205, TC-207, TC-208, TC-209, TC-210, TC-211, TC-212 |
| REQ-FR-004 | AC-079 | TC-029, TC-030, TC-235 |
| REQ-FR-004 | AC-080 | TC-027, TC-031, TC-032, TC-033, TC-034, TC-035, TC-036, TC-037, TC-235 |
| REQ-FR-005 | AC-081 | TC-038, TC-039, TC-040, TC-041, TC-236 |
| REQ-FR-006 | AC-082 | TC-044, TC-045, TC-046, TC-236 |
| REQ-FR-007 | AC-083 | TC-050, TC-051, TC-052, TC-053 |
| REQ-FR-001, REQ-NFR-001 | AC-084 | TC-054, TC-055 |
| REQ-FR-012 | AC-085 | TC-066, TC-067, TC-068 |
| REQ-FR-015 | AC-086 | TC-069, TC-070, TC-071, TC-072, TC-073 |
| REQ-FR-015, REQ-NFR-006 | AC-087 | TC-074, TC-075, TC-076, TC-237 |
| REQ-FR-013 | AC-088 | TC-079, TC-080, TC-237 |
| REQ-FR-016 | AC-089 | TC-086, TC-087 |
| REQ-FR-017, REQ-FR-018 | AC-090 | TC-092 |
| REQ-FR-001, REQ-NFR-001 | AC-091 | TC-095, TC-096 |
| REQ-FR-018 | AC-092 | TC-098 |
| REQ-FR-020 | AC-093 | TC-102, TC-103, TC-104, TC-105, TC-106, TC-238 |
| REQ-FR-024 | AC-094 | TC-107, TC-108, TC-109, TC-110, TC-238 |
| REQ-FR-021 | AC-095 | TC-114, TC-115, TC-116, TC-239 |
| REQ-FR-021, REQ-NFR-005 | AC-096 | TC-111 |
| REQ-FR-020 | AC-097 | TC-117, TC-239 |
| REQ-FR-001, REQ-NFR-001 | AC-098 | TC-120, TC-121 |
| REQ-FR-028 | AC-099 | TC-137, TC-138, TC-139, TC-140 |
| REQ-FR-028, REQ-NFR-012 | AC-100 | TC-141 |
| REQ-FR-032, REQ-FR-036 | AC-101 | TC-149, TC-150, TC-151, TC-240 |
| REQ-FR-037 | AC-102 | TC-159 |
| REQ-FR-001, REQ-NFR-001 | AC-103 | TC-172 |
| REQ-FR-041 | AC-104 | TC-176, TC-177, TC-242 |
| REQ-FR-042 | AC-105 | TC-178, TC-179, TC-180, TC-181, TC-231 |
| REQ-FR-042 | AC-106 | TC-188 |
| REQ-FR-043 | AC-107 | TC-191, TC-192, TC-193, TC-242 |
| REQ-FR-043, REQ-NFR-005 | AC-108 | TC-190 |
| REQ-FR-045 | AC-109 | TC-198, TC-199 |
| REQ-FR-001, REQ-NFR-001 | AC-110 | TC-201 |

### 3.1 Coverage summary (designed coverage — nothing has been executed)

| AC | Story | Journey (FLOW pending) | Case types designed | Status | Open Q / gap |
|---|---|---|---|---|---|
| AC-001 | — (Scope v0.1; US §8) | J6 | Permission | Full | — |
| AC-002 | — (Scope v0.1; US §8) | J6 | Boundary, Negative, Positive | Full | — |
| AC-003 | US-005 | J4 | Permission | Full | — |
| AC-004 | — (Scope v0.1; US §8) | J2, J6 | Negative, Positive | Full | — |
| AC-005 | — (Scope v0.1; US §8) | J5 | Boundary, Negative, Positive | Blocked | Q-50, Q-64 |
| AC-006 | — (Scope v0.1; US §8) | J5 | Boundary, Negative | Blocked | Q-64 |
| AC-007 | — (Scope v0.1; US §8) | N/A | NFR | Full | — |
| AC-008 | US-001 | J1 | Negative, Positive | Full | — |
| AC-009 | US-001 | J1 | Positive | Full | — |
| AC-010 | US-001 | J1 | Negative | Full | — |
| AC-011 | US-001 | J1 | Positive | Full | — |
| AC-012 | US-001 | J1 | Positive | Full | — |
| AC-013 | — (Scope v0.1; US §8) | J1 | Negative, Permission, Positive | Full | — |
| AC-014 | — (Scope v0.1; US §8) | J1 | Permission, Positive | Partial | Encryption in transit and at rest is not functionally observable from the API/UI; it is verified by SEC (security review, TT-31 boundary). Masking, permission refusal and access logging are covered. |
| AC-015 | US-002 | J1 | Positive | Full | — |
| AC-016 | US-002 | J1 | Negative | Full | — |
| AC-017 | US-002 | J1 | Permission, Positive | Full | — |
| AC-018 | US-002 | J1 | Positive | Full | — |
| AC-019 | US-002 | J2 | Positive | Full | — |
| AC-020 | US-002 | J1 | Boundary | Full | — |
| AC-021 | US-002 | J1 | Negative, Positive | Full | — |
| AC-022 | US-002 | J3 | Positive | Full | — |
| AC-023 | US-002 | J1 | Negative | Full | — |
| AC-024 | US-003 | J1, J2 | Positive | Blocked | Q-54 |
| AC-025 | US-003 | J2 | Positive | Full | — |
| AC-026 | US-003 | J2, J5 | Positive | Full | — |
| AC-027 | US-003 | J2 | Positive | Full | — |
| AC-028 | — (Scope v0.1; US §8) | J2, J3 | Boundary, Negative, Positive | Full | — |
| AC-029 | US-003 | J2 | Negative | Full | — |
| AC-030 | — (Scope v0.1; US §8) | J2 | Negative, Permission, Positive | Full | — |
| AC-031 | — (Scope v0.1; US §8) | J2 | Negative, Permission, Positive | Full | — |
| AC-034 | US-004 | J3 | Positive | Full | — |
| AC-035 | US-004 | J3 | Negative | Full | — |
| AC-036 | US-004 | J3 | Positive | Full | — |
| AC-037 | US-004 | J3 | Boundary, Negative, Positive | Full | — |
| AC-038 | US-004 | J3 | Positive | Full | — |
| AC-039 | US-004 | J3 | Negative | Full | — |
| AC-040 | — (Scope v0.1; US §8) | J3 | Negative, Permission, Positive | Full | — |
| AC-041 | US-004 | J3 | Positive | Full | — |
| AC-042 | US-004 | J3 | Boundary, Positive | Full | — |
| AC-043 | US-004 | J3, J5 | Negative, Positive | Blocked | Q-54 |
| AC-044 | US-004 | J3 | Positive | Full | — |
| AC-045 | US-004 | J3 | Error path, NFR | Full | — |
| AC-048 | US-005 | J4, J5 | Positive | Full | — |
| AC-049 | US-005 | J4 | Negative | Full | — |
| AC-050 | US-005 | J4 | Negative, Positive | Full | — |
| AC-051 | US-005 | J4 | Negative | Full | — |
| AC-052 | US-005 | J4 | Positive | Full | — |
| AC-053 | — (Scope v0.1; US §8) | J4 | Negative, Positive | Full | — |
| AC-054 | US-005 | J4 | Positive | Blocked | Q-54 |
| AC-055 | — (Scope v0.1; US §8) | J4 | Negative, Positive | Blocked | Q-54 |
| AC-056 | — (Scope v0.1; US §8) | J2 | Positive | Blocked | Q-50, Q-54 |
| AC-057 | — (Scope v0.1; US §8) | J2 | Positive | Blocked | Q-50 |
| AC-058 | — (Scope v0.1; US §8) | J2 | Positive | Blocked | Q-50 |
| AC-059 | — (Scope v0.1; US §8) | J3 | Positive | Blocked | Q-50 |
| AC-060 | — (Scope v0.1; US §8) | J3 | Positive | Blocked | Q-50 |
| AC-061 | — (Scope v0.1; US §8) | J3 | Positive | Blocked | Q-50 |
| AC-062 | — (Scope v0.1; US §8) | J4 | Positive | Blocked | Q-50 |
| AC-063 | — (Scope v0.1; US §8) | J5 | Permission, Positive | Full | — |
| AC-064 | — (Scope v0.1; US §8) | J5, J6 | Positive | Full | — |
| AC-066 | — (Scope v0.1; US §8) | J6 | Positive | Full | — |
| AC-067 | — (Scope v0.1; US §8) | J5, J6 | Permission, Positive | Full | — |
| AC-068 | — (Scope v0.1; US §8) | J6 | Positive | Full | — |
| AC-069 | — (Scope v0.1; US §8) | J6 | Positive | Full | — |
| AC-070 | — (Scope v0.1; US §8) | J6 | Positive | Full | — |
| AC-071 | — (Scope v0.1; US §8) | J6 | Positive | Full | — |
| AC-072 | — (Scope v0.1; US §8) | J2 | Negative, Positive | Full | — |
| AC-075 | US-005 | N/A | NFR | Full | — |
| AC-076 | — (Scope v0.1; US §8) | N/A | NFR | Blocked | Q-47(4) |
| AC-077 | — (Scope v0.1; US §8) | N/A | NFR | Blocked | Q-47(4) |
| AC-078 | — (Scope v0.1; US §8) | J2, J3, J4 | Positive | Blocked | Q-50, Q-54 |
| AC-079 | US-001 | J1 | Negative | Full | — |
| AC-080 | US-001 | J1 | Boundary, Negative | Full | — |
| AC-081 | US-001 | J1 | Boundary, Error path, Negative, Positive | Full | — |
| AC-082 | US-001 | J1 | Negative, Positive | Full | — |
| AC-083 | US-001 | J1 | Negative, Positive | Full | — |
| AC-084 | US-001 | N/A | Permission | Full | — |
| AC-085 | US-002 | J1 | Boundary, Negative | Blocked | Q-63 |
| AC-086 | US-002 | J1 | Boundary, Negative | Full | — |
| AC-087 | US-002 | J1 | Negative, Positive | Full | — |
| AC-088 | US-002 | J1 | Negative, Positive | Full | — |
| AC-089 | US-002 | J1 | Negative | Full | — |
| AC-090 | US-002 | J1 | Positive | Full | — |
| AC-091 | US-002 | N/A | Permission | Full | — |
| AC-092 | US-003 | J2 | Error path | Full | — |
| AC-093 | US-003 | J2 | Boundary, Negative | Full | — |
| AC-094 | US-003 | J2 | Error path, Negative | Full | — |
| AC-095 | US-003 | J2 | Error path, Negative | Full | — |
| AC-096 | US-003 | J2 | Positive | Full | — |
| AC-097 | US-003 | J2 | Boundary | Full | — |
| AC-098 | US-003 | N/A | Permission | Full | — |
| AC-099 | US-004 | J3 | Boundary, Negative | Full | — |
| AC-100 | US-004 | J3 | Boundary | Full | — |
| AC-101 | US-004 | J3 | Negative, Positive | Full | — |
| AC-102 | US-004 | J3 | Boundary | Full | — |
| AC-103 | US-004 | N/A | Permission | Full | — |
| AC-104 | US-005 | J4 | Negative, Positive | Full | — |
| AC-105 | US-005 | J4 | Negative, Positive | Blocked | Q-63 |
| AC-106 | US-005 | J4 | Positive | Full | — |
| AC-107 | US-005 | J4 | Boundary, Negative | Full | — |
| AC-108 | US-005 | J4 | Positive | Full | — |
| AC-109 | US-005 | J4 | Positive | Blocked | Q-54 |
| AC-110 | US-005 | N/A | Permission | Full | — |

**AC status totals:** Full 83 · Partial 1 · Blocked 19 · Uncovered 0 — total 103 in-scope ACs.

v1.0 does not change any AC's status: TC-232 – TC-246 add UI checks to ACs that were already covered, and none of them is blocked. UI coverage by screen is in §3.6.

### 3.2 Counts

| Measure | Value |
|---|---|
| Total active cases | 246 (TC-001 – TC-246); withdrawn: none |
| v1.0 changes | Kept unchanged 208 · Modified 23 · Added 15 · Withdrawn 0 (sum 246) |
| By platform | API 197 · Web 24 · Mobile 24 · Web and Mobile 1 (sum 246) |
| By type | Positive 102 · Negative 79 · Boundary 27 · Permission 23 · Error path 5 · NFR 10 (sum 246) |
| Blocked / not blocked | 23 / 223 (sum 246) |
| Automation target | API 197 · Playwright 22 · Maestro 12 · Manual 15 (sum 246). No automation is implemented. |
| Blocked cases by question | Q-47(4): 2 · Q-50: 9 · Q-54: 8 · Q-63: 2 · Q-64: 3 (a case can wait on two questions) |

### 3.3 Blocked cases

| TC | AC | Waiting on |
|---|---|---|
| TC-018 | AC-005 | Q-50 |
| TC-019 | AC-005 | Q-64 |
| TC-021 | AC-006 | Q-64 |
| TC-022 | AC-006 | Q-64 |
| TC-068 | AC-085 | Q-63 |
| TC-097 | AC-024 | Q-54 |
| TC-160 | AC-043 | Q-54 |
| TC-161 | AC-043 | Q-54 |
| TC-162 | AC-043 | Q-54 |
| TC-199 | AC-109 | Q-54 |
| TC-200 | AC-054 | Q-54 |
| TC-203 | AC-055 | Q-54 |
| TC-204 | AC-056, AC-078 | Q-50, Q-54 |
| TC-205 | AC-057, AC-078 | Q-50 |
| TC-207 | AC-058, AC-078 | Q-50 |
| TC-208 | AC-059, AC-078 | Q-50 |
| TC-209 | AC-060, AC-078 | Q-50 |
| TC-210 | AC-061, AC-078 | Q-50 |
| TC-211 | AC-062, AC-078 | Q-50 |
| TC-212 | AC-078 | Q-50 |
| TC-229 | AC-076 | Q-47(4) |
| TC-230 | AC-077 | Q-47(4) |
| TC-231 | AC-105 | Q-63 |

### 3.4 Coverage tags (not counted)

All active cases are proposed **regression** candidates (no approved test plan yet). Additional tags:

| Tag | TCs |
|---|---|
| compatibility | TC-227, TC-228 |
| compliance | TC-197 |
| concurrency | TC-153 |
| cross-browser | TC-229 |
| data-integrity | TC-014, TC-025, TC-028, TC-078, TC-093, TC-098, TC-107, TC-109, TC-111, TC-113, TC-127, TC-128, TC-157, TC-158, TC-160, TC-163, TC-190, TC-194, TC-196, TC-218, TC-226 |
| e2e | TC-017, TC-026, TC-048, TC-092, TC-101, TC-112, TC-162, TC-175, TC-200, TC-213 |
| integration | TC-204, TC-205, TC-207, TC-208, TC-209, TC-210, TC-211 |
| load | TC-230 |
| localization | TC-035, TC-212, TC-215, TC-216, TC-217, TC-244 |
| performance | TC-230 |
| security | TC-001, TC-002, TC-003, TC-004, TC-005, TC-006, TC-008, TC-012, TC-013, TC-018, TC-019, TC-020, TC-021, TC-022, TC-054, TC-055, TC-057, TC-058, TC-061, TC-062, TC-063, TC-075, TC-077, TC-095, TC-096, TC-114, TC-120, TC-121, TC-130, TC-131, TC-135, TC-152, TC-171, TC-172, TC-185, TC-186, TC-187, TC-201, TC-214, TC-220 |
| smoke (proposed) | TC-007, TC-017, TC-025, TC-038, TC-042, TC-045, TC-052, TC-056, TC-064, TC-074, TC-079, TC-092, TC-099, TC-111, TC-136, TC-142, TC-146, TC-154, TC-157, TC-173, TC-178, TC-183, TC-190, TC-200 |
| state-transition | TC-045, TC-074, TC-090, TC-118, TC-119, TC-126, TC-141, TC-165, TC-166, TC-178, TC-182, TC-189, TC-195, TC-199, TC-203 |
| ui | TC-006, TC-017, TC-023, TC-024, TC-026, TC-043, TC-048, TC-065, TC-081, TC-091, TC-101, TC-112, TC-142, TC-149, TC-162, TC-164, TC-174, TC-175, TC-213, TC-215, TC-216, TC-232 – TC-246 |
| ui-state (loading / empty / error / refused / pending / disabled) | TC-048, TC-091, TC-232, TC-233, TC-234, TC-235, TC-236, TC-237, TC-238, TC-239, TC-242 |
| layout | TC-244, TC-245 |

### 3.5 Testing types not designed, with reasons

| Type | Reason |
|---|---|
| Accessibility | No requirement: REQ-NFR-017 closed; Scope §13 item 8. The UI design states text contrast of 4.5:1 by design, but its own accessibility check is "Not Run" and no standard is approved, so no keyboard, screen-reader or contrast case is written. |
| Responsive web below 1440 width; dark theme | Not designed (UI design v0.1 checks: "Responsive web — Not Run"; one variable mode only). |
| Exact Tamil wording | Tamil copy is a working translation pending review (design Q-A); Tamil cases check language and layout only (Q-69). |
| Usability | No approved, observable usability criteria. |
| Stress, spike, endurance | No approved workload, duration or thresholds; only the REQ-NFR-016 capacity case is designed, and it waits on Q-47(4). |
| Cross-browser instances | Browser list pending Q-47(4); run as execution instances of the web cases once defined. |
| Database-level checks | No direct DB access is authorised; integrity is checked through the API (statements, dues, ledger views). |
| Security scanning (SAST/DAST/VAPT), encryption at rest/in transit | SEC scope; functional security checks are included (permission cases). |
| Exploratory, retesting | Execution activities; no TC IDs. |
| Backup/recovery, retention, legal validation | REQ-NFR-007, 008, 010 have no AC (Q-47(1), (2)). |

### 3.6 Screen traceability (UI Design v0.1)

Every designed screen and state has at least one case. English and Tamil twins are one `SCR-###`; Tamil is covered by TC-215, TC-216 and TC-244.

| SCR | Screen (state) | AC (design spec) | TC(s) |
|---|---|---|---|
| SCR-001 | Customer sign-in | AC-005 (REQ-FR-011; story deferred, design Q-B) | TC-017, TC-024, TC-216, TC-232, TC-245 |
| SCR-002 | Verify OTP (wrong OTP) | AC-005, AC-006 | TC-017, TC-232 |
| SCR-003 | Home — my tickets | AC-063, AC-043, AC-022 | TC-017, TC-024, TC-048, TC-162, TC-175, TC-213, TC-245, TC-246 |
| SCR-004 | Ticket detail — effective installment | AC-043, AC-022, AC-063 | TC-162, TC-213, TC-245, TC-246 |
| SCR-005 | Scheme agreement — accept / accepted | AC-011, AC-083 | TC-048, TC-213, TC-245 |
| SCR-006 | Payments and receipts (+ loading) | AC-025, AC-026, AC-063 | TC-112, TC-213, TC-233, TC-245 |
| SCR-007 | Receipt detail | AC-025, AC-026, AC-007 | TC-024, TC-112, TC-245 |
| SCR-008 | Auctions (+ empty) | AC-063 | TC-213, TC-234, TC-245 |
| SCR-009 | Prize statement and payment status | AC-048 | TC-175, TC-197, TC-243, TC-245 |
| SCR-101 | Staff sign-in | AC-002 (method per Q-47(3); story deferred) | TC-006, TC-023, TC-215 |
| SCR-102 | Customers list | AC-008, AC-009 | TC-006, TC-023, TC-026, TC-043 |
| SCR-103 | Register customer — validation errors | AC-008, AC-079, AC-080 | TC-026, TC-235 |
| SCR-104 | Customer detail — KYC and approval (refused) | AC-081, AC-009, AC-082 | TC-026, TC-043, TC-236 |
| SCR-105 | Scheme type and rule set — pending second approval | AC-015, AC-016, AC-017, AC-085, AC-086, AC-087, AC-088 | TC-065, TC-081, TC-237 |
| SCR-106 | Group detail — activation check (blocked) | AC-018, AC-020, AC-023, AC-089, AC-090, AC-083 | TC-081, TC-091 |
| SCR-107 | Collections — record payment | AC-025, AC-093, AC-094 | TC-101, TC-197, TC-238 |
| SCR-108 | Collections — verify payments (self-verification refused) | AC-026, AC-095, AC-096, AC-097 | TC-101, TC-197, TC-239 |
| SCR-109 | Auction round — live bid entry (bid rejected) | AC-035, AC-036, AC-037, AC-039, AC-045, AC-101 | TC-142, TC-149, TC-164, TC-240 |
| SCR-110 | Auction round — closed, winner and dividend | AC-038, AC-041, AC-042, AC-044, AC-109 | TC-164, TC-241 |
| SCR-111 | Prize payment — approval decision | AC-003, AC-048 – AC-052, AC-104, AC-107 | TC-174, TC-197, TC-242 |

### 3.7 Functions with no designed screen (known gap — Q-68, Q-69)

UI Design v0.1 records "Requirement coverage: Partial". The cases below keep outcome-based UI steps or test through the API. They need **BA acknowledgement (Q-69)** before freeze, and a minor version adds `SCR-###` once UX designs them (Q-68).

| Function | ACs | Web/Mobile cases affected | API cases covering the rule |
|---|---|---|---|
| Staff management, business settings, receipt series | AC-001, AC-002, AC-003, AC-004 | TC-006 (direct navigation steps 3–4) | TC-001 – TC-016 |
| Owner dashboard, statements, reports and export | AC-066 – AC-070 | TC-223 | TC-218 – TC-222, TC-224 |
| Activity log | AC-071 | — | TC-225 |
| Scheme-type and group create forms; ticket assignment | AC-015, AC-018, AC-020, AC-021, AC-089 | TC-065 (step 2), TC-081 (step 2) | TC-064, TC-066 – TC-087 |
| Bank-detail change; sensitive-data reveal and KYC download | AC-013, AC-014 | — | TC-056 – TC-063 |
| Payment reversal/correction, cash settlement, overdue follow-up list | AC-030, AC-031, AC-057, AC-072 | TC-226 (step 3) | TC-127 – TC-135, TC-206 |
| Auction scheduling form, held-round owner decision | AC-034, AC-040, AC-099, AC-100 | — | TC-136 – TC-141, TC-165 – TC-171 |
| Prize checks/preparation/submission forms, payout reference and settlement entry, group closure | AC-049, AC-053, AC-055, AC-105 – AC-108 | — | TC-176 – TC-196, TC-202, TC-203 |
| Notifications inbox (bell icon only), customer Profile tab, session expiry | AC-056 – AC-062, AC-078 | TC-204 – TC-212 (handset checks, blocked Q-50) | — |
| Responsive web below 1440, dark theme | — | — | — |

### 3.8 Cases modified in v1.0

| TC | What changed | Why |
|---|---|---|
| TC-006 | SCR-101/102 cited; sidebar named; LLD result kept | Design shows Dashboard/Settings to Manager and Accountant — conflict with LLD §7, Q-68 |
| TC-017 | SCR-001/002/003; designed actions and Home "My tickets" | Approved frames |
| TC-023, TC-024 | SCR cited; where the branding appears | Approved frames; placeholder branding (design Q-D) |
| TC-026 | Entry from Customers list; form sections; result on customer detail | No separate success frame |
| TC-043 | KYC card chips, "Mark verified", counter; list KYC column | Approved frames |
| TC-048 | Agreement opened from the ticket; accepted state with disabled button | No "Agreements" menu; checkbox rule open (Q-68) |
| TC-065, TC-081 | Result checked on scheme detail / group detail; create forms not designed | Partial design (Q-68) |
| TC-091 | Activation blocked shown before acting, "Activate group" disabled; priority P3 → P2 | Designed behaviour; server refusal stays in TC-089 |
| TC-101 | Record payment due card and notice; listing under "Pending verification" | Approved frames |
| TC-112 | Receipts tab, receipt detail fields, PDF download | Approved frames |
| TC-142 | Four auction cards named | Approved frame |
| TC-149 | Inline rejection and bid-log row; AC-101 added | Approved frame |
| TC-162 | Home "Next due" card and ticket installment card (still blocked Q-54) | Approved frames |
| TC-164 | Result and minutes cards; bid rows via minutes | Closed frame shows counts, not rows |
| TC-174 | Prize statement fields named | Approved frame |
| TC-175 | Prize reached from the prized ticket, not a "Prizes" tab | App navigation as designed |
| TC-197 | Screens named | Approved frames |
| TC-213 | Agreements/dividends on the ticket, dues on Payments tab, Auctions tab | App navigation as designed |
| TC-215 | Top-bar "EN / தமிழ்" toggle | Approved frames |
| TC-216 | Language chosen on the sign-in screen | Profile tab not designed (Q-68) |
| TC-223 | Marked "SCR not designed" | Q-68 |

## 4. Review record

| Finding | TC | Issue | Severity | Status |
|---|---|---|---|---|

*(Filled by `test-case-review`.)*

### 4.1 Freeze readiness (Stage 10)

| Gate | Result | Evidence |
|---|---|---|
| Every in-scope AC has a case | Met | §3 matrix: 103 of 103 ACs mapped, 0 uncovered |
| Every designed `SCR-###` has a case | Met | §3.6: 20 of 20 screens mapped, every designed state included |
| Every case has a `REQ / AC / FLOW` row citing a REQ or AC | Met | File check on 2026-12-12 (§7 v1.0) |
| IDs unique, no gaps, none reused or renumbered | Met | TC-001 – TC-246, 246 headings, no duplicates |
| No open Blocking or Major review finding | Not yet run | QA Lead review (`test-case-review`) happens in the portal |
| Known gaps acknowledged by BA | **Open** | Q-69 (§3.7 functions, Tamil wording, sign-in story) |
| Blocked cases acknowledged by BA as known blocked scope | **Open** | §3.3: 23 cases on Q-47(4), Q-50, Q-54, Q-63, Q-64 — part of Q-69's acknowledgement |
| Design conflict resolved or accepted | **Open** | Q-68 (role-based sidebar) — test result already follows the LLD |

The freeze is **not ready** until Q-69 is answered and the QA Lead review has no open Blocking finding.

## 5. Open questions, assumptions and dependencies

| ID | Item | Affects | Blocking? | Status |
|---|---|---|---|---|
| Q-61 | INTEREST_PA_DAILY penalty formula (LLD §4.4 rule 6) | INTEREST_PA_DAILY case under AC-028 | No (answered) | Answered: Actual/365; each day's amount rounded down to the paise, accruing from the first day after due date + grace. SA to record it in an LLD minor version |
| Q-62 | S-14: QA write access to `apps/**`; API test framework owner | Skeleton location; API skeletons | No | Answered: QA is authorised to write skeletons under `apps/web/e2e`, `apps/mobile/maestro`, `apps/api/test` once the apps exist; DEV chooses the API test framework at build |
| Q-63 | (1) Customer OTP in dev/staging; (2) error codes for ticketCount outside 2–200 and adjustments above the winning amount; (3) on-demand job runs | (2): ticket-count boundary case and adjustment case | Yes, for (2) until the LLD minor version publishes the codes | Answered: (1) fixed test OTP for allow-listed synthetic numbers in non-prod; (2) SA adds new specific codes in an LLD minor version; (3) no trigger — tests wait for the scheduled runs with back-dated group data |
| Q-64 | Does the fixed test OTP follow the normal validity/attempt/send limits; Maestro pending-flow convention | Expired-OTP, OTP-lock and OTP send-limit cases; Maestro skeletons | Yes, for those 3 cases | Open — raised to SA in this session |
| Q-50 | SMS provider / DLT and Firebase/APNs accounts | Notification cases (AC-056 – AC-062, AC-078); unknown-number OTP case | Yes, for those cases | Open (existing) |
| Q-54 | Reminder lead time — also controls when `GenerateDuesJob` raises cycle 2+ dues (LLD §4.4.1) | Cycle 2+ cases: AC-024 (cycle 2), AC-043, AC-054, AC-055, AC-056, AC-109 | Yes, for those cases | Open (existing) |
| Q-47(4) | Supported browsers; response-time target | AC-076 (portal), AC-077 | Yes, for those cases | Open (existing) |
| Q-47(3) | Staff sign-in method (designed as password only, ADR-006) | Staff sign-in cases under AC-002 would change if a second factor is added | No | Open (existing) |
| SA assumption (LLD §14) | No overpayment beyond the due's outstanding balance | AC-093 overpayment boundary case | No | Pending PM/CLIENT confirmation |
| SA assumption (LLD §14) | `rejectPaymentEntry` exists | AC-097 case | No | Pending PM/CLIENT confirmation |
| SA assumption (LLD §14) | `recordPayment` open to Manager and Owner | Collections actor set | No | Pending PM/CLIENT confirmation |
| A-003 | Prized tickets keep paying until closure | AC-024, AC-054, AC-055 | No | Pending client acceptance |
| Gap | Android/iOS device and OS versions not defined in approved sources | AC-076 mobile cases | No | To be set in the test plan |
| Q-68 | To UX: (1) Manager and Accountant frames show Dashboard and Settings in the sidebar, against LLD §7 (OWNER-only); (2) is "Accept agreement" disabled until the checkbox is ticked; (3) will the functions in §3.7 be designed before build | (1) TC-006 keeps the LLD result; (2) TC-048 does not check the unticked state; (3) §3.7 cases | No — results follow the LLD/AC; answers may add `SCR-###` in a minor version | Open — raised in this session |
| Q-69 | To BA: may the baseline be frozen with the §3.7 known gaps, Tamil checked for language and layout only (design Q-A), and sign-in screens tested ahead of their deferred story (design Q-B) | Freeze readiness (Stage 10) | **Yes, for the freeze** | Open — raised in this session |
| Design Q-A | Tamil copy is a working translation | TC-215, TC-216, TC-244 (wording not checked) | No | Open with BA / Client (UI design v0.1) |
| Design Q-B | Module M1 sign-in story deferred; SCR-001/002/101 designed ahead of their ACs | TC-017, TC-232 | No | Open with BA (UI design v0.1) |
| Design Q-D | Company name, logo and brand colours not supplied; placeholders in frames | TC-023, TC-024 (use the configured synthetic profile) | No | Open with BA / Client (UI design v0.1) |
| Gap | `FLOW-###` not yet assigned (no `application-flow.md`) | All cases (journey cited instead) | No | Minor version once the flow document exists. `SCR-###` now assigned from UI Design v0.1 |
| Gap | Deferred ACs (User Stories §8) have no `US-###` yet | AC-001 – 007, 013, 014, 028, 030, 031, 040, 053, 055 – 064, 066 – 072, 076 – 078 | No | Open with BA (User Stories §10) |

## 6. Pending automation skeleton drafts

Q-62 authorises QA to write skeletons under `apps/**`, but `apps/web` does not exist yet, so the drafts stay in `docs/roles/qa/test-cases/skeleton-drafts/web/` and move to the intended path once the web app is created. Every test is `test.fixme` with step comments only: no selectors, URLs or assertions, because the UI design (Stage 9) does not exist yet. None has been run.

| Draft file | Intended path | Cases |
|---|---|---|
| `skeleton-drafts/web/j6-admin-and-reports.spec.ts` | `apps/web/e2e/j6-admin-and-reports.spec.ts` | TC-006, TC-215, TC-223 |
| `skeleton-drafts/web/j1-onboarding-and-group-setup.spec.ts` | `apps/web/e2e/j1-onboarding-and-group-setup.spec.ts` | TC-026, TC-043, TC-065, TC-081, TC-091 |
| `skeleton-drafts/web/j2-collections.spec.ts` | `apps/web/e2e/j2-collections.spec.ts` | TC-101 |
| `skeleton-drafts/web/j3-auction.spec.ts` | `apps/web/e2e/j3-auction.spec.ts` | TC-142, TC-149, TC-164 |
| `skeleton-drafts/web/j4-prize-payment.spec.ts` | `apps/web/e2e/j4-prize-payment.spec.ts` | TC-174 |
| `skeleton-drafts/web/nfr-cross-browser.spec.ts` | `apps/web/e2e/nfr-cross-browser.spec.ts` | TC-229 |

v1.0: the 8 new Playwright cases (TC-235 – TC-242) and the changed steps of the modified web cases are **not yet** in the draft files; the drafts are updated after the freeze, with selectors taken from the built screens. No skeleton was changed or run in this session.

API (`apps/api/test`) skeletons follow once DEV selects the API test framework at build (Q-62). Maestro (`apps/mobile/maestro`) skeletons wait for the pending-flow convention (Q-64).

## 7. Revision history

| Version | Date | Author | Change | Reason |
|---|---|---|---|---|
| v0.1 | 2026-12-12 | QA | First version: 230 test cases for the 103 Increment 1 ACs, traceability matrix, coverage summary and 14 pending Playwright draft skeletons | Stage 8 — QA request for MVP test cases |
| v0.2 | 2026-12-12 | QA | Applied Q-61 (INTEREST_PA_DAILY case unblocked with expected values), Q-62 (skeleton location and API framework owner), Q-63 (fixed test OTP unblocks customer-token cases; new error codes pending LLD minor version; no job trigger); added TC-231 (adjustment above winning amount); OTP expiry/lock/send-limit cases now wait on new Q-64 | Q-61, Q-62, Q-63 |
| v1.0 (freeze candidate) | 2026-12-12 | QA | Stage 10 update against UI Design v0.1 (all 20 English frames read in Figma): 23 Web/Mobile cases modified (SCR cited, designed navigation and states); TC-232 – TC-246 added for designed UI states; matrix, counts, tags and open questions updated; screen traceability (§3.6), undesigned functions (§3.7) and change list (§3.8) added; no case withdrawn or renumbered. Q-68 (UX) and Q-69 (BA) raised | Stage 10 — Test Case update & freeze; Q-68, Q-69 |
