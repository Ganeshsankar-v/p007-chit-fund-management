# Sprint Plan & Milestones — Chit Fund Management, Increment 1

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Document | Sprint Plan & Milestones (Stage 11, G4) |
| Version | v0.2 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | PM |
| Reviewers (roles) | SA (breakdown matches LLD), QA (TC alignment), BA (plan approval, assignment and Workspace publish) |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | Q-72 – Q-77 answered: need-by dates, roster timing, automation split, contract, environments and VAPT window confirmed |
| Inputs (approved in the portal) | Requirement Register v0.2; Understanding Document v0.1; HLD v0.1; Scope Document v0.1; Proposal v0.1; LLD v0.2; User Stories v0.1; Test Cases v0.2; UI Design v0.1 |
| Date | 2026-12-12 |

> Owner: PM · Skill: `sprint-plan-and-milestones` · Gate: G4 (Stage 11) · Saved as `docs/roles/pm/sprint/sprint-plan.md`. All tasks are `Proposed`; the BA approves and assigns them. Dates are PM estimates given to the BA. Only the BA commits dates to the client (Rule 00).

**Planning decisions taken with the PM in this session**
- **Team:** 2 × DEV-API, 1 × DEV-WEB, 1 × DEV-MOB, 1 × QA, full time, 6 productive hours a day. The BA names the holders (DEV, REV, QA, UX) in TEAM.md by 2027-01-04 (Q-72).
- **Cadence:** 2-week sprints from **2027-01-04**. Tamil Nadu 2027 public holidays are taken off capacity.
- **Coverage:** the plan covers all **103 Increment 1 ACs**. The 33 ACs with no `US-###` (User Stories §8) are planned from their approved Scope v0.1 wording. The BA has confirmed their stories by staged dates (Q-72, D-007), and UX has confirmed the missing screens (Q-73, D-008). Their items wait on those dependencies.
- **Web path accepted:** with one web developer the build runs S1 – S8. System test and VAPT follow in S9, then UAT and release in S10. The mobile developer's spare capacity is kept as reserve, as the BA decided (Q-72, R-011).
- **Confirmed by the other roles (Q-72 – Q-77):** every need-by date in §4.2; the build order matches the LLD (SA); DEV automates the API-level TCs and QA owns UI automation and execution (QA); OPS environment dates; the SEC VAPT window 2027-04-26 – 05-05 with retest 05-10 – 05-12.
- **Increment 2** (REQ-FR-019, 027, 030 MOB, 031, 055, 057, 061) is **not planned**. It needs its own G3 and G4 (Rule 02; Q-52).

## 1. Increments

| Increment | Scope items / REQ | Stories | Target release | Plan status |
|---|---|---|---|---|
| INC-1 (MVP) | M1 – M8 Increment 1: REQ-FR-001 – 018, 020 – 026, 028, 029, 030 (WEB), 032 – 054, 056, 058 – 060, 062 – 064; REQ-NFR-001 – 016, 018, 019. 103 ACs: AC-001 – 031, 034 – 045, 048 – 064, 066 – 072, 075 – 110 | US-001 – US-005 cover 70 ACs; the other 33 ACs get stories by staged dates (D-007) | REL-1.0.0 (proposed; OPS assigns the ID), target 2027-05-21 (Draft) | Planned in this document (S0 – S10) |
| INC-2 | REQ-FR-019, 027, 030 (MOB), 031, 055, 057, 061; AC-032, 033, 046, 047, 065, 073, 074 | None yet | TBD | Not planned. Needs its own Increment 2 design (G3) and plan (G4); the design approach is open (Q-52) |

## 2. Capacity

### 2.1 Team

| Slot | Role | Holder | Allocation | Notes |
|---|---|---|---|---|
| API-1 | DEV-API | BA names by 2027-01-04 (Q-72) | Full time, 6 productive h/day | Backend; peer reviewer for API-2 |
| API-2 | DEV-API | BA names by 2027-01-04 (Q-72) | Full time, 6 productive h/day | Backend; peer reviewer for API-1 |
| WEB-1 | DEV-WEB | BA names by 2027-01-04 (Q-72) | Full time, 6 productive h/day | Critical path (R-001); needs a named REV for web PRs (R-005) |
| MOB-1 | DEV-MOB | BA names by 2027-01-04 (Q-72) | Full time, 6 productive h/day | About 180 h spare in S1 – S8, kept as reserve (R-011); needs a named REV for mobile PRs |
| QA-1 | QA | BA names by 2027-01-04 (Q-72) | Full time, 6 productive h/day | Single QA; DEV automates the API cases (Q-76 accepted) |
| — | OPS, SEC, REV, UX, SA | TBC | Outside the dev team capacity | OPS and SEC dates confirmed (Q-75, Q-77); their effort is a PM estimate for them to confirm |

### 2.2 Capacity per sprint

Working days are 10 less public holidays. Net hours per person = (working days − 1 ceremony day) × 6 h. The feature cap is 80 % of net (SPM-01). The other 20 % is reserved for PR review, defect fixing, QA retest and environment issues.

| Sprint | Dates | Working days | Holidays | Net h / person | Feature cap / person | API (2) planned / cap | Web (1) planned / cap | Mobile (1) planned / cap | QA (1) planned / cap |
|---|---|---|---|---|---|---|---|---|---|
| S1 | 2027-01-04 – 2027-01-15 | 9 | 01-15 Pongal | 48 | 38.4 | 66 / 76.8 (69 % of net) | 26 / 38.4 (54 % of net) | 22 / 38.4 (46 % of net) | 18 / 38.4 (38 % of net) |
| S2 | 2027-01-18 – 2027-01-29 | 8 | 01-22 Thaipoosam, 01-26 Republic Day | 42 | 33.6 | 62 / 67.2 (74 % of net) | 28 / 33.6 (67 % of net) | 18 / 33.6 (43 % of net) | 8 / 33.6 (19 % of net) |
| S3 | 2027-02-01 – 2027-02-12 | 10 | — | 54 | 43.2 | 86 / 86.4 (80 % of net) | 40 / 43.2 (74 % of net) | 8 / 43.2 (15 % of net) | 20 / 43.2 (37 % of net) |
| S4 | 2027-02-15 – 2027-02-26 | 10 | — | 54 | 43.2 | 84 / 86.4 (78 % of net) | 42 / 43.2 (78 % of net) | 24 / 43.2 (44 % of net) | 32 / 43.2 (59 % of net) |
| S5 | 2027-03-01 – 2027-03-12 | 9 | 03-10 Ramzan | 48 | 38.4 | 70 / 76.8 (73 % of net) | 36 / 38.4 (75 % of net) | 12 / 38.4 (25 % of net) | 24 / 38.4 (50 % of net) |
| S6 | 2027-03-15 – 2027-03-26 | 9 | 03-26 Good Friday | 48 | 38.4 | 74 / 76.8 (77 % of net) | 34 / 38.4 (71 % of net) | 0 / 38.4 (0 % of net) | 30 / 38.4 (62 % of net) |
| S7 | 2027-03-29 – 2027-04-09 | 9 | 04-07 Telugu New Year | 48 | 38.4 | 60 / 76.8 (62 % of net) | 38 / 38.4 (79 % of net) | 22 / 38.4 (46 % of net) | 37 / 38.4 (77 % of net) |
| S8 | 2027-04-12 – 2027-04-23 | 8 | 04-14 Tamil New Year / Ambedkar Jayanti, 04-19 Mahavir Jayanti | 42 | 33.6 | 6 / 67.2 (7 % of net) | 32 / 33.6 (76 % of net) | 10 / 33.6 (24 % of net) | 30 / 33.6 (71 % of net) |
| S9 | 2027-04-26 – 2027-05-07 | 10 | — | 54 | 43.2 | 0 / 86.4 (0 % of net) | 0 / 43.2 (0 % of net) | 0 / 43.2 (0 % of net) | 43 / 43.2 (80 % of net) |
| S10 | 2027-05-10 – 2027-05-21 | 9 | 05-17 Bakrid | 48 | 38.4 | 0 / 76.8 (0 % of net) | 0 / 38.4 (0 % of net) | 0 / 38.4 (0 % of net) | 8 / 38.4 (17 % of net) |
| **Total** | | | | | | **508** | **276** | **116** | **250** |

Developers have no new feature items in S9 or S10. That capacity is held for system-test defects, VAPT fixes, UAT fixes and release support. No individual leave is known yet; it will be deducted once the roster is named (A-007).

## 3. Sprints

| Sprint | Dates | Goal | Items | Planned h (all roles) | Milestone |
|---|---|---|---|---|---|
| S0 | 2026-12-14 – 2026-12-31 | Readiness: OPS repo, CI and dev environment; openapi.yaml linted (SA); roster; G4 approval and Stage 12 split. No dev-team capacity used | TASK-001, TASK-002 | 24 | M-001 |
| S1 | 2027-01-04 – 2027-01-15 | Platform foundation: API skeleton, migrations, RBAC, staff auth, idempotency; web and app scaffolds and component libraries; QA test plan and datasets | TASK-003 – TASK-016 (14) | 132 | — |
| S2 | 2027-01-18 – 2027-01-29 | Shared kernel and M1: audit, ledger, approvals, staff and settings, customer OTP; staff sign-in UI; app OTP sign-in | TASK-017 – TASK-029 (13) | 116 | M-002 |
| S3 | 2027-02-01 – 2027-02-12 | M2 onboarding and M3 scheme APIs, worker and outbox; staff, settings, approvals and customer registration screens; app agreement acceptance; QA M1 | TASK-030 – TASK-045 (16) | 154 | — |
| S4 | 2027-02-15 – 2027-02-26 | M3 groups and activation, M4 dues and collections APIs; onboarding and scheme screens; app home, ticket and payments; QA M2 | TASK-046 – TASK-064 (19) | 182 | — |
| S5 | 2027-03-01 – 2027-03-12 | M5 auctions and payment adjustments APIs; group activation, collections and cash settlement screens; app push; QA M3 | TASK-065 – TASK-079 (15) | 142 | — |
| S6 | 2027-03-15 – 2027-03-26 | M6 prizes and cycle, overdue, dashboard APIs; auction and overdue screens; QA M4 (core happy path US-001 to US-004 end to end) | TASK-080 – TASK-095 (16) | 138 | M-003 |
| S7 | 2027-03-29 – 2027-04-09 | M7 notifications, M8 reports, group closure APIs; prize, payout, adjustment and log screens; app auction, prize and statement views; staging; QA M4 late payment, M5 | TASK-096 – TASK-116 (21) | 169 | — |
| S8 | 2027-04-12 – 2027-04-23 | Web dashboard, reports and closure; app release builds; capacity data; QA M6 (Increment 1 feature complete on staging) | TASK-117 – TASK-125 (9) | 78 | M-004 |
| S9 | 2027-04-26 – 2027-05-07 | System test, NFR cases, full regression, SEC review and VAPT, defect fixing (G6) | TASK-126 – TASK-132 (7) | 79 | M-005 |
| S10 | 2027-05-10 – 2027-05-21 | UAT, VAPT retest, production readiness and release REL-1.0.0 (G7) | TASK-133 – TASK-135 (3) | 22 | M-006, M-007 |

### 3.1 Sprint backlogs

