# High Level Design (HLD)

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | SA |
| Reviewers (roles) | SEC (security architecture), OPS (deployment topology) |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | — (first version) |
| Inputs | Requirement Register v0.2 (Stage 1, approved in portal); Understanding Document v0.1 (Stage 2, approved in portal) |

> Owner: SA · Skill: `hld-generation` · Gate: G3 (Stage 3) · Save as `docs/roles/sa/architecture/hld.md`

**Scope of this design: MVP only.** It covers every requirement the Requirement Register tags *MVP*. The *Later* items (REQ-FR-019, 027, 030 mobile part, 031, 055, 057, 061) remain in the client's scope but are **not designed here**, and no component is added for them. §2.1 records which module would take each one when it is brought in through a CR.

**Fixed technology choices for this project (decided by the SA in this session):**
- **Database:** PostgreSQL (ADR-001)
- **Hosting:** AWS, Mumbai region `ap-south-1` (ADR-002)
- **Stack:** React web portal, NestJS API, Kotlin Multiplatform mobile app (POD base standards)

---

## 1. Context

### 1.1 System context

```mermaid
architecture-beta
    group people(internet)[Users]
    service staff(internet)[Owner Manager Accountant] in people
    service customer(internet)[Customer] in people

    group cfm(cloud)[Chit Fund Management System]
    service portal(internet)[Web portal] in cfm
    service app(internet)[Customer mobile app] in cfm
    service api(server)[Backend API] in cfm
    service db(database)[PostgreSQL] in cfm
    service files(disk)[KYC document store] in cfm

    group ext(cloud)[External services]
    service sms(server)[SMS provider DLT] in ext
    service push(server)[FCM and APNs push] in ext

    staff:R --> L:portal
    customer:R --> L:app
    portal:R --> L:api
    app:B --> T:api
    api:R --> L:db
    api:B --> T:files
    api:R --> L:sms
    api:B --> T:push
```

**Actors** (REQ-FR-001): Chit fund owner, Manager, Collection staff/Accountant (all on the web portal), and Customer/Subscriber (on the mobile app). "Prize payment approver" is a permission the owner grants, not a separate actor (REQ-FR-002, Q-45).

**External systems — only those named in the scope:**
- **SMS provider**: OTP for customer sign-in, plus customer notifications (REQ-FR-011, REQ-FR-047–053, REQ-NFR-019).
- **Push services**: Firebase Cloud Messaging for Android, and APNs for iOS through FCM (REQ-NFR-019).

**Not integrated, by scope (Q-42, Q-46):** no payment gateway, no payout API, no e-KYC service and no bank-statement feed. Money moves through the business's own bank account outside the system, and staff **record** it (REQ-NFR-011).

---

## 2. Modules

### 2.1 Logical architecture

The backend is a **modular monolith**: one NestJS application with one module per business capability, plus a background worker that runs the same codebase in worker mode (ADR-003, ADR-004). Modules call each other only through their public service interfaces; they never reach into another module's tables.

```mermaid
architecture-beta
    group clients(internet)[Clients]
    service web(internet)[React web portal] in clients
    service mob(internet)[KMP mobile app] in clients

    group backend(cloud)[NestJS modular monolith]
    service gw(server)[API layer auth RBAC i18n] in backend
    service core(server)[Business modules M1 to M8] in backend
    service shared(server)[Shared approval audit ledger] in backend
    service worker(server)[Worker jobs and outbox] in backend

    group data(cloud)[Data]
    service pg(database)[PostgreSQL] in data
    service s3(disk)[S3 KYC and exports] in data

    group ext(cloud)[External]
    service sms(server)[SMS provider] in ext
    service push(server)[FCM APNs] in ext

    web:R --> L:gw
    mob:R --> L:gw
    gw:R --> L:core
    core:B --> T:shared
    core:R --> L:pg
    shared:R --> L:pg
    worker:T --> B:pg
    core:B --> T:s3
    worker:R --> L:sms
    worker:B --> T:push
```

### 2.2 Module responsibilities

