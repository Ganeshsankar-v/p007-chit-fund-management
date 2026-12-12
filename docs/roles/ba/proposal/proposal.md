# Project Proposal — Chit Fund Management

**TZ_TBC_P_TBC_Chit_Fund_Management**

**REF NO:** TBC
**DATE:** 12/12/2026

| Prepared by: |
|---|
| TBC <br> Business Analyst <br> Tamilzorous Private Limited <br> 10, Second Floor, Tidel Neo, Karuppur (Po), Omalur (Tk) <br> Salem (Dt), Tamil Nadu 636502 <br> Mobile: TBC <br> Email id: TBC |

| Field | Value |
|---|---|
| Document type | Proposal |
| Project | Chit Fund Management (P007) |
| Client | TZ Customer |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | BA |
| Reviewers (roles) | PM (timeline, effort, commercials), SA (architecture); then CLIENT |
| Based on | Scope Document v0.1 (Stage 4), HLD v0.1 (Stage 3), Understanding Document v0.1 (Stage 2), Requirement Register v0.2 (Stage 1). All approved in the portal. |

> Owner: BA · Skill: `proposal-generation` · Stage 5 · Approved by PM + CLIENT

---

## 1. Project Overview

You run a chit fund business in Tamil Nadu and want to run it end to end in one system. Members pay a fixed installment each cycle (monthly or quarterly). Each cycle, an auction awards the pot to one eligible member who has not yet won; the lowest requested prize amount wins. The discount, less the foreman's commission, goes back to all members as a dividend.

We propose a solution in three parts:
- a **web portal** for the owner, Managers and Collection staff/Accountants;
- a **customer mobile app** for Android and iOS, with sign-in by mobile number and OTP;
- a **backend** that holds the scheme rules, the ledger and the audit trail, and sends SMS and push notifications.

Delivery is in **two increments**:
- **Increment 1** covers the full chit lifecycle. Auctions are held physically and a Manager enters the bids in the portal. All money (collections and prize payouts) moves through your own bank account, and staff record it in the system.
- **Increment 2** adds online installment payment and online bidding in the app, bank reconciliation, support tickets, a Manager dashboard and further financial reports.

The solution serves one company, in English and Tamil, and is designed to support the Chit Funds Act, 1982 and the Tamil Nadu Chit Funds Rules.

## 2. Project Objectives

The primary objectives of Chit Fund Management are:

| # | Objective | Measure of success |
|---|---|---|
| 1 | Run the full chit lifecycle in one system | Onboarding, group set-up, collection, auction, prize payment and closure are all recorded for every group |
| 2 | Keep a correct, auditable money trail | Every posting, reversal and correction can be traced to user, time and reason; no posted entry can be changed |
| 3 | Run auctions fairly and transparently | The server validates every bid and selects the winner; all bids and minutes are recorded |
| 4 | Control prize payments | No prize is paid without the three-step approval, and no prize is paid twice |
| 5 | Give customers self-service visibility | Customers see their own dues, receipts, dividends, auctions and payout status in the app, and receive SMS and push notifications |
| 6 | Let the owner configure schemes without software changes | New scheme types and all rule values are set by configuration, with no built-in defaults |

## 3. Scope of Work

| S.NO | Module | Scope | Platform(s) |
|---|---|---|---|
| 1 | Users, roles & settings | Four roles, staff and permission management, business settings, customer OTP sign-in, staff sign-in | Web, Mobile |
| 2 | Customer onboarding & KYC | Registration, manual KYC verification, Manager approval, customer ID, agreement acceptance | Web, Mobile |
| 3 | Scheme & group administration | Configurable scheme types and rules, groups, membership and tickets, eligibility, activation checks | Web |
| 4 | Collections | Dues, staff-recorded payments, verified receipts, status tracking, late-payment rules, reversals, cash settlement. *Increment 2:* online payment, bank reconciliation | Web, Mobile |
| 5 | Auction & dividend | Scheduling, staff-entered bids, server validation, automatic winner, owner decision on exceptions, minutes, dividend calculation. *Increment 2:* customer auction view and online bidding | Web, Mobile |
| 6 | Prize payment & group closure | Prize statement, pre-payment checks, three-step approval, payout record and tracking, cycle repetition, closure | Web, Mobile (view) |
| 7 | Notifications & customer self-service | SMS and push notifications, customer app views, English and Tamil. *Increment 2:* support tickets | Mobile, Web |
| 8 | Reports & audit | Owner dashboard, statements, member lists, daily reports, Excel/PDF export, activity log. *Increment 2:* Manager dashboard, bank reconciliation, dividend and commission reports | Web, Mobile (statements) |