Every item is `Proposed`, with an owner role and no assignee; the BA assigns. "Waits on" names the confirmed dependency (D-###, §4.2) or the still-open query that must land before the item can finish. The TCs for each item are listed in §6 and in the JSON block.

#### S0 — Readiness (2026-12-14 – 2026-12-31)

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-001 | Repo, branch protection (read back), CI for api, web and mobile; repo setup sign-off | OPS | 12 | — | — | AC-076 | — | D-002 |
| TASK-002 | AWS dev environment (ap-south-1): ECS, RDS PostgreSQL, S3, KMS | OPS | 12 | TASK-001 | — | AC-007 | — | D-002, Q-50 |

#### S1 — 2027-01-04 – 2027-01-15

Goal: Platform foundation: API skeleton, migrations, RBAC, staff auth, idempotency; web and app scaffolds and component libraries; QA test plan and datasets.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-003 | API skeleton: config, error envelope, health, logging, api-contract package | DEV-API | 12 | TASK-001 | US-001 | AC-080 | — | D-003 |
| TASK-004 | Migration runner, base schema, insert-only triggers, synthetic seed framework | DEV-API | 12 | TASK-003 | — (D-007) | AC-072 | — | — |
| TASK-005 | i18n error catalogue (packages/i18n-keys), Accept-Language | DEV-API | 6 | TASK-003 | — (D-007) | AC-064 | — | — |
| TASK-006 | Auth guard and RBAC PolicyGuard; deny-by-default startup check | DEV-API | 12 | TASK-003 | — (D-007) | AC-001 | — | — |
| TASK-007 | Staff login with lockout (ES256 JWT) | DEV-API | 8 | TASK-006, TASK-004 | — (D-007) | AC-002 | — | Q-47(3) |
| TASK-008 | Staff refresh, logout, change and reset password | DEV-API | 8 | TASK-007 | — (D-007) | AC-002 | — | — |
| TASK-009 | Idempotency-Key middleware for money and bid operations | DEV-API | 8 | TASK-004 | US-003 | AC-029, AC-094 | — | — |
| TASK-010 | Web scaffold: routing, i18n EN/TA, design tokens | DEV-WEB | 8 | TASK-001 | — (D-007) | AC-064 | — | — |
| TASK-011 | Generated API client and auth interceptor | DEV-WEB | 6 | TASK-010, TASK-003 | — (D-007) | AC-001 | — | — |
| TASK-012 | Component library part 1 (tokens and first 8 components) | DEV-WEB | 12 | TASK-010 | — (D-007) | AC-007 | — | — |
| TASK-013 | KMP scaffold: Ktor client, flavours, i18n EN/TA | DEV-MOB | 12 | TASK-001 | — (D-007) | AC-064, AC-076 | — | — |
| TASK-014 | App theme and components from the Figma library | DEV-MOB | 10 | TASK-013 | — (D-007) | AC-007 | — | — |
| TASK-015 | Test plan, synthetic datasets (D-STAFF to D-FILES), smoke-suite selection | QA | 12 | TASK-004 | US-001, US-002, US-003, US-004, US-005 | AC-002, AC-005, AC-008, AC-009, AC-012, AC-013, AC-015, AC-017, AC-018, AC-024, AC-025, AC-026, AC-034, AC-036, AC-037, AC-038, AC-042, AC-048, AC-050, AC-052, AC-054, AC-081, AC-082, AC-083, AC-087, AC-088, AC-090, AC-096, AC-105, AC-108 | — | — |
| TASK-016 | Playwright harness; move the 14 skeleton drafts to apps/web/e2e | QA | 6 | TASK-010 | US-001, US-002, US-003, US-004, US-005 | AC-001, AC-008, AC-009, AC-015, AC-018, AC-023, AC-025, AC-036, AC-037, AC-041, AC-048, AC-064, AC-070, AC-076 | — | — |

#### S2 — 2027-01-18 – 2027-01-29

Goal: Shared kernel and M1: audit, ledger, approvals, staff and settings, customer OTP; staff sign-in UI; app OTP sign-in.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-017 | shared/audit: activity log and data-access log writers | DEV-API | 8 | TASK-004 | — (D-007) | AC-071, AC-014 | — | — |
| TASK-018 | shared/ledger: insert-only ledger service | DEV-API | 8 | TASK-004 | — (D-007) | AC-072 | — | — |
| TASK-019 | shared/approval maker-checker kernel and approvals operations | DEV-API | 12 | TASK-017 | US-002 | AC-013, AC-017, AC-030 | — | — |
| TASK-020 | Staff users and permissions operations (7) | DEV-API | 12 | TASK-008, TASK-017 | US-005 | AC-001, AC-002, AC-003 | — | — |
| TASK-021 | Company settings, logo upload URL, receipt series | DEV-API | 10 | TASK-020 | — (D-007) | AC-004, AC-007 | — | — |
| TASK-022 | Customer OTP request and verify with rate limits; getMe, preferences | DEV-API | 12 | TASK-006 | — (D-007) | AC-005, AC-006, AC-064 | — | Q-64 |
| TASK-023 | Component library part 2 (remaining 9 components) | DEV-WEB | 10 | TASK-012 | — (D-007) | AC-007 | — | — |
| TASK-024 | Staff sign-in and password change | DEV-WEB | 10 | TASK-011, TASK-008 | — (D-007) | AC-002 | SCR-101 | Q-47(3) |
| TASK-025 | App shell, role-based menus, language switch | DEV-WEB | 8 | TASK-024 | — (D-007) | AC-001, AC-064 | — | D-008 |
| TASK-026 | OTP sign-in and verify; on-device token storage | DEV-MOB | 12 | TASK-022, TASK-014 | — (D-007) | AC-005, AC-006 | SCR-001, SCR-002 | Q-64 |
| TASK-027 | Language switch, profile and sign-out | DEV-MOB | 6 | TASK-026 | — (D-007) | AC-064 | — | D-008 |
| TASK-028 | Maestro harness and pending-flow convention | QA | 6 | TASK-026 | US-001, US-003, US-004, US-005 | AC-005, AC-011, AC-026, AC-043, AC-048, AC-063, AC-064 | — | Q-64 |
| TASK-029 | Execute token and session case | QA | 2 | TASK-008 | — | AC-001 | — | — |

#### S3 — 2027-02-01 – 2027-02-12

Goal: M2 onboarding and M3 scheme APIs, worker and outbox; staff, settings, approvals and customer registration screens; app agreement acceptance; QA M1.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-030 | shared/crypto (KMS envelope, keyed hash) and shared/files (S3 pre-signed URLs) | DEV-API | 12 | TASK-002 | US-001 | AC-014, AC-081 | — | — |
| TASK-031 | Customer registration with validation, encryption and unique code | DEV-API | 8 | TASK-030 | US-001 | AC-008, AC-012, AC-079, AC-080 | — | — |
| TASK-032 | Customer list, get (masked), update | DEV-API | 6 | TASK-031 | US-001 | AC-008, AC-084 | — | — |
| TASK-033 | KYC upload URL, add, list, verify, download URL | DEV-API | 10 | TASK-031 | US-001 | AC-009, AC-081, AC-014 | — | — |
| TASK-034 | Customer approval; agreement acceptance (staff record and app) | DEV-API | 10 | TASK-033 | US-001 | AC-082, AC-011, AC-083, AC-084 | — | — |
| TASK-035 | Bank-detail change via maker-checker; sensitive-data reveal | DEV-API | 10 | TASK-031, TASK-019 | — (D-007) | AC-013, AC-014 | — | D-007 |
| TASK-036 | Scheme types; rule proposal and approval | DEV-API | 12 | TASK-019 | US-002 | AC-015, AC-085, AC-086, AC-017, AC-087 | — | — |
| TASK-037 | Worker entry point, pg-boss, outbox dispatcher | DEV-API | 12 | TASK-004 | — (D-007) | AC-078 | — | — |
| TASK-038 | Activity-log and data-access-log listing operations | DEV-API | 6 | TASK-017 | — (D-007) | AC-071 | — | D-007 |
| TASK-039 | Staff management screens | DEV-WEB | 12 | TASK-020, TASK-025 | US-005 | AC-002, AC-003 | — | D-007, D-008 |
| TASK-040 | Company settings and receipt series screens | DEV-WEB | 8 | TASK-021, TASK-025 | — (D-007) | AC-004, AC-007 | — | D-007, D-008 |
| TASK-041 | Approvals inbox (maker-checker decide) | DEV-WEB | 8 | TASK-019, TASK-025 | US-002 | AC-013, AC-017, AC-030 | — | D-008 |
| TASK-042 | Customers list and register customer | DEV-WEB | 12 | TASK-032, TASK-025 | US-001 | AC-008, AC-012, AC-079, AC-080 | SCR-102, SCR-103 | — |
| TASK-043 | Scheme agreement accept | DEV-MOB | 8 | TASK-034, TASK-026 | US-001 | AC-011, AC-083 | SCR-005 | — |
| TASK-044 | Execute M1 access and staff cases | QA | 10 | TASK-020, TASK-025 | US-005 | AC-001, AC-002, AC-003 | — | — |
| TASK-045 | Execute M1 settings, OTP and branding cases | QA | 10 | TASK-021, TASK-022, TASK-026 | — | AC-004, AC-005, AC-006, AC-007 | — | Q-64 |

#### S4 — 2027-02-15 – 2027-02-26

Goal: M3 groups and activation, M4 dues and collections APIs; onboarding and scheme screens; app home, ticket and payments; QA M2.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-046 | Groups: create, update, documents, regulatory approvals | DEV-API | 12 | TASK-036 | US-002 | AC-018, AC-088, AC-091 | — | — |
| TASK-047 | Ticket assignment, list, get; eligibility | DEV-API | 10 | TASK-046, TASK-034 | US-001, US-002 | AC-010, AC-020, AC-021, AC-022, AC-089 | — | — |
| TASK-048 | Activation check and activation; pin rules, cycle 1 | DEV-API | 10 | TASK-047 | US-002 | AC-016, AC-023, AC-090, AC-019 | — | — |
| TASK-049 | GenerateDuesJob and listDues | DEV-API | 10 | TASK-048, TASK-037 | US-003 | AC-024, AC-092 | — | Q-54 |
| TASK-050 | Record payment with validation; list and get payments | DEV-API | 12 | TASK-049, TASK-009 | US-003 | AC-025, AC-029, AC-093, AC-094, AC-098 | — | — |
| TASK-051 | Verify payment: ledger posting, due update, receipt number | DEV-API | 10 | TASK-050, TASK-018 | US-003 | AC-026, AC-095, AC-096, AC-027 | — | — |
| TASK-052 | Reject wrong entry; receipt PDF | DEV-API | 4 | TASK-051 | US-003 | AC-097, AC-026 | — | — |
| TASK-053 | Cash settlement preview, create, list | DEV-API | 8 | TASK-051 | — (D-007) | AC-031 | — | D-007 |
| TASK-054 | Customer self-service: tickets, dues, payments, receipts, devices | DEV-API | 8 | TASK-022, TASK-051 | US-003 | AC-063, AC-026, AC-005 | — | D-007 |
| TASK-055 | Customer detail: KYC, approval, agreement record | DEV-WEB | 12 | TASK-034, TASK-042 | US-001 | AC-009, AC-081, AC-082, AC-083, AC-010 | SCR-104 | — |
| TASK-056 | Bank-detail change request and sensitive-data reveal | DEV-WEB | 10 | TASK-035, TASK-055 | — (D-007) | AC-013, AC-014 | — | D-007, D-008 |
| TASK-057 | Scheme types and rule set (pending approval) | DEV-WEB | 12 | TASK-036, TASK-041 | US-002 | AC-015, AC-085, AC-086, AC-087 | SCR-105 | — |
| TASK-058 | Groups: create, detail, documents, regulatory approval | DEV-WEB | 8 | TASK-046, TASK-057 | US-002 | AC-018, AC-088 | SCR-106 | — |
| TASK-059 | Home: my tickets | DEV-MOB | 8 | TASK-054, TASK-026 | — (D-007) | AC-005, AC-063 | SCR-003 | — |
| TASK-060 | Ticket detail with effective installment | DEV-MOB | 6 | TASK-059 | US-004 | AC-043, AC-063 | SCR-004 | — |
| TASK-061 | Payments and receipts | DEV-MOB | 10 | TASK-054, TASK-059 | US-003 | AC-026 | SCR-006, SCR-007 | — |
| TASK-062 | Execute M2 registration and validation cases | QA | 12 | TASK-032, TASK-042 | US-001 | AC-008, AC-012, AC-079, AC-080 | — | — |
| TASK-063 | Execute M2 KYC, approval and agreement cases | QA | 12 | TASK-034, TASK-043 | US-001 | AC-009, AC-010, AC-011, AC-081, AC-082, AC-083, AC-084 | — | — |
| TASK-064 | Execute M2 bank-detail and sensitive-data cases | QA | 8 | TASK-035 | — | AC-013, AC-014 | — | — |

#### S5 — 2027-03-01 – 2027-03-12

Goal: M5 auctions and payment adjustments APIs; group activation, collections and cash settlement screens; app push; QA M3.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-065 | Auction rounds: schedule, open, list, get (screen data) | DEV-API | 10 | TASK-048 | US-004 | AC-034, AC-099, AC-100, AC-036 | — | — |
| TASK-066 | Place bid with row lock, server time and validation | DEV-API | 10 | TASK-065, TASK-009 | US-004 | AC-035, AC-037, AC-045, AC-101 | — | — |
| TASK-067 | Bid list with rejected bids and entering user | DEV-API | 4 | TASK-066 | US-004 | AC-101, AC-041 | — | — |
| TASK-068 | Close round: winner selection, prized marking | DEV-API | 8 | TASK-066 | US-002, US-004 | AC-038, AC-039, AC-044, AC-022 | — | — |
| TASK-069 | Dividend calculation and negative-dividend guard | DEV-API | 6 | TASK-068 | US-004 | AC-042, AC-102 | — | — |
| TASK-070 | DividendCreditJob | DEV-API | 8 | TASK-069, TASK-049 | US-004 | AC-043 | — | Q-54 |
| TASK-071 | Held rounds: interrupt, owner decision, minutes | DEV-API | 12 | TASK-068 | US-004 | AC-040, AC-041, AC-103 | — | D-007 |
| TASK-072 | Payment reversal and correction via maker-checker | DEV-API | 12 | TASK-051, TASK-019 | — (D-007) | AC-030, AC-072 | — | D-007 |
| TASK-073 | Group tickets and activation check | DEV-WEB | 8 | TASK-048, TASK-058 | US-002 | AC-020, AC-021, AC-023, AC-089, AC-090, AC-016 | SCR-106 | — |
| TASK-074 | Collections: record payment | DEV-WEB | 10 | TASK-050, TASK-073 | US-003 | AC-025, AC-093, AC-094 | SCR-107 | — |
| TASK-075 | Collections: verify and reject payments | DEV-WEB | 10 | TASK-052, TASK-074 | US-003 | AC-026, AC-095, AC-096, AC-097 | SCR-108 | — |
| TASK-076 | Cash settlement | DEV-WEB | 8 | TASK-053, TASK-074 | — (D-007) | AC-031 | — | D-007, D-008 |
| TASK-077 | Push notifications (FCM / APNs) registration and handling | DEV-MOB | 12 | TASK-054, TASK-059 | — (D-007) | AC-078 | — | Q-50 |
| TASK-078 | Execute M3 scheme and rule cases | QA | 12 | TASK-036, TASK-057 | US-002 | AC-015, AC-017, AC-085, AC-086, AC-087 | — | D-003 |
| TASK-079 | Execute M3 group, ticket and activation cases | QA | 12 | TASK-048, TASK-073 | US-002, US-003 | AC-016, AC-018, AC-019, AC-020, AC-021, AC-023, AC-024, AC-088, AC-089, AC-090, AC-091 | — | — |

#### S6 — 2027-03-15 – 2027-03-26

Goal: M6 prizes and cycle, overdue, dashboard APIs; auction and overdue screens; QA M4 (core happy path US-001 to US-004 end to end).

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-080 | OverdueJob and late penalties (3 methods) | DEV-API | 10 | TASK-049 | US-003 | AC-028, AC-027 | — | D-007 |
| TASK-081 | Overdue follow-up list; overdue bid eligibility | DEV-API | 4 | TASK-080 | — (D-007) | AC-057, AC-028 | — | D-007 |
| TASK-082 | Prize statement and pre-payment checks | DEV-API | 10 | TASK-069 | US-005 | AC-048, AC-104 | — | — |
| TASK-083 | Prize payment request: prepare, submit, decide | DEV-API | 12 | TASK-082, TASK-019 | US-005 | AC-049, AC-050, AC-051, AC-003, AC-105, AC-106, AC-110 | — | — |
| TASK-084 | Payout reference and settlement confirmation | DEV-API | 8 | TASK-083, TASK-018 | US-005 | AC-052, AC-107, AC-108, AC-075 | — | — |
| TASK-085 | Payout failed and payout reversal | DEV-API | 6 | TASK-084 | — (D-007) | AC-053 | — | D-007 |
| TASK-086 | Cycle progression and group completion | DEV-API | 8 | TASK-084, TASK-049 | US-005 | AC-054, AC-109 | — | Q-54 |
| TASK-087 | Owner dashboard | DEV-API | 10 | TASK-051, TASK-082 | — (D-007) | AC-066 | — | D-007 |
| TASK-088 | Customer self-service: auctions, prizes, dividend credits, ticket statement | DEV-API | 6 | TASK-054, TASK-082, TASK-070 | US-004, US-005 | AC-063, AC-067, AC-043, AC-048 | — | D-007 |
| TASK-089 | Auction round: schedule, open, live bid entry | DEV-WEB | 12 | TASK-067, TASK-073 | US-004 | AC-034, AC-035, AC-036, AC-037, AC-101 | SCR-109 | — |
| TASK-090 | Auction round closed: winner, dividend, minutes | DEV-WEB | 8 | TASK-069, TASK-089 | US-004 | AC-038, AC-041, AC-042, AC-044 | SCR-110 | — |
| TASK-091 | Held round: owner decision | DEV-WEB | 6 | TASK-071, TASK-090 | — (D-007) | AC-040 | — | D-007, D-008 |
| TASK-092 | Dues and overdue follow-up list | DEV-WEB | 8 | TASK-081, TASK-075 | US-003 | AC-027, AC-057 | — | D-007, D-008 |
| TASK-093 | Execute eligibility, dues and payment-recording cases | QA | 12 | TASK-068, TASK-050 | US-002, US-003 | AC-022, AC-024, AC-025, AC-029, AC-092, AC-093, AC-094 | — | Q-54 |
| TASK-094 | Execute verification, receipt and status cases | QA | 10 | TASK-052, TASK-075, TASK-061 | US-003 | AC-026, AC-027, AC-028, AC-095, AC-096, AC-097, AC-098 | — | — |
| TASK-095 | Execute adjustment and cash-settlement cases | QA | 8 | TASK-072, TASK-053 | — | AC-030, AC-031, AC-072 | — | — |

#### S7 — 2027-03-29 – 2027-04-09

Goal: M7 notifications, M8 reports, group closure APIs; prize, payout, adjustment and log screens; app auction, prize and statement views; staging; QA M4 late payment, M5.

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-096 | Staging environment and deploy pipeline (migrations as a one-off task) | OPS | 12 | TASK-002 | — | AC-076, AC-077 | — | D-002 |
| TASK-097 | Notification events and EN/TA templates: receipts, auctions, payouts, overdue | DEV-API | 8 | TASK-037 | — (D-007) | AC-058, AC-059, AC-060, AC-061, AC-062, AC-057 | — | D-007 |
| TASK-098 | SMS provider and FCM/APNs adapters; device tokens | DEV-API | 8 | TASK-097 | — (D-007) | AC-078 | — | Q-50, D-007 |
| TASK-099 | DueReminderJob | DEV-API | 6 | TASK-097 | — (D-007) | AC-056 | — | Q-54, D-007 |
| TASK-100 | Scheme-, customer- and ticket-wise statements | DEV-API | 8 | TASK-051, TASK-084 | — (D-007) | AC-067 | — | D-007 |
| TASK-101 | Member lists; daily collection, cash settlement and outstanding reports | DEV-API | 8 | TASK-053, TASK-068 | — (D-007) | AC-068, AC-069 | — | D-007 |
| TASK-102 | Report export job: Excel | DEV-API | 8 | TASK-100, TASK-101 | — (D-007) | AC-070 | — | D-007 |
| TASK-103 | Report export: PDF | DEV-API | 6 | TASK-102 | — (D-007) | AC-070 | — | D-007 |
| TASK-104 | Group closure reconciliation and approval | DEV-API | 8 | TASK-086 | — (D-007) | AC-055 | — | D-007 |
| TASK-105 | Prize statement, pre-payment checks, prepare and submit | DEV-WEB | 8 | TASK-083, TASK-090 | US-005 | AC-048, AC-049, AC-104, AC-105 | SCR-111 | — |
| TASK-106 | Prize payment approval decision | DEV-WEB | 6 | TASK-105 | US-005 | AC-050, AC-051, AC-003 | SCR-111 | — |
| TASK-107 | Payouts: record, confirm, fail, reversal | DEV-WEB | 10 | TASK-085, TASK-106 | US-005 | AC-052, AC-053, AC-107, AC-108 | SCR-111 (partial) | D-007, D-008 |
| TASK-108 | Payment reversal and correction requests | DEV-WEB | 8 | TASK-072, TASK-075 | — (D-007) | AC-030 | — | D-007, D-008 |
| TASK-109 | Activity log and data-access log | DEV-WEB | 6 | TASK-038, TASK-025 | — (D-007) | AC-071, AC-014 | — | D-007, D-008 |
| TASK-110 | Auctions history | DEV-MOB | 6 | TASK-088, TASK-059 | — (D-007) | AC-063 | SCR-008 | — |
| TASK-111 | Prize statement and payment status | DEV-MOB | 6 | TASK-088, TASK-059 | US-005 | AC-048, AC-062 | SCR-009 | — |
| TASK-112 | Dues, dividend credits and ticket statement views | DEV-MOB | 10 | TASK-088, TASK-060 | — (D-007) | AC-063, AC-067 | — | D-007, D-008 |
| TASK-113 | Execute late-payment cases | QA | 5 | TASK-081 | — | AC-028 | — | — |
| TASK-114 | Execute auction scheduling and bid cases | QA | 12 | TASK-067, TASK-089 | US-004 | AC-034, AC-035, AC-036, AC-037, AC-039, AC-045, AC-099, AC-100, AC-101 | — | — |
| TASK-115 | Execute round close, dividend, minutes and held-round cases | QA | 12 | TASK-071, TASK-091 | US-004 | AC-038, AC-039, AC-040, AC-041, AC-042, AC-043, AC-044, AC-102, AC-103 | — | Q-54 |
| TASK-116 | Implement Playwright specs: onboarding, collections, admin | QA | 8 | TASK-016, TASK-075 | US-001, US-002, US-003 | AC-001, AC-008, AC-009, AC-015, AC-018, AC-023, AC-025, AC-064, AC-070 | — | — |

#### S8 — 2027-04-12 – 2027-04-23

Goal: Web dashboard, reports and closure; app release builds; capacity data; QA M6 (Increment 1 feature complete on staging).

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-117 | Synthetic capacity data generator (LLD §3.3) | DEV-API | 6 | TASK-004 | — (D-007) | AC-077 | — | Q-47(4) |
| TASK-118 | Owner dashboard | DEV-WEB | 10 | TASK-087, TASK-025 | — (D-007) | AC-066 | — | D-007, D-008 |
| TASK-119 | Scheme-, customer- and ticket-wise statements | DEV-WEB | 8 | TASK-100, TASK-025 | — (D-007) | AC-067 | — | D-007, D-008 |
| TASK-120 | Member lists, daily reports, Excel/PDF export | DEV-WEB | 8 | TASK-101, TASK-103, TASK-119 | — (D-007) | AC-068, AC-069, AC-070 | — | D-007, D-008 |
| TASK-121 | Group closure | DEV-WEB | 6 | TASK-104, TASK-073 | — (D-007) | AC-055 | — | D-007, D-008 |
| TASK-122 | Android and iOS release builds, signing, store listing prep | DEV-MOB | 10 | TASK-112 | — (D-007) | AC-076 | — | Q-50 |
| TASK-123 | Execute prize statement, checks and request cases | QA | 12 | TASK-083, TASK-106, TASK-111 | US-005 | AC-048, AC-049, AC-050, AC-051, AC-053, AC-104, AC-105, AC-106 | — | D-003 |
| TASK-124 | Execute payout, cycle and closure cases | QA | 12 | TASK-086, TASK-104, TASK-121 | US-005 | AC-052, AC-053, AC-054, AC-055, AC-075, AC-107, AC-108, AC-109, AC-110 | — | Q-54 |
| TASK-125 | Implement Maestro flows | QA | 6 | TASK-028, TASK-112 | US-001, US-003, US-004, US-005 | AC-005, AC-011, AC-026, AC-043, AC-048, AC-063, AC-064 | — | — |

#### S9 — 2027-04-26 – 2027-05-07

Goal: System test, NFR cases, full regression, SEC review and VAPT, defect fixing (G6).

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-126 | Production environment; backups and retention per Q-47(1) | OPS | 12 | TASK-096 | — | AC-007, AC-014 | — | D-002, Q-47(1) |
| TASK-127 | Execute notification and self-service cases | QA | 10 | TASK-098, TASK-099, TASK-112 | — | AC-056, AC-057, AC-058, AC-059, AC-060, AC-061, AC-062, AC-063, AC-064, AC-078 | — | Q-50, Q-54 |
| TASK-128 | Execute cross-role refusal, report and audit cases | QA | 9 | TASK-120, TASK-103 | — | AC-001, AC-066, AC-067, AC-068, AC-069, AC-070, AC-071, AC-072 | — | — |
| TASK-129 | Execute platform and capacity cases | QA | 8 | TASK-117, TASK-122, TASK-096 | — | AC-076, AC-077 | — | Q-47(4) |
| TASK-130 | Implement Playwright specs: auction, prize, cross-browser | QA | 4 | TASK-116 | US-004, US-005 | AC-036, AC-037, AC-041, AC-048, AC-076 | — | Q-47(4) |
| TASK-131 | Full regression and smoke on staging | QA | 12 | TASK-096 | US-001, US-002, US-003, US-004, US-005 | AC-002, AC-005, AC-008, AC-009, AC-012, AC-013, AC-015, AC-017, AC-018, AC-024, AC-025, AC-026, AC-034, AC-036, AC-037, AC-038, AC-042, AC-048, AC-050, AC-052, AC-054, AC-081, AC-082, AC-083, AC-087, AC-088, AC-090, AC-096, AC-105, AC-108 | — | — |
| TASK-132 | Security review and VAPT on staging | SEC | 24 | TASK-096 | — | AC-014, AC-001 | — | D-019 |

DEV-API, DEV-WEB and DEV-MOB in S9: defect fixing from system test, regression and VAPT (reserve; no new features).

#### S10 — 2027-05-10 – 2027-05-21

Goal: UAT, VAPT retest, production readiness and release REL-1.0.0 (G7).

| Item | Title | Owner role | Est (h) | Depends on | Story | ACs delivered | SCR | Waits on |
|---|---|---|---|---|---|---|---|---|
| TASK-133 | Release and rollback rehearsal; store submission | OPS | 8 | TASK-126, TASK-122 | — | AC-076 | — | D-002, Q-50 |
| TASK-134 | UAT support and production smoke | QA | 8 | TASK-126 | US-001, US-002, US-003, US-004, US-005 | AC-002, AC-005, AC-008, AC-009, AC-012, AC-013, AC-015, AC-017, AC-018, AC-024, AC-025, AC-026, AC-034, AC-036, AC-037, AC-038, AC-042, AC-048, AC-050, AC-052, AC-054, AC-081, AC-082, AC-083, AC-087, AC-088, AC-090, AC-096, AC-105, AC-108 | — | — |
| TASK-135 | Retest of security fixes; SEC verdict | SEC | 6 | TASK-132 | — | AC-014 | — | D-019 |

DEV in S10: UAT and VAPT-retest fixes, plus production deploy support (reserve).

## 4. Milestones, critical path and dependencies

| M | Name | Sprint | Target date (Draft) | Owner role | Mandatory deliverables (entry/exit) | Sign-off approver |
|---|---|---|---|---|---|---|
| M-001 | Handover and repo/CI baseline ready | S0 → S1 | 2027-01-04 | OPS + PM | • OPS repo setup sign-off recorded in APPROVALS_LOG; branch protection read back<br>• CI pipelines for api, web and mobile green on an empty build<br>• AWS dev environment (ap-south-1) up<br>• openapi.yaml generated from LLD §6 and linted (SA)<br>• G4 sprint plan approved (SA + QA + BA); tasks assigned by the BA<br>• Stage 12 team creation and developer setup split signed off; TEAM.md names every holder<br>• Figma file moved to the project team (UI Q-G; PM action) | BA |
| M-002 | Platform core ready; API contract frozen for integration | S2 | 2027-01-29 | DEV-API | • Staff auth, customer OTP, RBAC and idempotency on dev<br>• Shared audit, ledger and maker-checker kernel<br>• M1 staff, permissions and settings APIs<br>• LLD minor version applied (Q-61, Q-63(2)); contract v1 frozen, with later changes only through a Q-### to the SA | SA |
| M-003 | Core happy path US-001 – US-004 works end to end on dev | S6 | 2027-03-26 | PM | • Onboarding, scheme and group activation, collections with receipts, and auctions with dividend, across API, web and app views<br>• QA execution of the M1 – M4 cases done with evidence<br>• Demo to the BA; schedule re-forecast for M-004 | BA |
| M-004 | Increment 1 feature complete and deployed to staging | S8 | 2027-04-23 | DEV leads + OPS | • All 103 Increment 1 ACs built; unit and integration tests pass; coverage thresholds met; CI green<br>• Staging environment running all services; Android and iOS release-candidate builds<br>• QA execution of the M1 – M6 cases done; open defects triaged | SA + QA |
| M-005 | QA execution and SEC VAPT complete (G6) | S9 | 2027-05-07 | QA + SEC | • All 231 TCs executed with evidence; blocked cases cleared or formally accepted<br>• No open Critical or High defects<br>• SEC verdict Go, or Go-with-accepted-risk signed by the BA and SEC | BA |
| M-006 | UAT sign-off and release readiness REL-1.0.0 | S10 | 2027-05-14 | BA (UAT) + OPS | • Client UAT on staging with the client's scheme rule values<br>• Release notes; rollback rehearsed; production environment ready with backups per Q-47(1)<br>• Pre-launch legal validation done by the client (Q-47(2)); DLT templates live (Q-50) | BA + Client |
| M-007 | Production release REL-1.0.0 (G7) | S10 | 2027-05-21 | OPS | • Web portal, API and worker live in production<br>• Android and iOS apps submitted to Google Play and the App Store (store approval timing is outside our control, R-008)<br>• Production smoke passed | BA + Client |
| M-008 | Increment 2 design and plan approved (G3 and G4 for INC-2) | — | TBD (Q-52) | SA + PM | Increment 2 LLD; Increment 2 sprint plan | PM + Client (G3); SA + QA + BA (G4) |

Every target date is a Draft PM estimate. All owners have confirmed the need-by dates in §4.2 (Q-72 – Q-77). The dates hold only while those dependencies land on time; each sprint review checks the ones due next.

### 4.1 Critical path

The critical path (marked `crit` below) runs: S0 readiness and contract → API platform (S1) → kernel and M1 (S2) → M2 and M3 (S3) → groups and collections (S4) → auctions (S5) → prizes and cycle (S6) → reports and closure APIs (S7) → web reports, dashboard and closure (S8) → system test and VAPT (S9) → UAT and release (S10). The web track has no float after S5 (R-001).

```mermaid
gantt
    title P007 Increment 1 sprint plan (Draft)
    dateFormat YYYY-MM-DD
    axisFormat %d %b
    section Readiness
    OPS repo, CI, dev env, contract lint :crit, s0, 2026-12-14, 2026-12-31
    section API
    S1 Platform, RBAC, staff auth :crit, t1, 2027-01-04, 2027-01-15
    S2 Kernel, M1, OTP :crit, t2, 2027-01-18, 2027-01-29
    S3 Onboarding, schemes, worker :crit, t3, 2027-02-01, 2027-02-12
    S4 Groups, dues, collections :crit, t4, 2027-02-15, 2027-02-26
    S5 Auctions, adjustments :crit, t5, 2027-03-01, 2027-03-12
    S6 Prizes, overdue, dashboard :crit, t6, 2027-03-15, 2027-03-26
    S7 Notifications, reports, closure :crit, t7, 2027-03-29, 2027-04-09
    S8 Capacity data :t8, 2027-04-12, 2027-04-23
    section Web
    S1 Scaffold, components :t9, 2027-01-04, 2027-01-15
    S2 Components, sign-in, shell :t10, 2027-01-18, 2027-01-29
    S3 Staff, settings, customers :t11, 2027-02-01, 2027-02-12
    S4 KYC, schemes, groups :t12, 2027-02-15, 2027-02-26
    S5 Activation, collections :t13, 2027-03-01, 2027-03-12
    S6 Auctions, overdue :t14, 2027-03-15, 2027-03-26
    S7 Prizes, payouts, logs :t15, 2027-03-29, 2027-04-09
    S8 Dashboard, reports, closure :crit, t16, 2027-04-12, 2027-04-23
    section Mobile
    S1 Scaffold, theme :t17, 2027-01-04, 2027-01-15
    S2 OTP sign-in :t18, 2027-01-18, 2027-01-29
    S3 Agreement :t19, 2027-02-01, 2027-02-12
    S4 Tickets, payments :t20, 2027-02-15, 2027-02-26
    S5 Push :t21, 2027-03-01, 2027-03-12
    S7 Auctions, prize, statements :t22, 2027-03-29, 2027-04-09
    S8 Release builds :t23, 2027-04-12, 2027-04-23
    section QA
    S1 Plan, data, harness :t24, 2027-01-04, 2027-01-15
    S3 Execute M1 :t25, 2027-02-01, 2027-02-12
    S4 Execute M2 :t26, 2027-02-15, 2027-02-26
    S5 Execute M3 :t27, 2027-03-01, 2027-03-12
    S6 Execute M4 :t28, 2027-03-15, 2027-03-26
    S7 Execute M4 late, M5 :t29, 2027-03-29, 2027-04-09
    S8 Execute M6 :t30, 2027-04-12, 2027-04-23
    S9 System test, regression :t31, 2027-04-26, 2027-05-07
    S10 UAT support :t32, 2027-05-10, 2027-05-21
    section Release
    S9 SEC review and VAPT :crit, v1, 2027-04-26, 2027-05-07
    S10 UAT and release :crit, v2, 2027-05-10, 2027-05-21
    section Milestones
    M-001 Handover and repo/CI baseline ready :milestone, m001, 2027-01-04, 0d
    M-002 Platform core ready; API contract frozen for  :milestone, m002, 2027-01-29, 0d
    M-003 Core happy path US-001 – US-004 works end to  :milestone, m003, 2027-03-26, 0d
    M-004 Increment 1 feature complete and deployed to  :milestone, m004, 2027-04-23, 0d
    M-005 QA execution and SEC VAPT complete :milestone, m005, 2027-05-07, 0d
    M-006 UAT sign-off and release readiness REL-1.0.0 :milestone, m006, 2027-05-14, 0d
    M-007 Production release REL-1.0.0 :milestone, m007, 2027-05-21, 0d
```

### 4.2 External and cross-role dependencies (to RAID as D-###)

| D | Dependency | Owner | Need-by | Blocks | Ref | Status |
|---|---|---|---|---|---|---|
| D-001 | AWS account ownership for dev, staging and production | Client via BA | 2026-12-28 | M-001; TASK-002 | Q-50, Q-72 | Need-by confirmed (Q-72) |
| D-002 | OPS repo setup sign-off, CI, AWS dev environment | OPS | 2026-12-31 | M-001; G4 approval (Rule 02) | Q-75 | Need-by confirmed (Q-75) |
| D-003 | openapi.yaml generated from LLD §6 and linted | SA | 2026-12-31 | M-001; API and web clients | Q-74 | Need-by confirmed (Q-74) |
| D-004 | Named DEV, REV, QA and UX holders in TEAM.md | BA | 2027-01-04 | Assignment; separation of duties on PRs | Q-72 | Need-by confirmed (Q-72) |
| D-005 | Staff sign-in method confirmed (password only as designed, or 2FA) | Client via BA | 2027-01-04 | Staff auth items; 2FA would need a new LLD version | Q-47(3) | Need-by confirmed (Q-72) |
| D-006 | LLD minor version: Q-61 formula, Q-63(2) error codes, ADR-010 and ADR-011 | SA | 2027-01-15 | M-002; TC-068, TC-231 | Q-74 | Need-by confirmed (Q-74) |
| D-007 | User stories for the 33 deferred ACs (staged need-by dates in Q-72) | BA | 2027-01-15 → 2027-03-26 | Items waiting on D-007 | Q-72 | Need-by confirmed (Q-72) |
| D-008 | Missing UI screens in EN and TA (staged need-by dates in Q-73) | UX | 2027-01-18 → 2027-04-12 | Items waiting on D-008 | Q-73 | Need-by confirmed (Q-73) |
| D-009 | Q-64 answer (test-OTP limits; Maestro convention) | SA | 2027-01-29 | TASK-028, TASK-045 | Q-74 | Need-by confirmed (Q-74) |
| D-010 | Company name, logo and brand colours | Client via BA | 2027-02-01 | Branding (AC-007); UI Q-D | Q-72 | Need-by confirmed (Q-72) |
| D-011 | SMS provider and TRAI DLT registration (entity, sender, EN/TA templates) | Client via BA | 2027-02-26 | Notifications (AC-056 – 062, 078); OTP SMS in staging | Q-50, Q-72 | Need-by confirmed (Q-72) |
| D-012 | Reminder lead time (also drives when cycle-2+ dues are raised) | Client via BA | 2027-03-01 | DueReminderJob; 8 blocked TCs | Q-54, Q-72 | Need-by confirmed (Q-72) |
| D-013 | Firebase, Apple Developer and Google Play accounts | Client via BA | 2027-03-01 | Push (TASK-077); release builds | Q-50, Q-72 | Need-by confirmed (Q-72) |
| D-014 | Tamil copy reviewed by a native speaker or translator | Client via BA | 2027-03-15 | Tamil UI and templates; UI Q-A | Q-72 | Need-by confirmed (Q-72) |
| D-015 | Android and iOS device and OS list | QA | 2027-03-26 | TC-227, TC-228 | Q-76 | Need-by confirmed (Q-76) |
| D-016 | Uptime, backups, RPO/RTO and retention; supported browsers and response-time target | Client via BA | 2027-03-29 | TASK-126; TC-229, TC-230 | Q-47(1), Q-47(4) | Need-by confirmed (Q-72) |
| D-017 | Staging environment and deploy pipeline | OPS | 2027-04-09 | M-004 | Q-75 | Need-by confirmed (Q-75) |
| D-018 | Client's scheme rule values for UAT | Client (owner) via BA | 2027-04-26 | M-006 | Q-72 | Need-by confirmed (Q-72) |
| D-019 | SEC review and VAPT window 2027-04-26 – 05-05; retest 05-10 – 05-12 | SEC | 2027-04-26 | M-005 | Q-77 | Need-by confirmed (Q-77) |
| D-020 | Pre-launch legal validation | Client via BA | 2027-05-07 | M-006, M-007 | Q-47(2) | Need-by confirmed (Q-72) |
| D-021 | Tamil Nadu regulatory approval details for each live group | Client | Before each group is activated in production | Go-live of each group | Scope §11 | Per group, before activation |

## 5. Estimation basis

- **Method.** Bottom-up from LLD v0.2: 117 operations (§6), 39 entities (§3), 5 worker jobs, the roles matrix (§7) and the error catalogue (§9). Screens come from UI Design v0.1 (SCR-001 – 009, SCR-101 – 111). Where a screen does not exist yet, the estimate is by analogy with the nearest designed screen.
- **Unit of estimate.** Most-likely ideal hours per item, with every item at 12 h (two days) or less so it maps to one board task (SPM-04).
- **What an estimate includes.** Code, unit tests, DEV-written API integration tests for the item's ACs (A-005, Q-76), migrations for the item's entities, EN and TA strings, and opening the PR. Review effort sits in the 20 % reserve.
- **Uncertainty.** Planned totals are API 508 h, web 276 h, mobile 116 h and QA 250 h. The expected range is −10 % to +25 %. The upper end comes from the 33 ACs without stories, the roughly 20 web and mobile screens without designs, and late client answers. A +25 % overrun on web would add about one sprint (R-001).
- **Buffers.** One ceremony day per sprint. A 20 % reserve per person per sprint for PR review, defect fixing, QA retest and environment issues. S9 and S10 are whole reserve sprints for developers (system-test defects, VAPT fixes, UAT fixes).
- **Same-sprint pairs.** A few web or QA items use an API item built in the same sprint (customer registration, groups, the overdue list). The API item is sequenced first in the sprint, and web works against the generated contract until it lands (R-012).
- **Not estimated here.** OPS and SEC items carry PM estimates for OPS and SEC to confirm (Q-75, Q-77). The client's own tasks (DLT registration, legal validation, UAT) are dependencies, not items.
- **Holidays.** Tamil Nadu 2027 public holidays as reported when the list was announced. The official G.O. is not yet verified (A-007, R-010). Sources: [DT Next](https://www.dtnext.in/news/tamilnadu/tamil-nadu-announces-2027-public-holidays-7-long-weekend-opportunities-on-the-calendar), [Goodreturns](https://www.goodreturns.in/news/tamil-nadu-holidays-2027-government-announces-24-public-holidays-check-full-list-and-long-weekends-1543037.html), [Office Holidays](https://www.officeholidays.com/countries/india/tamil-nadu/2027).

## 6. Coverage check

Each Increment 1 REQ maps to at least one TASK and one TC. Rows follow the approved Test Cases v0.2 traceability matrix.

| REQ | AC | Story | TASK(s) | TC(s) |
|---|---|---|---|---|
| REQ-FR-001, REQ-NFR-001 | AC-001 | — (Q-72) | TASK-006, TASK-011, TASK-020, TASK-025, TASK-132; QA: TASK-029, TASK-044, TASK-128 | TC-001, TC-002, TC-003, TC-004, TC-005, TC-006 |
| REQ-FR-002 | AC-002 | — (Q-72) | TASK-007, TASK-008, TASK-020, TASK-024, TASK-039; QA: TASK-044 | TC-007, TC-008, TC-009, TC-010, TC-011, TC-012 |
| REQ-FR-002 | AC-003 | US-005 | TASK-020, TASK-039, TASK-083, TASK-106; QA: TASK-044 | TC-013 |
| REQ-FR-003 | AC-004 | — (Q-72) | TASK-021, TASK-040; QA: TASK-045 | TC-014, TC-015, TC-016 |
| REQ-FR-011, REQ-NFR-002 | AC-005 | — (Q-72) | TASK-022, TASK-026, TASK-054, TASK-059; QA: TASK-045 | TC-017, TC-018, TC-019 |
| REQ-FR-011 | AC-006 | — (Q-72) | TASK-022, TASK-026; QA: TASK-045 | TC-020, TC-021, TC-022 |
| REQ-NFR-018 | AC-007 | — (Q-72) | TASK-002, TASK-012, TASK-014, TASK-021, TASK-023, TASK-040, TASK-126; QA: TASK-045 | TC-023, TC-024 |
| REQ-FR-004 | AC-008 | US-001 | TASK-031, TASK-032, TASK-042; QA: TASK-062 | TC-025, TC-026, TC-027 |
| REQ-FR-005 | AC-009 | US-001 | TASK-033, TASK-055; QA: TASK-063 | TC-042, TC-043 |
| REQ-FR-006 | AC-010 | US-001 | TASK-047, TASK-055; QA: TASK-063 | TC-047 |
| REQ-FR-007 | AC-011 | US-001 | TASK-034, TASK-043; QA: TASK-063 | TC-048, TC-049 |
| REQ-FR-008 | AC-012 | US-001 | TASK-031, TASK-042; QA: TASK-062 | TC-025, TC-028 |
| REQ-NFR-006 | AC-013 | — (Q-72) | TASK-019, TASK-035, TASK-041, TASK-056; QA: TASK-064 | TC-056, TC-057, TC-058, TC-059, TC-060 |
| REQ-NFR-003, REQ-NFR-004 | AC-014 | — (Q-72) | TASK-017, TASK-030, TASK-033, TASK-035, TASK-056, TASK-109, TASK-126, TASK-132, TASK-135; QA: TASK-064 | TC-061, TC-062, TC-063 |
| REQ-FR-012, REQ-NFR-013 | AC-015 | US-002 | TASK-036, TASK-057; QA: TASK-078 | TC-064, TC-065 |
| REQ-FR-015, REQ-NFR-013 | AC-016 | US-002 | TASK-048, TASK-073; QA: TASK-079 | TC-088 |
| REQ-FR-015, REQ-NFR-006 | AC-017 | US-002 | TASK-019, TASK-036, TASK-041; QA: TASK-078 | TC-074, TC-077, TC-078 |
| REQ-FR-013 | AC-018 | US-002 | TASK-046, TASK-058; QA: TASK-079 | TC-079, TC-081 |
| REQ-FR-014 | AC-019 | US-002 | TASK-048; QA: TASK-079 | TC-093 |
| REQ-FR-016 | AC-020 | US-002 | TASK-047, TASK-073; QA: TASK-079 | TC-082 |
| REQ-FR-009 | AC-021 | US-002 | TASK-047, TASK-073; QA: TASK-079 | TC-083, TC-084, TC-085 |
| REQ-FR-010 | AC-022 | US-002 | TASK-047, TASK-068; QA: TASK-093 | TC-094 |
| REQ-FR-017, REQ-NFR-009 | AC-023 | US-002 | TASK-048, TASK-073; QA: TASK-079 | TC-089, TC-090, TC-091 |
| REQ-FR-018 | AC-024 | US-003 | TASK-049; QA: TASK-079, TASK-093 | TC-092, TC-097 |
| REQ-FR-020 | AC-025 | US-003 | TASK-050, TASK-074; QA: TASK-093 | TC-099, TC-100, TC-101 |
| REQ-FR-021 | AC-026 | US-003 | TASK-051, TASK-052, TASK-054, TASK-061, TASK-075; QA: TASK-094 | TC-111, TC-112, TC-113 |
| REQ-FR-022 | AC-027 | US-003 | TASK-051, TASK-080, TASK-092; QA: TASK-094 | TC-118, TC-119 |
| REQ-FR-023 | AC-028 | — (Q-72) | TASK-080, TASK-081; QA: TASK-094, TASK-113 | TC-119, TC-122, TC-123, TC-124, TC-125, TC-126 |
| REQ-FR-024 | AC-029 | US-003 | TASK-009, TASK-050; QA: TASK-093 | TC-107 |
| REQ-FR-025, REQ-NFR-006 | AC-030 | — (Q-72) | TASK-019, TASK-041, TASK-072, TASK-108; QA: TASK-095 | TC-127, TC-128, TC-129, TC-130, TC-131 |
| REQ-FR-026 | AC-031 | — (Q-72) | TASK-053, TASK-076; QA: TASK-095 | TC-132, TC-133, TC-134, TC-135 |
| REQ-FR-028 | AC-034 | US-004 | TASK-065, TASK-089; QA: TASK-114 | TC-136 |
| REQ-FR-029 | AC-035 | US-004 | TASK-066, TASK-089; QA: TASK-114 | TC-144, TC-145 |
| REQ-FR-030 (WEB) | AC-036 | US-004 | TASK-065, TASK-089; QA: TASK-114 | TC-142, TC-143 |
| REQ-FR-064, REQ-FR-032 | AC-037 | US-004 | TASK-066, TASK-089; QA: TASK-114 | TC-146, TC-147, TC-148, TC-149 |
| REQ-FR-033 | AC-038 | US-004 | TASK-068, TASK-090; QA: TASK-115 | TC-154 |
| REQ-FR-034 | AC-039 | US-004 | TASK-068; QA: TASK-114, TASK-115 | TC-144, TC-155 |
| REQ-FR-035 | AC-040 | — (Q-72) | TASK-071, TASK-091; QA: TASK-115 | TC-165, TC-166, TC-167, TC-168, TC-169, TC-170, TC-171 |
| REQ-FR-036 | AC-041 | US-004 | TASK-067, TASK-071, TASK-090; QA: TASK-115 | TC-163, TC-164, TC-168 |
| REQ-FR-037 | AC-042 | US-004 | TASK-069, TASK-090; QA: TASK-115 | TC-157, TC-158 |
| REQ-FR-038 | AC-043 | US-004 | TASK-060, TASK-070, TASK-088; QA: TASK-115 | TC-160, TC-161, TC-162 |
| REQ-FR-039 | AC-044 | US-004 | TASK-068, TASK-090; QA: TASK-115 | TC-156 |
| REQ-NFR-012 | AC-045 | US-004 | TASK-066; QA: TASK-114 | TC-152, TC-153 |
| REQ-FR-040 | AC-048 | US-005 | TASK-082, TASK-088, TASK-105, TASK-111; QA: TASK-123 | TC-173, TC-174, TC-175, TC-181 |
| REQ-FR-041 | AC-049 | US-005 | TASK-083, TASK-105; QA: TASK-123 | TC-182 |
| REQ-FR-042 | AC-050 | US-005 | TASK-083, TASK-106; QA: TASK-123 | TC-183, TC-184 |
| REQ-FR-042 | AC-051 | US-005 | TASK-083, TASK-106; QA: TASK-123 | TC-185, TC-186, TC-187 |
| REQ-FR-043 | AC-052 | US-005 | TASK-084, TASK-107; QA: TASK-124 | TC-189, TC-190 |
| REQ-FR-044 | AC-053 | — (Q-72) | TASK-085, TASK-107; QA: TASK-123, TASK-124 | TC-179, TC-180, TC-194, TC-195, TC-196 |
| REQ-FR-045 | AC-054 | US-005 | TASK-086; QA: TASK-124 | TC-200 |
| REQ-FR-046 | AC-055 | — (Q-72) | TASK-104, TASK-121; QA: TASK-124 | TC-202, TC-203 |
| REQ-FR-047 | AC-056 | — (Q-72) | TASK-099; QA: TASK-127 | TC-204 |
| REQ-FR-048 | AC-057 | — (Q-72) | TASK-081, TASK-092, TASK-097; QA: TASK-127 | TC-205, TC-206 |
| REQ-FR-049 | AC-058 | — (Q-72) | TASK-097; QA: TASK-127 | TC-207 |
| REQ-FR-050 | AC-059 | — (Q-72) | TASK-097; QA: TASK-127 | TC-208 |
| REQ-FR-051 | AC-060 | — (Q-72) | TASK-097; QA: TASK-127 | TC-209 |
| REQ-FR-052 | AC-061 | — (Q-72) | TASK-097; QA: TASK-127 | TC-210 |
| REQ-FR-053 | AC-062 | — (Q-72) | TASK-097, TASK-111; QA: TASK-127 | TC-211 |
| REQ-FR-054 | AC-063 | — (Q-72) | TASK-054, TASK-059, TASK-060, TASK-088, TASK-110, TASK-112; QA: TASK-127 | TC-213, TC-214 |
| REQ-NFR-015 | AC-064 | — (Q-72) | TASK-005, TASK-010, TASK-013, TASK-022, TASK-025, TASK-027; QA: TASK-127 | TC-215, TC-216, TC-217 |
| REQ-FR-056 | AC-066 | — (Q-72) | TASK-087, TASK-118; QA: TASK-128 | TC-218 |
| REQ-FR-058 | AC-067 | — (Q-72) | TASK-088, TASK-100, TASK-112, TASK-119; QA: TASK-128 | TC-219, TC-220 |
| REQ-FR-059 | AC-068 | — (Q-72) | TASK-101, TASK-120; QA: TASK-128 | TC-221 |
| REQ-FR-060 | AC-069 | — (Q-72) | TASK-101, TASK-120; QA: TASK-128 | TC-222 |
| REQ-FR-062 | AC-070 | — (Q-72) | TASK-102, TASK-103, TASK-120; QA: TASK-128 | TC-223, TC-224 |
| REQ-FR-063 | AC-071 | — (Q-72) | TASK-017, TASK-038, TASK-109; QA: TASK-128 | TC-225 |
| REQ-NFR-005 | AC-072 | — (Q-72) | TASK-004, TASK-018, TASK-072; QA: TASK-095, TASK-128 | TC-127, TC-128, TC-226 |
| REQ-NFR-011 | AC-075 | US-005 | TASK-084; QA: TASK-124 | TC-197 |
| REQ-NFR-014 | AC-076 | — (Q-72) | TASK-001, TASK-013, TASK-096, TASK-122, TASK-133; QA: TASK-129 | TC-227, TC-228, TC-229 |
| REQ-NFR-016 | AC-077 | — (Q-72) | TASK-096, TASK-117; QA: TASK-129 | TC-230 |
| REQ-NFR-019 | AC-078 | — (Q-72) | TASK-037, TASK-077, TASK-098; QA: TASK-127 | TC-204, TC-205, TC-207, TC-208, TC-209, TC-210, TC-211, TC-212 |
| REQ-FR-004 | AC-079 | US-001 | TASK-031, TASK-042; QA: TASK-062 | TC-029, TC-030 |
| REQ-FR-004 | AC-080 | US-001 | TASK-003, TASK-031, TASK-042; QA: TASK-062 | TC-027, TC-031, TC-032, TC-033, TC-034, TC-035, TC-036, TC-037 |
| REQ-FR-005 | AC-081 | US-001 | TASK-030, TASK-033, TASK-055; QA: TASK-063 | TC-038, TC-039, TC-040, TC-041 |
| REQ-FR-006 | AC-082 | US-001 | TASK-034, TASK-055; QA: TASK-063 | TC-044, TC-045, TC-046 |
| REQ-FR-007 | AC-083 | US-001 | TASK-034, TASK-043, TASK-055; QA: TASK-063 | TC-050, TC-051, TC-052, TC-053 |
| REQ-FR-001, REQ-NFR-001 | AC-084 | US-001 | TASK-032, TASK-034; QA: TASK-063 | TC-054, TC-055 |
| REQ-FR-012 | AC-085 | US-002 | TASK-036, TASK-057; QA: TASK-078 | TC-066, TC-067, TC-068 |
| REQ-FR-015 | AC-086 | US-002 | TASK-036, TASK-057; QA: TASK-078 | TC-069, TC-070, TC-071, TC-072, TC-073 |
| REQ-FR-015, REQ-NFR-006 | AC-087 | US-002 | TASK-036, TASK-057; QA: TASK-078 | TC-074, TC-075, TC-076 |
| REQ-FR-013 | AC-088 | US-002 | TASK-046, TASK-058; QA: TASK-079 | TC-079, TC-080 |
| REQ-FR-016 | AC-089 | US-002 | TASK-047, TASK-073; QA: TASK-079 | TC-086, TC-087 |
| REQ-FR-017, REQ-FR-018 | AC-090 | US-002 | TASK-048, TASK-073; QA: TASK-079 | TC-092 |
| REQ-FR-001, REQ-NFR-001 | AC-091 | US-002 | TASK-046; QA: TASK-079 | TC-095, TC-096 |
| REQ-FR-018 | AC-092 | US-003 | TASK-049; QA: TASK-093 | TC-098 |
| REQ-FR-020 | AC-093 | US-003 | TASK-050, TASK-074; QA: TASK-093 | TC-102, TC-103, TC-104, TC-105, TC-106 |
| REQ-FR-024 | AC-094 | US-003 | TASK-009, TASK-050, TASK-074; QA: TASK-093 | TC-107, TC-108, TC-109, TC-110 |
| REQ-FR-021 | AC-095 | US-003 | TASK-051, TASK-075; QA: TASK-094 | TC-114, TC-115, TC-116 |
| REQ-FR-021, REQ-NFR-005 | AC-096 | US-003 | TASK-051, TASK-075; QA: TASK-094 | TC-111 |
| REQ-FR-020 | AC-097 | US-003 | TASK-052, TASK-075; QA: TASK-094 | TC-117 |
| REQ-FR-001, REQ-NFR-001 | AC-098 | US-003 | TASK-050; QA: TASK-094 | TC-120, TC-121 |
| REQ-FR-028 | AC-099 | US-004 | TASK-065; QA: TASK-114 | TC-137, TC-138, TC-139, TC-140 |
| REQ-FR-028, REQ-NFR-012 | AC-100 | US-004 | TASK-065; QA: TASK-114 | TC-141 |
| REQ-FR-032, REQ-FR-036 | AC-101 | US-004 | TASK-066, TASK-067, TASK-089; QA: TASK-114 | TC-150, TC-151 |
| REQ-FR-037 | AC-102 | US-004 | TASK-069; QA: TASK-115 | TC-159 |
| REQ-FR-001, REQ-NFR-001 | AC-103 | US-004 | TASK-071; QA: TASK-115 | TC-172 |
| REQ-FR-041 | AC-104 | US-005 | TASK-082, TASK-105; QA: TASK-123 | TC-176, TC-177 |
| REQ-FR-042 | AC-105 | US-005 | TASK-083, TASK-105; QA: TASK-123 | TC-178, TC-179, TC-180, TC-181, TC-231 |
| REQ-FR-042 | AC-106 | US-005 | TASK-083; QA: TASK-123 | TC-188 |
| REQ-FR-043 | AC-107 | US-005 | TASK-084, TASK-107; QA: TASK-124 | TC-191, TC-192, TC-193 |
| REQ-FR-043, REQ-NFR-005 | AC-108 | US-005 | TASK-084, TASK-107; QA: TASK-124 | TC-190 |
| REQ-FR-045 | AC-109 | US-005 | TASK-086; QA: TASK-124 | TC-198, TC-199 |
| REQ-FR-001, REQ-NFR-001 | AC-110 | US-005 | TASK-083; QA: TASK-124 | TC-201 |
| REQ-NFR-007, REQ-NFR-008 | — (no AC; Q-47(1)) | — | TASK-126 | — (no AC yet) |
| REQ-NFR-010 | — (no AC; Q-47(2)) | — | — (client responsibility; gate condition on M-006) | — |

**Result:** all 103 Increment 1 ACs are in at least one DEV item, and all 231 TCs (TC-001 – TC-231) are in a QA execution item. REQ-NFR-007 and 008 are covered through the production-environment OPS item; REQ-NFR-010 is a gate condition on M-006. **Gaps:** 33 ACs have no story yet (Q-72); about 20 screens have no design yet (Q-73); 23 TCs are blocked on open questions (Test Cases §3.3).

## 7. Risks, assumptions and decisions (link to RAID)

`RAID_LOG.md` does not exist yet. The PM enters these rows when the plan is approved.

| R | Summary | Impact | Mitigation / owner |
|---|---|---|---|
| R-001 | Web is the critical path: one DEV-WEB with 276 h planned, at 70 – 77 % of net from S3 to S8 | Any web slip moves M-004 and the release | Contract-first work with mocks; weekly burn-up; re-forecast at M-003. The option to add web capacity stays with the BA. PM |
| R-002 | 33 ACs have no story (Q-72) and about 20 screens have no design (Q-73) | Blocks the flagged items from S2 onwards | BA and UX confirmed staged need-by dates (Q-72, Q-73; D-007, D-008); check at each sprint review. BA / UX |
| R-003 | Client third-party set-up: DLT registration lead time; Firebase, Apple and Google accounts (Q-50) | Notifications, push and store release blocked | Client confirmed 2027-02-26 and 2027-03-01 (Q-72); log adapter in non-prod. BA |
| R-004 | One QA for 231 TCs | Execution falls behind; G6 slips | Split accepted (Q-76): DEV automates API cases, QA runs them and owns UI automation. PM / QA |
| R-005 | No REV holder named; the single web and mobile developers cannot approve their own PRs (team mode) | PRs wait for review | BA names the REV holders by 2027-01-04 (Q-72) |
| R-006 | Open client decisions: Q-47(3) staff 2FA, Q-54 reminder lead time, Q-47(4) browsers and performance target | Rework (2FA means a new LLD version); 8 TCs blocked | Client confirmed need-by dates (Q-72; D-005, D-012, D-016). BA |
| R-007 | OPS repo sign-off and the openapi.yaml lint are not done | G4 cannot be approved (Rule 02); S1 starts without a contract | OPS and SA confirmed 2026-12-31 (Q-75, Q-74); M-001. OPS / SA |
| R-008 | First iOS and Play store review time is unknown | M-007 store availability may slip | Internal testing tracks from S8; submit early in S10. OPS |
| R-009 | Pre-launch legal validation (Q-47(2)) is outside the team's control | Go-live blocked | Client confirmed 2027-05-07 (Q-72). BA |
| R-010 | The holiday calendar comes from press reports of the 2027 list | Capacity off by a day | Confirm against the G.O. before S1. PM |
| R-011 | The mobile developer has about 180 h spare in S1 – S8 (opportunity) | Idle cost | BA decision: keep as reserve for defects and store readiness (Q-72). PM |
| R-012 | Same-sprint pairs of an API item and its consumer | Late integration within the sprint | API item first; contract mocks. DEV |

| A | Assumption | Confirm with |
|---|---|---|
| A-004 | 6 productive hours a day; one day per sprint for ceremonies; 80 % feature cap; all five people full time on P007 | BA: roster by 2027-01-04 (Q-72); leave to be deducted when named |
| A-005 | DEV writes API integration tests for each item's ACs inside the estimate; QA executes them and owns UI automation | Accepted by QA (Q-76) |
| A-006 | Non-prod uses the SMS `log` adapter and the fixed test OTP (Q-63); real SMS from staging once Q-50 closes | SA |
| A-007 | Tamil Nadu 2027 public holidays as announced; no individual leave known yet | PM (G.O.); BA (leave) |
| A-008 | OPS and SEC effort is outside the dev team capacity; the PM estimates need confirming | Dates confirmed (Q-75, Q-77); effort to be confirmed by OPS and SEC |
| A-009 | Increment 2 is not planned here and needs its own G3 and G4 | SA (Q-52) |

Existing assumption A-003 (prized tickets keep paying until closure) and the three SA assumptions in LLD §14 are still pending client confirmation through the BA. The plan builds what the approved LLD specifies.

## 8. Open questions

| Q | Question | To | Blocks | Status |
|---|---|---|---|---|
| Q-72 | Stories for the 33 deferred ACs; client need-by dates; roster and REV; use of the mobile slack | BA | Items waiting on D-007; M-001; D-001, 004, 005, 007, 010 – 014, 016, 018, 020 | Answered: dates confirmed; roster by 2027-01-04; slack kept |
| Q-73 | Missing web and mobile screens (EN and TA), with need-by dates | UX | Items waiting on D-008 | Answered: dates confirmed |
| Q-74 | openapi.yaml lint; LLD minor version; Q-64 answer; build-order check | SA | M-001, M-002 | Answered: dates confirmed; build order matches the LLD |
| Q-75 | Repo setup sign-off; dev, staging and production environments; rehearsal; dates and effort | OPS | M-001, M-004, M-006 | Answered: dates confirmed |
| Q-76 | DEV automates API-level TCs; QA owns UI automation and execution; device list | QA | QA plan; R-004 | Answered: split accepted |
| Q-77 | SEC review and VAPT window and effort | SEC | M-005 | Answered: window confirmed |
| Q-47(1) – (4) | Backups and retention; legal validator; staff sign-in; browsers and performance | Client via BA | D-005, 016, 020 | Open; client confirmed answer dates (Q-72) |
| Q-50 | SMS and DLT provider; owners of the AWS, Firebase, Apple and Google accounts | Client via BA | D-001, 011, 013 | Open; client confirmed answer dates (Q-72) |
| Q-52 | Increment 2 design approach | SA | INC-2 planning | Open (existing) |
| Q-54 | Reminder lead time | Client via BA | D-012; 8 TCs | Open; client confirmed answer by 2027-03-01 (Q-72) |
| Q-64 | Test-OTP limits; Maestro convention | SA | 3 TCs; TASK-028 | Open; SA confirmed answer by 2027-01-29 (Q-74) |
| UI Q-G | Move the Figma file from the Starter team to the project team | PM | M-001 | Open (PM action before S1) |

## 9. Review and approval

| Role | What to check | Name | Decision | Date |
|---|---|---|---|---|
| SA | Breakdown and sequence match LLD v0.2 (build order confirmed in Q-74) | | | |
| QA | Testing windows and TC alignment with Test Cases v0.2 (Q-76) | | | |
| BA | Plan approval, task assignment, Workspace publish | | | |

Approval is recorded in the portal. After approval, the tasks go on the board as `Proposed`, the BA assigns them, and Stage 12 (team creation and developer setup split) follows.

## 10. Revision history

| Version | Date | Author | Change | Reason |
|---|---|---|---|---|
| v0.1 | 2026-12-12 | PM | First draft: S0 – S10, 135 items, 7 dated milestones, 103 of 103 ACs and 231 of 231 TCs covered | Stage 11 (PM request) |
| v0.2 | 2026-12-12 | PM | Applied the answers to Q-72 – Q-77: need-by dates confirmed (§4.2 status column); items wait on D-### dependencies instead of open queries; assumptions A-004, A-005, A-008 and risks R-002 – R-011 updated; mobile slack kept as reserve. No change to sprints, estimates or milestone dates | Q-72 – Q-77 |

```json
{
  "project": "P007",
  "increment": "INC-1",
  "version": "v0.2",
  "status": "Draft",
  "sprints": [
    {
      "ref": "S0",
      "name": "S0 — Readiness",
      "start": "2026-12-14",
      "end": "2026-12-31",
      "goal": "Readiness: OPS repo, CI, dev environment; contract lint; roster; G4 approval",
      "working_days": null,
      "capacity_hours": null,
      "planned_hours": 24
    },
    {
      "ref": "S1",
      "name": "S1 — 2027-01-04 to 2027-01-15",
      "start": "2027-01-04",
      "end": "2027-01-15",
      "goal": "Platform foundation: API skeleton, migrations, RBAC, staff auth, idempotency; web and app scaffolds and component libraries; QA test plan and datasets",
      "working_days": 9,
      "capacity_hours": 192.0,
      "planned_hours": 132
    },
    {
      "ref": "S2",
      "name": "S2 — 2027-01-18 to 2027-01-29",
      "start": "2027-01-18",
      "end": "2027-01-29",
      "goal": "Shared kernel and M1: audit, ledger, approvals, staff and settings, customer OTP; staff sign-in UI; app OTP sign-in",
      "working_days": 8,
      "capacity_hours": 168.0,
      "planned_hours": 116
    },
    {
      "ref": "S3",
      "name": "S3 — 2027-02-01 to 2027-02-12",
      "start": "2027-02-01",
      "end": "2027-02-12",
      "goal": "M2 onboarding and M3 scheme APIs, worker and outbox; staff, settings, approvals and customer registration screens; app agreement acceptance; QA M1",
      "working_days": 10,
      "capacity_hours": 216.0,
      "planned_hours": 154
    },
    {
      "ref": "S4",
      "name": "S4 — 2027-02-15 to 2027-02-26",
      "start": "2027-02-15",
      "end": "2027-02-26",
      "goal": "M3 groups and activation, M4 dues and collections APIs; onboarding and scheme screens; app home, ticket and payments; QA M2",
      "working_days": 10,
      "capacity_hours": 216.0,
      "planned_hours": 182
    },
    {
      "ref": "S5",
      "name": "S5 — 2027-03-01 to 2027-03-12",
      "start": "2027-03-01",
      "end": "2027-03-12",
      "goal": "M5 auctions and payment adjustments APIs; group activation, collections and cash settlement screens; app push; QA M3",
      "working_days": 9,
      "capacity_hours": 192.0,
      "planned_hours": 142
    },
    {
      "ref": "S6",
      "name": "S6 — 2027-03-15 to 2027-03-26",
      "start": "2027-03-15",
      "end": "2027-03-26",
      "goal": "M6 prizes and cycle, overdue, dashboard APIs; auction and overdue screens; QA M4 (core happy path US-001 to US-004 end to end)",
      "working_days": 9,
      "capacity_hours": 192.0,
      "planned_hours": 138
    },
    {
      "ref": "S7",
      "name": "S7 — 2027-03-29 to 2027-04-09",
      "start": "2027-03-29",
      "end": "2027-04-09",
      "goal": "M7 notifications, M8 reports, group closure APIs; prize, payout, adjustment and log screens; app auction, prize and statement views; staging; QA M4 late payment, M5",
      "working_days": 9,
      "capacity_hours": 192.0,
      "planned_hours": 169
    },
    {
      "ref": "S8",
      "name": "S8 — 2027-04-12 to 2027-04-23",
      "start": "2027-04-12",
      "end": "2027-04-23",
      "goal": "Web dashboard, reports and closure; app release builds; capacity data; QA M6 (Increment 1 feature complete on staging)",
      "working_days": 8,
      "capacity_hours": 168.0,
      "planned_hours": 78
    },
    {
      "ref": "S9",
      "name": "S9 — 2027-04-26 to 2027-05-07",
      "start": "2027-04-26",
      "end": "2027-05-07",
      "goal": "System test, NFR cases, full regression, SEC review and VAPT, defect fixing (G6)",
      "working_days": 10,
      "capacity_hours": 216.0,
      "planned_hours": 79
    },
    {
      "ref": "S10",
      "name": "S10 — 2027-05-10 to 2027-05-21",
      "start": "2027-05-10",
      "end": "2027-05-21",
      "goal": "UAT, VAPT retest, production readiness and release REL-1.0.0 (G7)",
      "working_days": 9,
      "capacity_hours": 192.0,
      "planned_hours": 22
    }
  ],
  "items": [
    {
      "ref": "TASK-001",
      "title": "Repo, branch protection (read back), CI for api, web and mobile; repo setup sign-off",
      "sprint": "S0",
      "owner_role": "OPS",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [],
      "req": [
        "REQ-NFR-014"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-227",
        "TC-228",
        "TC-229"
      ],
      "screens": [],
      "blocked_by": [
        "D-002"
      ]
    },
    {
      "ref": "TASK-002",
      "title": "AWS dev environment (ap-south-1): ECS, RDS PostgreSQL, S3, KMS",
      "sprint": "S0",
      "owner_role": "OPS",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-001"
      ],
      "req": [
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-023",
        "TC-024"
      ],
      "screens": [],
      "blocked_by": [
        "D-002",
        "Q-50"
      ]
    },
    {
      "ref": "TASK-003",
      "title": "API skeleton: config, error envelope, health, logging, api-contract package",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-001"
      ],
      "req": [
        "REQ-FR-004"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-080 Registration field validation"
      ],
      "test_cases": [
        "TC-027",
        "TC-031",
        "TC-032",
        "TC-033",
        "TC-034",
        "TC-035",
        "TC-036",
        "TC-037"
      ],
      "screens": [],
      "blocked_by": [
        "D-003"
      ]
    },
    {
      "ref": "TASK-004",
      "title": "Migration runner, base schema, insert-only triggers, synthetic seed framework",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-003"
      ],
      "req": [
        "REQ-NFR-005"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-072 Posted financial entries cannot be changed"
      ],
      "test_cases": [
        "TC-127",
        "TC-128",
        "TC-226"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-005",
      "title": "i18n error catalogue (packages/i18n-keys), Accept-Language",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-003"
      ],
      "req": [
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-217"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-006",
      "title": "Auth guard and RBAC PolicyGuard; deny-by-default startup check",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-003"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-NFR-001"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role"
      ],
      "test_cases": [
        "TC-001",
        "TC-002",
        "TC-003",
        "TC-004",
        "TC-005"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-007",
      "title": "Staff login with lockout (ES256 JWT)",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-006",
        "TASK-004"
      ],
      "req": [
        "REQ-FR-002"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user"
      ],
      "test_cases": [
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012"
      ],
      "screens": [],
      "blocked_by": [
        "Q-47(3)"
      ]
    },
    {
      "ref": "TASK-008",
      "title": "Staff refresh, logout, change and reset password",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-007"
      ],
      "req": [
        "REQ-FR-002"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user"
      ],
      "test_cases": [
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-009",
      "title": "Idempotency-Key middleware for money and bid operations",
      "sprint": "S1",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-FR-024"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-029 Same payment posted only once",
        "AC-094 Duplicate bank reference and idempotency handling"
      ],
      "test_cases": [
        "TC-107",
        "TC-108",
        "TC-109",
        "TC-110"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-010",
      "title": "Web scaffold: routing, i18n EN/TA, design tokens",
      "sprint": "S1",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-001"
      ],
      "req": [
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-215"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-011",
      "title": "Generated API client and auth interceptor",
      "sprint": "S1",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-010",
        "TASK-003"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-NFR-001"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role"
      ],
      "test_cases": [
        "TC-006"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-012",
      "title": "Component library part 1 (tokens and first 8 components)",
      "sprint": "S1",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-010"
      ],
      "req": [
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-023"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-013",
      "title": "KMP scaffold: Ktor client, flavours, i18n EN/TA",
      "sprint": "S1",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-001"
      ],
      "req": [
        "REQ-NFR-014",
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-064 English / Tamil interface switch",
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-216",
        "TC-227",
        "TC-228"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-014",
      "title": "App theme and components from the Figma library",
      "sprint": "S1",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-013"
      ],
      "req": [
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-024"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-015",
      "title": "Test plan, synthetic datasets (D-STAFF to D-FILES), smoke-suite selection",
      "sprint": "S1",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-FR-002",
        "REQ-FR-004",
        "REQ-FR-005",
        "REQ-FR-006",
        "REQ-FR-007",
        "REQ-FR-008",
        "REQ-FR-011",
        "REQ-FR-012",
        "REQ-FR-013",
        "REQ-FR-015",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-FR-020",
        "REQ-FR-021",
        "REQ-FR-028",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-033",
        "REQ-FR-037",
        "REQ-FR-040",
        "REQ-FR-042",
        "REQ-FR-043",
        "REQ-FR-045",
        "REQ-FR-064",
        "REQ-NFR-002",
        "REQ-NFR-005",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-001",
        "US-002",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user",
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-008 Manager registers a customer with all details",
        "AC-009 KYC document marked verified",
        "AC-012 Unique customer ID",
        "AC-013 Bank-detail change needs a second approver",
        "AC-015 Owner creates a scheme type without software change",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-018 Group saved with unique ID and values",
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-026 Receipt issued on accountant verification",
        "AC-034 Manager schedules the auction round",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-038 Single lowest valid bid wins automatically",
        "AC-042 Dividend calculation (test example)",
        "AC-048 Prize statement on portal and app",
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-052 Completed only after bank reference and settlement",
        "AC-054 Cycle repeats until every ticket has won",
        "AC-081 KYC upload type and size limits",
        "AC-082 Approval needs a verified ID document",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-087 Rule-set self-approval refused; supersede on approval",
        "AC-088 Group needs an active rule set; created as draft",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-105 Payment request rules: one live, not already paid",
        "AC-108 Settlement completes payout and posts ledger"
      ],
      "test_cases": [
        "TC-007",
        "TC-017",
        "TC-025",
        "TC-038",
        "TC-042",
        "TC-045",
        "TC-052",
        "TC-056",
        "TC-064",
        "TC-074",
        "TC-079",
        "TC-092",
        "TC-099",
        "TC-111",
        "TC-136",
        "TC-142",
        "TC-146",
        "TC-154",
        "TC-157",
        "TC-173",
        "TC-178",
        "TC-183",
        "TC-190",
        "TC-200"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-016",
      "title": "Playwright harness; move the 14 skeleton drafts to apps/web/e2e",
      "sprint": "S1",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-010"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-004",
        "REQ-FR-005",
        "REQ-FR-012",
        "REQ-FR-013",
        "REQ-FR-017",
        "REQ-FR-020",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-036",
        "REQ-FR-040",
        "REQ-FR-062",
        "REQ-FR-064",
        "REQ-NFR-001",
        "REQ-NFR-009",
        "REQ-NFR-013",
        "REQ-NFR-014",
        "REQ-NFR-015"
      ],
      "story": [
        "US-001",
        "US-002",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-008 Manager registers a customer with all details",
        "AC-009 KYC document marked verified",
        "AC-015 Owner creates a scheme type without software change",
        "AC-018 Group saved with unique ID and values",
        "AC-023 Activation refused with the missing item named",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-041 Auction record shows bids, result and minutes",
        "AC-048 Prize statement on portal and app",
        "AC-064 English / Tamil interface switch",
        "AC-070 Excel / PDF export matches the screen",
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-006",
        "TC-026",
        "TC-043",
        "TC-065",
        "TC-081",
        "TC-091",
        "TC-101",
        "TC-142",
        "TC-149",
        "TC-164",
        "TC-174",
        "TC-215",
        "TC-223",
        "TC-229"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-017",
      "title": "shared/audit: activity log and data-access log writers",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-FR-063",
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-071 Staff actions in the activity log",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-061",
        "TC-062",
        "TC-063",
        "TC-225"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-018",
      "title": "shared/ledger: insert-only ledger service",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-NFR-005"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-072 Posted financial entries cannot be changed"
      ],
      "test_cases": [
        "TC-127",
        "TC-128",
        "TC-226"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-019",
      "title": "shared/approval maker-checker kernel and approvals operations",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-017"
      ],
      "req": [
        "REQ-FR-015",
        "REQ-FR-025",
        "REQ-NFR-006"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-013 Bank-detail change needs a second approver",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-030 Reversal or correction only after a second approver"
      ],
      "test_cases": [
        "TC-056",
        "TC-057",
        "TC-058",
        "TC-059",
        "TC-060",
        "TC-074",
        "TC-077",
        "TC-078",
        "TC-127",
        "TC-128",
        "TC-129",
        "TC-130",
        "TC-131"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-020",
      "title": "Staff users and permissions operations (7)",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-008",
        "TASK-017"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-002",
        "REQ-NFR-001"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-002 Owner creates and deactivates a staff user",
        "AC-003 Prize approval needs the prize-approval permission"
      ],
      "test_cases": [
        "TC-001",
        "TC-002",
        "TC-003",
        "TC-004",
        "TC-005",
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012",
        "TC-013"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-021",
      "title": "Company settings, logo upload URL, receipt series",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-020"
      ],
      "req": [
        "REQ-FR-003",
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-004 Receipt carries company profile and next series number",
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-014",
        "TC-015",
        "TC-016"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-022",
      "title": "Customer OTP request and verify with rate limits; getMe, preferences",
      "sprint": "S2",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-006"
      ],
      "req": [
        "REQ-FR-011",
        "REQ-NFR-002",
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-006 Wrong OTP is refused",
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-018",
        "TC-019",
        "TC-020",
        "TC-021",
        "TC-022",
        "TC-217"
      ],
      "screens": [],
      "blocked_by": [
        "Q-64"
      ]
    },
    {
      "ref": "TASK-023",
      "title": "Component library part 2 (remaining 9 components)",
      "sprint": "S2",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-012"
      ],
      "req": [
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-023"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-024",
      "title": "Staff sign-in and password change",
      "sprint": "S2",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-011",
        "TASK-008"
      ],
      "req": [
        "REQ-FR-002"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user"
      ],
      "test_cases": [
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012"
      ],
      "screens": [
        "SCR-101"
      ],
      "blocked_by": [
        "Q-47(3)"
      ]
    },
    {
      "ref": "TASK-025",
      "title": "App shell, role-based menus, language switch",
      "sprint": "S2",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-024"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-NFR-001",
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-006",
        "TC-215"
      ],
      "screens": [],
      "blocked_by": [
        "D-008"
      ]
    },
    {
      "ref": "TASK-026",
      "title": "OTP sign-in and verify; on-device token storage",
      "sprint": "S2",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-022",
        "TASK-014"
      ],
      "req": [
        "REQ-FR-011",
        "REQ-NFR-002"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-006 Wrong OTP is refused"
      ],
      "test_cases": [
        "TC-017"
      ],
      "screens": [
        "SCR-001",
        "SCR-002"
      ],
      "blocked_by": [
        "Q-64"
      ]
    },
    {
      "ref": "TASK-027",
      "title": "Language switch, profile and sign-out",
      "sprint": "S2",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-026"
      ],
      "req": [
        "REQ-NFR-015"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-216"
      ],
      "screens": [],
      "blocked_by": [
        "D-008"
      ]
    },
    {
      "ref": "TASK-028",
      "title": "Maestro harness and pending-flow convention",
      "sprint": "S2",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-026"
      ],
      "req": [
        "REQ-FR-007",
        "REQ-FR-011",
        "REQ-FR-021",
        "REQ-FR-038",
        "REQ-FR-040",
        "REQ-FR-054",
        "REQ-NFR-002",
        "REQ-NFR-015"
      ],
      "story": [
        "US-001",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-011 Agreement acceptance recorded with date and time",
        "AC-026 Receipt issued on accountant verification",
        "AC-043 Dividend credited against installment where allowed",
        "AC-048 Prize statement on portal and app",
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-017",
        "TC-048",
        "TC-112",
        "TC-162",
        "TC-175",
        "TC-213",
        "TC-216"
      ],
      "screens": [],
      "blocked_by": [
        "Q-64"
      ]
    },
    {
      "ref": "TASK-029",
      "title": "Execute token and session case",
      "sprint": "S2",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 2,
      "depends_on": [
        "TASK-008"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-NFR-001"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role"
      ],
      "test_cases": [
        "TC-005"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-030",
      "title": "shared/crypto (KMS envelope, keyed hash) and shared/files (S3 pre-signed URLs)",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-002"
      ],
      "req": [
        "REQ-FR-005",
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-014 Sensitive data encrypted; access logged",
        "AC-081 KYC upload type and size limits"
      ],
      "test_cases": [
        "TC-038",
        "TC-039",
        "TC-040",
        "TC-041",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-031",
      "title": "Customer registration with validation, encryption and unique code",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-030"
      ],
      "req": [
        "REQ-FR-004",
        "REQ-FR-008"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-008 Manager registers a customer with all details",
        "AC-012 Unique customer ID",
        "AC-079 Duplicate mobile or ID document refused",
        "AC-080 Registration field validation"
      ],
      "test_cases": [
        "TC-025",
        "TC-027",
        "TC-028",
        "TC-029",
        "TC-030",
        "TC-031",
        "TC-032",
        "TC-033",
        "TC-034",
        "TC-035",
        "TC-036",
        "TC-037"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-032",
      "title": "Customer list, get (masked), update",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-031"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-004",
        "REQ-NFR-001"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-008 Manager registers a customer with all details",
        "AC-084 Accountant and customer refused onboarding actions"
      ],
      "test_cases": [
        "TC-025",
        "TC-027",
        "TC-054",
        "TC-055"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-033",
      "title": "KYC upload URL, add, list, verify, download URL",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-031"
      ],
      "req": [
        "REQ-FR-005",
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-009 KYC document marked verified",
        "AC-081 KYC upload type and size limits",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-038",
        "TC-039",
        "TC-040",
        "TC-041",
        "TC-042",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-034",
      "title": "Customer approval; agreement acceptance (staff record and app)",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-033"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-006",
        "REQ-FR-007",
        "REQ-NFR-001"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-082 Approval needs a verified ID document",
        "AC-011 Agreement acceptance recorded with date and time",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-084 Accountant and customer refused onboarding actions"
      ],
      "test_cases": [
        "TC-044",
        "TC-045",
        "TC-046",
        "TC-049",
        "TC-050",
        "TC-051",
        "TC-052",
        "TC-053",
        "TC-054",
        "TC-055"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-035",
      "title": "Bank-detail change via maker-checker; sensitive-data reveal",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-031",
        "TASK-019"
      ],
      "req": [
        "REQ-NFR-003",
        "REQ-NFR-004",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-013 Bank-detail change needs a second approver",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-056",
        "TC-057",
        "TC-058",
        "TC-059",
        "TC-060",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-036",
      "title": "Scheme types; rule proposal and approval",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-019"
      ],
      "req": [
        "REQ-FR-012",
        "REQ-FR-015",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-015 Owner creates a scheme type without software change",
        "AC-085 Scheme type consistency and unique name",
        "AC-086 Scheme-rule value validation",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-087 Rule-set self-approval refused; supersede on approval"
      ],
      "test_cases": [
        "TC-064",
        "TC-066",
        "TC-067",
        "TC-068",
        "TC-069",
        "TC-070",
        "TC-071",
        "TC-072",
        "TC-073",
        "TC-074",
        "TC-075",
        "TC-076",
        "TC-077",
        "TC-078"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-037",
      "title": "Worker entry point, pg-boss, outbox dispatcher",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-NFR-019"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-078 Every notification by SMS and push"
      ],
      "test_cases": [
        "TC-204",
        "TC-205",
        "TC-207",
        "TC-208",
        "TC-209",
        "TC-210",
        "TC-211",
        "TC-212"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-038",
      "title": "Activity-log and data-access-log listing operations",
      "sprint": "S3",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-017"
      ],
      "req": [
        "REQ-FR-063"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-071 Staff actions in the activity log"
      ],
      "test_cases": [
        "TC-225"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-039",
      "title": "Staff management screens",
      "sprint": "S3",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-020",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-002"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user",
        "AC-003 Prize approval needs the prize-approval permission"
      ],
      "test_cases": [
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012",
        "TC-013"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-040",
      "title": "Company settings and receipt series screens",
      "sprint": "S3",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-021",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-003",
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-004 Receipt carries company profile and next series number",
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-023"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-041",
      "title": "Approvals inbox (maker-checker decide)",
      "sprint": "S3",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-019",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-015",
        "REQ-FR-025",
        "REQ-NFR-006"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-013 Bank-detail change needs a second approver",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-030 Reversal or correction only after a second approver"
      ],
      "test_cases": [
        "TC-056",
        "TC-057",
        "TC-058",
        "TC-059",
        "TC-060",
        "TC-074",
        "TC-077",
        "TC-078",
        "TC-127",
        "TC-128",
        "TC-129",
        "TC-130",
        "TC-131"
      ],
      "screens": [],
      "blocked_by": [
        "D-008"
      ]
    },
    {
      "ref": "TASK-042",
      "title": "Customers list and register customer",
      "sprint": "S3",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-032",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-004",
        "REQ-FR-008"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-008 Manager registers a customer with all details",
        "AC-012 Unique customer ID",
        "AC-079 Duplicate mobile or ID document refused",
        "AC-080 Registration field validation"
      ],
      "test_cases": [
        "TC-026"
      ],
      "screens": [
        "SCR-102",
        "SCR-103"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-043",
      "title": "Scheme agreement accept",
      "sprint": "S3",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-034",
        "TASK-026"
      ],
      "req": [
        "REQ-FR-007"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-011 Agreement acceptance recorded with date and time",
        "AC-083 Agreement acceptance repeat / missing-file rules"
      ],
      "test_cases": [
        "TC-048"
      ],
      "screens": [
        "SCR-005"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-044",
      "title": "Execute M1 access and staff cases",
      "sprint": "S3",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-020",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-002",
        "REQ-NFR-001"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-002 Owner creates and deactivates a staff user",
        "AC-003 Prize approval needs the prize-approval permission"
      ],
      "test_cases": [
        "TC-001",
        "TC-006",
        "TC-007",
        "TC-008",
        "TC-009",
        "TC-010",
        "TC-011",
        "TC-012",
        "TC-013"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-045",
      "title": "Execute M1 settings, OTP and branding cases",
      "sprint": "S3",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-021",
        "TASK-022",
        "TASK-026"
      ],
      "req": [
        "REQ-FR-003",
        "REQ-FR-011",
        "REQ-NFR-002",
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-004 Receipt carries company profile and next series number",
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-006 Wrong OTP is refused",
        "AC-007 Only the one company's branding and data shown"
      ],
      "test_cases": [
        "TC-014",
        "TC-015",
        "TC-016",
        "TC-017",
        "TC-018",
        "TC-019",
        "TC-020",
        "TC-021",
        "TC-022",
        "TC-023",
        "TC-024"
      ],
      "screens": [],
      "blocked_by": [
        "Q-64"
      ]
    },
    {
      "ref": "TASK-046",
      "title": "Groups: create, update, documents, regulatory approvals",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-036"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-013",
        "REQ-NFR-001"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-018 Group saved with unique ID and values",
        "AC-088 Group needs an active rule set; created as draft",
        "AC-091 Manager / accountant refused scheme and group admin"
      ],
      "test_cases": [
        "TC-079",
        "TC-080",
        "TC-095",
        "TC-096"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-047",
      "title": "Ticket assignment, list, get; eligibility",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-046",
        "TASK-034"
      ],
      "req": [
        "REQ-FR-006",
        "REQ-FR-009",
        "REQ-FR-010",
        "REQ-FR-016"
      ],
      "story": [
        "US-001",
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-010 Ticket assignment refused until customer approved",
        "AC-020 Assignment refused at the member limit",
        "AC-021 Tickets in several groups; second ticket per scheme rule",
        "AC-022 Winning ticket prized; other ticket stays eligible",
        "AC-089 Assignment refused on active group or taken number"
      ],
      "test_cases": [
        "TC-047",
        "TC-082",
        "TC-083",
        "TC-084",
        "TC-085",
        "TC-086",
        "TC-087",
        "TC-094"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-048",
      "title": "Activation check and activation; pin rules, cycle 1",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-047"
      ],
      "req": [
        "REQ-FR-014",
        "REQ-FR-015",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-NFR-009",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-016 Activation refused while scheme rules unset; no defaults",
        "AC-023 Activation refused with the missing item named",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-019 Groups are independent of each other"
      ],
      "test_cases": [
        "TC-088",
        "TC-089",
        "TC-090",
        "TC-092",
        "TC-093"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-049",
      "title": "GenerateDuesJob and listDues",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-048",
        "TASK-037"
      ],
      "req": [
        "REQ-FR-018"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-092 Dues job re-run creates no duplicates"
      ],
      "test_cases": [
        "TC-092",
        "TC-097",
        "TC-098"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-050",
      "title": "Record payment with validation; list and get payments",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-049",
        "TASK-009"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-020",
        "REQ-FR-024",
        "REQ-NFR-001"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-029 Same payment posted only once",
        "AC-093 Payment amount, reference and date validation",
        "AC-094 Duplicate bank reference and idempotency handling",
        "AC-098 Manager / customer refused payment actions"
      ],
      "test_cases": [
        "TC-099",
        "TC-100",
        "TC-102",
        "TC-103",
        "TC-104",
        "TC-105",
        "TC-106",
        "TC-107",
        "TC-108",
        "TC-109",
        "TC-110",
        "TC-120",
        "TC-121"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-051",
      "title": "Verify payment: ledger posting, due update, receipt number",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-050",
        "TASK-018"
      ],
      "req": [
        "REQ-FR-021",
        "REQ-FR-022",
        "REQ-NFR-005"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-026 Receipt issued on accountant verification",
        "AC-095 Self-verification, not-pending, no-series refused",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-027 Due status paid / partial / overdue with history"
      ],
      "test_cases": [
        "TC-111",
        "TC-113",
        "TC-114",
        "TC-115",
        "TC-116",
        "TC-118",
        "TC-119"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-052",
      "title": "Reject wrong entry; receipt PDF",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 4,
      "depends_on": [
        "TASK-051"
      ],
      "req": [
        "REQ-FR-020",
        "REQ-FR-021"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-097 Wrong entry rejected with reason before verification",
        "AC-026 Receipt issued on accountant verification"
      ],
      "test_cases": [
        "TC-111",
        "TC-113",
        "TC-117"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-053",
      "title": "Cash settlement preview, create, list",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-051"
      ],
      "req": [
        "REQ-FR-026"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-031 Day's cash settlement recorded"
      ],
      "test_cases": [
        "TC-132",
        "TC-133",
        "TC-134",
        "TC-135"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-054",
      "title": "Customer self-service: tickets, dues, payments, receipts, devices",
      "sprint": "S4",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-022",
        "TASK-051"
      ],
      "req": [
        "REQ-FR-011",
        "REQ-FR-021",
        "REQ-FR-054",
        "REQ-NFR-002"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-026 Receipt issued on accountant verification",
        "AC-005 Customer OTP sign-in; sees own tickets only"
      ],
      "test_cases": [
        "TC-018",
        "TC-019",
        "TC-111",
        "TC-113",
        "TC-214"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-055",
      "title": "Customer detail: KYC, approval, agreement record",
      "sprint": "S4",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-034",
        "TASK-042"
      ],
      "req": [
        "REQ-FR-005",
        "REQ-FR-006",
        "REQ-FR-007"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-009 KYC document marked verified",
        "AC-081 KYC upload type and size limits",
        "AC-082 Approval needs a verified ID document",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-010 Ticket assignment refused until customer approved"
      ],
      "test_cases": [
        "TC-043"
      ],
      "screens": [
        "SCR-104"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-056",
      "title": "Bank-detail change request and sensitive-data reveal",
      "sprint": "S4",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-035",
        "TASK-055"
      ],
      "req": [
        "REQ-NFR-003",
        "REQ-NFR-004",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-013 Bank-detail change needs a second approver",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-056",
        "TC-057",
        "TC-058",
        "TC-059",
        "TC-060",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-057",
      "title": "Scheme types and rule set (pending approval)",
      "sprint": "S4",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-036",
        "TASK-041"
      ],
      "req": [
        "REQ-FR-012",
        "REQ-FR-015",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-015 Owner creates a scheme type without software change",
        "AC-085 Scheme type consistency and unique name",
        "AC-086 Scheme-rule value validation",
        "AC-087 Rule-set self-approval refused; supersede on approval"
      ],
      "test_cases": [
        "TC-065"
      ],
      "screens": [
        "SCR-105"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-058",
      "title": "Groups: create, detail, documents, regulatory approval",
      "sprint": "S4",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-046",
        "TASK-057"
      ],
      "req": [
        "REQ-FR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-018 Group saved with unique ID and values",
        "AC-088 Group needs an active rule set; created as draft"
      ],
      "test_cases": [
        "TC-081"
      ],
      "screens": [
        "SCR-106"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-059",
      "title": "Home: my tickets",
      "sprint": "S4",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-054",
        "TASK-026"
      ],
      "req": [
        "REQ-FR-011",
        "REQ-FR-054",
        "REQ-NFR-002"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions"
      ],
      "test_cases": [
        "TC-017",
        "TC-213"
      ],
      "screens": [
        "SCR-003"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-060",
      "title": "Ticket detail with effective installment",
      "sprint": "S4",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-059"
      ],
      "req": [
        "REQ-FR-038",
        "REQ-FR-054"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-043 Dividend credited against installment where allowed",
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions"
      ],
      "test_cases": [
        "TC-162",
        "TC-213"
      ],
      "screens": [
        "SCR-004"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-061",
      "title": "Payments and receipts",
      "sprint": "S4",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-054",
        "TASK-059"
      ],
      "req": [
        "REQ-FR-021"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-026 Receipt issued on accountant verification"
      ],
      "test_cases": [
        "TC-112"
      ],
      "screens": [
        "SCR-006",
        "SCR-007"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-062",
      "title": "Execute M2 registration and validation cases",
      "sprint": "S4",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-032",
        "TASK-042"
      ],
      "req": [
        "REQ-FR-004",
        "REQ-FR-008"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-008 Manager registers a customer with all details",
        "AC-012 Unique customer ID",
        "AC-079 Duplicate mobile or ID document refused",
        "AC-080 Registration field validation"
      ],
      "test_cases": [
        "TC-025",
        "TC-026",
        "TC-027",
        "TC-028",
        "TC-029",
        "TC-030",
        "TC-031",
        "TC-032",
        "TC-033",
        "TC-034",
        "TC-035",
        "TC-036",
        "TC-037"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-063",
      "title": "Execute M2 KYC, approval and agreement cases",
      "sprint": "S4",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-034",
        "TASK-043"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-005",
        "REQ-FR-006",
        "REQ-FR-007",
        "REQ-NFR-001"
      ],
      "story": [
        "US-001"
      ],
      "acceptance_criteria": [
        "AC-009 KYC document marked verified",
        "AC-010 Ticket assignment refused until customer approved",
        "AC-011 Agreement acceptance recorded with date and time",
        "AC-081 KYC upload type and size limits",
        "AC-082 Approval needs a verified ID document",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-084 Accountant and customer refused onboarding actions"
      ],
      "test_cases": [
        "TC-038",
        "TC-039",
        "TC-040",
        "TC-041",
        "TC-042",
        "TC-043",
        "TC-044",
        "TC-045",
        "TC-046",
        "TC-047",
        "TC-048",
        "TC-049",
        "TC-050",
        "TC-051",
        "TC-052",
        "TC-053",
        "TC-054",
        "TC-055"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-064",
      "title": "Execute M2 bank-detail and sensitive-data cases",
      "sprint": "S4",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-035"
      ],
      "req": [
        "REQ-NFR-003",
        "REQ-NFR-004",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-013 Bank-detail change needs a second approver",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-056",
        "TC-057",
        "TC-058",
        "TC-059",
        "TC-060",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-065",
      "title": "Auction rounds: schedule, open, list, get (screen data)",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-048"
      ],
      "req": [
        "REQ-FR-028",
        "REQ-FR-030 (WEB)",
        "REQ-NFR-012"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-034 Manager schedules the auction round",
        "AC-099 Round scheduling validation",
        "AC-100 Round cannot open before its scheduled start",
        "AC-036 Auction screen shows value, range, timing, current lowest"
      ],
      "test_cases": [
        "TC-136",
        "TC-137",
        "TC-138",
        "TC-139",
        "TC-140",
        "TC-141",
        "TC-143"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-066",
      "title": "Place bid with row lock, server time and validation",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-065",
        "TASK-009"
      ],
      "req": [
        "REQ-FR-029",
        "REQ-FR-032",
        "REQ-FR-036",
        "REQ-FR-064",
        "REQ-NFR-012"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-035 Bid for a prized or ineligible ticket rejected",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-045 Server timestamp; winner decided on the server",
        "AC-101 Bids outside the open window refused and logged"
      ],
      "test_cases": [
        "TC-144",
        "TC-145",
        "TC-146",
        "TC-147",
        "TC-148",
        "TC-150",
        "TC-151",
        "TC-152",
        "TC-153"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-067",
      "title": "Bid list with rejected bids and entering user",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 4,
      "depends_on": [
        "TASK-066"
      ],
      "req": [
        "REQ-FR-032",
        "REQ-FR-036"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-101 Bids outside the open window refused and logged",
        "AC-041 Auction record shows bids, result and minutes"
      ],
      "test_cases": [
        "TC-150",
        "TC-151",
        "TC-163",
        "TC-168"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-068",
      "title": "Close round: winner selection, prized marking",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-066"
      ],
      "req": [
        "REQ-FR-010",
        "REQ-FR-033",
        "REQ-FR-034",
        "REQ-FR-039"
      ],
      "story": [
        "US-002",
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-038 Single lowest valid bid wins automatically",
        "AC-039 A ticket that has won cannot win again",
        "AC-044 Winner marked prized; no automatic payment approval",
        "AC-022 Winning ticket prized; other ticket stays eligible"
      ],
      "test_cases": [
        "TC-094",
        "TC-144",
        "TC-154",
        "TC-155",
        "TC-156"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-069",
      "title": "Dividend calculation and negative-dividend guard",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-068"
      ],
      "req": [
        "REQ-FR-037"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-042 Dividend calculation (test example)",
        "AC-102 Close refused when discount is below commission"
      ],
      "test_cases": [
        "TC-157",
        "TC-158",
        "TC-159"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-070",
      "title": "DividendCreditJob",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-069",
        "TASK-049"
      ],
      "req": [
        "REQ-FR-038"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-043 Dividend credited against installment where allowed"
      ],
      "test_cases": [
        "TC-160",
        "TC-161"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-071",
      "title": "Held rounds: interrupt, owner decision, minutes",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-068"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-035",
        "REQ-FR-036",
        "REQ-NFR-001"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-040 Ties, no bids, interruptions held for owner decision",
        "AC-041 Auction record shows bids, result and minutes",
        "AC-103 Accountant cannot run auctions; can view"
      ],
      "test_cases": [
        "TC-163",
        "TC-165",
        "TC-166",
        "TC-167",
        "TC-168",
        "TC-169",
        "TC-170",
        "TC-171",
        "TC-172"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-072",
      "title": "Payment reversal and correction via maker-checker",
      "sprint": "S5",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-051",
        "TASK-019"
      ],
      "req": [
        "REQ-FR-025",
        "REQ-NFR-005",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-030 Reversal or correction only after a second approver",
        "AC-072 Posted financial entries cannot be changed"
      ],
      "test_cases": [
        "TC-127",
        "TC-128",
        "TC-129",
        "TC-130",
        "TC-131",
        "TC-226"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-073",
      "title": "Group tickets and activation check",
      "sprint": "S5",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-048",
        "TASK-058"
      ],
      "req": [
        "REQ-FR-009",
        "REQ-FR-015",
        "REQ-FR-016",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-NFR-009",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-020 Assignment refused at the member limit",
        "AC-021 Tickets in several groups; second ticket per scheme rule",
        "AC-023 Activation refused with the missing item named",
        "AC-089 Assignment refused on active group or taken number",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-016 Activation refused while scheme rules unset; no defaults"
      ],
      "test_cases": [
        "TC-091"
      ],
      "screens": [
        "SCR-106"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-074",
      "title": "Collections: record payment",
      "sprint": "S5",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-050",
        "TASK-073"
      ],
      "req": [
        "REQ-FR-020",
        "REQ-FR-024"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-093 Payment amount, reference and date validation",
        "AC-094 Duplicate bank reference and idempotency handling"
      ],
      "test_cases": [
        "TC-101"
      ],
      "screens": [
        "SCR-107"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-075",
      "title": "Collections: verify and reject payments",
      "sprint": "S5",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-052",
        "TASK-074"
      ],
      "req": [
        "REQ-FR-020",
        "REQ-FR-021",
        "REQ-NFR-005"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-026 Receipt issued on accountant verification",
        "AC-095 Self-verification, not-pending, no-series refused",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-097 Wrong entry rejected with reason before verification"
      ],
      "test_cases": [
        "TC-111",
        "TC-112",
        "TC-113",
        "TC-114",
        "TC-115",
        "TC-116",
        "TC-117"
      ],
      "screens": [
        "SCR-108"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-076",
      "title": "Cash settlement",
      "sprint": "S5",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-053",
        "TASK-074"
      ],
      "req": [
        "REQ-FR-026"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-031 Day's cash settlement recorded"
      ],
      "test_cases": [
        "TC-132",
        "TC-133",
        "TC-134",
        "TC-135"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-077",
      "title": "Push notifications (FCM / APNs) registration and handling",
      "sprint": "S5",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-054",
        "TASK-059"
      ],
      "req": [
        "REQ-NFR-019"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-078 Every notification by SMS and push"
      ],
      "test_cases": [
        "TC-204",
        "TC-205",
        "TC-207",
        "TC-208",
        "TC-209",
        "TC-210",
        "TC-211",
        "TC-212"
      ],
      "screens": [],
      "blocked_by": [
        "Q-50"
      ]
    },
    {
      "ref": "TASK-078",
      "title": "Execute M3 scheme and rule cases",
      "sprint": "S5",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-036",
        "TASK-057"
      ],
      "req": [
        "REQ-FR-012",
        "REQ-FR-015",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002"
      ],
      "acceptance_criteria": [
        "AC-015 Owner creates a scheme type without software change",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-085 Scheme type consistency and unique name",
        "AC-086 Scheme-rule value validation",
        "AC-087 Rule-set self-approval refused; supersede on approval"
      ],
      "test_cases": [
        "TC-064",
        "TC-065",
        "TC-066",
        "TC-067",
        "TC-068",
        "TC-069",
        "TC-070",
        "TC-071",
        "TC-072",
        "TC-073",
        "TC-074",
        "TC-075",
        "TC-076",
        "TC-077",
        "TC-078"
      ],
      "screens": [],
      "blocked_by": [
        "D-003"
      ]
    },
    {
      "ref": "TASK-079",
      "title": "Execute M3 group, ticket and activation cases",
      "sprint": "S5",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-048",
        "TASK-073"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-009",
        "REQ-FR-013",
        "REQ-FR-014",
        "REQ-FR-015",
        "REQ-FR-016",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-NFR-001",
        "REQ-NFR-009",
        "REQ-NFR-013"
      ],
      "story": [
        "US-002",
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-016 Activation refused while scheme rules unset; no defaults",
        "AC-018 Group saved with unique ID and values",
        "AC-019 Groups are independent of each other",
        "AC-020 Assignment refused at the member limit",
        "AC-021 Tickets in several groups; second ticket per scheme rule",
        "AC-023 Activation refused with the missing item named",
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-088 Group needs an active rule set; created as draft",
        "AC-089 Assignment refused on active group or taken number",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-091 Manager / accountant refused scheme and group admin"
      ],
      "test_cases": [
        "TC-079",
        "TC-080",
        "TC-081",
        "TC-082",
        "TC-083",
        "TC-084",
        "TC-085",
        "TC-086",
        "TC-087",
        "TC-088",
        "TC-089",
        "TC-090",
        "TC-091",
        "TC-092",
        "TC-093",
        "TC-095",
        "TC-096"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-080",
      "title": "OverdueJob and late penalties (3 methods)",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-049"
      ],
      "req": [
        "REQ-FR-022",
        "REQ-FR-023"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-028 Late penalty and bid eligibility per scheme",
        "AC-027 Due status paid / partial / overdue with history"
      ],
      "test_cases": [
        "TC-118",
        "TC-119",
        "TC-122",
        "TC-123",
        "TC-124",
        "TC-125",
        "TC-126"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-081",
      "title": "Overdue follow-up list; overdue bid eligibility",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 4,
      "depends_on": [
        "TASK-080"
      ],
      "req": [
        "REQ-FR-023",
        "REQ-FR-048"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-057 Overdue notice and staff follow-up list",
        "AC-028 Late penalty and bid eligibility per scheme"
      ],
      "test_cases": [
        "TC-119",
        "TC-122",
        "TC-123",
        "TC-124",
        "TC-125",
        "TC-126",
        "TC-206"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-082",
      "title": "Prize statement and pre-payment checks",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-069"
      ],
      "req": [
        "REQ-FR-040",
        "REQ-FR-041"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-048 Prize statement on portal and app",
        "AC-104 Pre-payment checks: security docs and liability"
      ],
      "test_cases": [
        "TC-173",
        "TC-176",
        "TC-177",
        "TC-181"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-083",
      "title": "Prize payment request: prepare, submit, decide",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-082",
        "TASK-019"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-002",
        "REQ-FR-041",
        "REQ-FR-042",
        "REQ-NFR-001"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-049 Submission refused until pre-payment checks recorded",
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-051 Preparer or submitter cannot approve",
        "AC-003 Prize approval needs the prize-approval permission",
        "AC-105 Payment request rules: one live, not already paid",
        "AC-106 New request after rejection; rejected stays final",
        "AC-110 Role refusals across the prize steps"
      ],
      "test_cases": [
        "TC-013",
        "TC-178",
        "TC-179",
        "TC-180",
        "TC-181",
        "TC-182",
        "TC-183",
        "TC-184",
        "TC-185",
        "TC-186",
        "TC-187",
        "TC-188",
        "TC-201",
        "TC-231"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-084",
      "title": "Payout reference and settlement confirmation",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-083",
        "TASK-018"
      ],
      "req": [
        "REQ-FR-043",
        "REQ-NFR-005",
        "REQ-NFR-011"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-052 Completed only after bank reference and settlement",
        "AC-107 Payout reference state, amount and duplicate checks",
        "AC-108 Settlement completes payout and posts ledger",
        "AC-075 System only records; never holds funds"
      ],
      "test_cases": [
        "TC-189",
        "TC-190",
        "TC-191",
        "TC-192",
        "TC-193"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-085",
      "title": "Payout failed and payout reversal",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-084"
      ],
      "req": [
        "REQ-FR-044"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-053 No double payout; pending, failed, reversed shown"
      ],
      "test_cases": [
        "TC-179",
        "TC-180",
        "TC-194",
        "TC-195",
        "TC-196"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-086",
      "title": "Cycle progression and group completion",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-084",
        "TASK-049"
      ],
      "req": [
        "REQ-FR-045"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-054 Cycle repeats until every ticket has won",
        "AC-109 Next round during prize payment; group completes"
      ],
      "test_cases": [
        "TC-198",
        "TC-199",
        "TC-200"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-087",
      "title": "Owner dashboard",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-051",
        "TASK-082"
      ],
      "req": [
        "REQ-FR-056"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-066 Owner dashboard figures"
      ],
      "test_cases": [
        "TC-218"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-088",
      "title": "Customer self-service: auctions, prizes, dividend credits, ticket statement",
      "sprint": "S6",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-054",
        "TASK-082",
        "TASK-070"
      ],
      "req": [
        "REQ-FR-038",
        "REQ-FR-040",
        "REQ-FR-054",
        "REQ-FR-058"
      ],
      "story": [
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-067 Scheme-, customer- and ticket-wise statements",
        "AC-043 Dividend credited against installment where allowed",
        "AC-048 Prize statement on portal and app"
      ],
      "test_cases": [
        "TC-160",
        "TC-161",
        "TC-173",
        "TC-181",
        "TC-214",
        "TC-219",
        "TC-220"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-089",
      "title": "Auction round: schedule, open, live bid entry",
      "sprint": "S6",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-067",
        "TASK-073"
      ],
      "req": [
        "REQ-FR-028",
        "REQ-FR-029",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-036",
        "REQ-FR-064"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-034 Manager schedules the auction round",
        "AC-035 Bid for a prized or ineligible ticket rejected",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-101 Bids outside the open window refused and logged"
      ],
      "test_cases": [
        "TC-142",
        "TC-149"
      ],
      "screens": [
        "SCR-109"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-090",
      "title": "Auction round closed: winner, dividend, minutes",
      "sprint": "S6",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-069",
        "TASK-089"
      ],
      "req": [
        "REQ-FR-033",
        "REQ-FR-036",
        "REQ-FR-037",
        "REQ-FR-039"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-038 Single lowest valid bid wins automatically",
        "AC-041 Auction record shows bids, result and minutes",
        "AC-042 Dividend calculation (test example)",
        "AC-044 Winner marked prized; no automatic payment approval"
      ],
      "test_cases": [
        "TC-164"
      ],
      "screens": [
        "SCR-110"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-091",
      "title": "Held round: owner decision",
      "sprint": "S6",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-071",
        "TASK-090"
      ],
      "req": [
        "REQ-FR-035"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-040 Ties, no bids, interruptions held for owner decision"
      ],
      "test_cases": [
        "TC-165",
        "TC-166",
        "TC-167",
        "TC-168",
        "TC-169",
        "TC-170",
        "TC-171"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-092",
      "title": "Dues and overdue follow-up list",
      "sprint": "S6",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-081",
        "TASK-075"
      ],
      "req": [
        "REQ-FR-022",
        "REQ-FR-048"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-027 Due status paid / partial / overdue with history",
        "AC-057 Overdue notice and staff follow-up list"
      ],
      "test_cases": [
        "TC-118",
        "TC-119",
        "TC-205",
        "TC-206"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-093",
      "title": "Execute eligibility, dues and payment-recording cases",
      "sprint": "S6",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-068",
        "TASK-050"
      ],
      "req": [
        "REQ-FR-010",
        "REQ-FR-018",
        "REQ-FR-020",
        "REQ-FR-024"
      ],
      "story": [
        "US-002",
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-022 Winning ticket prized; other ticket stays eligible",
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-029 Same payment posted only once",
        "AC-092 Dues job re-run creates no duplicates",
        "AC-093 Payment amount, reference and date validation",
        "AC-094 Duplicate bank reference and idempotency handling"
      ],
      "test_cases": [
        "TC-094",
        "TC-097",
        "TC-098",
        "TC-099",
        "TC-100",
        "TC-101",
        "TC-102",
        "TC-103",
        "TC-104",
        "TC-105",
        "TC-106",
        "TC-107",
        "TC-108",
        "TC-109",
        "TC-110"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-094",
      "title": "Execute verification, receipt and status cases",
      "sprint": "S6",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-052",
        "TASK-075",
        "TASK-061"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-020",
        "REQ-FR-021",
        "REQ-FR-022",
        "REQ-FR-023",
        "REQ-NFR-001",
        "REQ-NFR-005"
      ],
      "story": [
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-026 Receipt issued on accountant verification",
        "AC-027 Due status paid / partial / overdue with history",
        "AC-028 Late penalty and bid eligibility per scheme",
        "AC-095 Self-verification, not-pending, no-series refused",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-097 Wrong entry rejected with reason before verification",
        "AC-098 Manager / customer refused payment actions"
      ],
      "test_cases": [
        "TC-111",
        "TC-112",
        "TC-113",
        "TC-114",
        "TC-115",
        "TC-116",
        "TC-117",
        "TC-118",
        "TC-119",
        "TC-120",
        "TC-121"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-095",
      "title": "Execute adjustment and cash-settlement cases",
      "sprint": "S6",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-072",
        "TASK-053"
      ],
      "req": [
        "REQ-FR-025",
        "REQ-FR-026",
        "REQ-NFR-005",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-030 Reversal or correction only after a second approver",
        "AC-031 Day's cash settlement recorded",
        "AC-072 Posted financial entries cannot be changed"
      ],
      "test_cases": [
        "TC-127",
        "TC-128",
        "TC-129",
        "TC-130",
        "TC-131",
        "TC-132",
        "TC-133",
        "TC-134",
        "TC-135"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-096",
      "title": "Staging environment and deploy pipeline (migrations as a one-off task)",
      "sprint": "S7",
      "owner_role": "OPS",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-002"
      ],
      "req": [
        "REQ-NFR-014",
        "REQ-NFR-016"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-076 Works on Android, iOS and supported browsers",
        "AC-077 Capacity: 1,000 customers, 50 groups, 50 bidders"
      ],
      "test_cases": [
        "TC-227",
        "TC-228",
        "TC-229",
        "TC-230"
      ],
      "screens": [],
      "blocked_by": [
        "D-002"
      ]
    },
    {
      "ref": "TASK-097",
      "title": "Notification events and EN/TA templates: receipts, auctions, payouts, overdue",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-037"
      ],
      "req": [
        "REQ-FR-048",
        "REQ-FR-049",
        "REQ-FR-050",
        "REQ-FR-051",
        "REQ-FR-052",
        "REQ-FR-053"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-058 Receipt sent by SMS and push",
        "AC-059 Auction scheduling notified to all members",
        "AC-060 Bid confirmation to the ticket holder",
        "AC-061 Auction outcome notified to all members",
        "AC-062 Winner notified of payout status changes",
        "AC-057 Overdue notice and staff follow-up list"
      ],
      "test_cases": [
        "TC-206"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-098",
      "title": "SMS provider and FCM/APNs adapters; device tokens",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-097"
      ],
      "req": [
        "REQ-NFR-019"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-078 Every notification by SMS and push"
      ],
      "test_cases": [
        "TC-204",
        "TC-205",
        "TC-207",
        "TC-208",
        "TC-209",
        "TC-210",
        "TC-211",
        "TC-212"
      ],
      "screens": [],
      "blocked_by": [
        "Q-50",
        "D-007"
      ]
    },
    {
      "ref": "TASK-099",
      "title": "DueReminderJob",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-097"
      ],
      "req": [
        "REQ-FR-047"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-056 Due reminder by SMS and push"
      ],
      "test_cases": [
        "TC-204"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54",
        "D-007"
      ]
    },
    {
      "ref": "TASK-100",
      "title": "Scheme-, customer- and ticket-wise statements",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-051",
        "TASK-084"
      ],
      "req": [
        "REQ-FR-058"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-067 Scheme-, customer- and ticket-wise statements"
      ],
      "test_cases": [
        "TC-219",
        "TC-220"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-101",
      "title": "Member lists; daily collection, cash settlement and outstanding reports",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-053",
        "TASK-068"
      ],
      "req": [
        "REQ-FR-059",
        "REQ-FR-060"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-068 Prized and non-prized member lists",
        "AC-069 Daily collection, cash settlement, outstanding reports"
      ],
      "test_cases": [
        "TC-221",
        "TC-222"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-102",
      "title": "Report export job: Excel",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-100",
        "TASK-101"
      ],
      "req": [
        "REQ-FR-062"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-070 Excel / PDF export matches the screen"
      ],
      "test_cases": [
        "TC-224"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-103",
      "title": "Report export: PDF",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-102"
      ],
      "req": [
        "REQ-FR-062"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-070 Excel / PDF export matches the screen"
      ],
      "test_cases": [
        "TC-224"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-104",
      "title": "Group closure reconciliation and approval",
      "sprint": "S7",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-086"
      ],
      "req": [
        "REQ-FR-046"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-055 Closure only after reconciliation, recovery, approval"
      ],
      "test_cases": [
        "TC-202",
        "TC-203"
      ],
      "screens": [],
      "blocked_by": [
        "D-007"
      ]
    },
    {
      "ref": "TASK-105",
      "title": "Prize statement, pre-payment checks, prepare and submit",
      "sprint": "S7",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-083",
        "TASK-090"
      ],
      "req": [
        "REQ-FR-040",
        "REQ-FR-041",
        "REQ-FR-042"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-048 Prize statement on portal and app",
        "AC-049 Submission refused until pre-payment checks recorded",
        "AC-104 Pre-payment checks: security docs and liability",
        "AC-105 Payment request rules: one live, not already paid"
      ],
      "test_cases": [
        "TC-174"
      ],
      "screens": [
        "SCR-111"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-106",
      "title": "Prize payment approval decision",
      "sprint": "S7",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-105"
      ],
      "req": [
        "REQ-FR-002",
        "REQ-FR-042"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-051 Preparer or submitter cannot approve",
        "AC-003 Prize approval needs the prize-approval permission"
      ],
      "test_cases": [
        "TC-013",
        "TC-183",
        "TC-184",
        "TC-185",
        "TC-186",
        "TC-187"
      ],
      "screens": [
        "SCR-111"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-107",
      "title": "Payouts: record, confirm, fail, reversal",
      "sprint": "S7",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-085",
        "TASK-106"
      ],
      "req": [
        "REQ-FR-043",
        "REQ-FR-044",
        "REQ-NFR-005"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-052 Completed only after bank reference and settlement",
        "AC-053 No double payout; pending, failed, reversed shown",
        "AC-107 Payout reference state, amount and duplicate checks",
        "AC-108 Settlement completes payout and posts ledger"
      ],
      "test_cases": [
        "TC-179",
        "TC-180",
        "TC-189",
        "TC-190",
        "TC-191",
        "TC-192",
        "TC-193",
        "TC-194",
        "TC-195",
        "TC-196"
      ],
      "screens": [
        "SCR-111"
      ],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-108",
      "title": "Payment reversal and correction requests",
      "sprint": "S7",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-072",
        "TASK-075"
      ],
      "req": [
        "REQ-FR-025",
        "REQ-NFR-006"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-030 Reversal or correction only after a second approver"
      ],
      "test_cases": [
        "TC-127",
        "TC-128",
        "TC-129",
        "TC-130",
        "TC-131"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-109",
      "title": "Activity log and data-access log",
      "sprint": "S7",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-038",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-063",
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-071 Staff actions in the activity log",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-061",
        "TC-062",
        "TC-063",
        "TC-225"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-110",
      "title": "Auctions history",
      "sprint": "S7",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-088",
        "TASK-059"
      ],
      "req": [
        "REQ-FR-054"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions"
      ],
      "test_cases": [
        "TC-213"
      ],
      "screens": [
        "SCR-008"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-111",
      "title": "Prize statement and payment status",
      "sprint": "S7",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-088",
        "TASK-059"
      ],
      "req": [
        "REQ-FR-040",
        "REQ-FR-053"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-048 Prize statement on portal and app",
        "AC-062 Winner notified of payout status changes"
      ],
      "test_cases": [
        "TC-175",
        "TC-211"
      ],
      "screens": [
        "SCR-009"
      ],
      "blocked_by": []
    },
    {
      "ref": "TASK-112",
      "title": "Dues, dividend credits and ticket statement views",
      "sprint": "S7",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-088",
        "TASK-060"
      ],
      "req": [
        "REQ-FR-054",
        "REQ-FR-058"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-067 Scheme-, customer- and ticket-wise statements"
      ],
      "test_cases": [
        "TC-213"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-113",
      "title": "Execute late-payment cases",
      "sprint": "S7",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 5,
      "depends_on": [
        "TASK-081"
      ],
      "req": [
        "REQ-FR-023"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-028 Late penalty and bid eligibility per scheme"
      ],
      "test_cases": [
        "TC-122",
        "TC-123",
        "TC-124",
        "TC-125",
        "TC-126"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-114",
      "title": "Execute auction scheduling and bid cases",
      "sprint": "S7",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-067",
        "TASK-089"
      ],
      "req": [
        "REQ-FR-028",
        "REQ-FR-029",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-034",
        "REQ-FR-036",
        "REQ-FR-064",
        "REQ-NFR-012"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-034 Manager schedules the auction round",
        "AC-035 Bid for a prized or ineligible ticket rejected",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-039 A ticket that has won cannot win again",
        "AC-045 Server timestamp; winner decided on the server",
        "AC-099 Round scheduling validation",
        "AC-100 Round cannot open before its scheduled start",
        "AC-101 Bids outside the open window refused and logged"
      ],
      "test_cases": [
        "TC-136",
        "TC-137",
        "TC-138",
        "TC-139",
        "TC-140",
        "TC-141",
        "TC-142",
        "TC-143",
        "TC-144",
        "TC-145",
        "TC-146",
        "TC-147",
        "TC-148",
        "TC-149",
        "TC-150",
        "TC-151",
        "TC-152",
        "TC-153"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-115",
      "title": "Execute round close, dividend, minutes and held-round cases",
      "sprint": "S7",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-071",
        "TASK-091"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-033",
        "REQ-FR-034",
        "REQ-FR-035",
        "REQ-FR-036",
        "REQ-FR-037",
        "REQ-FR-038",
        "REQ-FR-039",
        "REQ-NFR-001"
      ],
      "story": [
        "US-004"
      ],
      "acceptance_criteria": [
        "AC-038 Single lowest valid bid wins automatically",
        "AC-039 A ticket that has won cannot win again",
        "AC-040 Ties, no bids, interruptions held for owner decision",
        "AC-041 Auction record shows bids, result and minutes",
        "AC-042 Dividend calculation (test example)",
        "AC-043 Dividend credited against installment where allowed",
        "AC-044 Winner marked prized; no automatic payment approval",
        "AC-102 Close refused when discount is below commission",
        "AC-103 Accountant cannot run auctions; can view"
      ],
      "test_cases": [
        "TC-154",
        "TC-155",
        "TC-156",
        "TC-157",
        "TC-158",
        "TC-159",
        "TC-160",
        "TC-161",
        "TC-162",
        "TC-163",
        "TC-164",
        "TC-165",
        "TC-166",
        "TC-167",
        "TC-168",
        "TC-169",
        "TC-170",
        "TC-171",
        "TC-172"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-116",
      "title": "Implement Playwright specs: onboarding, collections, admin",
      "sprint": "S7",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-016",
        "TASK-075"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-004",
        "REQ-FR-005",
        "REQ-FR-012",
        "REQ-FR-013",
        "REQ-FR-017",
        "REQ-FR-020",
        "REQ-FR-062",
        "REQ-NFR-001",
        "REQ-NFR-009",
        "REQ-NFR-013",
        "REQ-NFR-015"
      ],
      "story": [
        "US-001",
        "US-002",
        "US-003"
      ],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-008 Manager registers a customer with all details",
        "AC-009 KYC document marked verified",
        "AC-015 Owner creates a scheme type without software change",
        "AC-018 Group saved with unique ID and values",
        "AC-023 Activation refused with the missing item named",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-064 English / Tamil interface switch",
        "AC-070 Excel / PDF export matches the screen"
      ],
      "test_cases": [
        "TC-006",
        "TC-026",
        "TC-043",
        "TC-065",
        "TC-081",
        "TC-091",
        "TC-101",
        "TC-215",
        "TC-223"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-117",
      "title": "Synthetic capacity data generator (LLD §3.3)",
      "sprint": "S8",
      "owner_role": "DEV-API",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-004"
      ],
      "req": [
        "REQ-NFR-016"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-077 Capacity: 1,000 customers, 50 groups, 50 bidders"
      ],
      "test_cases": [
        "TC-230"
      ],
      "screens": [],
      "blocked_by": [
        "Q-47(4)"
      ]
    },
    {
      "ref": "TASK-118",
      "title": "Owner dashboard",
      "sprint": "S8",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-087",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-056"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-066 Owner dashboard figures"
      ],
      "test_cases": [
        "TC-218"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-119",
      "title": "Scheme-, customer- and ticket-wise statements",
      "sprint": "S8",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-100",
        "TASK-025"
      ],
      "req": [
        "REQ-FR-058"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-067 Scheme-, customer- and ticket-wise statements"
      ],
      "test_cases": [
        "TC-219",
        "TC-220"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-120",
      "title": "Member lists, daily reports, Excel/PDF export",
      "sprint": "S8",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-101",
        "TASK-103",
        "TASK-119"
      ],
      "req": [
        "REQ-FR-059",
        "REQ-FR-060",
        "REQ-FR-062"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-068 Prized and non-prized member lists",
        "AC-069 Daily collection, cash settlement, outstanding reports",
        "AC-070 Excel / PDF export matches the screen"
      ],
      "test_cases": [
        "TC-223"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-121",
      "title": "Group closure",
      "sprint": "S8",
      "owner_role": "DEV-WEB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-104",
        "TASK-073"
      ],
      "req": [
        "REQ-FR-046"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-055 Closure only after reconciliation, recovery, approval"
      ],
      "test_cases": [
        "TC-202",
        "TC-203"
      ],
      "screens": [],
      "blocked_by": [
        "D-007",
        "D-008"
      ]
    },
    {
      "ref": "TASK-122",
      "title": "Android and iOS release builds, signing, store listing prep",
      "sprint": "S8",
      "owner_role": "DEV-MOB",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-112"
      ],
      "req": [
        "REQ-NFR-014"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-227",
        "TC-228"
      ],
      "screens": [],
      "blocked_by": [
        "Q-50"
      ]
    },
    {
      "ref": "TASK-123",
      "title": "Execute prize statement, checks and request cases",
      "sprint": "S8",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-083",
        "TASK-106",
        "TASK-111"
      ],
      "req": [
        "REQ-FR-040",
        "REQ-FR-041",
        "REQ-FR-042",
        "REQ-FR-044"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-048 Prize statement on portal and app",
        "AC-049 Submission refused until pre-payment checks recorded",
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-051 Preparer or submitter cannot approve",
        "AC-053 No double payout; pending, failed, reversed shown",
        "AC-104 Pre-payment checks: security docs and liability",
        "AC-105 Payment request rules: one live, not already paid",
        "AC-106 New request after rejection; rejected stays final"
      ],
      "test_cases": [
        "TC-173",
        "TC-174",
        "TC-175",
        "TC-176",
        "TC-177",
        "TC-178",
        "TC-179",
        "TC-180",
        "TC-181",
        "TC-182",
        "TC-183",
        "TC-184",
        "TC-185",
        "TC-186",
        "TC-187",
        "TC-188",
        "TC-231"
      ],
      "screens": [],
      "blocked_by": [
        "D-003"
      ]
    },
    {
      "ref": "TASK-124",
      "title": "Execute payout, cycle and closure cases",
      "sprint": "S8",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-086",
        "TASK-104",
        "TASK-121"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-043",
        "REQ-FR-044",
        "REQ-FR-045",
        "REQ-FR-046",
        "REQ-NFR-001",
        "REQ-NFR-005",
        "REQ-NFR-011"
      ],
      "story": [
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-052 Completed only after bank reference and settlement",
        "AC-053 No double payout; pending, failed, reversed shown",
        "AC-054 Cycle repeats until every ticket has won",
        "AC-055 Closure only after reconciliation, recovery, approval",
        "AC-075 System only records; never holds funds",
        "AC-107 Payout reference state, amount and duplicate checks",
        "AC-108 Settlement completes payout and posts ledger",
        "AC-109 Next round during prize payment; group completes",
        "AC-110 Role refusals across the prize steps"
      ],
      "test_cases": [
        "TC-189",
        "TC-190",
        "TC-191",
        "TC-192",
        "TC-193",
        "TC-194",
        "TC-195",
        "TC-196",
        "TC-197",
        "TC-198",
        "TC-199",
        "TC-200",
        "TC-201",
        "TC-202",
        "TC-203"
      ],
      "screens": [],
      "blocked_by": [
        "Q-54"
      ]
    },
    {
      "ref": "TASK-125",
      "title": "Implement Maestro flows",
      "sprint": "S8",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-028",
        "TASK-112"
      ],
      "req": [
        "REQ-FR-007",
        "REQ-FR-011",
        "REQ-FR-021",
        "REQ-FR-038",
        "REQ-FR-040",
        "REQ-FR-054",
        "REQ-NFR-002",
        "REQ-NFR-015"
      ],
      "story": [
        "US-001",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-011 Agreement acceptance recorded with date and time",
        "AC-026 Receipt issued on accountant verification",
        "AC-043 Dividend credited against installment where allowed",
        "AC-048 Prize statement on portal and app",
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-064 English / Tamil interface switch"
      ],
      "test_cases": [
        "TC-017",
        "TC-048",
        "TC-112",
        "TC-162",
        "TC-175",
        "TC-213",
        "TC-216"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-126",
      "title": "Production environment; backups and retention per Q-47(1)",
      "sprint": "S9",
      "owner_role": "OPS",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-096"
      ],
      "req": [
        "REQ-NFR-003",
        "REQ-NFR-004",
        "REQ-NFR-018"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-007 Only the one company's branding and data shown",
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-023",
        "TC-024",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": [
        "D-002",
        "Q-47(1)"
      ]
    },
    {
      "ref": "TASK-127",
      "title": "Execute notification and self-service cases",
      "sprint": "S9",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 10,
      "depends_on": [
        "TASK-098",
        "TASK-099",
        "TASK-112"
      ],
      "req": [
        "REQ-FR-047",
        "REQ-FR-048",
        "REQ-FR-049",
        "REQ-FR-050",
        "REQ-FR-051",
        "REQ-FR-052",
        "REQ-FR-053",
        "REQ-FR-054",
        "REQ-NFR-015",
        "REQ-NFR-019"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-056 Due reminder by SMS and push",
        "AC-057 Overdue notice and staff follow-up list",
        "AC-058 Receipt sent by SMS and push",
        "AC-059 Auction scheduling notified to all members",
        "AC-060 Bid confirmation to the ticket holder",
        "AC-061 Auction outcome notified to all members",
        "AC-062 Winner notified of payout status changes",
        "AC-063 Customer sees own agreements, payments, dividends, dues, auctions",
        "AC-064 English / Tamil interface switch",
        "AC-078 Every notification by SMS and push"
      ],
      "test_cases": [
        "TC-204",
        "TC-205",
        "TC-206",
        "TC-207",
        "TC-208",
        "TC-209",
        "TC-210",
        "TC-211",
        "TC-212",
        "TC-213",
        "TC-214",
        "TC-215",
        "TC-216",
        "TC-217"
      ],
      "screens": [],
      "blocked_by": [
        "Q-50",
        "Q-54"
      ]
    },
    {
      "ref": "TASK-128",
      "title": "Execute cross-role refusal, report and audit cases",
      "sprint": "S9",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 9,
      "depends_on": [
        "TASK-120",
        "TASK-103"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-FR-056",
        "REQ-FR-058",
        "REQ-FR-059",
        "REQ-FR-060",
        "REQ-FR-062",
        "REQ-FR-063",
        "REQ-NFR-001",
        "REQ-NFR-005"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-001 Role access refused outside the role",
        "AC-066 Owner dashboard figures",
        "AC-067 Scheme-, customer- and ticket-wise statements",
        "AC-068 Prized and non-prized member lists",
        "AC-069 Daily collection, cash settlement, outstanding reports",
        "AC-070 Excel / PDF export matches the screen",
        "AC-071 Staff actions in the activity log",
        "AC-072 Posted financial entries cannot be changed"
      ],
      "test_cases": [
        "TC-002",
        "TC-003",
        "TC-004",
        "TC-218",
        "TC-219",
        "TC-220",
        "TC-221",
        "TC-222",
        "TC-223",
        "TC-224",
        "TC-225",
        "TC-226"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-129",
      "title": "Execute platform and capacity cases",
      "sprint": "S9",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-117",
        "TASK-122",
        "TASK-096"
      ],
      "req": [
        "REQ-NFR-014",
        "REQ-NFR-016"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-076 Works on Android, iOS and supported browsers",
        "AC-077 Capacity: 1,000 customers, 50 groups, 50 bidders"
      ],
      "test_cases": [
        "TC-227",
        "TC-228",
        "TC-229",
        "TC-230"
      ],
      "screens": [],
      "blocked_by": [
        "Q-47(4)"
      ]
    },
    {
      "ref": "TASK-130",
      "title": "Implement Playwright specs: auction, prize, cross-browser",
      "sprint": "S9",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 4,
      "depends_on": [
        "TASK-116"
      ],
      "req": [
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-036",
        "REQ-FR-040",
        "REQ-FR-064",
        "REQ-NFR-014"
      ],
      "story": [
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-041 Auction record shows bids, result and minutes",
        "AC-048 Prize statement on portal and app",
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-142",
        "TC-149",
        "TC-164",
        "TC-174",
        "TC-229"
      ],
      "screens": [],
      "blocked_by": [
        "Q-47(4)"
      ]
    },
    {
      "ref": "TASK-131",
      "title": "Full regression and smoke on staging",
      "sprint": "S9",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 12,
      "depends_on": [
        "TASK-096"
      ],
      "req": [
        "REQ-FR-002",
        "REQ-FR-004",
        "REQ-FR-005",
        "REQ-FR-006",
        "REQ-FR-007",
        "REQ-FR-008",
        "REQ-FR-011",
        "REQ-FR-012",
        "REQ-FR-013",
        "REQ-FR-015",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-FR-020",
        "REQ-FR-021",
        "REQ-FR-028",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-033",
        "REQ-FR-037",
        "REQ-FR-040",
        "REQ-FR-042",
        "REQ-FR-043",
        "REQ-FR-045",
        "REQ-FR-064",
        "REQ-NFR-002",
        "REQ-NFR-005",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-001",
        "US-002",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user",
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-008 Manager registers a customer with all details",
        "AC-009 KYC document marked verified",
        "AC-012 Unique customer ID",
        "AC-013 Bank-detail change needs a second approver",
        "AC-015 Owner creates a scheme type without software change",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-018 Group saved with unique ID and values",
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-026 Receipt issued on accountant verification",
        "AC-034 Manager schedules the auction round",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-038 Single lowest valid bid wins automatically",
        "AC-042 Dividend calculation (test example)",
        "AC-048 Prize statement on portal and app",
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-052 Completed only after bank reference and settlement",
        "AC-054 Cycle repeats until every ticket has won",
        "AC-081 KYC upload type and size limits",
        "AC-082 Approval needs a verified ID document",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-087 Rule-set self-approval refused; supersede on approval",
        "AC-088 Group needs an active rule set; created as draft",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-105 Payment request rules: one live, not already paid",
        "AC-108 Settlement completes payout and posts ledger"
      ],
      "test_cases": [
        "TC-007",
        "TC-017",
        "TC-025",
        "TC-038",
        "TC-042",
        "TC-045",
        "TC-052",
        "TC-056",
        "TC-064",
        "TC-074",
        "TC-079",
        "TC-092",
        "TC-099",
        "TC-111",
        "TC-136",
        "TC-142",
        "TC-146",
        "TC-154",
        "TC-157",
        "TC-173",
        "TC-178",
        "TC-183",
        "TC-190",
        "TC-200"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-132",
      "title": "Security review and VAPT on staging",
      "sprint": "S9",
      "owner_role": "SEC",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 24,
      "depends_on": [
        "TASK-096"
      ],
      "req": [
        "REQ-FR-001",
        "REQ-NFR-001",
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-014 Sensitive data encrypted; access logged",
        "AC-001 Role access refused outside the role"
      ],
      "test_cases": [
        "TC-001",
        "TC-002",
        "TC-003",
        "TC-004",
        "TC-005",
        "TC-006",
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": [
        "D-019"
      ]
    },
    {
      "ref": "TASK-133",
      "title": "Release and rollback rehearsal; store submission",
      "sprint": "S10",
      "owner_role": "OPS",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-126",
        "TASK-122"
      ],
      "req": [
        "REQ-NFR-014"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-076 Works on Android, iOS and supported browsers"
      ],
      "test_cases": [
        "TC-227",
        "TC-228",
        "TC-229"
      ],
      "screens": [],
      "blocked_by": [
        "D-002",
        "Q-50"
      ]
    },
    {
      "ref": "TASK-134",
      "title": "UAT support and production smoke",
      "sprint": "S10",
      "owner_role": "QA",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 8,
      "depends_on": [
        "TASK-126"
      ],
      "req": [
        "REQ-FR-002",
        "REQ-FR-004",
        "REQ-FR-005",
        "REQ-FR-006",
        "REQ-FR-007",
        "REQ-FR-008",
        "REQ-FR-011",
        "REQ-FR-012",
        "REQ-FR-013",
        "REQ-FR-015",
        "REQ-FR-017",
        "REQ-FR-018",
        "REQ-FR-020",
        "REQ-FR-021",
        "REQ-FR-028",
        "REQ-FR-030 (WEB)",
        "REQ-FR-032",
        "REQ-FR-033",
        "REQ-FR-037",
        "REQ-FR-040",
        "REQ-FR-042",
        "REQ-FR-043",
        "REQ-FR-045",
        "REQ-FR-064",
        "REQ-NFR-002",
        "REQ-NFR-005",
        "REQ-NFR-006",
        "REQ-NFR-013"
      ],
      "story": [
        "US-001",
        "US-002",
        "US-003",
        "US-004",
        "US-005"
      ],
      "acceptance_criteria": [
        "AC-002 Owner creates and deactivates a staff user",
        "AC-005 Customer OTP sign-in; sees own tickets only",
        "AC-008 Manager registers a customer with all details",
        "AC-009 KYC document marked verified",
        "AC-012 Unique customer ID",
        "AC-013 Bank-detail change needs a second approver",
        "AC-015 Owner creates a scheme type without software change",
        "AC-017 Scheme-rule change needs a second approver",
        "AC-018 Group saved with unique ID and values",
        "AC-024 Dues raised for every active ticket, prized included",
        "AC-025 Payment saved awaiting verification; no receipt",
        "AC-026 Receipt issued on accountant verification",
        "AC-034 Manager schedules the auction round",
        "AC-036 Auction screen shows value, range, timing, current lowest",
        "AC-037 Server bid validation: lower, within limits, in time",
        "AC-038 Single lowest valid bid wins automatically",
        "AC-042 Dividend calculation (test example)",
        "AC-048 Prize statement on portal and app",
        "AC-050 Owner or delegate approves, or rejects with reason",
        "AC-052 Completed only after bank reference and settlement",
        "AC-054 Cycle repeats until every ticket has won",
        "AC-081 KYC upload type and size limits",
        "AC-082 Approval needs a verified ID document",
        "AC-083 Agreement acceptance repeat / missing-file rules",
        "AC-087 Rule-set self-approval refused; supersede on approval",
        "AC-088 Group needs an active rule set; created as draft",
        "AC-090 Activation pins rules, sets cycle 1, queues dues",
        "AC-096 Verification posts ledger, updates due, numbers receipt",
        "AC-105 Payment request rules: one live, not already paid",
        "AC-108 Settlement completes payout and posts ledger"
      ],
      "test_cases": [
        "TC-007",
        "TC-017",
        "TC-025",
        "TC-038",
        "TC-042",
        "TC-045",
        "TC-052",
        "TC-056",
        "TC-064",
        "TC-074",
        "TC-079",
        "TC-092",
        "TC-099",
        "TC-111",
        "TC-136",
        "TC-142",
        "TC-146",
        "TC-154",
        "TC-157",
        "TC-173",
        "TC-178",
        "TC-183",
        "TC-190",
        "TC-200"
      ],
      "screens": [],
      "blocked_by": []
    },
    {
      "ref": "TASK-135",
      "title": "Retest of security fixes; SEC verdict",
      "sprint": "S10",
      "owner_role": "SEC",
      "suggested_assignee": null,
      "status": "Proposed",
      "estimate_hours": 6,
      "depends_on": [
        "TASK-132"
      ],
      "req": [
        "REQ-NFR-003",
        "REQ-NFR-004"
      ],
      "story": [],
      "acceptance_criteria": [
        "AC-014 Sensitive data encrypted; access logged"
      ],
      "test_cases": [
        "TC-061",
        "TC-062",
        "TC-063"
      ],
      "screens": [],
      "blocked_by": [
        "D-019"
      ]
    }
  ],
  "milestones": [
    {
      "ref": "M-001",
      "name": "Handover and repo/CI baseline ready",
      "date": "2027-01-04",
      "deliverables": [
        "OPS repo setup sign-off recorded in APPROVALS_LOG; branch protection read back",
        "CI pipelines for api, web and mobile green on an empty build",
        "AWS dev environment (ap-south-1) up",
        "openapi.yaml generated from LLD §6 and linted (SA)",
        "G4 sprint plan approved (SA + QA + BA); tasks assigned by the BA",
        "Stage 12 team creation and developer setup split signed off; TEAM.md names every holder",
        "Figma file moved to the project team (UI Q-G; PM action)"
      ],
      "sprint": "S1"
    },
    {
      "ref": "M-002",
      "name": "Platform core ready; API contract frozen for integration",
      "date": "2027-01-29",
      "deliverables": [
        "Staff auth, customer OTP, RBAC and idempotency on dev",
        "Shared audit, ledger and maker-checker kernel",
        "M1 staff, permissions and settings APIs",
        "LLD minor version applied (Q-61, Q-63(2)); contract v1 frozen, with later changes only through a Q-### to the SA"
      ],
      "sprint": "S2"
    },
    {
      "ref": "M-003",
      "name": "Core happy path US-001 – US-004 works end to end on dev",
      "date": "2027-03-26",
      "deliverables": [
        "Onboarding, scheme and group activation, collections with receipts, and auctions with dividend, across API, web and app views",
        "QA execution of the M1 – M4 cases done with evidence",
        "Demo to the BA; schedule re-forecast for M-004"
      ],
      "sprint": "S6"
    },
    {
      "ref": "M-004",
      "name": "Increment 1 feature complete and deployed to staging",
      "date": "2027-04-23",
      "deliverables": [
        "All 103 Increment 1 ACs built; unit and integration tests pass; coverage thresholds met; CI green",
        "Staging environment running all services; Android and iOS release-candidate builds",
        "QA execution of the M1 – M6 cases done; open defects triaged"
      ],
      "sprint": "S8"
    },
    {
      "ref": "M-005",
      "name": "QA execution and SEC VAPT complete (G6)",
      "date": "2027-05-07",
      "deliverables": [
        "All 231 TCs executed with evidence; blocked cases cleared or formally accepted",
        "No open Critical or High defects",
        "SEC verdict Go, or Go-with-accepted-risk signed by the BA and SEC"
      ],
      "sprint": "S9"
    },
    {
      "ref": "M-006",
      "name": "UAT sign-off and release readiness REL-1.0.0",
      "date": "2027-05-14",
      "deliverables": [
        "Client UAT on staging with the client's scheme rule values",
        "Release notes; rollback rehearsed; production environment ready with backups per Q-47(1)",
        "Pre-launch legal validation done by the client (Q-47(2)); DLT templates live (Q-50)"
      ],
      "sprint": "S10"
    },
    {
      "ref": "M-007",
      "name": "Production release REL-1.0.0 (G7)",
      "date": "2027-05-21",
      "deliverables": [
        "Web portal, API and worker live in production",
        "Android and iOS apps submitted to Google Play and the App Store (store approval timing is outside our control, R-008)",
        "Production smoke passed"
      ],
      "sprint": "S10"
    }
  ]
}
```