| Module | Responsibility | Scope items / REQ | Apps involved |
|---|---|---|---|
| **M1 Identity, access & settings** | Customer OTP sign-in; staff sign-in (method pending Q-47(3)); sessions and tokens; the four roles plus grantable permissions (e.g. prize approval); staff user management; company profile and receipt-number series. | REQ-FR-001, 002, 003, 011; REQ-NFR-001, 002, 018 | WEB, MOB, API |
| **M2 Customers & KYC** | Customer registration; identity, bank and nominee details; KYC document upload with manual verification flags; Manager approval; unique customer ID; agreement acceptance with timestamp. Bank-detail changes go through maker-checker. | REQ-FR-004, 005, 006, 007, 008; REQ-NFR-003, 004, 006 | WEB, MOB (agreement acceptance, view), API |
| **M3 Schemes & groups** | Scheme types and per-scheme rule configuration with no built-in defaults (rule changes need maker-checker); groups; membership and tickets (several per customer where allowed); per-ticket eligibility state; activation checks (membership, agreements, TN regulatory approval record); group closure checks. | REQ-FR-009, 010, 012, 013, 014, 015, 016, 017, 046; REQ-NFR-006, 013 | WEB, API |
| **M4 Collections** | Dues generated per active ticket per cycle; staff record cash and bank-transfer payments; accountant verification, then the receipt is issued; status tracking (paid, pending, overdue, partial); late-payment rules; duplicate prevention; maker-checker reversals and corrections; daily cash settlement. | REQ-FR-018, 020, 021, 022, 023, 024, 025, 026 | WEB, MOB (view), API, Worker |
| **M5 Auctions & dividends** | Round scheduling; auction screen data; staff-entered bids validated on the server using server time; lowest valid bid wins at close; no ticket wins twice; ties, no bids and interruptions held for an owner decision; bid log and minutes; discount, commission and dividend calculation; dividend credited against installments where the scheme allows. | REQ-FR-010, 028, 029, 030 (WEB), 032, 033, 034, 035, 036, 037, 038, 039, 064; REQ-NFR-012 | WEB, MOB (results view), API |
| **M6 Prize payments & cycle** | Prize statement; pre-payment check record; three-step request (prepare, submit, approve or reject) with segregation of duties; manual payout record (bank reference plus settlement confirmation); pending, failed and reversed tracking with double-payout block; cycle progression to group completion. | REQ-FR-040, 041, 042, 043, 044, 045; REQ-NFR-006, 011 | WEB, MOB (status view), API |
| **M7 Notifications & self-service** | Notification templates (EN/TA); transactional outbox; SMS and push dispatch through the worker; device token registration; customer self-service read APIs (agreements, payments, dividends, dues, auction history, statements). | REQ-FR-047–054; REQ-NFR-015, 019 | MOB, API, Worker |
| **M8 Reports & audit** | Owner dashboard; scheme, customer and ticket statements; prized and non-prized lists; daily collection, cash settlement and outstanding reports; Excel and PDF export; activity log viewer. | REQ-FR-056, 058, 059, 060, 062, 063; REQ-NFR-005 | WEB, MOB (statements), API, Worker (large exports) |
| **Shared kernel** (not a business module) | **Approval service** (generic maker-checker); **audit service** (append-only activity and data-access log); **ledger** (append-only financial postings); **i18n** (EN/TA); **file service** (S3 pre-signed URLs). | REQ-NFR-004, 005, 006, 015 | API |

**Where each *Later* item would go** (nothing is built for these now): REQ-FR-019 → M4 plus a payment-gateway integration (new ADR and CR); REQ-FR-027, 061 → M4/M8; REQ-FR-030 (MOB), 031 → M5 plus a real-time channel (new ADR); REQ-FR-055 → M7; REQ-FR-057 → M8.

### 2.3 Conceptual domain model

Entity names and relationships only. Attributes, keys and `ENT-###` IDs belong in the LLD (`database-design.md`).