## 4. Functional Scope

### 4.1 Users, roles & settings

**Objective**
Give each role exactly the access it needs, and let the owner manage staff, permissions and business settings.

**Functional Flow**
Owner creates staff user → assigns role and permissions → staff signs in to the portal → customer signs in to the app with mobile number + OTP → each user sees only what their role allows

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Roles | Owner, Manager, Customer/Subscriber, Collection staff/Accountant | Prize-payment approval is a permission the owner can delegate |
| Staff management | Create, change, deactivate staff; set permissions | Owner only |
| Business settings | Company profile; receipt numbering | Owner only |
| Customer sign-in | Registered mobile number + OTP | Customer sees own memberships and tickets only |
| Staff sign-in | Portal sign-in | Method to be confirmed (Q-47(3)) |

### 4.2 Customer onboarding & KYC

**Objective**
Register and approve customers with verified identity, bank and nominee details before they join a group.

**Functional Flow**
Manager registers customer → uploads identity documents → marks each document verified → Manager approves customer → customer ID issued → customer accepts the scheme agreement

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Registration | Mobile number, name, address, contact, identity documents, bank and nominee details | Web portal |
| KYC | Document upload; manual verified flag per document | No automated e-KYC |
| Approval | Manager approves before the customer can join a group | — |
| Agreement | Acceptance recorded with date and time | Web, Mobile |
| Bank-detail change | Applied only after a second authorised user approves | Maker-checker |
| Data protection | Identity and bank data encrypted; access limited and logged | — |

### 4.3 Scheme & group administration

**Objective**
Define scheme types and rules by configuration, and run many groups at the same time, each activated only when compliant.

**Functional Flow**
Owner creates scheme type → configures rules → creates group → Manager assigns tickets → agreements and regulatory approval recorded → owner activates group

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Scheme types | Chit value, tickets/rounds, frequency (monthly or quarterly), installment | No software change needed |
| Scheme rules | Commission %, bid limits, dividend allocation and timing, security/guarantor, late-payment rules | No built-in defaults; changes need maker-checker |
| Groups | Group ID, member limit, chit value, installment, duration, auction schedule | Several groups run independently |
| Membership & eligibility | Tickets up to the member limit; prized/non-prized and bid eligibility per ticket | Several tickets per customer where the scheme permits |
| Activation | Blocked until membership, signed agreements and the Tamil Nadu regulatory approval record are in place | — |

### 4.4 Collections

**Objective**
Raise every due, record every payment once, issue verified receipts and keep balances accurate.

**Functional Flow**
Cycle starts → dues raised → customer pays by cash or bank transfer → staff record the payment → accountant verifies → receipt issued and sent → status updated → day-end cash settlement

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Dues | Installment due per active ticket per cycle, prized tickets included | — |
| Payment recording | Cash and bank-transfer payments on the portal collection screen | — |
| Receipts | Unique receipt only after accountant verification | — |
| Status | Paid, pending, overdue, partially paid; outstanding balance; history | — |
| Late payment | Grace period, penalty/interest and bid eligibility as configured per scheme | — |
| Controls | Duplicate prevention; reversals and corrections only with maker-checker | — |
| Cash settlement | Reconcile the day's cash collections | — |
| Online payment | Customer pays in the app through an authorised payment provider | Increment 2; provider to be confirmed (Q-52) |
| Bank reconciliation | Reconcile bank collections against statements | Increment 2 (Q-52) |

