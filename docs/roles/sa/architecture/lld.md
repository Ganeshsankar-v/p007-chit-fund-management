# Low Level Design (LLD) — Chit Fund Management, Increment 1

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Version | v0.2 |
| Status | Approved — v2, 2026-12-12 (onboarding app) |
| Author (role) | SA |
| Reviewers (roles) | PM (schedule and scope alignment); then CLIENT |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | v0.2: applied the BA's answer to Q-58 (scheme-rule value shapes and edge rules) |
| Inputs | Requirement Register v0.2; Understanding Document v0.1; HLD v0.1; Scope Document v0.1; Proposal v0.1 (all approved in the portal) |

> Owner: SA · Skill: `lld-generation` · Gate: G3 (Stage 6) · Saved as `docs/roles/sa/architecture/lld.md`

**What this document covers.** Increment 1 (MVP) only, as set out in Scope v0.1 §3. Increment 2 items (REQ-FR-019, 027, 030 mobile part, 031, 055, 057, 061) are not designed here; that design is open under **Q-52**. Nothing below is built for them.

**What this document contains.** The portal tracks one file for this stage, so this LLD holds everything in one place: the module design, the entity model (`ENT-###`, which takes the place of a separate `database-design.md`), the API operation catalogue (`operationId`s with request and response fields, which takes the place of `openapi.yaml` and `api-specification.md` for review), the sequence diagrams, the roles matrix, the error codes and the configuration. Once this LLD is approved, `openapi.yaml` is produced from §6 with no additions, and linted before the build starts (§13).

**Decisions made in this session (SA):**
- **Staff sign-in: password only** (ADR-006, §2.3). The SA made this choice so the design can proceed. **Q-47(3) is still open with the client**; if the client asks for a second factor, that is a new LLD version.
- **Application flows** are taken from the approved Understanding journeys **J1–J6** and the Scope §4 functional flows, because `application-flow.md` does not exist yet. Once the flow document assigns `FLOW-###` IDs, the trace column in §6 gets a minor update, with no change to the contract.
- **Scheme-rule value shapes** (bid limits, penalty method, dividend options, owner decisions, prize adjustments, verifier ≠ recorder, rounding, company profile fields) are **confirmed by the BA's answer to Q-58**: bid-limit basis and penalty method are chosen per scheme; dividends are an equal share per ticket, credited in a cycle the owner picks per scheme; the SA's provisional design for the five edge rules is accepted. Items settled by that answer are marked **(Q-58)** below.

---

## 1. Code organisation

| Area | Path | Notes (see standards skills) |
|---|---|---|
| Web portal | `apps/web` | React SPA (`react-coding-standards`). Feature folders per module: `features/{auth,staff,settings,customers,schemes,groups,collections,auctions,prizes,approvals,reports,audit}`. i18n bundles `locales/en`, `locales/ta` (REQ-NFR-015). API client generated from `openapi.yaml`. |
| API | `apps/api` | NestJS modular monolith (`nestjs-coding-standards`, ADR-003). One Nest module per HLD module, listed in §1.1. One process with two entry points: `main.ts` (HTTP) and `worker.ts` (pg-boss jobs and outbox dispatch, ADR-004). |
| Mobile | `apps/mobile` | Kotlin Multiplatform (`kmp-coding-standards`). `shared/` (Ktor client, repositories, view models), `androidApp/`, `iosApp/`. Customer features only: sign-in, tickets, dues, payments and receipts, dividends, auctions history, prize status, agreements, statements, language, push. |
| Shared | `packages/api-contract` | `openapi.yaml` plus generated TypeScript types used by web and API DTO checks. |
| Shared | `packages/i18n-keys` | Error-code and notification-key catalogue (§9) shared by web and API. |
| Database | `apps/api/src/database/migrations` | Forward-only SQL migrations (TypeORM migration runner), run as a one-off ECS task before deploy (HLD §7.3). Seeds in `apps/api/src/database/seeds` use **synthetic data only** (Rule 05). |

### 1.1 API module layout