```mermaid
erDiagram
    SCHEME_TYPE ||--|| SCHEME_RULE_SET : "configured by"
    SCHEME_TYPE ||--o{ CHIT_GROUP : "has"
    CHIT_GROUP ||--o{ TICKET : "has"
    CUSTOMER ||--o{ TICKET : "holds"
    CUSTOMER ||--o{ KYC_DOCUMENT : "uploads"
    CUSTOMER ||--o{ AGREEMENT_ACCEPTANCE : "accepts"
    CHIT_GROUP ||--o{ AUCTION_ROUND : "runs"
    AUCTION_ROUND ||--o{ BID : "records"
    TICKET ||--o{ BID : "places"
    AUCTION_ROUND ||--o| PRIZE : "awards"
    PRIZE ||--o| PRIZE_PAYMENT_REQUEST : "paid through"
    TICKET ||--o{ INSTALLMENT_DUE : "owes"
    INSTALLMENT_DUE ||--o{ PAYMENT : "settled by"
    PAYMENT ||--o| RECEIPT : "issues"
    LEDGER_ENTRY }o--|| TICKET : "posts to"
    APPROVAL_REQUEST }o--|| STAFF_USER : "made and checked by"
```

---

## 3. Integrations

| System | Purpose | Protocol / auth | REQ | Owner of credentials |
|---|---|---|---|---|
| **SMS provider** (India, DLT-compliant; vendor not chosen) | OTP for customer sign-in; reminders, overdue notices, receipts, auction invitations, bid confirmations, results and payout updates. | HTTPS REST API, called from the worker only; API key held in AWS Secrets Manager. Every message uses a DLT-registered sender header and template ID. Behind an `SmsProvider` adapter interface (ADR-007). | REQ-FR-011, 047–053; REQ-NFR-002, 019 | Pending **Q-50**: who registers on DLT and holds the provider account |
| **Firebase Cloud Messaging** (Android, and iOS through APNs) | Push notifications to the customer app. | HTTPS (FCM HTTP v1) using a Google service-account key in Secrets Manager; APNs auth key uploaded to Firebase. The app registers device tokens with M7. | REQ-FR-047–053; REQ-NFR-019 | Pending **Q-50**: Firebase project, Apple Developer and Google Play account ownership |
| **Business bank account** | *Not an integration.* Collections and payouts happen outside the system; staff record references. | — | REQ-NFR-011; REQ-FR-020, 043 | — |

---

## 4. Data flow

### 4.1 Overview
- **Web portal → API:** HTTPS JSON over the public load balancer. All business logic and validation run in the API; the portal is a static single-page app served from CloudFront.
- **Mobile app → API:** the same API with customer-scoped endpoints. Customers can only **read** their own data, plus accept agreements and register devices (REQ-FR-011).
- **API → PostgreSQL:** every state change runs in one database transaction. Notifications are written to an **outbox table in the same transaction** (ADR-005), so a notification is never sent for a change that was rolled back.
- **Worker → SMS/push:** the worker reads the outbox, sends, and records delivery status with retries and backoff.
- **API ↔ S3:** KYC documents and generated exports are uploaded and downloaded through short-lived pre-signed URLs; the bytes never pass through the API.
- **Scheduled jobs (worker):** dues generation per cycle, pre-due reminders, overdue marking with late-payment rules, and auction reminders (REQ-FR-018, 023, 047, 048, 050).

### 4.2 Customer OTP sign-in (REQ-FR-011, REQ-NFR-002)

```mermaid
sequenceDiagram
    actor C as Customer
    participant App as Mobile app
    participant API as API M1
    participant DB as PostgreSQL
    participant W as Worker
    participant SMS as SMS provider
    C->>App: Enter registered mobile number
    App->>API: Request OTP
    API->>DB: Store hashed OTP with expiry and attempt count, write outbox row
    API-->>App: OTP sent, generic reply even if number unknown
    W->>DB: Read outbox
    W->>SMS: Send OTP via DLT template
    C->>App: Enter OTP
    App->>API: Verify OTP
    API->>DB: Check hash, expiry, attempts, approved customer
    API-->>App: Access token and rotating refresh token
```

### 4.3 Record a collection and issue a receipt (REQ-FR-020, 021, 024, 049)