### 4.5 Auction & dividend

**Objective**
Run each round's auction fairly on the server, pick the winner automatically, and calculate and credit dividends.

**Functional Flow**
Manager schedules round → members notified → Manager enters each bid called at the physical auction → server validates → round closed → lowest valid bid wins (or the owner decides an exception) → dividend calculated → members notified

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Scheduling | Auction for each group round | Manager |
| Bid entry | Manager enters each requested amount; it must be lower than the current lowest | Entering user recorded |
| Validation | Eligibility, bid limits and timing checked on the server | Server time |
| Winner | Lowest valid amount selected at close; a ticket can win only once | — |
| Exceptions | Equal bids, no bids or interrupted auction held for the owner's decision | Recorded in the minutes |
| Dividend | Discount, commission, dividend per ticket; credited against installment where the scheme allows | — |
| Customer auction view and online bidding | In the app | Increment 2 (Q-52) |

### 4.6 Prize payment & group closure

**Objective**
Pay each prize only after checks and a three-step approval, record the bank payout, and close the group when every cycle is complete.

**Functional Flow**
Prize statement → pre-payment checks → accountant prepares → Manager submits → owner/delegate approves or rejects → payout made from the business bank account → bank reference recorded → completed → … → final reconciliation → owner closes group

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Prize statement | Winning amount and adjustments | Web, Mobile |
| Pre-payment checks | Bank details, security/guarantor documents, remaining liability | Required before submission |
| Approval | Prepare → submit → approve; the approver differs from preparer and submitter | — |
| Payout record & tracking | Bank reference and settlement confirmation; pending, failed, reversed; no double payout | Money moves outside the system |
| Closure | After final reconciliation, recovery and the owner's approval | — |

### 4.7 Notifications & customer self-service

**Objective**
Keep customers informed by SMS and push, and let them see their own position in the app.

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Notifications | Due reminders, overdue notices, receipts, auction invitation, bid confirmation, auction result, payout status | SMS and push; reminder lead time to be confirmed (Q-54) |
| Self-service | Agreements, payment history, dividend credits, future dues, auction history | Own data only |
| Language | English and Tamil on app and portal | User-selectable |
| Support tickets | Raise, reply, close | Increment 2 (Q-52) |

### 4.8 Reports & audit

**Objective**
Give the owner, Managers and accountants oversight, statements and exportable reports, plus a full activity log.

**Features**

| Component | Subcomponent / Feature | Remarks |
|---|---|---|
| Owner dashboard | Active schemes, subscribers, expected vs actual collections, overdue, prize payments, commission | — |
| Statements & lists | Scheme-, customer- and ticket-wise statements; prized/non-prized member lists | — |
| Daily reports | Daily collection, cash settlement, outstanding | — |
| Export | Excel and PDF | — |
| Activity log | User actions, viewable by the owner | — |
| Manager dashboard; bank reconciliation, dividend and commission reports | — | Increment 2 |

## 5. Platform / Protocol / Integration Support

| Item | Scope |
|---|---|
| Customer mobile app | Android and iOS (Kotlin Multiplatform) |
| Web portal | Browser application (React); supported browsers to be confirmed (Q-47(4)) |
| Backend | NestJS API and worker, PostgreSQL, hosted on AWS Mumbai (ap-south-1) so data stays in India |
| SMS | India DLT-compliant SMS provider for OTP and notifications; provider to be confirmed (Q-50) |
| Push | Firebase Cloud Messaging (Android; iOS via APNs) |
| Payment provider | Increment 2 only; provider to be confirmed (Q-52) |
| Bank account | Not integrated; staff record collections and payouts |
| Languages | English and Tamil |

## 6. End-to-End User Journey