| Nest module | Folder | HLD module | Owns entities |
|---|---|---|---|
| `AuthModule` | `src/modules/auth` | M1 | ENT-008, ENT-009 |
| `StaffModule` | `src/modules/staff` | M1 | ENT-001, ENT-002 |
| `SettingsModule` | `src/modules/settings` | M1 | ENT-011, ENT-012 |
| `CustomersModule` | `src/modules/customers` | M2 | ENT-003 – ENT-007 |
| `SchemesModule` | `src/modules/schemes` | M3 | ENT-013, ENT-014 |
| `GroupsModule` | `src/modules/groups` | M3, M6 (closure) | ENT-015 – ENT-017, ENT-037 |
| `CollectionsModule` | `src/modules/collections` | M4 | ENT-018 – ENT-021 |
| `AuctionsModule` | `src/modules/auctions` | M5 | ENT-022 – ENT-025 |
| `PrizesModule` | `src/modules/prizes` | M6 | ENT-026 – ENT-029 |
| `NotificationsModule` | `src/modules/notifications` | M7 | ENT-010, ENT-034, ENT-035 |
| `SelfServiceModule` | `src/modules/self-service` | M7 | none (reads through other modules' services) |
| `ReportsModule` | `src/modules/reports` | M8 | ENT-036 |
| `shared/approval` | `src/shared/approval` | Shared kernel | ENT-031 |
| `shared/audit` | `src/shared/audit` | Shared kernel | ENT-032, ENT-033 |
| `shared/ledger` | `src/shared/ledger` | Shared kernel | ENT-030 |
| `shared/files` | `src/shared/files` | Shared kernel | none (S3 pre-signed URLs) |
| `shared/crypto` | `src/shared/crypto` | Shared kernel | none (KMS envelope encryption, ADR-009) |
| `shared/i18n` | `src/shared/i18n` | Shared kernel | none |

Module boundary rule (HLD §2.1): a module reads or writes only its own tables. It calls other modules through their exported service interface, never their repositories.

### 1.2 Component view

```mermaid
architecture-beta
    group clients(internet)[Clients]
    service web(internet)[React portal] in clients
    service mob(internet)[KMP app] in clients

    group api(cloud)[NestJS API process]
    service guard(server)[Auth guard RBAC i18n idempotency] in api
    service mods(server)[Modules M1 to M8] in api
    service kernel(server)[Approval audit ledger crypto files] in api

    group wrk(cloud)[NestJS worker process]
    service jobs(server)[Scheduled jobs] in wrk
    service outbox(server)[Outbox dispatcher] in wrk

    group data(cloud)[Data]
    service pg(database)[PostgreSQL] in data
    service s3(disk)[S3 KYC agreements exports] in data
    service kms(server)[KMS and Secrets Manager] in data

    group ext(cloud)[External]
    service sms(server)[SMS provider] in ext
    service fcm(server)[FCM APNs] in ext

    web:R --> L:guard
    mob:B --> T:guard
    guard:R --> L:mods
    mods:B --> T:kernel
    kernel:R --> L:pg
    mods:R --> L:pg
    kernel:B --> T:s3
    kernel:B --> T:kms
    jobs:R --> L:pg
    outbox:R --> L:pg
    outbox:B --> T:sms
    outbox:B --> T:fcm
```

---

## 2. Cross-cutting design

### 2.1 API conventions

| Item | Design |
|---|---|
| Base path | `/api/v1`. JSON over HTTPS only. |
| Success envelope | `{ "data": <payload>, "meta": { "requestId": "…", "page"?: {…} } }` |
| Error envelope | `{ "error": { "code": "COLL_DUPLICATE_PAYMENT", "message": "<localised text>", "details"?: [{ "field": "amount", "code": "…" }], "requestId": "…" } }`. Codes are listed in §9. |
| Pagination | Offset pagination: `?page=1&pageSize=25` (maximum 100). `meta.page = { page, pageSize, total }`. The data volumes in REQ-NFR-016 do not need cursors. |
| Sorting and filters | `?sort=field,-field`; filters are named query parameters on each operation in §6. |
| Language | `Accept-Language: en` or `ta` selects the language of messages; when absent, the user's stored preference is used (REQ-NFR-015). |
| Idempotency | Every state-changing money operation (`recordPayment`, `verifyPayment`, `recordPayoutReference`, `confirmPayoutSettlement`, `placeBid`) requires an `Idempotency-Key` header (UUID). Keys are unique per user for 24 hours (ENT-019 for payments; ENT-038 for the rest). A replay with the same key and body returns the first response; the same key with a different body returns `409 COMMON_IDEMPOTENCY_CONFLICT` (REQ-FR-024). |
| Concurrency | Mutable records carry `version` (integer). `PATCH`/`PUT` require `If-Match: <version>`; a mismatch returns `409 COMMON_VERSION_CONFLICT`. |
| Money | Indian rupees, stored as `numeric(14,2)` and handled with a decimal library (no floating point). JSON carries amounts as strings, e.g. `"75000.00"`. |
| Time | Stored as `timestamptz` in UTC; business dates (due date, settlement date) as `date` in the `Asia/Kolkata` calendar. Bid and decision timestamps always come from the server clock (REQ-NFR-012). |
| IDs | Primary keys are UUID v7. Human-readable business codes are separate unique columns: customer `CUS-000001` (REQ-FR-008), group `GRP-0001` (REQ-FR-013), ticket `GRP-0001/07`, receipt from the receipt series (REQ-FR-003). |

### 2.2 Roles and permissions (REQ-FR-001, 002; REQ-NFR-001)

Roles: `OWNER`, `MANAGER`, `ACCOUNTANT` (the register's "Collection staff/Accountant"), `CUSTOMER`. Each staff user has exactly one role. Customers are a separate principal type (ENT-003), never staff users.

Grantable permissions (REQ-FR-002; Q-45 "permission, not a role"). The owner grants or removes them per staff user. `OWNER` implicitly holds all of them.

| Permission | Lets the holder | Maker-checker item (REQ-NFR-006) |
|---|---|---|
| `prize.approve` | Approve or reject prize payment requests (REQ-FR-042) | Prize payouts |
| `approval.payment_adjustment` | Approve payment reversals and corrections (REQ-FR-025) and prize payout reversals (REQ-FR-044) | Reversals, financial corrections |
| `approval.scheme_rule` | Approve scheme-rule changes (REQ-FR-015) | Scheme-rule changes |
| `approval.bank_detail` | Approve customer bank-detail changes | Bank-detail changes |
| `customer.sensitive.view` | See unmasked bank account and ID numbers and download KYC files (REQ-NFR-004) | — |

The HLD names one grantable permission (`prize.approve`). The other four are the SA's design for "second, different **authorised** user" in REQ-NFR-006 and for "only authorised roles" in REQ-NFR-004. They introduce no new behaviour.

Enforcement: a global `AuthGuard` (JWT check) followed by a `PolicyGuard` reading `@Roles()`/`@Permissions()` metadata on each handler. **Deny by default:** a handler with no metadata is rejected at boot by a startup check. Data-scope checks (customer sees own data only) are in the service layer (§4.7).

### 2.3 Authentication (REQ-FR-011, REQ-NFR-002; ADR-006)

| Item | Customers (mobile app) | Staff (web portal) |
|---|---|---|
| Credential | Registered mobile number + 6-digit OTP over SMS | Login ID (mobile number) + password. **Password only** (SA decision in this session; Q-47(3) open with the client) |
| Secret storage | OTP hashed (HMAC-SHA-256 with a server pepper) in ENT-008, single use | Password hashed with Argon2id (memory 19 MiB, iterations 2, parallelism 1; OWASP Password Storage Cheat Sheet) |
| Policy | OTP valid 5 min; at most 5 wrong attempts per OTP; at most 3 OTP sends per number per 15 min and 10 per IP per 15 min. Same reply whether or not the number exists. Only `APPROVED` customers get a working OTP (HLD §4.2). | Password of at least 12 characters, checked against a list of common passwords; no composition rules (NIST SP 800-63B). 5 failed attempts lock the account for 15 min. The owner sets a temporary password; the user must change it at first sign-in. |
| Access token | JWT, ES256, signed with a key held in Secrets Manager; lifetime 15 min. Claims: `sub`, `typ` (`staff`/`customer`), `role`, `perms`, `sid` (session id), `ver` (user token version). | Same |
| Refresh token | Opaque 256-bit random value, stored as SHA-256 in ENT-009; rotated on every use. Reusing an old token revokes the whole session family. Lifetime 30 days sliding. Stored in Android Keystore / iOS Keychain (HLD §6.1). | Same rotation; idle timeout 30 min, absolute lifetime 12 h. Held in an `HttpOnly; Secure; SameSite=Strict` cookie scoped to `/api/v1/auth`. The access token is kept in memory only. |
| Revocation | Logout revokes the session. | Logout revokes the session. Deactivating a staff user, resetting their password or changing their permissions increments `token_version`; the guard rejects tokens with an older `ver` straight away (REQ-FR-002, AC-002). |

All values above are environment settings (§11) so OPS and SEC can tune them without a code change.

### 2.4 Maker-checker (shared approval service; REQ-NFR-006)

- `ApprovalService.request(type, subjectRef, payload, makerId, reason)` creates ENT-031 with status `PENDING` and stores the **proposed change** as JSON. The live record is not touched.
- `ApprovalService.decide(id, checkerId, decision, reason)`:
  - rejects with `APPROVAL_SELF_DECISION` when `checkerId` is the maker (or, for prize payments, the preparer or the submitter: BR-014);
  - rejects with `AUTH_PERMISSION_DENIED` when the checker lacks the permission for the type (§2.2);
  - requires a reason when rejecting (`APPROVAL_REASON_REQUIRED`);
  - on approval, calls the owning module's `apply(payload)` **inside the same transaction**, writes the activity log, and writes the outbox rows.
- Types: `PRIZE_PAYMENT`, `PAYMENT_REVERSAL`, `PAYMENT_CORRECTION`, `PAYOUT_REVERSAL`, `SCHEME_RULE_CHANGE`, `BANK_DETAIL_CHANGE`.
- Only one `PENDING` request may exist per subject and type (partial unique index), so two changes cannot race.

### 2.5 Ledger (REQ-NFR-005; ADR-008)

ENT-030 is insert-only. A trigger raises on `UPDATE`/`DELETE`, and the application database role has only `INSERT, SELECT` on it. Each financial event writes balanced postings:

| Event | Entry type | Amount sign (ticket view) |
|---|---|---|
| Due raised (REQ-FR-018) | `DUE_RAISED` | + gross installment |
| Late penalty applied (REQ-FR-023) | `LATE_PENALTY` | + penalty |
| Dividend credited (REQ-FR-038) | `DIVIDEND_CREDIT` | − dividend |
| Payment verified (REQ-FR-021) | `PAYMENT_RECEIVED` | − amount |
| Payment reversed or corrected (REQ-FR-025) | `PAYMENT_REVERSAL` (references original) | + original amount; a correction then adds a new `PAYMENT_RECEIVED` |
| Prize payout completed (REQ-FR-043) | `PRIZE_PAYOUT` | prize-side posting on the prize account |
| Prize payout reversed (REQ-FR-044) | `PRIZE_PAYOUT_REVERSAL` (references original) | compensating |
| Commission recognised at round close (REQ-FR-037) | `COMMISSION` | group-level posting |

A ticket's outstanding balance is the sum of its ledger amounts (REQ-FR-022). Corrections never edit a row; they reference `reverses_entry_id` and carry `reason` and `created_by` (AC-072).

### 2.6 Audit (REQ-FR-063, REQ-NFR-004, 005)

- **Activity log (ENT-032):** an interceptor writes one row for every successful state-changing request by staff: actor, role, action (`operationId`), entity type and id, `before`/`after` summary (no sensitive fields), IP, user agent, request id, server time. It is written in the same transaction as the change.
- **Data-access log (ENT-033):** written by `customer.sensitive.view` operations: unmasked reveal of bank or ID numbers, and every KYC or agreement file download URL issued.
- Both tables are insert-only by trigger and grants, like the ledger.
- Application logs (CloudWatch) never contain OTPs, passwords, tokens, full bank or ID numbers (Rule 05; HLD §6.5). A log redaction list is part of the logger configuration.

### 2.7 Sensitive data (REQ-NFR-003, 004; ADR-009)

| Field | Storage | Returned to roles without `customer.sensitive.view` |
|---|---|---|
| Bank account number | `bytea` ciphertext (AES-256-GCM, data key wrapped by KMS) + `account_no_hmac` (HMAC-SHA-256, for exact-match duplicate checks) + `account_no_last4` | `XXXXXX1234` |
| Identity document number | Same pattern | Last 4 only |
| KYC and agreement files | Private S3 bucket, SSE-KMS, versioned; object key `kyc/{customerId}/{uuid}` | No URL issued |

Pre-signed URLs: upload `PUT` valid 5 min, content types `application/pdf`, `image/jpeg`, `image/png`, maximum 5 MB; download `GET` valid 5 min. Each download URL writes ENT-033 first.

### 2.8 Notifications (REQ-FR-047 – 053; REQ-NFR-019; ADR-005, ADR-007)

- Business code calls `NotificationService.enqueue(eventKey, customerIds, params)` inside its transaction. This writes one ENT-034 row per customer per channel (`SMS`, `PUSH`).
- The worker polls `PENDING` rows every 5 s (`FOR UPDATE SKIP LOCKED`, batch 50), renders ENT-035 in the customer's language, sends, and records `SENT`/`FAILED` with the provider message id. Retries: 5 attempts with exponential backoff (30 s base). After that the row is `FAILED` and a CloudWatch metric is raised (HLD §7.1).
- SMS goes through the `SmsProvider` interface (`send(to, dltTemplateId, senderId, text)`). The concrete adapter is chosen once the provider is known (**Q-50**). Until then dev and staging use a `LogSmsProvider` that writes the message to the log with the OTP masked.
- Push goes to every active ENT-010 token of the customer through FCM HTTP v1; tokens FCM reports as unregistered are deactivated.
- Templates (ENT-035) are seed data, one per event and language, carrying the DLT template id. They are not editable in the portal, because a DLT-registered text cannot change without re-registration.

| Event key | Trigger | Recipients | REQ / AC |
|---|---|---|---|
| `AUTH_OTP` | `customerRequestOtp` | The customer (SMS only) | REQ-FR-011 |
| `DUE_REMINDER` | Reminder job, lead time per **Q-54** | Ticket holder | REQ-FR-047, AC-056 |
| `DUE_OVERDUE` | Overdue job | Ticket holder | REQ-FR-048, AC-057 |
| `PAYMENT_RECEIPT` | `verifyPayment` | Ticket holder | REQ-FR-049, AC-058 |
| `AUCTION_SCHEDULED` | `scheduleAuctionRound` | All active ticket holders of the group | REQ-FR-050, AC-059 |
| `BID_RECORDED` | `placeBid` accepted | Holder of the bidding ticket | REQ-FR-051, AC-060 |
| `AUCTION_RESULT` | Round result final (close or owner decision) | All active ticket holders of the group | REQ-FR-052, AC-061 |
| `PRIZE_PAYMENT_STATUS` | Every prize payment request or payout status change | Winner | REQ-FR-053, AC-062 |

---

## 3. Data model

### 3.1 Entity relationship diagram

```mermaid
erDiagram
    STAFF_USER ||--o{ STAFF_PERMISSION : "granted"
    STAFF_USER ||--o{ AUTH_SESSION : "signs in"
    CUSTOMER ||--o{ AUTH_SESSION : "signs in"
    CUSTOMER ||--o{ AUTH_OTP : "requests"
    CUSTOMER ||--o{ DEVICE_TOKEN : "registers"
    CUSTOMER ||--|| CUSTOMER_BANK_ACCOUNT : "has"
    CUSTOMER ||--o{ CUSTOMER_NOMINEE : "names"
    CUSTOMER ||--o{ KYC_DOCUMENT : "uploads"
    SCHEME_TYPE ||--o{ SCHEME_RULE_SET : "versions"
    SCHEME_TYPE ||--o{ CHIT_GROUP : "has"
    SCHEME_RULE_SET ||--o{ CHIT_GROUP : "pinned by"
    CHIT_GROUP ||--o{ REGULATORY_APPROVAL : "records"
    CHIT_GROUP ||--o{ TICKET : "has"
    CUSTOMER ||--o{ TICKET : "holds"
    TICKET ||--o| AGREEMENT_ACCEPTANCE : "accepts"
    TICKET ||--o{ INSTALLMENT_DUE : "owes"
    INSTALLMENT_DUE ||--o{ PAYMENT : "settled by"
    PAYMENT ||--o| RECEIPT : "issues"
    STAFF_USER ||--o{ CASH_SETTLEMENT : "settles"
    CHIT_GROUP ||--o{ AUCTION_ROUND : "runs"
    AUCTION_ROUND ||--o{ BID : "records"
    TICKET ||--o{ BID : "places"
    AUCTION_ROUND ||--o{ AUCTION_MINUTE : "minutes"
    AUCTION_ROUND ||--o| ROUND_DIVIDEND : "computes"
    ROUND_DIVIDEND ||--o{ DIVIDEND_CREDIT : "credits"
    AUCTION_ROUND ||--o| PRIZE : "awards"
    PRIZE ||--o| PREPAYMENT_CHECK : "checked by"
    PRIZE ||--o{ PRIZE_PAYMENT_REQUEST : "paid through"
    PRIZE_PAYMENT_REQUEST ||--o{ PAYOUT : "settled by"
    TICKET ||--o{ LEDGER_ENTRY : "posts"
    CHIT_GROUP ||--o| GROUP_CLOSURE : "closed by"
    APPROVAL_REQUEST }o--|| STAFF_USER : "maker and checker"
    CUSTOMER ||--o{ NOTIFICATION_OUTBOX : "receives"
```

### 3.2 Entity catalogue

Conventions on every table unless stated: `id uuid PK`, `created_at timestamptz NOT NULL DEFAULT now()`, `created_by uuid NULL` (staff user), `updated_at timestamptz`, `version int NOT NULL DEFAULT 1`. Insert-only tables (ENT-030, 032, 033, 023, 024) have no `updated_at`/`version`. **PII** column: `None`, `PII` (personal), `SPI` (sensitive: bank or ID numbers, KYC files). No hard deletes on any entity (REQ-NFR-008); the retention and archival job waits on **Q-47(1)**.

#### M1 Identity, access and settings

**ENT-001 `staff_user`** (REQ-FR-001, 002)

| Field | Type | Null | Default / constraint | PII |
|---|---|---|---|---|
| full_name | varchar(120) | N | | PII |
| mobile_number | varchar(15) | N | UNIQUE; E.164 `+91XXXXXXXXXX`; used as login ID | PII |
| role | enum `staff_role` (`OWNER`,`MANAGER`,`ACCOUNTANT`) | N | | None |
| status | enum (`ACTIVE`,`DEACTIVATED`) | N | `ACTIVE` | None |
| password_hash | varchar(255) | N | Argon2id | SPI |
| must_change_password | boolean | N | true | None |
| failed_login_count | smallint | N | 0 | None |
| locked_until | timestamptz | Y | | None |
| token_version | int | N | 1 | None |
| preferred_language | enum (`en`,`ta`) | N | `en` | None |
| last_login_at | timestamptz | Y | | None |

Rules: at least one `ACTIVE` `OWNER` must remain (the last owner cannot be deactivated or demoted). Index: `(role, status)`.

**ENT-002 `staff_permission`** (REQ-FR-002) — `staff_user_id` FK, `permission` enum (§2.2), `granted_by` FK, `granted_at`. UNIQUE `(staff_user_id, permission)`. Revocation deletes the grant row and writes the activity log (this is configuration, not a financial record).

**ENT-008 `auth_otp`** (REQ-FR-011) — `customer_id` FK NULL (NULL when the number is unknown; no SMS is sent then), `mobile_number` varchar(15), `otp_hmac` bytea, `expires_at`, `attempts` smallint DEFAULT 0, `consumed_at` NULL, `request_ip` inet. Index `(mobile_number, created_at DESC)`. Rows older than 24 h are purged by a job (they are not business records).

**ENT-009 `auth_session`** — `principal_type` enum (`STAFF`,`CUSTOMER`), `principal_id` uuid, `family_id` uuid, `refresh_hash` bytea UNIQUE, `expires_at`, `idle_expires_at` NULL, `rotated_at` NULL, `revoked_at` NULL, `revoke_reason` varchar(40), `ip` inet, `user_agent` varchar(255). Index `(principal_type, principal_id)`.

**ENT-011 `company_settings`** (REQ-FR-003, REQ-NFR-018) — single row (CHECK `id = '00000000-0000-0000-0000-000000000001'`). Fields (Q-58): `legal_name` varchar(160) N, `display_name` varchar(80) N, `address` text N, `phone` varchar(15) N, `registration_number` varchar(60) Y, `logo_object_key` varchar(255) Y. Used on receipts, statements and exports (AC-004, AC-007).

**ENT-012 `receipt_series`** (REQ-FR-003) — single active row: `prefix` varchar(12) N (e.g. `RCPT/`), `next_number` bigint N CHECK ≥ 1, `pad_length` smallint N DEFAULT 6, `is_active` boolean. Partial unique index on `is_active = true`. The number is taken with `SELECT … FOR UPDATE` in the verification transaction, so numbers have no gaps and no duplicates (AC-004, AC-026). A change applies to the next receipt; `next_number` can only move forward (`SETTINGS_RECEIPT_NUMBER_BACKWARDS`).

#### M2 Customers and KYC

**ENT-003 `customer`** (REQ-FR-004, 006, 008)

| Field | Type | Null | Default / constraint | PII |
|---|---|---|---|---|
| customer_code | varchar(12) | N | UNIQUE, `CUS-` + 6-digit sequence (REQ-FR-008) | None |
| full_name | varchar(120) | N | | PII |
| mobile_number | varchar(15) | N | UNIQUE (sign-in identity, REQ-FR-011) | PII |
| alt_phone | varchar(15) | Y | | PII |
| email | varchar(120) | Y | contact detail only, no e-mail channel | PII |
| address_line1, address_line2, city, district, pin_code | varchar | N except line2 | pin_code 6 digits | PII |
| id_doc_type | enum (`AADHAAR`,`PAN`,`VOTER_ID`,`PASSPORT`,`DRIVING_LICENCE`) | N | | None |
| id_doc_number_enc | bytea | N | ADR-009 | SPI |
| id_doc_number_hmac | bytea | N | UNIQUE with `id_doc_type` | SPI |
| id_doc_number_last4 | char(4) | N | | PII |
| status | enum `customer_status` | N | `REGISTERED` | None |
| approved_by, approved_at | uuid, timestamptz | Y | set by `approveCustomer` | None |
| preferred_language | enum (`en`,`ta`) | N | `en` | None |

The identity-document type list is the common Indian KYC set; it is reference data and can be changed by a migration without an API change.

**ENT-004 `customer_bank_account`** (REQ-FR-004; REQ-NFR-003, 006) — `customer_id` FK UNIQUE, `account_holder_name` varchar(120) PII, `account_number_enc` bytea SPI, `account_number_hmac` bytea SPI, `account_number_last4` char(4), `ifsc` char(11) CHECK `^[A-Z]{4}0[A-Z0-9]{6}$`, `bank_name` varchar(120). Set at registration; every later change goes through `BANK_DETAIL_CHANGE` approval (AC-013).

**ENT-005 `customer_nominee`** (REQ-FR-004) — `customer_id` FK, `full_name` PII, `relationship` varchar(40), `phone` varchar(15) Y PII, `address` text Y PII. At least one nominee per customer (validated at registration).

**ENT-006 `kyc_document`** (REQ-FR-005) — `customer_id` FK, `doc_type` enum (same list as `id_doc_type`, plus `ADDRESS_PROOF`, `PHOTO`, `SECURITY_DOCUMENT`), `object_key` varchar(255) SPI, `content_type`, `size_bytes` int CHECK ≤ 5 242 880, `verification_status` enum (`NOT_VERIFIED`,`VERIFIED`) DEFAULT `NOT_VERIFIED`, `verified_by` Y, `verified_at` Y, `remarks` varchar(255) Y. `SECURITY_DOCUMENT` holds the security/guarantor documents checked before prize payment (REQ-FR-041).

**ENT-007 `agreement_acceptance`** (REQ-FR-007, 017) — `ticket_id` FK UNIQUE, `customer_id` FK, `group_agreement_object_key` varchar(255) (the agreement version accepted), `channel` enum (`MOBILE`,`STAFF_RECORDED`), `accepted_at` timestamptz (server time), `recorded_by` uuid Y (staff, for `STAFF_RECORDED`), `ip` inet Y. Insert-only.

#### M3 Schemes and groups

**ENT-013 `scheme_type`** (REQ-FR-012; REQ-NFR-013) — `name` varchar(80) UNIQUE, `chit_value` numeric(14,2) N CHECK > 0, `ticket_count` smallint N CHECK between 2 and 200 (number of tickets = number of rounds, BR-009), `frequency` enum (`MONTHLY`,`QUARTERLY`), `gross_installment` numeric(14,2) N CHECK > 0, `status` enum (`ACTIVE`,`RETIRED`). CHECK `gross_installment * ticket_count = chit_value` (BR-009: N tickets each paying the installment for N rounds make up the chit value; illustrated by SRC-001 §8, 5,000 × 20 = 1,00,000). `active_rule_set_id` FK Y.

**ENT-014 `scheme_rule_set`** (REQ-FR-015, 023, 037, 038; BR-008) — versioned; a rule set becomes `ACTIVE` only through `SCHEME_RULE_CHANGE` approval (AC-017). **Every rule column is nullable and has no default** (Q-43, AC-016); `is_complete` is a generated column that is true only when all required rules are set.

| Field | Type | Meaning | Source |
|---|---|---|---|
| scheme_type_id | FK | | |
| rule_version | int | 1, 2, … per scheme type; UNIQUE with scheme_type_id | |
| status | enum (`PENDING_APPROVAL`,`ACTIVE`,`SUPERSEDED`,`REJECTED`) | | REQ-NFR-006 |
| commission_pct | numeric(5,2) | Foreman commission as % of chit value (BR-005 example: 5 % of 1,00,000 = 5,000) | REQ-FR-015 |
| bid_limit_basis | enum (`PCT_OF_CHIT_VALUE`,`AMOUNT`) (Q-58) | How min/max are expressed | REQ-FR-015 |
| min_bid_value, max_bid_value | numeric(14,2) | Lower and upper limit on the requested prize amount; CHECK min ≤ max | REQ-FR-015, 032 |
| dividend_allocation | enum (`EQUAL_PER_TICKET`) (Q-58) | BR-006 is the only method defined | REQ-FR-015, 037 |
| dividend_credit_mode | enum (`CREDIT_AGAINST_INSTALLMENT`,`NO_CREDIT`) | Whether dividends reduce the installment | REQ-FR-038, BR-007 |
| dividend_credit_cycle_offset | smallint (Q-58) | Which cycle's due receives the credit, as set by the owner per scheme (1 = next cycle); CHECK ≥ 1 | REQ-FR-038 |
| security_requirements | jsonb | List of required security/guarantor document labels, e.g. `["Guarantor letter"]`; empty list allowed, NULL not | REQ-FR-015, 041 |
| grace_period_days | smallint | Days after due date before late rules apply | REQ-FR-023 |
| late_penalty_method | enum (`FLAT`,`PCT_ONCE`,`INTEREST_PA_DAILY`) (Q-58) | | REQ-FR-023 |
| late_penalty_value | numeric(10,2) | Amount or % for the method | REQ-FR-023 |
| overdue_ticket_may_bid | boolean | Whether a ticket with an overdue due may bid | REQ-FR-023, AC-028 |
| multiple_tickets_per_customer | boolean | Whether one customer may hold more than one ticket in a group | REQ-FR-009, AC-021 |
| change_reason | varchar(255) N | | REQ-NFR-005 |

A group pins the rule set that was active when it was **activated** (`chit_group.rule_set_id`). A later rule change applies to groups activated after it is approved. Changing a running group's rules is not in scope.

**ENT-015 `chit_group`** (REQ-FR-013, 014, 017, 046)

| Field | Type | Null | Constraint |
|---|---|---|---|
| group_code | varchar(12) | N | UNIQUE, `GRP-` + 4 digits |
| name | varchar(80) | N | |
| scheme_type_id | FK | N | |
| rule_set_id | FK | Y | set at activation |
| member_limit | smallint | N | CHECK = scheme ticket_count (BR-009) |
| chit_value, installment_amount | numeric(14,2) | N | copied from the scheme type at creation (REQ-FR-013 lists them per group) |
| duration_cycles | smallint | N | = ticket_count |
| frequency | enum | N | copied from the scheme type |
| first_due_date | date | N | cycle *n* due date = first_due_date + (n−1) × frequency |
| auction_day_offset_days | smallint | N | days after the cycle due date on which the round is held (auction schedule, REQ-FR-013) |
| agreement_object_key | varchar(255) | Y | scheme agreement file for this group (REQ-FR-007, 017) |
| status | enum `group_status` | N | `DRAFT` |
| current_cycle | smallint | N | 0 |
| activated_at, activated_by, closed_at, closed_by | | Y | |

**ENT-016 `regulatory_approval`** (REQ-FR-017; REQ-NFR-009) — `group_id` FK, `authority` varchar(120), `reference_number` varchar(80), `approval_date` date, `document_object_key` varchar(255) Y, `recorded_by`. At least one is required to activate.

**ENT-017 `ticket`** (REQ-FR-009, 010, 016, 029, 034, 039)

| Field | Type | Null | Constraint |
|---|---|---|---|
| group_id | FK | N | |
| ticket_number | smallint | N | UNIQUE `(group_id, ticket_number)`, 1..member_limit |
| ticket_code | varchar(20) | N | UNIQUE, `GRP-0001/07` |
| customer_id | FK | N | customer must be `APPROVED` (REQ-FR-006, AC-010) |
| status | enum (`ACTIVE`,`CLOSED`) | N | `ACTIVE` |
| prize_status | enum (`NON_PRIZED`,`PRIZED`) | N | `NON_PRIZED` |
| prized_round_id | FK | Y | partial UNIQUE where not null |
| assigned_by | FK | N | |

`eligible_to_bid` is **computed**, not stored: `status = ACTIVE AND prize_status = NON_PRIZED AND (rule.overdue_ticket_may_bid OR no OVERDUE due)` (REQ-FR-010, 023, 029). It is returned on every ticket read.
Unique index `(group_id, customer_id)` is enforced in the service, not the DB, because it depends on `multiple_tickets_per_customer` (REQ-FR-009).

**ENT-037 `group_closure`** (REQ-FR-046, BR-016) — `group_id` FK UNIQUE, `final_reconciliation_note` text N, `reconciled_by`, `reconciled_at`, `outstanding_at_reconciliation` numeric(14,2), `recovery_note` text N, `recovery_recorded_by`, `recovery_recorded_at`, `owner_approved_by` Y, `owner_approved_at` Y.

#### M4 Collections

**ENT-018 `installment_due`** (REQ-FR-018, 022, 023, 038)

| Field | Type | Null | Constraint |
|---|---|---|---|
| ticket_id | FK | N | UNIQUE `(ticket_id, cycle_number)` |
| cycle_number | smallint | N | |
| due_date | date | N | |
| gross_amount | numeric(14,2) | N | group installment |
| dividend_credit | numeric(14,2) | N | 0 |
| penalty_amount | numeric(14,2) | N | 0 |
| effective_amount | numeric(14,2) | N | generated: gross − dividend_credit + penalty (AC-043) |
| paid_amount | numeric(14,2) | N | 0; sum of verified payments |
| status | enum `due_status` (`PENDING`,`PARTIALLY_PAID`,`PAID`,`OVERDUE`) | N | `PENDING` |
| penalty_applied_at | timestamptz | Y | |

Status is recalculated in the same transaction as every verification, reversal, credit or penalty (REQ-FR-022, AC-027). `OVERDUE` takes precedence over `PARTIALLY_PAID` once due_date + grace has passed with a balance outstanding. Index `(status, due_date)`.

**ENT-019 `payment`** (REQ-FR-020, 021, 024, 025)

| Field | Type | Null | Constraint |
|---|---|---|---|
| ticket_id | FK | N | |
| due_id | FK | N | the due the payment is applied to (oldest open due by default) |
| mode | enum (`CASH`,`BANK_TRANSFER`) | N | |
| amount | numeric(14,2) | N | CHECK > 0; ≤ the due's outstanding balance (SA assumption: no overpayment, §14) |
| paid_on | date | N | not in the future |
| bank_reference | varchar(60) | Y | required for `BANK_TRANSFER`; partial UNIQUE `(bank_reference)` where mode = BANK_TRANSFER and status ≠ REJECTED (REQ-FR-024) |
| status | enum `payment_status` | N | `PENDING_VERIFICATION` |
| recorded_by | FK | N | |
| idempotency_key | uuid | N | UNIQUE `(recorded_by, idempotency_key)` (REQ-FR-024, AC-029) |
| verified_by, verified_at | | Y | verifier ≠ recorder (Q-58) |
| rejection_reason | varchar(255) | Y | |
| ledger_entry_id | FK | Y | set on verification |
| reverses_payment_id | FK | Y | for a corrected replacement entry |

**ENT-020 `receipt`** (REQ-FR-021, 049) — `payment_id` FK UNIQUE, `receipt_number` varchar(30) UNIQUE, `issued_at`, `issued_by`, `company_snapshot` jsonb (name, address, registration number at issue time, AC-004), `pdf_object_key` Y (rendered on first download).

**ENT-021 `cash_settlement`** (REQ-FR-026) — `settlement_date` date, `staff_user_id` FK (whose cash), `system_cash_total` numeric(14,2) (sum of that user's `CASH` payments recorded that date, excluding `REJECTED`), `counted_cash` numeric(14,2), `difference` generated, `payment_ids` uuid[] (snapshot), `note` varchar(255) (required when difference ≠ 0), `settled_by` FK. UNIQUE `(settlement_date, staff_user_id)`.

#### M5 Auctions and dividends

**ENT-022 `auction_round`** (REQ-FR-028, 030, 033, 035, 036)

| Field | Type | Null | Constraint |
|---|---|---|---|
| group_id | FK | N | UNIQUE `(group_id, round_number)` where status ≠ CANCELLED |
| round_number | smallint | N | = cycle number |
| scheduled_start, scheduled_end | timestamptz | N | end > start |
| status | enum `round_status` | N | `SCHEDULED` |
| opened_at, closed_at | timestamptz | Y | server time |
| opened_by, closed_by | FK | Y | |
| current_lowest_bid_id | FK | Y | |
| hold_reason | enum (`TIE`,`NO_BIDS`,`INTERRUPTED`) | Y | REQ-FR-035 |
| winning_ticket_id | FK | Y | |
| winning_amount | numeric(14,2) | Y | requested prize amount |
| rescheduled_from_round_id | FK | Y | |

**ENT-023 `bid`** (REQ-FR-032, 036, 064) — insert-only. `round_id` FK, `ticket_id` FK, `requested_amount` numeric(14,2), `outcome` enum (`ACCEPTED`,`REJECTED`), `rejection_code` varchar(40) Y, `server_time` timestamptz N DEFAULT `clock_timestamp()`, `entered_by` FK. Rejected entries are kept too, so the bid log is complete. Index `(round_id, server_time)`.

**ENT-024 `auction_minute`** (REQ-FR-035, 036) — insert-only. `round_id` FK, `entry_type` enum (`OPENED`,`BID_ACCEPTED`,`BID_REJECTED`,`INTERRUPTED`,`CLOSED`,`HELD`,`OWNER_DECISION`,`RESULT`), `text` text, `data` jsonb, `actor_id`, `server_time`. Generated automatically; the owner decision adds `decision` and `reason`.

**ENT-025a `round_dividend`** (REQ-FR-037) — `round_id` FK UNIQUE, `chit_value`, `winning_amount`, `discount` (= chit value − winning amount, BR-004), `commission` (= commission_pct × chit value, BR-005), `distributable_dividend` (= discount − commission), `ticket_count`, `dividend_per_ticket` (= distributable ÷ ticket_count, rounded down to the paise (Q-58)), `rounding_remainder`, `rule_set_id`. CHECK `discount ≥ commission` (else `AUCTION_DIVIDEND_NEGATIVE` on close).

**ENT-025b `dividend_credit`** (REQ-FR-038) — `round_dividend_id` FK, `ticket_id` FK, `amount`, `credited_due_id` FK Y, `status` enum (`SCHEDULED`,`CREDITED`,`NOT_APPLICABLE`), `credited_at` Y. UNIQUE `(round_dividend_id, ticket_id)`. Every active ticket gets a row, prized ones included (BR-006 divides by all tickets).

#### M6 Prize payments

**ENT-026 `prize`** (REQ-FR-039, 040) — `round_id` FK UNIQUE, `ticket_id` FK UNIQUE (BR-002: a ticket wins once, AC-039), `winning_amount`, `adjustments` jsonb (Q-58) (list of `{label, amount, reason}` added by the accountant when preparing), `net_payable` numeric(14,2) (= winning amount − sum of adjustments; CHECK ≥ 0), `status` enum (`AWAITING_PAYMENT`,`PAID`) DEFAULT `AWAITING_PAYMENT`.

**ENT-027 `prize_payment_request`** (REQ-FR-042, 044; BR-014) — `prize_id` FK, `status` enum `ppr_status`, `prepared_by`, `prepared_at`, `submitted_by` Y, `submitted_at` Y, `decided_by` Y, `decided_at` Y, `decision_reason` varchar(255) Y, `amount` numeric(14,2), `approval_request_id` FK Y. Partial UNIQUE `(prize_id)` where status in (`PREPARED`,`SUBMITTED`,`APPROVED`,`PAID`) — only one live request per prize (AC-053).

**ENT-028 `prepayment_check`** (REQ-FR-041) — `prize_id` FK UNIQUE, `bank_details_checked` boolean, `security_documents_checked` boolean, `security_document_ids` uuid[] (ENT-006 rows used), `remaining_liability_amount` numeric(14,2) (system-computed outstanding for the ticket's future cycles plus current balance), `liability_checked` boolean, `checked_by`, `checked_at`, `remarks`. All three booleans must be true for submission (AC-049).

**ENT-029 `payout`** (REQ-FR-043, 044) — `request_id` FK, `bank_reference` varchar(60) N UNIQUE, `paid_on` date, `amount`, `status` enum `payout_status`, `recorded_by`, `settlement_confirmed_by` Y, `settlement_confirmed_at` Y, `failure_reason` Y, `ledger_entry_id` Y. Partial UNIQUE `(request_id)` where status in (`REFERENCE_RECORDED`,`COMPLETED`) — no double payout (AC-053).

#### Shared kernel

**ENT-030 `ledger_entry`** (REQ-NFR-005) — insert-only. `entry_type` enum (§2.5), `group_id` FK, `ticket_id` FK Y, `due_id` Y, `payment_id` Y, `payout_id` Y, `round_id` Y, `amount` numeric(14,2) (signed), `reverses_entry_id` FK Y UNIQUE, `reason` varchar(255) N, `created_by` N, `created_at` N (server). Index `(ticket_id, created_at)`, `(group_id, entry_type, created_at)`.

**ENT-031 `approval_request`** (REQ-NFR-006) — `type` enum (§2.4), `subject_type` varchar(40), `subject_id` uuid, `payload` jsonb (proposed change; sensitive fields encrypted inside, ADR-009), `maker_id` FK, `maker_reason` varchar(255) N, `status` enum (`PENDING`,`APPROVED`,`REJECTED`), `checker_id` Y, `checker_reason` Y, `decided_at` Y. Partial UNIQUE `(type, subject_id)` where status = PENDING. CHECK `checker_id <> maker_id`.

**ENT-032 `activity_log`** and **ENT-033 `data_access_log`** — insert-only, fields per §2.6. Index `(created_at DESC)`, `(actor_id, created_at)`, `(entity_type, entity_id)`.

**ENT-038 `idempotency_key`** (REQ-FR-024; §2.1) — `principal_id` uuid, `key` uuid, `operation_id` varchar(60), `request_hash` bytea (SHA-256 of the body), `response_status` smallint, `response_body` jsonb, `expires_at` (created + 24 h). UNIQUE `(principal_id, key)`. Used by `verifyPayment`, `placeBid`, `recordPayoutReference` and `confirmPayoutSettlement`; `recordPayment` uses its own unique column on ENT-019. Purged after expiry (not a business record).

#### M7 Notifications

**ENT-010 `device_token`** (REQ-NFR-019) — `customer_id` FK, `platform` enum (`ANDROID`,`IOS`), `fcm_token` varchar(255) UNIQUE, `is_active` boolean, `last_seen_at`.

**ENT-034 `notification_outbox`** (ADR-005) — `event_key`, `customer_id` FK, `channel` enum (`SMS`,`PUSH`), `language`, `params` jsonb (no OTP in clear: the OTP is held encrypted and deleted after sending), `status` enum (`PENDING`,`SENT`,`FAILED`), `attempts`, `next_attempt_at`, `provider_message_id` Y, `last_error` Y, `source_ref` varchar(80) (e.g. `payment:<id>`). UNIQUE `(event_key, customer_id, channel, source_ref)` prevents duplicate notifications. Index `(status, next_attempt_at)`.

**ENT-035 `notification_template`** — `event_key`, `channel`, `language`, `body` text with `{{param}}` placeholders, `dlt_template_id` varchar(30) Y (SMS), `title` (push). UNIQUE `(event_key, channel, language)`. Seed data; DLT IDs filled once registered (**Q-50**).

#### M8 Reports

**ENT-036 `report_export`** (REQ-FR-062) — `report_key`, `params` jsonb, `format` enum (`XLSX`,`PDF`), `status` enum (`QUEUED`,`RUNNING`,`READY`,`FAILED`), `object_key` Y, `requested_by`, `completed_at` Y, `row_count` Y. Files kept in S3 under `exports/`; download URL valid 5 min; S3 lifecycle deletes export files after 7 days (exports are copies, not records).

### 3.3 Migration and seed approach

- Migrations: forward-only, one per change, reviewed in the PR; run by the ECS one-off task before the new API version takes traffic (HLD §7.3). The first migration creates the enums, tables, the insert-only triggers (`ledger_entry`, `activity_log`, `data_access_log`, `bid`, `auction_minute`, `agreement_acceptance`) and the grants: the app role gets `INSERT, SELECT` only on those tables.
- Seeds (all environments): notification templates (EN/TA), the receipt series row with `is_active = false` (the owner must set it), the company settings row with placeholder values, and one bootstrap `OWNER` account whose mobile number and temporary password come from Secrets Manager at first deploy (never from the repo).
- Dev/staging test data: a synthetic data generator (fake names, `+9190000xxxxx` numbers, fake IFSC) sized to REQ-NFR-016 (1,000 customers, 50 groups) for the capacity test (AC-077). Production data is never copied down (HLD §6.3).

---

## 4. Module design

Each module lists the components, the rules (with their source), the states, the operations it provides (§6), the entities (§3) and the error codes (§9).

### 4.1 M1 Identity, access and settings

- **REQ / journeys:** REQ-FR-001, 002, 003, 011; REQ-NFR-001, 002, 018 · J5, J6 · AC-001 – AC-007.
- **Components:** `AuthController`, `StaffAuthService` (password verification, lock-out), `CustomerOtpService` (issue, verify, throttle), `TokenService` (JWT sign, refresh rotation, reuse detection), `AuthGuard`, `PolicyGuard`; `StaffController`/`StaffService`; `SettingsController`/`SettingsService`, `ReceiptNumberService.next(tx)`.
- **Rules:**
  1. OTP issue and verification as §2.3; unknown or non-`APPROVED` numbers get the same `202` reply and no SMS (HLD §4.2). Wrong OTP → `AUTH_OTP_INVALID` (AC-006); expired → `AUTH_OTP_EXPIRED`; too many tries → `AUTH_OTP_LOCKED`; too many sends → `AUTH_RATE_LIMITED`.
  2. Staff login fails with the same `AUTH_INVALID_CREDENTIALS` for an unknown ID or wrong password; `DEACTIVATED` → `AUTH_ACCOUNT_DEACTIVATED`; locked → `AUTH_ACCOUNT_LOCKED` (with `retryAfter`). When `must_change_password` is true, the login returns a token limited to `staffChangePassword` only.
  3. Only `OWNER` manages staff, permissions and settings (REQ-FR-002, 003; AC-001). The last active owner cannot be deactivated or demoted (`STAFF_LAST_OWNER`).
  4. Deactivation, password reset, role or permission change increments `token_version` and revokes the user's sessions (AC-002, AC-003).
  5. Receipt series: `next_number` only moves forward (`SETTINGS_RECEIPT_NUMBER_BACKWARDS`); prefix change applies to the next receipt (AC-004).
- **States — staff user:** `ACTIVE → DEACTIVATED` (owner). There is no reactivation operation in scope; a returning person gets a new account.
- **Operations:** `staffLogin`, `staffChangePassword`, `customerRequestOtp`, `customerVerifyOtp`, `refreshSession`, `logout`, `getMe`, `updateMyPreferences`, `listStaffUsers`, `createStaffUser`, `getStaffUser`, `updateStaffUser`, `deactivateStaffUser`, `resetStaffPassword`, `setStaffPermissions`, `getCompanySettings`, `updateCompanySettings`, `getReceiptSeries`, `updateReceiptSeries`, `createSettingsLogoUploadUrl`.
- **Entities:** ENT-001, 002, 008, 009, 011, 012.

### 4.2 M2 Customers and KYC

- **REQ / journeys:** REQ-FR-004 – 008; REQ-NFR-003, 004, 006 · J1 steps 3–4 · AC-008 – AC-014.
- **Components:** `CustomersController`, `CustomerService`, `KycService`, `AgreementService`, `BankDetailChangeHandler` (approval `apply`), `SensitiveDataService` (decrypt + audit).
- **Rules:**
  1. Registration requires all REQ-FR-004 fields: mobile, name, address, contact, identity document type and number, bank details, at least one nominee (AC-008). Mobile must be unique (`CUST_MOBILE_EXISTS`); the identity number must be unique per type (`CUST_ID_DOC_EXISTS`, via HMAC).
  2. The customer code is issued at registration from a DB sequence (REQ-FR-008, AC-012).
  3. KYC files are uploaded with a pre-signed URL, then registered with `addKycDocument`; each starts `NOT_VERIFIED`; a `MANAGER` or `OWNER` sets `VERIFIED`/`NOT_VERIFIED` (REQ-FR-005, AC-009).
  4. `approveCustomer` (`MANAGER`, `OWNER`) requires at least one `VERIFIED` identity document (`CUST_KYC_NOT_VERIFIED`). Only `APPROVED` customers can be given tickets (REQ-FR-006, AC-010) or sign in (REQ-FR-011).
  5. Bank details change only through `requestBankDetailChange` → approval `BANK_DETAIL_CHANGE` → applied by a different user holding `approval.bank_detail` (REQ-NFR-006, AC-013).
  6. Masked by default; `revealCustomerSensitiveData` and KYC download need `customer.sensitive.view` and write ENT-033 (REQ-NFR-004, AC-014).
  7. Agreement: the group's agreement file (ENT-015) is accepted per ticket — by the customer in the app (`acceptMyAgreement`) or recorded by staff from the signed paper copy (`recordAgreementAcceptance`) — with server time (REQ-FR-007, AC-011). Acceptance cannot be repeated or withdrawn (`AGREEMENT_ALREADY_ACCEPTED`).
- **States — customer:**

```mermaid
stateDiagram-v2
    [*] --> REGISTERED: createCustomer
    REGISTERED --> APPROVED: approveCustomer (verified ID document present)
    APPROVED --> [*]
```

- **Operations:** `listCustomers`, `createCustomer`, `getCustomer`, `updateCustomer`, `approveCustomer`, `requestBankDetailChange`, `revealCustomerSensitiveData`, `createKycUploadUrl`, `addKycDocument`, `listKycDocuments`, `setKycVerification`, `getKycDownloadUrl`, `recordAgreementAcceptance`, `listMyAgreements`, `acceptMyAgreement`, `getMyAgreementDownloadUrl`.
- **Entities:** ENT-003 – 007.

### 4.3 M3 Schemes and groups

- **REQ / journeys:** REQ-FR-009, 010, 012 – 017; REQ-NFR-006, 009, 013 · J1 · AC-015 – AC-023.
- **Components:** `SchemesController`, `SchemeService`, `RuleSetValidator`, `SchemeRuleChangeHandler` (approval `apply`); `GroupsController`, `GroupService`, `TicketService`, `EligibilityService.isEligible(ticket, at)`, `ActivationChecker`.
- **Rules:**
  1. Scheme types are data; creating one needs no deployment (REQ-FR-012, AC-015). `gross_installment × ticket_count = chit_value` (`SCHEME_VALUES_INCONSISTENT`).
  2. Rule values have **no defaults**. `proposeSchemeRules` stores a new `PENDING_APPROVAL` rule set (full set of values, each field may still be null) and an approval request; on approval it becomes `ACTIVE` and the previous one `SUPERSEDED` (REQ-FR-015, AC-017). The approver must differ from the proposer.
  3. `RuleSetValidator`: commission 0 < pct ≤ 100; min_bid ≤ max_bid; max_bid ≤ chit value when `AMOUNT`, ≤ 100 when `PCT_OF_CHIT_VALUE`; grace ≥ 0; penalty value ≥ 0 (`SCHEME_RULE_INVALID` with field details). Legal limits are **not** hard-coded: the owner configures them, and the pre-launch legal validation (Q-47(2)) checks them (HLD §9 risk).
  4. Group creation copies chit value, installment, duration and frequency from the scheme type; member limit = ticket count (REQ-FR-013, AC-018).
  5. `assignTicket`: customer `APPROVED` (`GROUP_CUSTOMER_NOT_APPROVED`, AC-010); group `DRAFT` (`GROUP_NOT_DRAFT`); tickets < member limit (`GROUP_MEMBER_LIMIT_REACHED`, AC-020); a second ticket for the same customer only when the scheme's active rule set allows it (`GROUP_MULTIPLE_TICKETS_NOT_ALLOWED`, AC-021).
  6. `activateGroup` (`OWNER`) runs `ActivationChecker` and fails with `GROUP_ACTIVATION_BLOCKED`, listing every missing item (AC-016, AC-023):
     - scheme has an `ACTIVE`, complete rule set (no null rule);
     - tickets assigned = member limit (required membership, BR-012);
     - every ticket has an agreement acceptance;
     - at least one regulatory approval record (Tamil Nadu, REQ-FR-017);
     - agreement file uploaded.
     On success: pins `rule_set_id`, sets `ACTIVE`, sets `current_cycle = 1`, and enqueues the dues job for cycle 1.
  7. Groups are independent: every query and lock is scoped by `group_id` (REQ-FR-014, AC-019).
  8. Eligibility is computed per ticket (REQ-FR-010, AC-022): §3.2 ENT-017.
  9. Closure (REQ-FR-046, AC-055): `recordGroupClosureReconciliation` (`OWNER`/`ACCOUNTANT`) requires the group to be `COMPLETED`; `approveGroupClosure` (`OWNER`) requires the reconciliation note, the recovery note and — for outstanding balance > 0 — the recovery note to explain it (A-003 pending: prized-ticket defaults are recovered here). Then `CLOSED` and all tickets `CLOSED`.
- **States — group:**

```mermaid
stateDiagram-v2
    [*] --> DRAFT: createGroup
    DRAFT --> ACTIVE: activateGroup (all checks pass)
    ACTIVE --> COMPLETED: last round prize paid and last cycle dues raised
    COMPLETED --> CLOSED: approveGroupClosure (reconciliation and recovery recorded)
    CLOSED --> [*]
```

- **Operations:** `listSchemeTypes`, `createSchemeType`, `getSchemeType`, `getSchemeRules`, `proposeSchemeRules`, `listGroups`, `createGroup`, `getGroup`, `updateGroup`, `createGroupDocumentUploadUrl`, `setGroupAgreement`, `addRegulatoryApproval`, `listRegulatoryApprovals`, `getActivationCheck`, `activateGroup`, `listGroupTickets`, `assignTicket`, `getTicket`, `recordGroupClosureReconciliation`, `approveGroupClosure`.
- **Entities:** ENT-013 – 017, ENT-037.

### 4.4 M4 Collections

- **REQ / journeys:** REQ-FR-018, 020 – 026, 048 · J2 · AC-024 – AC-031, AC-057.
- **Components:** `DuesService`, `PaymentsController`, `PaymentService`, `VerificationService`, `PaymentAdjustmentHandler` (approval `apply`), `CashSettlementService`; jobs `GenerateDuesJob`, `OverdueJob`, `DueReminderJob`, `DividendCreditJob` (§4.4.1).
- **Rules:**
  1. Dues: one per active ticket per cycle, prized included (REQ-FR-018, BR-001, AC-024); unique `(ticket_id, cycle_number)` makes the job safe to re-run.
  2. `recordPayment` (`ACCOUNTANT`, `MANAGER`, `OWNER`) saves `PENDING_VERIFICATION`; no ledger posting and no receipt yet (REQ-FR-020, AC-025). Amount > 0 and ≤ outstanding of the due (`COLL_AMOUNT_EXCEEDS_OUTSTANDING`; SA assumption, §14). `BANK_TRANSFER` requires a bank reference, unique among live payments (`COLL_DUPLICATE_BANK_REFERENCE`). Same idempotency key → the first result (`REQ-FR-024`, AC-029).
  3. `verifyPayment` (`ACCOUNTANT`, `OWNER`) — one transaction: lock the payment and due rows; check status `PENDING_VERIFICATION` (`COLL_PAYMENT_NOT_PENDING`); verifier ≠ recorder (`COLL_SELF_VERIFICATION`) (Q-58); write `PAYMENT_RECEIVED` ledger entry; update `paid_amount` and status; take the next receipt number; create the receipt; enqueue `PAYMENT_RECEIPT` (REQ-FR-021, 049; AC-026, AC-058).
  4. `rejectPaymentEntry` (`ACCOUNTANT`, `OWNER`): for an entry found wrong before verification; reason required; nothing was posted, so no ledger entry. **Assumption**: needed so a wrong entry is not left pending for ever; it creates no financial record.
  5. Reversal or correction of a `VERIFIED` payment: `requestPaymentAdjustment` with `kind = REVERSAL | CORRECTION`, reason required. On approval by a different user with `approval.payment_adjustment`: write `PAYMENT_REVERSAL` referencing the original ledger entry, set the payment `REVERSED`, recalculate the due; for a correction, also create and post the corrected payment (`reverses_payment_id` set) and issue a new receipt. The original payment, its receipt and the reason stay visible (REQ-FR-025, AC-030, AC-072).
  6. Late payment (REQ-FR-023, AC-028), `OverdueJob`: for dues with balance > 0 and `due_date + grace_period_days < today`: set `OVERDUE`, apply the penalty once per the rule method (for `INTEREST_PA_DAILY`, recompute daily on the balance), write `LATE_PENALTY` entries, enqueue `DUE_OVERDUE` once per due. The ticket's bid eligibility follows `overdue_ticket_may_bid`.
  7. Cash settlement (REQ-FR-026, AC-031): `getCashSettlementPreview(date, staffUserId)` lists that user's recorded cash payments for the date; `createCashSettlement` records the counted cash and the difference; a note is required when the difference ≠ 0 (`COLL_SETTLEMENT_NOTE_REQUIRED`); one settlement per user per date (`COLL_SETTLEMENT_EXISTS`).
  8. Overdue follow-up list (REQ-FR-048): `listOverdueDues` returns overdue dues with customer name, mobile and amount, for staff.
- **States — due and payment:**

```mermaid
stateDiagram-v2
    [*] --> PENDING: due raised
    PENDING --> PARTIALLY_PAID: verified payment less than effective amount
    PENDING --> PAID: verified payments cover effective amount
    PARTIALLY_PAID --> PAID: remaining balance verified
    PENDING --> OVERDUE: grace period passed with balance
    PARTIALLY_PAID --> OVERDUE: grace period passed with balance
    OVERDUE --> PAID: balance and penalty verified
    PAID --> PARTIALLY_PAID: approved reversal
```

```mermaid
stateDiagram-v2
    [*] --> PENDING_VERIFICATION: recordPayment
    PENDING_VERIFICATION --> VERIFIED: verifyPayment (receipt issued)
    PENDING_VERIFICATION --> REJECTED: rejectPaymentEntry
    VERIFIED --> REVERSED: approved reversal or correction
```

#### 4.4.1 Scheduled jobs (worker, pg-boss; times in Asia/Kolkata)

| Job | Schedule | What it does | REQ |
|---|---|---|---|
| `GenerateDuesJob` | Daily 00:30, and on group activation | For each `ACTIVE` group whose next cycle's due date is within the reminder lead time + 1 day (Q-54), raises that cycle's dues and `DUE_RAISED` ledger entries; advances `current_cycle` | REQ-FR-018, 045 |
| `DividendCreditJob` | Daily 00:45 | Applies `SCHEDULED` dividend credits to the target cycle's due once it exists; posts `DIVIDEND_CREDIT` | REQ-FR-038 |
| `DueReminderJob` | Daily 09:00 | `DUE_REMINDER` for dues with balance whose due date is *lead time* days ahead. **Lead time is pending Q-54**; held in config `DUE_REMINDER_LEAD_DAYS` until answered (no value set in this LLD) | REQ-FR-047 |
| `OverdueJob` | Daily 01:00 | Rule 6 above | REQ-FR-023, 048 |
| `OutboxDispatcher` | Every 5 s | §2.8 | REQ-NFR-019 |
| `ExportJob` | On demand | §4.8 | REQ-FR-062 |
| `OtpPurgeJob` | Hourly | Deletes ENT-008 rows older than 24 h | — |

All jobs are idempotent (unique keys per cycle, due or event) and safe to re-run after a failure.

- **Operations:** `listDues`, `listOverdueDues`, `recordPayment`, `listPayments`, `getPayment`, `verifyPayment`, `rejectPaymentEntry`, `requestPaymentAdjustment`, `getReceipt`, `getReceiptPdf`, `getCashSettlementPreview`, `createCashSettlement`, `listCashSettlements`.
- **Entities:** ENT-018 – 021, ENT-030.

### 4.5 M5 Auctions and dividends

- **REQ / journeys:** REQ-FR-010, 028 – 030 (WEB), 032 – 039, 050 – 052, 064; REQ-NFR-012 · J3 · AC-034 – AC-045, AC-059 – AC-061.
- **Components:** `AuctionsController`, `RoundService`, `BidValidator`, `WinnerSelector`, `DividendCalculator`, `AuctionMinutesWriter`.
- **Rules:**
  1. `scheduleAuctionRound` (`MANAGER`, `OWNER`): group `ACTIVE`; round number = next round with no prize; start/end in the future; one live round per group (`AUCTION_ROUND_EXISTS`). Enqueues `AUCTION_SCHEDULED` to all members (REQ-FR-028, 050; AC-034, AC-059).
  2. `openAuctionRound`: only at or after `scheduled_start` by server time (`AUCTION_NOT_STARTED`).
  3. `placeBid` (`MANAGER`, `OWNER`; REQ-FR-064) — in one transaction with `SELECT … FOR UPDATE` on the round row (REQ-NFR-012):
     - round `OPEN` and server now ≤ `scheduled_end` (`AUCTION_NOT_OPEN`, `AUCTION_WINDOW_CLOSED`);
     - ticket belongs to the group and is eligible (§4.3 rule 8) (`AUCTION_TICKET_NOT_ELIGIBLE`, AC-035);
     - amount within the rule set's min/max (`AUCTION_BID_OUT_OF_RANGE`);
     - amount strictly lower than the current lowest accepted bid (`AUCTION_BID_NOT_LOWER`, AC-037).
     Accepted or rejected, the entry is stored in ENT-023 with server time and the entering user, and in the minutes (REQ-FR-036). An accepted bid updates `current_lowest_bid_id` and enqueues `BID_RECORDED` to the ticket holder (REQ-FR-051, AC-060).
  4. Because each accepted bid must be strictly lower, two accepted bids can never be equal. A **tie** therefore arises only when the Manager records that two tickets called the same lowest amount at the same moment; `placeBid` with `simultaneousWithBidId` set stores the second equal bid as `ACCEPTED` with `tie_with` and the round is flagged `TIE` at close (REQ-FR-035). The owner-decision options in rule 7 are confirmed by Q-58.
  5. `closeAuctionRound` (`MANAGER`, `OWNER`; REQ-FR-033): server time; then
     - exactly one lowest accepted bid → winner: ticket `PRIZED`, `prized_round_id` set, prize row created (unique per ticket: AC-039), `round_dividend` and `dividend_credit` rows calculated (BR-004 – 006, AC-042), commission ledger entry, result minutes, `AUCTION_RESULT` to all members (REQ-FR-039, 052; AC-038, AC-044, AC-061). No payment is approved (BR-010).
     - no accepted bids → `HELD` with `NO_BIDS`; tie → `HELD` with `TIE` (AC-040).
  6. `markAuctionInterrupted` (`MANAGER`, `OWNER`): from `OPEN`; reason required; status `HELD` with `INTERRUPTED` (REQ-FR-035).
  7. `recordAuctionDecision` (`OWNER` only; BR-013): round `HELD`; reason required (`AUCTION_DECISION_REASON_REQUIRED`); decision (Q-58): `AWARD` (ticket among eligible tickets, plus amount within bid limits; then processed as rule 5's winner path) or `RESCHEDULE` (round `CANCELLED`, a new round scheduled with `rescheduled_from_round_id`). Decision and reason go into the minutes (AC-040).
  8. Dividend credit (REQ-FR-038, AC-043): when `dividend_credit_mode = CREDIT_AGAINST_INSTALLMENT`, each ticket's credit is `SCHEDULED` for cycle `round + dividend_credit_cycle_offset` and applied by `DividendCreditJob`; otherwise `NOT_APPLICABLE`.
  9. Auction screen (REQ-FR-030 WEB, AC-036): `getAuctionRound` returns chit value, permitted range (computed to INR), scheduled window, server time, status, current lowest amount and the eligible tickets.
- **States — auction round:**

```mermaid
stateDiagram-v2
    [*] --> SCHEDULED: scheduleAuctionRound
    SCHEDULED --> OPEN: openAuctionRound
    OPEN --> CLOSED: closeAuctionRound with single lowest bid
    OPEN --> HELD: close with tie or no bids, or markAuctionInterrupted
    HELD --> CLOSED: recordAuctionDecision AWARD
    HELD --> CANCELLED: recordAuctionDecision RESCHEDULE
    CLOSED --> [*]
    CANCELLED --> [*]
```

- **Operations:** `listAuctionRounds`, `scheduleAuctionRound`, `getAuctionRound`, `openAuctionRound`, `placeBid`, `listBids`, `closeAuctionRound`, `markAuctionInterrupted`, `recordAuctionDecision`, `getAuctionMinutes`.
- **Entities:** ENT-022 – 025b, ENT-017 (prize status), ENT-030.

### 4.6 M6 Prize payments and cycle

- **REQ / journeys:** REQ-FR-040 – 045; REQ-NFR-006, 011 · J4 · AC-048 – AC-054, AC-062, AC-075.
- **Components:** `PrizesController`, `PrizeStatementService`, `PrePaymentCheckService`, `PrizePaymentRequestService`, `PayoutService`, `CycleProgressionService`.
- **Rules:**
  1. Prize statement (REQ-FR-040, AC-048): chit value, winning amount, discount, commission, dividend per ticket, adjustments (Q-58), net payable; visible on the portal and to the winner in the app.
  2. `recordPrePaymentChecks` (`ACCOUNTANT`, `MANAGER`): the three checks of REQ-FR-041; `remaining_liability_amount` is calculated by the system from the ticket's future dues and current balance and shown to the user. Security documents must be ENT-006 rows of type `SECURITY_DOCUMENT` matching the rule set's `security_requirements`.
  3. Three steps (REQ-FR-042, BR-014):
     - `preparePrizePaymentRequest` (`ACCOUNTANT`): prize `AWAITING_PAYMENT`, no live request (`PRIZE_REQUEST_EXISTS`); amount = net payable.
     - `submitPrizePaymentRequest` (`MANAGER`): checks recorded and all true (`PRIZE_CHECKS_INCOMPLETE`, AC-049). Creates the approval request.
     - `decidePrizePaymentRequest` (needs `prize.approve`; AC-003): user ≠ preparer and ≠ submitter (`APPROVAL_SELF_DECISION`, AC-051); rejection needs a reason (AC-050). A rejected request is final; the accountant may prepare a new one.
  4. Payout (REQ-FR-043, BR-011, AC-052): `recordPayoutReference` (`ACCOUNTANT`, `OWNER`) on an `APPROVED` request, unique bank reference → payout `REFERENCE_RECORDED`; `confirmPayoutSettlement` (`ACCOUNTANT`, `OWNER`) → payout `COMPLETED`, request `PAID`, prize `PAID`, `PRIZE_PAYOUT` ledger entry.
  5. Failure and reversal (REQ-FR-044, AC-053): `markPayoutFailed` (reason) from `REFERENCE_RECORDED` → `FAILED`; the request stays `APPROVED`, so a new reference can be recorded. `requestPayoutReversal` on a `COMPLETED` payout → approval `PAYOUT_REVERSAL` (`approval.payment_adjustment`) → payout `REVERSED`, request back to `APPROVED`, prize `AWAITING_PAYMENT`, compensating ledger entry. The partial unique indexes on ENT-027 and ENT-029 block a second live payout.
  6. Every status change enqueues `PRIZE_PAYMENT_STATUS` to the winner (REQ-FR-053, AC-062).
  7. The system never moves money (REQ-NFR-011, AC-075): no operation calls a bank or payment API.
  8. Cycle progression (REQ-FR-045, AC-054): the next round may be scheduled when the previous round is `CLOSED` (prize payment runs in parallel, BR-010). After the last round's prize is `PAID` and the last cycle's dues are raised, the group moves to `COMPLETED`, which opens closure (§4.3 rule 9).
- **States — prize payment request and payout:**

```mermaid
stateDiagram-v2
    [*] --> PREPARED: preparePrizePaymentRequest
    PREPARED --> SUBMITTED: submitPrizePaymentRequest (checks complete)
    SUBMITTED --> APPROVED: decide APPROVE (different user, prize.approve)
    SUBMITTED --> REJECTED: decide REJECT with reason
    APPROVED --> PAID: payout settlement confirmed
    PAID --> APPROVED: approved payout reversal
    REJECTED --> [*]
```

```mermaid
stateDiagram-v2
    [*] --> REFERENCE_RECORDED: recordPayoutReference
    REFERENCE_RECORDED --> COMPLETED: confirmPayoutSettlement
    REFERENCE_RECORDED --> FAILED: markPayoutFailed
    COMPLETED --> REVERSED: approved payout reversal
```

- **Operations:** `listPrizes`, `getPrize`, `recordPrePaymentChecks`, `preparePrizePaymentRequest`, `listPrizePaymentRequests`, `getPrizePaymentRequest`, `submitPrizePaymentRequest`, `decidePrizePaymentRequest`, `recordPayoutReference`, `confirmPayoutSettlement`, `markPayoutFailed`, `requestPayoutReversal`.
- **Entities:** ENT-026 – 029, ENT-030, ENT-031.

### 4.7 M7 Notifications and customer self-service

- **REQ / journeys:** REQ-FR-011, 038, 040, 047 – 054, 058 (customer part); REQ-NFR-015, 019 · J5 · AC-056 – AC-064, AC-067.
- **Components:** `NotificationService`, `OutboxDispatcher`, `SmsProvider` (interface), `FcmPushSender`, `TemplateRenderer`; `SelfServiceController` (customer-only), `DevicesController`.
- **Rules:**
  1. Every `/me/*` handler takes the customer id from the token, never from the request; ticket, receipt and prize ids are checked against it and return `404 COMMON_NOT_FOUND` (not `403`) when they belong to someone else, so ids cannot be probed (REQ-FR-011, AC-005, AC-063).
  2. Customers can only read, plus `acceptMyAgreement`, device registration and language preference (HLD §4.1).
  3. Notifications per §2.8, in the customer's language (REQ-NFR-015).
- **Operations:** `registerDevice`, `unregisterDevice`, `listMyTickets`, `getMyTicket`, `listMyDues`, `listMyPayments`, `getMyReceipt`, `listMyDividendCredits`, `listMyAuctions`, `listMyPrizes`, `getMyTicketStatement`, plus the M2 agreement operations.
- **Entities:** ENT-010, 034, 035.

### 4.8 M8 Reports and audit

- **REQ / journeys:** REQ-FR-056, 058 – 060, 062, 063; REQ-NFR-004, 005 · J6 · AC-066 – AC-072.
- **Components:** `ReportsController`, `DashboardQuery`, `StatementQuery`, `DailyReportsQuery`, `ExportService` (XLSX with ExcelJS, PDF with a server-side HTML-to-PDF renderer in the worker), `AuditController`.
- **Rules:**
  1. Dashboard (REQ-FR-056, AC-066), owner only, for a date range: active scheme types, active groups, subscribers (approved customers holding an active ticket), expected collections (sum of effective due amounts in range), actual collections (verified payments in range), overdue amount, prize payments (count and amount by status), commission (sum of `COMMISSION` entries).
  2. Statements (REQ-FR-058, AC-067): scheme-wise (per scheme type: groups, collections, prizes, commission), customer-wise (all tickets with dues, payments, dividends, prizes), ticket-wise (ledger lines with running balance). Customers get only their ticket-wise statement through `/me`.
  3. Member lists (REQ-FR-059, AC-068): prized and non-prized tickets of a group, separately.
  4. Daily reports (REQ-FR-060, AC-069): daily collection (verified payments on a date by mode and staff), cash settlement (settlements on a date), outstanding (dues with balance as of a date).
  5. Export (REQ-FR-062, AC-070): every report in this section can be exported. `createReportExport` queues ENT-036; the worker renders the **same query** with the same parameters, so the file matches the screen; the result is downloaded through a 5-minute URL.
  6. Activity log and data-access log (REQ-FR-063, REQ-NFR-004; AC-071), owner only, filter by user, entity, action and date.
- **Operations:** `getOwnerDashboard`, `getSchemeStatement`, `getCustomerStatement`, `getTicketStatement`, `getGroupMemberLists`, `getDailyCollectionReport`, `getCashSettlementReport`, `getOutstandingReport`, `createReportExport`, `getReportExport`, `listActivityLog`, `listDataAccessLog`.
- **Entities:** ENT-036 (reads all others through module services or read-only reporting views).

### 4.9 Shared approvals

- **REQ:** REQ-NFR-006 · AC-013, 017, 030, 050, 051.
- **Operations:** `listApprovalRequests` (filter by type and status; shows only types the caller may decide, plus requests they made), `getApprovalRequest` (proposed change with masked sensitive values), `decideApprovalRequest` (all types except `PRIZE_PAYMENT`, which uses `decidePrizePaymentRequest` so the three-step checks stay in one place).
- **States:** `PENDING → APPROVED | REJECTED` (final).

---

## 5. Sequence diagrams

### 5.1 Staff sign-in and refresh (REQ-NFR-002; ADR-006)

```mermaid
sequenceDiagram
    actor U as Staff user
    participant W as Web portal
    participant API as API AuthModule
    participant DB as PostgreSQL
    U->>W: Login ID and password
    W->>API: POST /auth/staff/login
    API->>DB: Load staff_user by mobile number
    alt Unknown ID or wrong password
        API->>DB: Increment failed_login_count, lock at 5 for 15 min
        API-->>W: 401 AUTH_INVALID_CREDENTIALS
    else Deactivated or locked
        API-->>W: 403 AUTH_ACCOUNT_DEACTIVATED or 423 AUTH_ACCOUNT_LOCKED
    else Valid
        API->>DB: Reset counter, create auth_session with hashed refresh token
        API-->>W: 200 access token, refresh cookie, mustChangePassword flag
    end
    Note over W,API: Access token expires after 15 min
    W->>API: POST /auth/refresh with cookie
    API->>DB: Find session by refresh hash
    alt Token already rotated
        API->>DB: Revoke whole session family
        API-->>W: 401 AUTH_SESSION_REVOKED
    else Valid and not idle-expired
        API->>DB: Rotate refresh hash
        API-->>W: 200 new access token and cookie
    end
```

### 5.2 Customer OTP sign-in (REQ-FR-011)

```mermaid
sequenceDiagram
    actor C as Customer
    participant App as Mobile app
    participant API as API AuthModule
    participant DB as PostgreSQL
    participant Wk as Worker
    participant SMS as SMS provider
    C->>App: Mobile number
    App->>API: POST /auth/customer/otp
    API->>API: Rate limit per number and IP
    alt Over limit
        API-->>App: 429 AUTH_RATE_LIMITED
    else Within limit
        API->>DB: If APPROVED customer, store OTP hash and outbox row in one transaction
        API-->>App: 202 OTP sent if the number is registered
    end
    Wk->>DB: Claim outbox row
    Wk->>SMS: Send AUTH_OTP with DLT template
    C->>App: Enter OTP
    App->>API: POST /auth/customer/otp/verify
    API->>DB: Latest unconsumed OTP for number
    alt Expired
        API-->>App: 401 AUTH_OTP_EXPIRED
    else Wrong code
        API->>DB: attempts + 1, lock OTP at 5
        API-->>App: 401 AUTH_OTP_INVALID
    else Correct
        API->>DB: Mark consumed, create session
        API-->>App: 200 access and refresh tokens
    end
```

### 5.3 Record and verify a payment (REQ-FR-020, 021, 024; AC-025, 026, 029)

```mermaid
sequenceDiagram
    actor S as Collection staff
    actor A as Accountant
    participant API as API Collections
    participant DB as PostgreSQL
    participant Wk as Worker
    S->>API: POST /payments with Idempotency-Key
    API->>DB: Lookup recorded_by and key
    alt Key seen with same body
        API-->>S: 201 original payment
    else Key seen with different body
        API-->>S: 409 COMMON_IDEMPOTENCY_CONFLICT
    else New
        API->>DB: Validate ticket, due open, amount within outstanding, bank reference unique
        API->>DB: Insert payment PENDING_VERIFICATION
        API-->>S: 201 awaiting verification
    end
    A->>API: POST /payments/id/verify
    API->>DB: BEGIN, lock payment, due, receipt_series
    alt Not pending or verifier is recorder
        API-->>A: 409 COLL_PAYMENT_NOT_PENDING or 403 COLL_SELF_VERIFICATION
    else OK
        API->>DB: Ledger PAYMENT_RECEIVED, due paid_amount and status
        API->>DB: Next receipt number, receipt, activity log, outbox PAYMENT_RECEIPT, COMMIT
        API-->>A: 200 receipt
    end
    Wk->>DB: Claim outbox rows
    Wk-->>Wk: Send SMS and push to customer
```

### 5.4 Bid entry and round close (REQ-FR-064, 032, 033, 035; REQ-NFR-012)

```mermaid
sequenceDiagram
    actor M as Manager
    participant API as API Auctions
    participant DB as PostgreSQL
    actor O as Owner
    M->>API: POST /auction-rounds/id/bids ticket and amount
    API->>DB: BEGIN, SELECT round FOR UPDATE
    API->>API: Server now within window, round OPEN
    API->>DB: Ticket in group, eligible, amount in limits, lower than current lowest
    alt Any check fails
        API->>DB: Insert bid REJECTED with code, minute, COMMIT
        API-->>M: 422 with reason code
    else Valid
        API->>DB: Insert bid ACCEPTED with server time, update current lowest, minute, outbox BID_RECORDED, COMMIT
        API-->>M: 201 bid with server timestamp
    end
    M->>API: POST /auction-rounds/id/close
    API->>DB: BEGIN, lock round, set closed_at by server
    alt Single lowest accepted bid
        API->>DB: Ticket PRIZED, prize row, dividend rows, commission ledger, minutes, outbox AUCTION_RESULT, COMMIT
        API-->>M: 200 CLOSED with winner
    else Tie or no bids
        API->>DB: Status HELD with reason, minute, COMMIT
        API-->>M: 200 HELD
        O->>API: POST /auction-rounds/id/decision with reason
        API->>DB: AWARD path as above, or CANCELLED and new round
        API-->>O: 200
    end
```

### 5.5 Prize payment (REQ-FR-041 – 044; BR-014)

```mermaid
sequenceDiagram
    actor Acc as Accountant
    actor M as Manager
    actor Ap as Owner or delegate
    participant API as API Prizes
    participant DB as PostgreSQL
    Acc->>API: PUT /prizes/id/pre-payment-checks
    Acc->>API: POST /prizes/id/payment-requests
    API->>DB: Insert request PREPARED, unique live request per prize
    M->>API: POST /prize-payment-requests/id/submit
    alt Checks incomplete
        API-->>M: 422 PRIZE_CHECKS_INCOMPLETE
    else Complete
        API->>DB: SUBMITTED, approval request, outbox status
    end
    Ap->>API: POST /prize-payment-requests/id/decision
    alt No prize.approve or same user as preparer or submitter
        API-->>Ap: 403 AUTH_PERMISSION_DENIED or APPROVAL_SELF_DECISION
    else Reject without reason
        API-->>Ap: 422 APPROVAL_REASON_REQUIRED
    else Approve
        API->>DB: APPROVED, outbox status
    end
    Acc->>API: POST /prize-payment-requests/id/payouts bank reference
    API->>DB: Payout REFERENCE_RECORDED, unique live payout per request
    Acc->>API: POST /payouts/id/confirm-settlement
    API->>DB: COMPLETED, request PAID, prize PAID, ledger PRIZE_PAYOUT, outbox status
```

### 5.6 Maker-checker change (bank details, scheme rules, payment adjustments; REQ-NFR-006)

```mermaid
sequenceDiagram
    actor Mk as Maker
    actor Ck as Checker
    participant API as API owning module
    participant Ap as Approval service
    participant DB as PostgreSQL
    Mk->>API: Request change with reason
    API->>Ap: request type subject payload
    Ap->>DB: Insert approval PENDING, unique pending per subject
    alt Pending request already exists
        Ap-->>Mk: 409 APPROVAL_ALREADY_PENDING
    else Created
        Ap-->>Mk: 202 pending approval
    end
    Ck->>Ap: POST /approvals/id/decision
    alt Checker is maker or lacks permission
        Ap-->>Ck: 403 APPROVAL_SELF_DECISION or AUTH_PERMISSION_DENIED
    else Approve
        Ap->>DB: BEGIN, owning module apply payload, activity log, COMMIT
        Ap-->>Ck: 200 approved
    else Reject with reason
        Ap->>DB: REJECTED, live record unchanged
        Ap-->>Ck: 200 rejected
    end
```

### 5.7 Group activation and first dues (REQ-FR-017, 018)

```mermaid
sequenceDiagram
    actor O as Owner
    participant API as API Groups
    participant DB as PostgreSQL
    participant Wk as Worker
    O->>API: GET /groups/id/activation-check
    API-->>O: List of checks with pass or missing
    O->>API: POST /groups/id/activate
    API->>DB: Re-run checks inside transaction
    alt Any check missing
        API-->>O: 422 GROUP_ACTIVATION_BLOCKED with missing items
    else All pass
        API->>DB: Pin rule set, ACTIVE, current_cycle 1, queue dues job
        API-->>O: 200 ACTIVE
    end
    Wk->>DB: Raise cycle 1 dues for every ticket, DUE_RAISED ledger entries
```

---

## 6. API operation catalogue

Base path `/api/v1`. **Auth**: `S` = staff bearer token, `C` = customer bearer token, `—` = public. Roles per §7. Request and response fields are listed for each operation; the full JSON Schemas in `openapi.yaml` are generated from this table (§13). Every list operation supports §2.1 pagination. Errors listed are those specific to the operation; `COMMON_*` and `AUTH_*` apply everywhere.

### 6.1 Auth and profile (M1)

| operationId | Method and path | Auth | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|---|
| staffLogin | POST /auth/staff/login | — | `{ loginId, password }` | `{ accessToken, expiresIn, mustChangePassword, user: StaffUser }` + refresh cookie | AUTH_INVALID_CREDENTIALS, AUTH_ACCOUNT_LOCKED, AUTH_ACCOUNT_DEACTIVATED | J6 / REQ-NFR-002 |
| staffChangePassword | POST /auth/staff/password | S | `{ currentPassword, newPassword }` | `204` | AUTH_INVALID_CREDENTIALS, AUTH_PASSWORD_POLICY | REQ-NFR-002 |
| customerRequestOtp | POST /auth/customer/otp | — | `{ mobileNumber }` | `202 { resendAfterSeconds }` | AUTH_RATE_LIMITED | J5 / REQ-FR-011 |
| customerVerifyOtp | POST /auth/customer/otp/verify | — | `{ mobileNumber, otp }` | `{ accessToken, refreshToken, expiresIn, customer: CustomerSummary }` | AUTH_OTP_INVALID, AUTH_OTP_EXPIRED, AUTH_OTP_LOCKED | J5 / REQ-FR-011, AC-005, 006 |
| refreshSession | POST /auth/refresh | — (refresh token) | staff: cookie; customer: `{ refreshToken }` | `{ accessToken, expiresIn, refreshToken? }` | AUTH_SESSION_EXPIRED, AUTH_SESSION_REVOKED | REQ-NFR-002 |
| logout | POST /auth/logout | S, C | — | `204` | — | REQ-NFR-002 |
| getMe | GET /me | S, C | — | `StaffUser` or `CustomerProfile` (masked) | — | REQ-FR-011 |
| updateMyPreferences | PATCH /me/preferences | S, C | `{ language: en\|ta }` | updated profile | — | REQ-NFR-015, AC-064 |

### 6.2 Staff and settings (M1)

| operationId | Method and path | Request | Response `data` | Specific errors | REQ |
|---|---|---|---|---|---|
| listStaffUsers | GET /staff-users?role&status | — | `StaffUser[]` | — | REQ-FR-002 |
| createStaffUser | POST /staff-users | `{ fullName, mobileNumber, role, temporaryPassword, permissions[] }` | `StaffUser` | STAFF_MOBILE_EXISTS, AUTH_PASSWORD_POLICY | REQ-FR-002, AC-002 |
| getStaffUser | GET /staff-users/{id} | — | `StaffUser` (with permissions) | — | REQ-FR-002 |
| updateStaffUser | PATCH /staff-users/{id} | `{ fullName?, role? }` + If-Match | `StaffUser` | STAFF_LAST_OWNER | REQ-FR-002 |
| deactivateStaffUser | POST /staff-users/{id}/deactivate | `{ reason }` | `StaffUser` | STAFF_LAST_OWNER | REQ-FR-002, AC-002 |
| resetStaffPassword | POST /staff-users/{id}/reset-password | `{ temporaryPassword }` | `204` | AUTH_PASSWORD_POLICY | REQ-NFR-002 |
| setStaffPermissions | PUT /staff-users/{id}/permissions | `{ permissions[] }` | `StaffUser` | STAFF_PERMISSION_INVALID | REQ-FR-002, AC-003 |
| getCompanySettings | GET /settings/company | — | `CompanySettings` | — | REQ-FR-003 |
| updateCompanySettings | PUT /settings/company | `CompanySettings` (Q-58) + If-Match | `CompanySettings` | — | REQ-FR-003, AC-004, 007 |
| createSettingsLogoUploadUrl | POST /settings/company/logo-upload-url | `{ contentType, sizeBytes }` | `{ uploadUrl, objectKey, expiresAt }` | FILE_TYPE_NOT_ALLOWED, FILE_TOO_LARGE | REQ-NFR-018 |
| getReceiptSeries | GET /settings/receipt-series | — | `{ prefix, nextNumber, padLength, isActive }` | — | REQ-FR-003 |
| updateReceiptSeries | PUT /settings/receipt-series | `{ prefix, nextNumber, padLength }` + If-Match | same | SETTINGS_RECEIPT_NUMBER_BACKWARDS | REQ-FR-003, AC-004 |

### 6.3 Customers, KYC and agreements (M2)

| operationId | Method and path | Auth | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|---|
| listCustomers | GET /customers?q&status | S | `q` matches name, customer code or mobile | `CustomerSummary[]` | — | J1 / REQ-FR-004 |
| createCustomer | POST /customers | S | `{ fullName, mobileNumber, altPhone?, email?, address{…}, idDocument{ type, number }, bankAccount{ holderName, accountNumber, ifsc, bankName }, nominees[{ fullName, relationship, phone?, address? }], preferredLanguage }` | `Customer` (masked) | CUST_MOBILE_EXISTS, CUST_ID_DOC_EXISTS, COMMON_VALIDATION | J1 / REQ-FR-004, 008, AC-008, 012 |
| getCustomer | GET /customers/{id} | S | — | `Customer` (masked) with tickets and KYC summary | — | REQ-FR-004 |
| updateCustomer | PATCH /customers/{id} | S | name, contact, address, nominees, language (not bank, not ID number) + If-Match | `Customer` | CUST_MOBILE_EXISTS | REQ-FR-004 |
| approveCustomer | POST /customers/{id}/approve | S | — | `Customer` | CUST_KYC_NOT_VERIFIED, CUST_ALREADY_APPROVED | J1 / REQ-FR-006, AC-010 |
| requestBankDetailChange | POST /customers/{id}/bank-account-changes | S | `{ holderName, accountNumber, ifsc, bankName, reason }` | `202 ApprovalRequest` | APPROVAL_ALREADY_PENDING | REQ-NFR-006, AC-013 |
| revealCustomerSensitiveData | POST /customers/{id}/sensitive-reveal | S | `{ fields: [bankAccountNumber\|idDocumentNumber], purpose }` | `{ bankAccountNumber?, idDocumentNumber? }` | — | REQ-NFR-004, AC-014 |
| createKycUploadUrl | POST /customers/{id}/kyc-documents/upload-url | S | `{ docType, contentType, sizeBytes }` | `{ uploadUrl, objectKey, expiresAt }` | FILE_TYPE_NOT_ALLOWED, FILE_TOO_LARGE | REQ-FR-005 |
| addKycDocument | POST /customers/{id}/kyc-documents | S | `{ docType, objectKey }` | `KycDocument` | FILE_NOT_UPLOADED | REQ-FR-005 |
| listKycDocuments | GET /customers/{id}/kyc-documents | S | — | `KycDocument[]` | — | REQ-FR-005 |
| setKycVerification | POST /kyc-documents/{docId}/verification | S | `{ status: VERIFIED\|NOT_VERIFIED, remarks? }` | `KycDocument` | — | REQ-FR-005, AC-009 |
| getKycDownloadUrl | GET /kyc-documents/{docId}/download-url | S | — | `{ downloadUrl, expiresAt }` | — | REQ-NFR-004, AC-014 |
| recordAgreementAcceptance | POST /tickets/{ticketId}/agreement-acceptance | S | `{ acceptedOn (date of signed copy), note? }` | `AgreementAcceptance` | AGREEMENT_ALREADY_ACCEPTED, GROUP_AGREEMENT_MISSING | J1 / REQ-FR-007, 017 |
| listMyAgreements | GET /me/agreements | C | — | `[{ ticketId, groupName, accepted, acceptedAt? }]` | — | J5 / REQ-FR-054, 007 |
| getMyAgreementDownloadUrl | GET /me/agreements/{ticketId}/download-url | C | — | `{ downloadUrl, expiresAt }` | — | REQ-FR-054 |
| acceptMyAgreement | POST /me/agreements/{ticketId}/accept | C | `{ confirm: true }` | `AgreementAcceptance` | AGREEMENT_ALREADY_ACCEPTED | J1 step 4 / REQ-FR-007, AC-011 |

### 6.4 Schemes and groups (M3)

| operationId | Method and path | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|
| listSchemeTypes | GET /scheme-types | — | `SchemeType[]` | — | J1 / REQ-FR-012 |
| createSchemeType | POST /scheme-types | `{ name, chitValue, ticketCount, frequency, grossInstallment }` | `SchemeType` | SCHEME_NAME_EXISTS, SCHEME_VALUES_INCONSISTENT | REQ-FR-012, AC-015 |
| getSchemeType | GET /scheme-types/{id} | — | `SchemeType` with active rule set and pending change | — | REQ-FR-012 |
| getSchemeRules | GET /scheme-types/{id}/rules?version | — | `SchemeRuleSet` (with `isComplete`, `missingRules[]`) | — | REQ-FR-015 |
| proposeSchemeRules | POST /scheme-types/{id}/rules | `SchemeRuleSet` values (nullable) + `changeReason` | `202 { ruleSet, approvalRequest }` | SCHEME_RULE_INVALID, APPROVAL_ALREADY_PENDING | REQ-FR-015, AC-016, 017 |
| listGroups | GET /groups?status&schemeTypeId | — | `GroupSummary[]` | — | REQ-FR-013, 014 |
| createGroup | POST /groups | `{ name, schemeTypeId, firstDueDate, auctionDayOffsetDays }` | `Group` | SCHEME_NOT_ACTIVE | REQ-FR-013, AC-018 |
| getGroup | GET /groups/{id} | — | `Group` with counts and current cycle | — | REQ-FR-013 |
| updateGroup | PATCH /groups/{id} | `{ name?, firstDueDate?, auctionDayOffsetDays? }` + If-Match | `Group` | GROUP_NOT_DRAFT | REQ-FR-013 |
| createGroupDocumentUploadUrl | POST /groups/{id}/document-upload-url | `{ purpose: AGREEMENT\|REGULATORY, contentType, sizeBytes }` | `{ uploadUrl, objectKey, expiresAt }` | FILE_TYPE_NOT_ALLOWED, FILE_TOO_LARGE | REQ-FR-007, 017 |
| setGroupAgreement | PUT /groups/{id}/agreement | `{ objectKey }` | `Group` | GROUP_NOT_DRAFT | REQ-FR-007, 017 |
| addRegulatoryApproval | POST /groups/{id}/regulatory-approvals | `{ authority, referenceNumber, approvalDate, objectKey? }` | `RegulatoryApproval` | — | REQ-FR-017, AC-023 |
| listRegulatoryApprovals | GET /groups/{id}/regulatory-approvals | — | `RegulatoryApproval[]` | — | REQ-FR-017 |
| getActivationCheck | GET /groups/{id}/activation-check | — | `{ ready, checks: [{ key, passed, detail }] }` | — | REQ-FR-017, AC-016, 023 |
| activateGroup | POST /groups/{id}/activate | — | `Group` | GROUP_ACTIVATION_BLOCKED | J1 step 5 / REQ-FR-017 |
| listGroupTickets | GET /groups/{id}/tickets | — | `Ticket[]` (with `eligibleToBid`) | — | REQ-FR-010, 016 |
| assignTicket | POST /groups/{id}/tickets | `{ customerId, ticketNumber? }` | `Ticket` | GROUP_CUSTOMER_NOT_APPROVED, GROUP_MEMBER_LIMIT_REACHED, GROUP_MULTIPLE_TICKETS_NOT_ALLOWED, GROUP_NOT_DRAFT, GROUP_TICKET_NUMBER_TAKEN | J1 step 4 / REQ-FR-009, 016, AC-010, 020, 021 |
| getTicket | GET /tickets/{id} | — | `Ticket` with dues summary, eligibility, agreement | — | REQ-FR-010, AC-022 |
| recordGroupClosureReconciliation | POST /groups/{id}/closure | `{ finalReconciliationNote, recoveryNote }` | `GroupClosure` (with outstanding amount) | GROUP_NOT_COMPLETED | J4 step 5 / REQ-FR-046 |
| approveGroupClosure | POST /groups/{id}/closure/approve | `{ note? }` | `Group` (CLOSED) | GROUP_CLOSURE_INCOMPLETE | REQ-FR-046, AC-055 |

### 6.5 Collections (M4)

| operationId | Method and path | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|
| listDues | GET /dues?groupId&ticketId&customerId&status&dueFrom&dueTo | — | `Due[]` | — | J2 / REQ-FR-022 |
| listOverdueDues | GET /dues/overdue?groupId | — | `[{ due, ticketCode, customerName, mobileNumber, daysOverdue }]` | — | REQ-FR-048, AC-057 |
| recordPayment | POST /payments | `{ ticketId, dueId?, mode, amount, paidOn, bankReference? }` + Idempotency-Key | `201 Payment` | COLL_DUE_NOT_OPEN, COLL_AMOUNT_EXCEEDS_OUTSTANDING, COLL_DUPLICATE_BANK_REFERENCE, COLL_BANK_REFERENCE_REQUIRED, COMMON_IDEMPOTENCY_CONFLICT | J2 step 2 / REQ-FR-020, 024, AC-025, 029 |
| listPayments | GET /payments?status&mode&recordedBy&date&ticketId | — | `Payment[]` | — | REQ-FR-022 |
| getPayment | GET /payments/{id} | — | `Payment` with receipt and adjustments | — | REQ-FR-022 |
| verifyPayment | POST /payments/{id}/verify | Idempotency-Key | `{ payment, receipt }` | COLL_PAYMENT_NOT_PENDING, COLL_SELF_VERIFICATION, SETTINGS_RECEIPT_SERIES_NOT_SET | J2 step 3 / REQ-FR-021, AC-026 |
| rejectPaymentEntry | POST /payments/{id}/reject | `{ reason }` | `Payment` | COLL_PAYMENT_NOT_PENDING | REQ-FR-020 |
| requestPaymentAdjustment | POST /payments/{id}/adjustments | `{ kind: REVERSAL\|CORRECTION, reason, corrected?: { amount, mode, paidOn, bankReference?, ticketId } }` | `202 ApprovalRequest` | COLL_PAYMENT_NOT_VERIFIED, APPROVAL_ALREADY_PENDING | J2 step 5 / REQ-FR-025, AC-030 |
| getReceipt | GET /receipts/{id} | — | `Receipt` | — | REQ-FR-021 |
| getReceiptPdf | GET /receipts/{id}/pdf | — | `{ downloadUrl, expiresAt }` | — | REQ-FR-021, 049 |
| getCashSettlementPreview | GET /cash-settlements/preview?date&staffUserId | — | `{ date, staffUserId, payments[], systemCashTotal }` | — | J2 step 5 / REQ-FR-026 |
| createCashSettlement | POST /cash-settlements | `{ date, staffUserId, countedCash, note? }` | `CashSettlement` | COLL_SETTLEMENT_EXISTS, COLL_SETTLEMENT_NOTE_REQUIRED | REQ-FR-026, AC-031 |
| listCashSettlements | GET /cash-settlements?dateFrom&dateTo&staffUserId | — | `CashSettlement[]` | — | REQ-FR-026 |

### 6.6 Auctions (M5)

| operationId | Method and path | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|
| listAuctionRounds | GET /groups/{id}/auction-rounds | — | `AuctionRound[]` | — | J3 / REQ-FR-028 |
| scheduleAuctionRound | POST /groups/{id}/auction-rounds | `{ scheduledStart, scheduledEnd }` | `AuctionRound` | GROUP_NOT_ACTIVE, AUCTION_ROUND_EXISTS, AUCTION_SCHEDULE_INVALID, AUCTION_NO_ELIGIBLE_TICKETS | J3 step 1 / REQ-FR-028, 050, AC-034, 059 |
| getAuctionRound | GET /auction-rounds/{id} | — | `AuctionScreen { round, chitValue, bidRange{min,max}, window, serverTime, currentLowest?, eligibleTickets[] }` | — | J3 step 2 / REQ-FR-030, AC-036 |
| openAuctionRound | POST /auction-rounds/{id}/open | — | `AuctionRound` | AUCTION_NOT_STARTED, AUCTION_INVALID_STATE | REQ-FR-028 |
| placeBid | POST /auction-rounds/{id}/bids | `{ ticketId, requestedAmount, simultaneousWithBidId? }` + Idempotency-Key | `201 Bid` (accepted) | AUCTION_NOT_OPEN, AUCTION_WINDOW_CLOSED, AUCTION_TICKET_NOT_ELIGIBLE, AUCTION_BID_OUT_OF_RANGE, AUCTION_BID_NOT_LOWER | J3 step 3 / REQ-FR-029, 032, 064, AC-035, 037, 045 |
| listBids | GET /auction-rounds/{id}/bids | — | `Bid[]` (accepted and rejected) | — | REQ-FR-036, AC-041 |
| closeAuctionRound | POST /auction-rounds/{id}/close | — | `{ round, prize?, dividend? }` | AUCTION_INVALID_STATE, AUCTION_DIVIDEND_NEGATIVE | J3 step 4 / REQ-FR-033, 034, 037, 039, AC-038 – 040, 042, 044 |
| markAuctionInterrupted | POST /auction-rounds/{id}/interrupt | `{ reason }` | `AuctionRound` (HELD) | AUCTION_INVALID_STATE | J3 step 5 / REQ-FR-035 |
| recordAuctionDecision | POST /auction-rounds/{id}/decision | `{ decision: AWARD\|RESCHEDULE, reason, ticketId?, amount?, newStart?, newEnd? }` (Q-58) | `{ round, prize?, newRound? }` | AUCTION_INVALID_STATE, AUCTION_DECISION_REASON_REQUIRED, AUCTION_TICKET_NOT_ELIGIBLE, AUCTION_BID_OUT_OF_RANGE | REQ-FR-035, AC-040 |
| getAuctionMinutes | GET /auction-rounds/{id}/minutes | — | `{ round, bids[], minutes[], decision?, dividend? }` | — | REQ-FR-036, AC-041 |

### 6.7 Prizes (M6)

| operationId | Method and path | Request | Response `data` | Specific errors | Journey / REQ |
|---|---|---|---|---|---|
| listPrizes | GET /prizes?groupId&status | — | `Prize[]` | — | J4 / REQ-FR-040 |
| getPrize | GET /prizes/{id} | — | `PrizeStatement` (with checks, requests, payouts) | — | REQ-FR-040, AC-048 |
| recordPrePaymentChecks | PUT /prizes/{id}/pre-payment-checks | `{ bankDetailsChecked, securityDocumentsChecked, securityDocumentIds[], liabilityChecked, remarks? }` | `PrePaymentCheck` (with system remaining liability) | PRIZE_SECURITY_DOCS_MISMATCH | J4 step 2 / REQ-FR-041 |
| preparePrizePaymentRequest | POST /prizes/{id}/payment-requests | `{ adjustments?: [{ label, amount, reason }] }` (Q-58) | `PrizePaymentRequest` | PRIZE_REQUEST_EXISTS, PRIZE_ALREADY_PAID | J4 step 3 / REQ-FR-042 |
| listPrizePaymentRequests | GET /prize-payment-requests?status | — | `PrizePaymentRequest[]` | — | REQ-FR-044 |
| getPrizePaymentRequest | GET /prize-payment-requests/{id} | — | `PrizePaymentRequest` with payouts | — | REQ-FR-044 |
| submitPrizePaymentRequest | POST /prize-payment-requests/{id}/submit | — | `PrizePaymentRequest` | PRIZE_CHECKS_INCOMPLETE, PRIZE_INVALID_STATE | REQ-FR-041, 042, AC-049 |
| decidePrizePaymentRequest | POST /prize-payment-requests/{id}/decision | `{ decision: APPROVE\|REJECT, reason? }` | `PrizePaymentRequest` | APPROVAL_SELF_DECISION, APPROVAL_REASON_REQUIRED, PRIZE_INVALID_STATE | REQ-FR-042, AC-003, 050, 051 |
| recordPayoutReference | POST /prize-payment-requests/{id}/payouts | `{ bankReference, paidOn, amount }` + Idempotency-Key | `Payout` | PRIZE_NOT_APPROVED, PRIZE_PAYOUT_IN_PROGRESS, PRIZE_DUPLICATE_BANK_REFERENCE, PRIZE_AMOUNT_MISMATCH | J4 step 4 / REQ-FR-043, 044, AC-052, 053 |
| confirmPayoutSettlement | POST /payouts/{id}/confirm-settlement | Idempotency-Key | `Payout` | PRIZE_INVALID_STATE | REQ-FR-043, AC-052 |
| markPayoutFailed | POST /payouts/{id}/mark-failed | `{ reason }` | `Payout` | PRIZE_INVALID_STATE | REQ-FR-044 |
| requestPayoutReversal | POST /payouts/{id}/reversal-requests | `{ reason }` | `202 ApprovalRequest` | PRIZE_INVALID_STATE, APPROVAL_ALREADY_PENDING | REQ-FR-044, REQ-NFR-006 |

### 6.8 Approvals (shared)

| operationId | Method and path | Request | Response `data` | Specific errors | REQ |
|---|---|---|---|---|---|
| listApprovalRequests | GET /approvals?type&status&mine | — | `ApprovalRequest[]` | — | REQ-NFR-006 |
| getApprovalRequest | GET /approvals/{id} | — | `ApprovalRequest` (proposed vs current, masked) | — | REQ-NFR-006 |
| decideApprovalRequest | POST /approvals/{id}/decision | `{ decision: APPROVE\|REJECT, reason? }` | `ApprovalRequest` | APPROVAL_SELF_DECISION, APPROVAL_REASON_REQUIRED, APPROVAL_NOT_PENDING, APPROVAL_TYPE_NOT_HERE (for `PRIZE_PAYMENT`) | REQ-NFR-006, AC-013, 017, 030 |

### 6.9 Customer self-service (M7, customer token only)

| operationId | Method and path | Response `data` | Journey / REQ |
|---|---|---|---|
| registerDevice | POST /me/devices `{ platform, fcmToken }` | `Device` | REQ-NFR-019 |
| unregisterDevice | DELETE /me/devices/{id} | `204` | REQ-NFR-019 |
| listMyTickets | GET /me/tickets | `[{ ticketCode, groupName, prizeStatus, eligibleToBid, nextDue }]` | J5 / REQ-FR-011, AC-005 |
| getMyTicket | GET /me/tickets/{id} | ticket detail with effective due (gross, dividend credit, penalty) | REQ-FR-038, AC-043 |
| listMyDues | GET /me/dues?status | `Due[]` (future and open) | REQ-FR-054 |
| listMyPayments | GET /me/payments | `Payment[]` with receipt numbers | REQ-FR-049, 054, AC-026, 058 |
| getMyReceipt | GET /me/receipts/{id} | `Receipt` + `downloadUrl` | REQ-FR-021, 049 |
| listMyDividendCredits | GET /me/dividend-credits | `DividendCredit[]` | REQ-FR-054 |
| listMyAuctions | GET /me/auctions | rounds of the customer's groups with result and own bids | REQ-FR-054 |
| listMyPrizes | GET /me/prizes | `PrizeStatement[]` with payment request and payout status | REQ-FR-040, 053 |
| getMyTicketStatement | GET /me/tickets/{id}/statement | ticket-wise statement | REQ-FR-058, AC-067 |

### 6.10 Reports and audit (M8)

| operationId | Method and path | Request | Response `data` | REQ |
|---|---|---|---|---|
| getOwnerDashboard | GET /reports/dashboard?from&to | — | §4.8 rule 1 figures | REQ-FR-056, AC-066 |
| getSchemeStatement | GET /reports/statements/scheme/{schemeTypeId}?from&to | — | statement | REQ-FR-058 |
| getCustomerStatement | GET /reports/statements/customer/{customerId}?from&to | — | statement | REQ-FR-058 |
| getTicketStatement | GET /reports/statements/ticket/{ticketId}?from&to | — | statement | REQ-FR-058 |
| getGroupMemberLists | GET /groups/{id}/member-lists | — | `{ prized[], nonPrized[] }` | REQ-FR-059, AC-068 |
| getDailyCollectionReport | GET /reports/daily-collection?date | — | rows + totals | REQ-FR-060 |
| getCashSettlementReport | GET /reports/cash-settlement?date | — | rows + totals | REQ-FR-060 |
| getOutstandingReport | GET /reports/outstanding?asOf&groupId | — | rows + totals | REQ-FR-060, AC-069 |
| createReportExport | POST /reports/exports | `{ reportKey, params, format: XLSX\|PDF }` | `202 ReportExport` | REQ-FR-062, AC-070 |
| getReportExport | GET /reports/exports/{id} | — | `ReportExport` + `downloadUrl` when READY | REQ-FR-062 |
| listActivityLog | GET /audit/activity?actorId&entityType&entityId&action&from&to | — | `ActivityLogEntry[]` | REQ-FR-063, AC-071 |
| listDataAccessLog | GET /audit/data-access?actorId&customerId&from&to | — | `DataAccessLogEntry[]` | REQ-NFR-004 |

**Count:** 117 operations: auth and profile 8, staff and settings 12, customers, KYC and agreements 16 (including the 3 customer agreement operations), schemes and groups 20, collections 13, auctions 10, prizes 12, approvals 3, self-service 11, reports and audit 12. Each one maps to a journey step or REQ above; none serves an Increment 2 item.

---

## 7. Roles matrix

`Y` allowed · `P` allowed only with the named permission (OWNER always has it) · `—` denied. Customer operations (§6.9 and `/me/agreements*`) are customer-only and denied to every staff role; staff operations are denied to customers. Public: `staffLogin`, `customerRequestOtp`, `customerVerifyOtp`, `refreshSession`.

| Area / operationId | OWNER | MANAGER | ACCOUNTANT | CUSTOMER |
|---|---|---|---|---|
| getMe, updateMyPreferences, logout, staffChangePassword | Y | Y | Y | Y (not staffChangePassword) |
| Staff: list/create/get/update/deactivate/resetPassword/setPermissions | Y | — | — | — |
| Settings: get/update company, receipt series, logo upload | Y | — | — | — |
| listCustomers, getCustomer | Y | Y | Y | — |
| createCustomer, updateCustomer, approveCustomer | Y | Y | — | — |
| KYC: createKycUploadUrl, addKycDocument, listKycDocuments, setKycVerification | Y | Y | — | — |
| getKycDownloadUrl, revealCustomerSensitiveData | Y | P `customer.sensitive.view` | P `customer.sensitive.view` | — |
| requestBankDetailChange | Y | Y | — | — |
| recordAgreementAcceptance | Y | Y | — | — |
| listMyAgreements, getMyAgreementDownloadUrl, acceptMyAgreement | — | — | — | Y (own) |
| listSchemeTypes, getSchemeType, getSchemeRules | Y | Y | Y | — |
| createSchemeType, proposeSchemeRules | Y | — | — | — |
| listGroups, getGroup, listGroupTickets, getTicket, listRegulatoryApprovals, getActivationCheck | Y | Y | Y | — |
| createGroup, updateGroup, createGroupDocumentUploadUrl, setGroupAgreement, addRegulatoryApproval, activateGroup | Y | — | — | — |
| assignTicket | Y | Y | — | — |
| recordGroupClosureReconciliation | Y | — | Y | — |
| approveGroupClosure | Y | — | — | — |
| listDues, listOverdueDues, listPayments, getPayment, getReceipt, getReceiptPdf | Y | Y | Y | — |
| recordPayment | Y | Y | Y | — |
| verifyPayment, rejectPaymentEntry | Y | — | Y | — |
| requestPaymentAdjustment | Y | Y | Y | — |
| Cash settlement: preview, create, list | Y | — | Y | — |
| listAuctionRounds, getAuctionRound, listBids, getAuctionMinutes | Y | Y | Y | — |
| scheduleAuctionRound, openAuctionRound, placeBid, closeAuctionRound, markAuctionInterrupted | Y | Y | — | — |
| recordAuctionDecision | Y | — | — | — |
| listPrizes, getPrize, listPrizePaymentRequests, getPrizePaymentRequest | Y | Y | Y | — |
| recordPrePaymentChecks | Y | Y | Y | — |
| preparePrizePaymentRequest | Y | — | Y | — |
| submitPrizePaymentRequest | Y | Y | — | — |
| decidePrizePaymentRequest | Y | P `prize.approve` | P `prize.approve` | — |
| recordPayoutReference, confirmPayoutSettlement, markPayoutFailed | Y | — | Y | — |
| requestPayoutReversal | Y | — | Y | — |
| listApprovalRequests, getApprovalRequest | Y | Y (own and decidable) | Y (own and decidable) | — |
| decideApprovalRequest | Y | P per type (§2.2) | P per type (§2.2) | — |
| Self-service (§6.9) | — | — | — | Y (own) |
| getOwnerDashboard, listActivityLog, listDataAccessLog | Y | — | — | — |
| Statements (scheme, customer, ticket), getGroupMemberLists | Y | Y | — | getMyTicketStatement only |
| Daily collection, cash settlement, outstanding reports | Y | — | Y | — |
| createReportExport, getReportExport | Y | Y (reports they may view) | Y (reports they may view) | — |

Notes on the matrix:
- Collection staff and accountant are one role (REQ-FR-001). `recordPayment` is also open to Manager and Owner, so a payment taken at a branch counter can be recorded by whoever is present; verification stays with Accountant/Owner (BR-015).
- Even with the role allowed, the same-user rules apply: verifier ≠ recorder (Q-58); checker ≠ maker; prize approver ≠ preparer and submitter (BR-014). An Owner who prepared or submitted a request cannot approve it either.
- Screens follow the same matrix: the portal hides menus the user's role or permissions do not allow, but the server check is the control (REQ-NFR-001). Screen IDs (`SCR-###`) are assigned by UX in Stage 9 and will be mapped to these operations there.

---

## 8. Validation summary (field level)

| Field | Rule | Source |
|---|---|---|
| Mobile number | `^\+91[6-9]\d{9}$` (Indian mobile, E.164) | REQ-FR-004, 011 |
| OTP | 6 digits | §2.3 |
| Password | 12–128 characters; not in common-password list | §2.3 |
| IFSC | `^[A-Z]{4}0[A-Z0-9]{6}$` | REQ-FR-004 |
| Bank account number | 9–18 digits | REQ-FR-004 |
| PIN code | 6 digits, first digit 1–9 | REQ-FR-004 |
| Amounts | > 0, 2 decimals, ≤ 99,99,99,99,999.99 | §2.1 |
| Names | 2–120 characters, Unicode letters (English and Tamil script), spaces, `.` `'` `-` | REQ-NFR-015 |
| Reasons | 5–255 characters, required on every reject, reversal, correction, decision, interruption, rule change | REQ-NFR-005 |
| Upload | PDF, JPEG, PNG; ≤ 5 MB | §2.7 |
| Dates | `paidOn` not in the future; `scheduledStart` in the future at scheduling | REQ-FR-020, 028 |

---

## 9. Error code catalogue

User messages are the English text; each code has a Tamil string in `packages/i18n-keys` (REQ-NFR-015). Wording is final once the UX design specification (Stage 9) confirms it.

| Code | HTTP | Meaning | User message (EN) |
|---|---|---|---|
| COMMON_VALIDATION | 422 | One or more fields invalid (`details[]`) | Please correct the highlighted fields. |
| COMMON_NOT_FOUND | 404 | Not found, or not visible to this user | We could not find that record. |
| COMMON_VERSION_CONFLICT | 409 | `If-Match` version is stale | This record was changed by someone else. Reload and try again. |
| COMMON_IDEMPOTENCY_CONFLICT | 409 | Same key, different request | This request was already sent with different details. |
| COMMON_IDEMPOTENCY_KEY_REQUIRED | 400 | Missing `Idempotency-Key` | Something went wrong. Please try again. |
| COMMON_RATE_LIMITED | 429 | Too many requests | Too many attempts. Please wait and try again. |
| COMMON_INTERNAL | 500 | Unexpected error (logged with request id) | Something went wrong. Please try again later. |
| AUTH_UNAUTHENTICATED | 401 | No or invalid access token | Please sign in again. |
| AUTH_PERMISSION_DENIED | 403 | Role or permission does not allow it | You do not have permission to do this. |
| AUTH_INVALID_CREDENTIALS | 401 | Wrong login ID or password | The login ID or password is incorrect. |
| AUTH_ACCOUNT_LOCKED | 423 | Too many failed sign-ins | Your account is locked. Try again after {minutes} minutes. |
| AUTH_ACCOUNT_DEACTIVATED | 403 | Staff user deactivated | Your account is not active. Contact the owner. |
| AUTH_PASSWORD_POLICY | 422 | Password too short or too common | Choose a password of at least 12 characters that is not commonly used. |
| AUTH_PASSWORD_CHANGE_REQUIRED | 403 | Temporary password must be changed first | Please set a new password to continue. |
| AUTH_OTP_INVALID | 401 | Wrong OTP | The OTP is incorrect. |
| AUTH_OTP_EXPIRED | 401 | OTP expired | The OTP has expired. Request a new one. |
| AUTH_OTP_LOCKED | 401 | Too many wrong OTPs | Too many wrong attempts. Request a new OTP. |
| AUTH_RATE_LIMITED | 429 | OTP send limit reached | Too many OTP requests. Please wait and try again. |
| AUTH_SESSION_EXPIRED | 401 | Refresh token expired or idle timeout | Your session has expired. Please sign in again. |
| AUTH_SESSION_REVOKED | 401 | Session revoked (logout, reuse, deactivation) | Your session has ended. Please sign in again. |
| STAFF_MOBILE_EXISTS | 409 | Login ID already used | A staff user with this mobile number already exists. |
| STAFF_LAST_OWNER | 409 | Would leave no active owner | At least one active owner is required. |
| STAFF_PERMISSION_INVALID | 422 | Unknown permission | One of the selected permissions is not valid. |
| SETTINGS_RECEIPT_NUMBER_BACKWARDS | 422 | Next number lower than current | The next receipt number cannot be lower than the current one. |
| SETTINGS_RECEIPT_SERIES_NOT_SET | 409 | No active receipt series | Set up receipt numbering in Settings before verifying payments. |
| FILE_TYPE_NOT_ALLOWED | 422 | Content type not allowed | Upload a PDF, JPEG or PNG file. |
| FILE_TOO_LARGE | 422 | Over 5 MB | The file must be 5 MB or smaller. |
| FILE_NOT_UPLOADED | 422 | Object key not found in storage | The file upload did not complete. Please upload again. |
| CUST_MOBILE_EXISTS | 409 | Customer mobile already registered | A customer with this mobile number already exists. |
| CUST_ID_DOC_EXISTS | 409 | ID number already registered | A customer with this identity document already exists. |
| CUST_KYC_NOT_VERIFIED | 422 | No verified identity document | Verify at least one identity document before approving. |
| CUST_ALREADY_APPROVED | 409 | Customer already approved | This customer is already approved. |
| AGREEMENT_ALREADY_ACCEPTED | 409 | Acceptance exists for the ticket | The agreement for this ticket is already accepted. |
| GROUP_AGREEMENT_MISSING | 422 | Group has no agreement file | Upload the group agreement first. |
| SCHEME_NAME_EXISTS | 409 | Duplicate scheme type name | A scheme type with this name already exists. |
| SCHEME_VALUES_INCONSISTENT | 422 | Installment × tickets ≠ chit value | Installment × number of tickets must equal the chit value. |
| SCHEME_RULE_INVALID | 422 | A rule value is out of range | One or more rule values are not valid. |
| SCHEME_NOT_ACTIVE | 422 | Scheme retired or has no active rules | This scheme type cannot be used for a new group. |
| GROUP_NOT_DRAFT | 409 | Change allowed only in draft | This group is already active; it cannot be changed. |
| GROUP_NOT_ACTIVE | 409 | Group not active | This group is not active. |
| GROUP_CUSTOMER_NOT_APPROVED | 422 | Customer not approved | The customer must be approved before joining a group. |
| GROUP_MEMBER_LIMIT_REACHED | 422 | Member limit reached | This group is full. |
| GROUP_MULTIPLE_TICKETS_NOT_ALLOWED | 422 | Scheme forbids second ticket | This scheme allows only one ticket per customer in a group. |
| GROUP_TICKET_NUMBER_TAKEN | 409 | Ticket number used | This ticket number is already assigned. |
| GROUP_ACTIVATION_BLOCKED | 422 | Activation checks failed (`details[]` lists items) | The group cannot be activated yet: {missing items}. |
| GROUP_NOT_COMPLETED | 409 | Closure before all rounds done | All rounds must be completed before closure. |
| GROUP_CLOSURE_INCOMPLETE | 422 | Reconciliation or recovery not recorded | Record the final reconciliation and recovery before closing. |
| COLL_DUE_NOT_OPEN | 422 | Due already paid | This due is already paid. |
| COLL_AMOUNT_EXCEEDS_OUTSTANDING | 422 | Amount above balance (SA assumption, §14) | The amount is more than the outstanding balance of {amount}. |
| COLL_BANK_REFERENCE_REQUIRED | 422 | Bank transfer without reference | Enter the bank transaction reference. |
| COLL_DUPLICATE_BANK_REFERENCE | 409 | Reference already used | This bank reference is already recorded. |
| COLL_PAYMENT_NOT_PENDING | 409 | Payment not awaiting verification | This payment is not awaiting verification. |
| COLL_PAYMENT_NOT_VERIFIED | 409 | Adjustment on unverified payment | Only verified payments can be reversed or corrected. |
| COLL_SELF_VERIFICATION | 403 | Verifier recorded it (Q-58) | You cannot verify a payment you recorded. |
| COLL_SETTLEMENT_EXISTS | 409 | Settlement for user and date exists | Cash for this user and date is already settled. |
| COLL_SETTLEMENT_NOTE_REQUIRED | 422 | Difference without note | Explain the difference between counted and recorded cash. |
| AUCTION_ROUND_EXISTS | 409 | Live round already exists | This group already has an auction round scheduled or open. |
| AUCTION_SCHEDULE_INVALID | 422 | Start/end invalid | Check the auction start and end times. |
| AUCTION_NO_ELIGIBLE_TICKETS | 422 | No eligible tickets | There are no eligible tickets for an auction. |
| AUCTION_NOT_STARTED | 409 | Before scheduled start | The auction cannot be opened before its start time. |
| AUCTION_INVALID_STATE | 409 | Action not allowed in this state | This action is not allowed at the current auction stage. |
| AUCTION_NOT_OPEN | 409 | Round not open | The auction is not open. |
| AUCTION_WINDOW_CLOSED | 422 | After scheduled end | The auction time is over. |
| AUCTION_TICKET_NOT_ELIGIBLE | 422 | Prized, inactive, overdue-barred or other group | This ticket is not eligible to bid: {reason}. |
| AUCTION_BID_OUT_OF_RANGE | 422 | Outside min/max | The amount must be between {min} and {max}. |
| AUCTION_BID_NOT_LOWER | 422 | Not below current lowest | The amount must be lower than {current}. |
| AUCTION_DIVIDEND_NEGATIVE | 422 | Discount below commission | The winning amount leaves a discount smaller than the commission. Check the bid limits. |
| AUCTION_DECISION_REASON_REQUIRED | 422 | Decision without reason | Enter the reason for your decision. |
| PRIZE_REQUEST_EXISTS | 409 | Live request exists | A payment request for this prize is already in progress. |
| PRIZE_ALREADY_PAID | 409 | Prize paid | This prize is already paid. |
| PRIZE_CHECKS_INCOMPLETE | 422 | Pre-payment checks missing | Record all pre-payment checks before submitting. |
| PRIZE_SECURITY_DOCS_MISMATCH | 422 | Required security documents not linked | Attach the security documents this scheme requires. |
| PRIZE_INVALID_STATE | 409 | Wrong state for the action | This action is not allowed at the current payment stage. |
| PRIZE_NOT_APPROVED | 409 | Payout before approval | The payment request must be approved first. |
| PRIZE_PAYOUT_IN_PROGRESS | 409 | Live payout exists | A payout for this prize is already recorded. |
| PRIZE_DUPLICATE_BANK_REFERENCE | 409 | Reference used | This bank reference is already recorded. |
| PRIZE_AMOUNT_MISMATCH | 422 | Payout ≠ approved amount | The payout amount must equal the approved amount. |
| APPROVAL_SELF_DECISION | 403 | Maker/preparer/submitter deciding | You cannot approve a request you made, prepared or submitted. |
| APPROVAL_REASON_REQUIRED | 422 | Reject without reason | Enter a reason for rejecting. |
| APPROVAL_ALREADY_PENDING | 409 | Pending request exists | A change for this record is already waiting for approval. |
| APPROVAL_NOT_PENDING | 409 | Already decided | This request has already been decided. |
| APPROVAL_TYPE_NOT_HERE | 422 | Prize payment decided elsewhere | Decide prize payments from the prize payment screen. |

---

## 10. NFR realisation (LLD level)

| REQ-NFR | Where in this LLD | Status |
|---|---|---|
| 001 Access control | §2.2, §7; startup check for handlers without metadata; authorization tests per operation | Designed |
| 002 Authentication | §2.3, §5.1, §5.2 | Designed; staff method pending client confirmation in Q-47(3) |
| 003 Encryption | §2.7; TLS and KMS per HLD §6.3 | Designed |
| 004 Data protection | §2.6, §2.7, ENT-033 | Designed |
| 005 Auditability | §2.5, §2.6, insert-only triggers (§3.3) | Designed |
| 006 Maker-checker | §2.4, §5.6 | Designed |
| 007 Backup and recovery | HLD §7 (RDS PITR, S3 versioning) | Values pending Q-47(1) |
| 008 Retention | No hard deletes; archival job not specified | Pending Q-47(1) |
| 009 Compliance | Rule configuration with no defaults; activation checks; immutable minutes, bids, ledger | Designed; legal check Q-47(2) |
| 011 Custody of funds | §4.6 rule 7 | Designed |
| 012 Auction fairness | §4.5 rule 3, §5.4 (row lock, server clock) | Designed |
| 013 Configurability | ENT-013, ENT-014 | Designed; value shapes confirmed (Q-58) |
| 014 Platforms | §1 | Browser list pending Q-47(4) |
| 015 Localisation | §2.1, §2.8, §9 | Designed |
| 016 Capacity | Indexes in §3.2; capacity test data in §3.3 | Response-time target pending Q-47(4) |
| 018 Tenancy | ENT-011 single row; no tenant key | Designed |
| 019 Channels | §2.8 | Designed; provider pending Q-50 |

---

## 11. Configuration

Placeholders only; real values live in AWS Secrets Manager or the ECS task definition (HLD §6.4). These rows feed `.env.example`.

### 11.1 API and worker (`apps/api`)

| Variable | Purpose | Example (placeholder) |
|---|---|---|
| NODE_ENV | Runtime mode | `development` |
| APP_MODE | `api` or `worker` entry point | `api` |
| PORT | HTTP port | `3000` |
| API_BASE_PATH | Route prefix | `/api/v1` |
| CORS_ALLOWED_ORIGINS | Portal origin(s) | `https://portal.example.invalid` |
| DATABASE_URL | PostgreSQL connection (secret) | `postgres://app_user:<secret>@localhost:5432/cfm` |
| DATABASE_POOL_MAX | Connection pool size | `10` |
| DATABASE_SSL | TLS to RDS | `true` |
| JWT_PRIVATE_KEY | ES256 signing key, PEM (secret) | `<from-secrets-manager>` |
| JWT_PUBLIC_KEY | ES256 verify key, PEM | `<from-secrets-manager>` |
| JWT_ACCESS_TTL_SECONDS | Access token lifetime | `900` |
| STAFF_REFRESH_IDLE_MINUTES | Staff idle timeout | `30` |
| STAFF_REFRESH_ABSOLUTE_HOURS | Staff session lifetime | `12` |
| CUSTOMER_REFRESH_TTL_DAYS | Customer refresh lifetime | `30` |
| REFRESH_COOKIE_DOMAIN | Cookie domain for the staff refresh token | `portal.example.invalid` |
| PASSWORD_MIN_LENGTH | Staff password minimum | `12` |
| LOGIN_MAX_FAILURES | Failures before lock | `5` |
| LOGIN_LOCK_MINUTES | Lock duration | `15` |
| OTP_TTL_SECONDS | OTP validity | `300` |
| OTP_MAX_ATTEMPTS | Wrong tries per OTP | `5` |
| OTP_SENDS_PER_NUMBER_15M | Send limit per number | `3` |
| OTP_SENDS_PER_IP_15M | Send limit per IP | `10` |
| OTP_HMAC_PEPPER | OTP hashing pepper (secret) | `<from-secrets-manager>` |
| PII_HMAC_KEY | Keyed hash for bank and ID numbers (secret) | `<from-secrets-manager>` |
| KMS_DATA_KEY_ARN | KMS key for envelope encryption | `arn:aws:kms:ap-south-1:000000000000:key/<id>` |
| AWS_REGION | AWS region | `ap-south-1` |
| S3_FILES_BUCKET | KYC, agreements, regulatory, logo | `cfm-dev-files` |
| S3_EXPORTS_BUCKET | Report exports and receipt PDFs | `cfm-dev-exports` |
| PRESIGNED_URL_TTL_SECONDS | Upload and download URL life | `300` |
| UPLOAD_MAX_BYTES | Upload size limit | `5242880` |
| SMS_PROVIDER | Adapter name (`log` until Q-50) | `log` |
| SMS_API_BASE_URL | Provider endpoint | `https://sms.example.invalid` |
| SMS_API_KEY | Provider key (secret) | `<from-secrets-manager>` |
| SMS_DLT_ENTITY_ID | DLT principal entity id | `<dlt-entity-id>` |
| SMS_SENDER_ID | DLT sender header | `XXXXXX` |
| FCM_PROJECT_ID | Firebase project | `<firebase-project-id>` |
| FCM_SERVICE_ACCOUNT_JSON | FCM HTTP v1 credentials (secret) | `<from-secrets-manager>` |
| OUTBOX_POLL_INTERVAL_MS | Dispatcher interval | `5000` |
| OUTBOX_BATCH_SIZE | Rows per poll | `50` |
| OUTBOX_MAX_ATTEMPTS | Retries before FAILED | `5` |
| DUE_REMINDER_LEAD_DAYS | Reminder lead time — **no value until Q-54 is answered**; job does not run while unset | `` |
| BUSINESS_TIMEZONE | Calendar for dates and jobs | `Asia/Kolkata` |
| IDEMPOTENCY_TTL_HOURS | Idempotency key window | `24` |
| LOG_LEVEL | Logger level | `info` |

### 11.2 Web portal (`apps/web`, build-time, no secrets)

| Variable | Purpose | Example (placeholder) |
|---|---|---|
| VITE_API_BASE_URL | API base URL | `https://api.example.invalid/api/v1` |
| VITE_DEFAULT_LANGUAGE | Initial language | `en` |
| VITE_IDLE_WARNING_MINUTES | Warn before staff idle timeout | `25` |

### 11.3 Mobile app (`apps/mobile`, build config, no secrets)

| Variable | Purpose | Example (placeholder) |
|---|---|---|
| API_BASE_URL | API base URL per flavour (dev, staging, prod) | `https://api.example.invalid/api/v1` |
| FIREBASE_CONFIG | `google-services.json` / `GoogleService-Info.plist` per flavour (not committed) | `<per-environment file>` |
| DEFAULT_LANGUAGE | Initial language | `en` |

---

## 12. Traceability: requirements to design

| REQ | Entities | Key operations | Journey |
|---|---|---|---|
| REQ-FR-001 | ENT-001, 002 | §7 matrix, PolicyGuard | J1–J6 |
| REQ-FR-002 | ENT-001, 002 | createStaffUser, updateStaffUser, deactivateStaffUser, setStaffPermissions | J6 |
| REQ-FR-003 | ENT-011, 012 | updateCompanySettings, updateReceiptSeries | J6 |
| REQ-FR-004 | ENT-003, 004, 005 | createCustomer, updateCustomer | J1 |
| REQ-FR-005 | ENT-006 | createKycUploadUrl, addKycDocument, setKycVerification | J1 |
| REQ-FR-006 | ENT-003 | approveCustomer | J1 |
| REQ-FR-007 | ENT-007 | acceptMyAgreement, recordAgreementAcceptance | J1 |
| REQ-FR-008 | ENT-003 | createCustomer | J1 |
| REQ-FR-009 | ENT-014, 017 | assignTicket | J1 |
| REQ-FR-010 | ENT-017 | getTicket, listGroupTickets | J3 |
| REQ-FR-011 | ENT-008, 009 | customerRequestOtp, customerVerifyOtp, /me/* | J5 |
| REQ-FR-012 | ENT-013 | createSchemeType | J1 |
| REQ-FR-013 | ENT-015 | createGroup, updateGroup | J1 |
| REQ-FR-014 | ENT-015 | group-scoped queries and locks | J1–J4 |
| REQ-FR-015 | ENT-014 | proposeSchemeRules, decideApprovalRequest | J1 |
| REQ-FR-016 | ENT-017 | assignTicket | J1 |
| REQ-FR-017 | ENT-015, 016, 007 | getActivationCheck, activateGroup, addRegulatoryApproval | J1 |
| REQ-FR-018 | ENT-018, 030 | GenerateDuesJob, listDues | J2 |
| REQ-FR-020 | ENT-019 | recordPayment | J2 |
| REQ-FR-021 | ENT-019, 020 | verifyPayment, getReceipt | J2 |
| REQ-FR-022 | ENT-018, 030 | listDues, getTicketStatement | J2 |
| REQ-FR-023 | ENT-014, 018 | OverdueJob | J2 |
| REQ-FR-024 | ENT-019 | recordPayment (idempotency, unique reference) | J2 |
| REQ-FR-025 | ENT-019, 030, 031 | requestPaymentAdjustment, decideApprovalRequest | J2 |
| REQ-FR-026 | ENT-021 | getCashSettlementPreview, createCashSettlement | J2 |
| REQ-FR-028 | ENT-022 | scheduleAuctionRound, openAuctionRound | J3 |
| REQ-FR-029 | ENT-017 | placeBid (eligibility) | J3 |
| REQ-FR-030 (WEB) | ENT-022 | getAuctionRound | J3 |
| REQ-FR-032 | ENT-023 | placeBid | J3 |
| REQ-FR-033 | ENT-022 | closeAuctionRound | J3 |
| REQ-FR-034 | ENT-017, 026 | closeAuctionRound, recordAuctionDecision (unique prize per ticket) | J3 |
| REQ-FR-035 | ENT-022, 024 | markAuctionInterrupted, recordAuctionDecision | J3 |
| REQ-FR-036 | ENT-023, 024 | listBids, getAuctionMinutes | J3 |
| REQ-FR-037 | ENT-025a | closeAuctionRound | J3 |
| REQ-FR-038 | ENT-025b, 018 | DividendCreditJob, getMyTicket | J3, J5 |
| REQ-FR-039 | ENT-017, 026 | closeAuctionRound | J3 |
| REQ-FR-040 | ENT-026 | getPrize, listMyPrizes | J4, J5 |
| REQ-FR-041 | ENT-028 | recordPrePaymentChecks, submitPrizePaymentRequest | J4 |
| REQ-FR-042 | ENT-027, 031 | preparePrizePaymentRequest, submitPrizePaymentRequest, decidePrizePaymentRequest | J4 |
| REQ-FR-043 | ENT-029 | recordPayoutReference, confirmPayoutSettlement | J4 |
| REQ-FR-044 | ENT-027, 029 | markPayoutFailed, requestPayoutReversal | J4 |
| REQ-FR-045 | ENT-015, 018, 022 | CycleProgressionService, GenerateDuesJob | J4 |
| REQ-FR-046 | ENT-037 | recordGroupClosureReconciliation, approveGroupClosure | J4 |
| REQ-FR-047 – 053 | ENT-034, 035, 010 | NotificationService events (§2.8) | J2–J4 |
| REQ-FR-054 | — | §6.9 self-service | J5 |
| REQ-FR-056 | — | getOwnerDashboard | J6 |
| REQ-FR-058 | — | get*Statement, getMyTicketStatement | J5, J6 |
| REQ-FR-059 | ENT-017 | getGroupMemberLists | J6 |
| REQ-FR-060 | ENT-019, 021 | daily reports | J6 |
| REQ-FR-062 | ENT-036 | createReportExport, getReportExport | J6 |
| REQ-FR-063 | ENT-032 | listActivityLog | J6 |
| REQ-FR-064 | ENT-023 | placeBid | J3 |

All 58 Increment 1 functional requirements are mapped (REQ-FR-001 – 064, less the six whole Increment 2 items; REQ-FR-030 counted for its web part). Increment 2 requirements (REQ-FR-019, 027, 030 MOB, 031, 055, 057, 061) are intentionally not mapped.

---

## 13. Verification plan for this design

| Check | How | Result in this version |
|---|---|---|
| Every Increment 1 REQ maps to an entity or operation | §12 | Done: 58 of 58 |
| Every journey step J1–J6 has its operations | §6 journey column | Done; `FLOW-###` IDs added when `application-flow.md` exists |
| No Increment 2 operation or entity | Review of §3 and §6 | Done |
| OpenAPI contract validates | Generate `openapi.yaml` from §6 after approval and run `npx @redocly/cli lint docs/roles/sa/architecture/openapi.yaml` | **Not run** — no YAML file exists in this version (single-file portal output). To be run and quoted before Stage 7 hand-off to DEV |
| Consistent with HLD v0.1 | Modules, ADR-001 – 009, sequences 4.2 – 4.5 kept | Done, with the deviations below |

**Deviations from or additions to HLD v0.1** (none changes scope; SEC and OPS should note them):

| Item | Change | Record |
|---|---|---|
| ADR-006 | Staff sign-in decided as password only (HLD left it open) | Update ADR-006; client confirmation via Q-47(3) |
| ADR-010 (new, proposed) | Money as `numeric(14,2)` strings in JSON, decimal arithmetic only | To be written with this LLD |
| ADR-011 (new, proposed) | Idempotency keys on all money and bid operations | To be written with this LLD |
| HLD §4.1 "auction reminders" job | Not designed as a separate job: the scheduling notification (AC-059) covers REQ-FR-050; a later reminder would need a lead time nobody has given | Noted; raise with Q-54 if the client wants one |

---

## 14. Open questions and assumptions

| ID | Item | Affects | Blocking? | Status |
|---|---|---|---|---|
| **Q-58** | Scheme-rule value shapes: bid-limit basis; late-penalty method; dividend allocation and credit-timing options; owner decision options for held rounds; prize adjustments; verifier ≠ recorder; dividend rounding; company profile fields. Answer: bid-limit basis and penalty method chosen per scheme (`bid_limit_basis`, `late_penalty_method`); equal share per ticket with the credit cycle chosen by the owner (`dividend_credit_cycle_offset`); SA provisional design accepted for the five edge rules | ENT-011, ENT-014, ENT-019, ENT-025a, ENT-026; placeBid, recordAuctionDecision, preparePrizePaymentRequest, verifyPayment | No | Answered — BA, 2026-12-12; applied in v0.2 |
| Q-47(1) | Uptime, backup, RPO/RTO, retention period | Archival job; RDS and S3 settings | Yes for REQ-NFR-007/008 | Open — to BA |
| Q-47(2) | Pre-launch legal validator | Launch only | No (design) | Open — to BA |
| Q-47(3) | Staff sign-in method. **Designed as password only (SA decision); a different answer means a new LLD version** | §2.3, §5.1 | No | Open — to BA |
| Q-47(4) | Supported browsers, response-time target | Performance test pass marks | No | Open — to BA |
| Q-50 | SMS provider and DLT owner; Firebase, Apple, Google, AWS account owners | SmsProvider adapter, ENT-035 DLT ids, store builds | Yes for go-live | Open — to BA |
| Q-52 | Increment 2 design approach | Increment 2 only | No (Increment 1) | Open — SA |
| Q-54 | Reminder lead time, and whether per scheme | DueReminderJob, `DUE_REMINDER_LEAD_DAYS` | No (job stays off until answered) | Open — to BA |
| A-003 | Prized tickets keep paying until closure; defaults recovered at closure | §4.3 rule 9 | No | Pending client acceptance |
| Assumption | `rejectPaymentEntry` exists so a wrong entry can be closed before verification; it posts nothing | §4.4 rule 4 | No | SA assumption — confirm in PM/CLIENT review |
| Assumption | `recordPayment` is open to Manager and Owner as well as Accountant | §7 | No | SA assumption — confirm in PM/CLIENT review |
| Assumption | No overpayment beyond a due's outstanding balance (not covered by Q-58) | §4.4 rule 2 | No | SA assumption — confirm in PM/CLIENT review |

---

## 15. Revision history

| Version | Date | Author | Change | Reason |
|---|---|---|---|---|
| v0.1 | 2026-12-12 | SA | First version: Increment 1 module design, 39 entities (ENT-001 – 038, with ENT-025 split a/b), 117 operations, roles matrix, error catalogue, configuration | Stage 6 |
| v0.2 | 2026-12-12 | SA | Q-58 answered: provisional markers removed, Q-58 closed in §14, rule fields confirmed in §3.2; overpayment kept as a separate SA assumption. No change to entities or operations | Q-58 |