```mermaid
sequenceDiagram
    actor S as Collection staff
    actor A as Accountant
    participant API as API M4
    participant DB as PostgreSQL
    participant W as Worker
    S->>API: Record cash or bank-transfer payment with idempotency key
    API->>DB: Insert payment Pending verification, unique key blocks a duplicate
    API-->>S: Recorded, awaiting verification
    A->>API: Verify entry
    API->>DB: One transaction: ledger posting, due status update, next receipt number, outbox row
    API-->>A: Receipt issued
    W->>DB: Read outbox
    W-->>W: Send receipt by SMS and push
```

### 4.4 Staff-entered auction (REQ-FR-064, 032, 033, 035, 037; REQ-NFR-012)

```mermaid
sequenceDiagram
    actor M as Manager
    participant API as API M5
    participant DB as PostgreSQL
    actor O as Owner
    M->>API: Open round
    loop Each bid called at the physical auction
        M->>API: Ticket and requested prize amount
        API->>DB: Lock round row, check eligibility, limits, server time window, lower than current lowest
        API-->>M: Accepted with server timestamp, or rejected with reason
    end
    M->>API: Close round
    alt Single lowest valid bid
        API->>DB: Mark ticket prized, compute discount, commission, dividend per ticket
    else Tie, no bid or interrupted
        API->>DB: Hold result as Pending owner decision
        O->>API: Record decision and reason in minutes
    end
    API->>DB: Write outbox rows for result notifications
```

### 4.5 Prize payment (REQ-FR-041–044; BR-014)

```mermaid
sequenceDiagram
    actor Acc as Accountant
    actor M as Manager
    actor Ap as Owner or delegate
    participant API as API M6
    participant DB as PostgreSQL
    Acc->>API: Record pre-payment checks and prepare request
    M->>API: Submit request
    Ap->>API: Approve or reject with reason
    API->>API: Reject if approver is the preparer or submitter
    API->>DB: Status Approved, one payout per prize enforced by unique constraint
    Acc->>API: Record bank transaction reference
    Acc->>API: Confirm settlement
    API->>DB: Status Completed, ledger posting, outbox notification to winner
```

---

## 5. NFR approach

| REQ-NFR | Approach |
|---|---|
| **001** Access control | RBAC on every endpoint: role plus fine-grained permissions, checked by a NestJS guard with deny-by-default. Data-scope checks in the service layer (a customer can only reach their own tickets). Authorization tests are part of the API test suite. |
| **002** Authentication | Customers: mobile number + OTP (§4.2). **Staff: method open, Q-47(3).** The design supports a password with a second-factor OTP over SMS, or OTP alone; M1 isolates the choice. ADR-006 is completed once Q-47(3) is answered. |
| **003** Encryption (scope set here) | **In transit:** TLS 1.2+ on every public endpoint (CloudFront, ALB) and TLS to RDS. **At rest:** RDS storage, snapshots and S3 encrypted with AWS KMS customer-managed keys. **Field level:** bank account numbers and identity-document numbers additionally encrypted in the application (envelope encryption with a KMS data key), with only masked values returned to roles without access. KYC files sit in a private S3 bucket with SSE-KMS. |
| **004** Data protection | Only permitted roles can decrypt or view identity and bank data. Every view and download of KYC files or unmasked bank details writes a data-access audit row. Pre-signed URLs expire within minutes. |
| **005** Auditability | Financial postings live in an **append-only ledger**. Database grants and a trigger block UPDATE and DELETE on ledger and audit tables; corrections are new compensating entries that reference the original and carry the reason. Every posting records user, server time and reason. |
| **006** Maker-checker | One shared **approval service** for: prize payouts, payment reversals, financial corrections, scheme-rule changes and customer bank-detail changes. The change is stored as *pending* and applied only when a **different** permitted user approves; checked on the server. |
| **007** Backup & recovery | RDS automated backups with point-in-time recovery, plus S3 versioning on the KYC bucket. **Backup frequency, retention, RPO/RTO and uptime targets: open, Q-47(1).** Multi-AZ RDS is recommended for production and will be confirmed against the Q-47(1) answer (cost impact, ADR-002). |
| **008** Data retention | Retention period: **open, Q-47(1).** Design: no hard deletes of financial or KYC records; a retention/archival job is specified in the LLD once the period is known. |
| **009** Regulatory compliance | Rules are configured per scheme (no defaults); immutable auction minutes, bid log and ledger; group activation gated on a recorded regulatory approval (REQ-FR-017). Data stays in India (ap-south-1). |
| **010** Pre-launch validation | Not a system feature. The validator is **open, Q-47(2)**. The design provides the evidence (rule configuration, auction minutes, reports) for that review. |
| **011** Custody of funds | No payment or payout integration in the MVP. The system only records the bank references for money that moves through the business account. |
| **012** Auction fairness | Validation and winner selection only on the server; the server clock (UTC, NTP-synced through AWS) stamps every bid; a row lock on the round serializes concurrent bid entries; the client UI never decides a winner. |
| **013** Configurability | Scheme rules are stored as validated configuration (typed rule set per scheme). New scheme types are created as data. A scheme with any rule missing cannot be activated, because there are no defaults. |
| **014** Platforms | React SPA (browser list **open, Q-47(4)**); KMP app on Android and iOS. |
| **015** Localisation | EN/TA resource bundles on web and mobile; the user's language preference is stored in the profile; notification templates exist in both languages (DLT templates registered per language). |
| **016** Capacity | Up to 1,000 customers, 50 groups and 50 bidders per auction. A modular monolith on 2 small Fargate tasks plus a small RDS instance has ample headroom. Response-time target **open, Q-47(4)**; performance tests are defined once it is answered. |
| **017** Accessibility | No requirement (closed). Base standards only. |
| **018** Tenancy | Single company: one deployment, one database, no tenant key. Company profile and branding come from M1 settings. |
| **019** Notification channels | SMS and push through the outbox and worker (§4.1), with per-message delivery status and retries. |