```mermaid
flowchart TD
    A[Owner creates scheme type and rules] --> B[Owner creates group]
    B --> C[Manager registers, verifies and approves customers]
    C --> D[Manager assigns tickets; customers accept agreement]
    D --> E[Owner activates group]
    E --> F[Dues raised; reminders sent]
    F --> G[Staff record payments; accountant verifies; receipts sent]
    G --> H[Manager runs auction; server picks winner or owner decides exception]
    H --> I[Dividend calculated and credited; members notified]
    I --> J[Prize: checks, prepare, submit, approve, bank payout recorded]
    J --> K{All tickets won and liabilities settled?}
    K -- No --> F
    K -- Yes --> L[Final reconciliation and recovery; owner closes group]
```

In Increment 2, customers can also pay installments (step G) and bid (step H) in the app.

## 7. Scope Summary

| Module | In Scope | Key Deliverables |
|---|---|---|
| Users, roles & settings | Yes (Inc 1) | Roles, staff management, settings, sign-in |
| Customer onboarding & KYC | Yes (Inc 1) | Registration, KYC, approval, agreement |
| Scheme & group administration | Yes (Inc 1) | Schemes, rules, groups, activation |
| Collections | Yes (Inc 1 + 2) | Manual collections and receipts; online payment and bank reconciliation (Inc 2) |
| Auction & dividend | Yes (Inc 1 + 2) | Staff-entered auctions, dividend; online bidding (Inc 2) |
| Prize payment & closure | Yes (Inc 1) | Prize approval, payout record, closure |
| Notifications & self-service | Yes (Inc 1 + 2) | SMS/push, app views; support tickets (Inc 2) |
| Reports & audit | Yes (Inc 1 + 2) | Dashboard, statements, reports, export, activity log; Manager dashboard and financial reports (Inc 2) |

## 8. Proposed Project Timeline / Milestones

Indicative timeline for planning purposes. Every duration and date comes from the PM and is pending **Q-53**.

**Estimated Duration:** TBC — PM (Q-53)

| Phase / Milestone | Activities | Estimated duration / target date |
|---|---|---|
| Phase 1 | Requirement analysis and scope finalisation | Completed (Stages 1–4) |
| Phase 2 | Detailed design — Increment 1 (LLD, API contract, application flows) | TBC (Q-53) |
| Phase 3 | UX/UI design — Increment 1 (portal and app, English and Tamil) | TBC (Q-53) |
| Phase 4 | Build — Increment 1 | TBC (Q-53) |
| Phase 5 | Integration and QA — Increment 1 | TBC (Q-53) |
| Phase 6 | UAT and client feedback — Increment 1 | TBC (Q-53) |
| Phase 7 | Production release — Increment 1 (portal, app store submission) | TBC (Q-53) |
| Phase 8 | Design, build, QA, UAT and release — Increment 2 | TBC (Q-52, Q-53) |

## 9. Commercials

All figures come from the PM and management and are pending **Q-56**.

| Item | Amount | Notes |
|---|---|---|
| Increment 1 — development and delivery | TBC (Q-56) | — |
| Increment 2 — development and delivery | TBC (Q-56) | Subject to the Increment 2 design (Q-52) |
| Payment milestones | TBC (Q-56) | — |
| Recurring third-party costs (AWS hosting, SMS, Apple and Google store accounts, payment provider) | TBC (Q-56) | Paid by the account owner (Q-50) |

## 10. Key Assumptions

| ID | Assumption |
|---|---|
| A-001 | The scheme values in the client's BRD are examples only. Every real value is configured per scheme. |
| A-002 | The two-increment plan removes nothing from your scope; Increment 2 items are delivered after Increment 1. |
| A-003 | Prized tickets keep paying installments until closure; a defaulting prized ticket is recovered at closure. *Pending your confirmation.* |
| — | Any new requirement identified after scope freeze is treated as a change request unless it is already covered by the agreed scope. |

## 11. Client Responsibilities and Dependencies

Need-by dates are set by the PM (Q-53).

| Dependency | Owner | Needed by |
|---|---|---|
| SMS provider account and TRAI DLT registration (entity, sender header, templates in English and Tamil) | Client (Q-50) | Before OTP sign-in testing |
| AWS, Firebase, Apple Developer and Google Play accounts | Client (Q-50) | Before environment set-up and store submission |
| Uptime, backup frequency, recovery targets and data retention period | Client / legal advisor (Q-47(1)) | Before hosting sign-off |
| Pre-launch legal validation of the auction procedure, commission, discount limits and payment arrangements | Client (Q-47(2)) | Before production launch |
| Staff sign-in method; supported browsers; response-time target | Client (Q-47(3), (4)) | Before detailed design |
| Tamil Nadu regulatory approval details for each group | Client | Before each group is activated |
| Scheme rule values for each live scheme | Client (owner) | Before UAT / go-live |
| Authorised payment provider account | Client (Q-52) | Before the Increment 2 build |
| Timely review and sign-off of designs, UAT and releases | Client | As per the timeline (Q-53) |

## 12. Constraints

- **Regulatory:** Chit Funds Act, 1982 and its amendments, the Tamil Nadu Chit Funds Rules, and data protection obligations.
- **Custody of funds:** money moves only through your bank accounts (and, in Increment 2, an authorised payment provider). Tamilzorous never holds subscriber funds.
- **Single company** deployment.
- **No built-in rule defaults:** every scheme rule is configured by you.
- **Maker-checker** on prize payouts, reversals, corrections, scheme-rule changes and bank-detail changes.
- **Capacity:** up to 1,000 customers, 50 active groups and 50 bidders per auction.
- **Data residency:** hosted in AWS Mumbai (ap-south-1).

## 13. Out of Scope / Change Control

The following items are not part of the baseline scope unless specifically approved:

| # | Item | Reason |
|---|---|---|
| 1 | Online payment and online bidding in Increment 1 | Delivered in Increment 2 |
| 2 | Automated prize payout through a bank or payout API | Not requested; payouts are recorded manually |
| 3 | e-KYC or automated identity verification | Not requested; verification is manual |
| 4 | Automatic bank-statement feed or bank API integration | Not requested |
| 5 | Multi-company operation, franchise or branch hierarchy | Not requested |
| 6 | Customer web portal | Customers use the mobile app |
| 7 | Languages other than English and Tamil | Not requested |
| 8 | Accessibility conformance standard (e.g. WCAG) | No requirement |
| 9 | Notification channels other than SMS and push (e-mail, WhatsApp, voice) | Not requested |
| 10 | Offline mode | Not requested |
| 11 | Migration of existing data or legacy records | Not requested |
| 12 | Accounting software integration or GST invoicing | Not requested |
| 13 | A second, backup SMS provider | Not proposed |
| 14 | Legal validation, regulatory registration and DLT registration | Client responsibility |
| 15 | Auction video/live streaming or public auction display | Not requested |

Any new requirement that affects scope, timeline, resources, architecture or third-party dependencies goes through change control: change request → impact assessment → client decision → new scope version.

## 14. Expected Project Deliverables

At project completion, Chit Fund Management is expected to deliver:

| # | Deliverable | Format / location |
|---|---|---|
| 1 | Detailed design, database design and API contract | Design documents |
| 2 | UI/UX design for the portal and app (English and Tamil) | Design files |
| 3 | User stories, acceptance criteria and test cases | Project documents |
| 4 | Web portal (owner, Manager, Collection staff/Accountant) | Deployed on AWS |
| 5 | Customer mobile app — Android and iOS | Google Play and Apple App Store builds |
| 6 | Backend API and worker | Deployed on AWS ap-south-1 |
| 7 | Environments: development, staging, production | AWS |
| 8 | QA/UAT build | Staging environment |
| 9 | Production release build and release notes | Production |
| 10 | Deployment, rollback and operations documentation | Project documents |