---

## 6. Security architecture

### 6.1 Authentication
- **Customers:** OTP over SMS. The OTP is stored hashed, single use, short expiry, with limits on attempts and on resends per number and per IP. The reply is the same whether or not the number exists.
- **Staff:** pending Q-47(3) (see REQ-NFR-002 above). Whatever the method, there are lock-out after repeated failures and idle session timeouts.
- **Tokens:** short-lived JWT access token (signed with an asymmetric key held in Secrets Manager); rotating refresh tokens stored hashed server-side and revocable. Deactivating a staff user (REQ-FR-002) revokes their sessions immediately.
- **Mobile:** tokens stored in Android Keystore / iOS Keychain. No secrets are embedded in the app.

### 6.2 Authorization
- Four roles (REQ-FR-001) plus permissions the owner grants (REQ-FR-002), e.g. `prize.approve`.
- Guards on every route, deny-by-default; ownership checks for customer data; segregation-of-duties checks in the approval service (BR-014, REQ-NFR-006).

### 6.3 Data protection
- Encryption as in REQ-NFR-003 above (TLS in transit; KMS at rest; field-level for bank and ID numbers).
- KYC bucket: private, Block Public Access on, SSE-KMS, versioning, access only through pre-signed URLs issued after a permission check and audit write.
- Synthetic data only in dev and staging; production data is never copied to lower environments (Rule 05).

### 6.4 Secrets
- AWS Secrets Manager holds the DB credentials, JWT signing key, SMS API key and FCM key; ECS injects them at runtime. No secrets in the repo, images or logs; `.env.example` holds placeholders only.
- CI/CD reaches AWS through GitHub OIDC with role assumption, so there are no long-lived AWS keys.

### 6.5 Audit logging
- **Activity log** (REQ-FR-063): every state-changing staff action — who, what, when, from where, before/after reference.
- **Data-access log** (REQ-NFR-004): views and downloads of KYC and unmasked bank data.
- Both are append-only (REQ-NFR-005) and viewable by the owner. Application logs never contain OTPs, tokens, full bank numbers or ID numbers.