Items 4–9 are delivered for Increment 1, then again for Increment 2.

## 15. High-Level Architecture

From the approved HLD v0.1 (Increment 1). The Increment 2 design is open (Q-52).

```mermaid
architecture-beta
    group people(internet)[Users]
    service staff(internet)[Owner Manager Accountant] in people
    service customer(internet)[Customer] in people

    group cfm(cloud)[Chit Fund Management on AWS ap-south-1]
    service portal(internet)[React web portal] in cfm
    service app(internet)[KMP mobile app] in cfm
    service api(server)[NestJS API] in cfm
    service worker(server)[Worker jobs and notifications] in cfm
    service db(database)[PostgreSQL] in cfm
    service files(disk)[S3 KYC and exports] in cfm

    group ext(cloud)[External services]
    service sms(server)[SMS provider DLT] in ext
    service push(server)[FCM and APNs] in ext

    staff:R --> L:portal
    customer:R --> L:app
    portal:R --> L:api
    app:B --> T:api
    api:R --> L:db
    api:B --> T:files
    worker:T --> B:db
    worker:R --> L:sms
    worker:B --> T:push
```

Key design points (HLD v0.1):
- **Security:** TLS in transit; encryption at rest with AWS KMS; bank and ID numbers additionally encrypted in the application; role-based access, deny by default; AWS WAF.
- **Audit:** append-only ledger and audit log; corrections are new entries with a reason.
- **Reliability:** API on at least two containers across two availability zones; automated database backups with point-in-time recovery (targets pending Q-47(1)).
- **Delivery:** automated build, test and security scans; separate development, staging and production environments.

## 16. Requirement Traceability

Every item in this proposal is traced to the approved Scope Document v0.1 and the requirement register (`REQ-FR-###` / `REQ-NFR-###`). This proposal does not add or change any requirement.

## 17. Terms & Conditions

- Tamilzorous Private Limited will develop the modules and features as specified in the approved project proposal / scope document.
- Any additional requirements outside the agreed scope will be considered new requests and will be subject to additional charges.
- Payments will be made upon delivery, and payment must be released within 15 days of work completion.
- A support period of one month will be provided for bug fixes within the agreed scope. Any additional changes or enhancements will be charged separately.
- Tamilzorous Private Limited will maintain the confidentiality of client data. Any delays caused by client dependencies may impact the agreed timelines.
- Either party may terminate this agreement by providing a 30-day written notice.
- This agreement is governed by and shall be interpreted in accordance with the laws of India.

## 18. Open Questions

| ID | Question | Owner | Blocking? |
|---|---|---|---|
| Q-53 | Duration, milestones and need-by dates for Increments 1 and 2 | PM | Yes — §8, §11 |
| Q-56 | Project cost, payment milestones and recurring third-party costs | PM | Yes — §9 |
| Q-52 | Increment 2 design approach and payment provider | SA | Yes — Increment 2 pricing and timeline |
| Q-47(1) | Uptime, backup, recovery targets and retention | Client (via BA) | Yes — hosting sign-off |
| Q-47(2) | Who performs the pre-launch legal validation | Client (via BA) | Yes — launch |
| Q-47(3) | Staff portal sign-in method | Client (via BA) | No |
| Q-47(4) | Supported browsers and response-time target | Client (via BA) | No |
| Q-50 | SMS provider and DLT registration owner; ownership of AWS, Firebase, Apple and Google accounts | Client (via BA) | Yes — go-live |
| Q-54 | Days before the due date to send the installment reminder | Client (via BA) | No |
| A-003 | Prized tickets keep paying until closure; defaults recovered at closure | Client (via BA) | No |

## 19. Revision History

| S. No | MODIFICATIONS | AUTHOR | DATE | Version / reason (Q-### / CR-###) |
|---|---|---|---|---|
| 1 | Initial Proposal | BA (name TBC) | 12-12-2026 | v0.1 |