### 6.6 Perimeter
- AWS WAF on CloudFront and the ALB, with managed rule sets and rate-limiting on OTP and sign-in endpoints.
- API and worker run in private subnets; RDS runs in isolated subnets that only the app security group can reach; no public database endpoint.

---

## 7. Deployment topology

### 7.1 AWS production (ap-south-1)

```mermaid
architecture-beta
    service users(internet)[Browsers and mobile apps]
    service cicd(server)[GitHub Actions CI CD]

    group aws(cloud)[AWS ap-south-1]
    service cdn(internet)[CloudFront and WAF] in aws
    service webs3(disk)[S3 web bundle] in aws
    service kyc(disk)[S3 KYC and exports KMS] in aws
    service ecr(disk)[ECR images] in aws
    service sec(server)[Secrets Manager and KMS] in aws
    service cw(server)[CloudWatch logs alarms] in aws

    group vpc(cloud)[VPC] in aws
    group pub(cloud)[Public subnets two AZ] in vpc
    service alb(server)[ALB with WAF] in pub
    service nat(server)[NAT gateway] in pub

    group priv(cloud)[Private app subnets two AZ] in vpc
    service apisvc(server)[ECS Fargate API] in priv
    service worker(server)[ECS Fargate worker] in priv

    group iso(cloud)[Isolated data subnets] in vpc
    service rds(database)[RDS PostgreSQL] in iso

    group ext(cloud)[External]
    service sms(server)[SMS provider] in ext
    service push(server)[FCM APNs] in ext

    users:R --> L:cdn
    cdn:B --> T:webs3
    users:B --> T:alb
    alb:R --> L:apisvc
    apisvc:R --> L:rds
    worker:T --> B:rds
    apisvc:B --> T:kyc
    worker:R --> L:nat
    nat:R --> L:sms
    nat:B --> T:push
    cicd:R --> L:ecr
```

| Component | Choice | Notes |
|---|---|---|
| Web portal | S3 + CloudFront (+ WAF) | Static React build; cache-busting deploys. |
| API | ECS Fargate service behind an ALB, at least 2 tasks across 2 AZs | Stateless; autoscaling on CPU. |
| Worker | ECS Fargate service, same image in worker mode | Outbox dispatch and scheduled jobs; queue on PostgreSQL (ADR-004). |
| Database | Amazon RDS for PostgreSQL, encrypted with KMS | Multi-AZ in production recommended (subject to Q-47(1)); automated backups and PITR. |
| Files | S3 (KYC, exports), private, SSE-KMS, versioned | Lifecycle rules once retention (Q-47(1)) is known. |
| Secrets | Secrets Manager + KMS | Rotation for DB credentials. |
| Monitoring | CloudWatch logs, metrics and alarms (API 5xx, latency, task health, RDS CPU/storage, outbox backlog, failed SMS) | Alarms to the OPS channel. Thresholds set by OPS. |
| Egress | NAT gateway | Outbound to the SMS provider and FCM only. |

### 7.2 Environments

| Environment | Purpose | Shape | Data |
|---|---|---|---|
| **dev** | Integration of the `develop` branch | Single small API task, single-AZ RDS | Synthetic |
| **staging** | QA, UAT, release candidates (`release/*`) | Same shape as production, smaller sizes | Synthetic |
| **production** | Live (`main`, tagged releases) | As in §7.1 | Real |

Each environment runs in its own AWS account (preferred) or at least its own VPC, with separate KMS keys and secrets. The account structure depends on the ownership answer in **Q-50**.

### 7.3 CI/CD
- GitHub Actions: lint, unit tests and coverage gates, dependency and container scans, build → push image to ECR → deploy to dev automatically; staging on a release branch; production behind the OPS environment reviewers (Rule 05).
- Database migrations run as a one-off ECS task before the new API version takes traffic; migrations are forward-only and reviewed.
- Mobile: KMP builds in CI; store submission through the Apple and Google accounts (ownership pending **Q-50**).
- Infrastructure as code (Terraform or AWS CDK — OPS to choose in the LLD/OPS deployment plan).

---

## 8. Architecture decisions

The ADRs are summarised here; the full records will be created as `docs/roles/sa/architecture/adr/ADR-###-*.md` alongside this HLD's review.

| ADR | Title | Decision and main trade-off | Status |
|---|---|---|---|
| ADR-001 | Database: PostgreSQL | Chosen over MongoDB for ACID transactions, unique constraints (duplicate posting and payout prevention, REQ-FR-024, 044) and relational reporting. MongoDB would push these guarantees into application code. | Proposed |
| ADR-002 | Hosting: AWS ap-south-1 | Chosen over DigitalOcean for data residency in India plus KMS, WAF, Secrets Manager and Multi-AZ RDS (REQ-NFR-003, 004, 007). Higher cost than DigitalOcean; OPS to cost it for the proposal. | Proposed |
| ADR-003 | Modular monolith backend | One NestJS deployable with strict module boundaries, rather than microservices. It fits the capacity (REQ-NFR-016) and single-tenant scope, and keeps financial operations in one transaction. Modules can be split later if needed. | Proposed |
| ADR-004 | Jobs on PostgreSQL, no separate queue | A PostgreSQL-backed job queue (e.g. pg-boss) for scheduled jobs and the outbox, rather than Redis/BullMQ or SQS. One less component to run and secure; enough for this volume. | Proposed |
| ADR-005 | Transactional outbox for notifications | Notifications are written in the same transaction as the business change and sent by the worker. No lost or phantom messages; adds a small delay before delivery. | Proposed |
| ADR-006 | Authentication model | Customers: OTP over SMS; JWT + rotating refresh tokens. Staff method **pending Q-47(3)**. | Proposed — pending Q-47(3) |
| ADR-007 | SMS behind a provider adapter | An `SmsProvider` interface with one implementation for the chosen DLT-compliant provider. The provider can change without touching business modules. Provider pending **Q-50**. | Proposed — pending Q-50 |
| ADR-008 | Append-only ledger and audit | Financial postings and audit rows are insert-only, enforced by DB grants and triggers. Corrections are compensating entries through maker-checker (REQ-NFR-005, 006). | Proposed |
| ADR-009 | Field-level encryption for sensitive data | Bank account and ID numbers encrypted in the application with KMS envelope keys, on top of storage encryption (REQ-NFR-003). Exact matches need a keyed hash column; partial search on these fields is not possible. | Proposed |

---

## 9. Risks and open questions

| ID | Item | Q / R ref |
|---|---|---|
| Q-47(1) | Uptime, backup frequency, RPO/RTO and retention period. These decide Multi-AZ, backup retention, PITR window and S3 lifecycle. **Blocking for final OPS sign-off on §7.** | Q-47 (open, to BA) |
| Q-47(2) | Who performs the pre-launch legal validation (REQ-NFR-010). Not a design blocker; a launch blocker. | Q-47 (open, to BA) |
| Q-47(3) | Staff portal sign-in method. ADR-006 is completed once it is answered. | Q-47 (open, to BA) |
| Q-47(4) | Supported browsers and response-time targets; needed for performance tests. | Q-47 (open, to BA) |
| Q-50 (1) | Who registers on TRAI DLT and holds the SMS provider account; which provider. Customer sign-in depends on SMS, so this is **on the critical path for go-live**. | Q-50 (open, to BA) |
| Q-50 (2) | Ownership of the AWS, Firebase, Apple Developer and Google Play accounts. Affects the account structure (§7.2) and data-ownership terms. | Q-50 (open, to BA) |
| Risk | **DLT registration lead time.** Entity, header and template registration must be complete before OTP login works in any environment that uses real SMS. PM to log in RAID. | R-### to be raised by PM |
| Risk | **SMS-only customer sign-in.** If the SMS provider is down, customers cannot sign in. Mitigation: delivery monitoring and alarms; a second provider is not proposed (it would be out of scope without a CR). PM to log in RAID. | R-### to be raised by PM |
| Risk | **Regulatory interpretation.** Rule configuration is flexible (no defaults), so a mis-configured scheme could breach the Tamil Nadu rules. Mitigation: activation checks plus maker-checker on rule changes; legal validation per Q-47(2). | R-### to be raised by PM |
