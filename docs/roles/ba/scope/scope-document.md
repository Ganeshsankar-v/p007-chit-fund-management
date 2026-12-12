# Project Scope Document — Chit Fund Management

**TZ_TBC_P_TBC_Chit_Fund_Management_Scope**

**REF NO:** TBC (issued with the client proposal)
**DATE:** 12/12/2026

| Prepared by: |
|---|
| TBC <br> Business Analyst <br> Tamilzorous Private Limited <br> 10, Second Floor, Tidel Neo, Karuppur (Po), Omalur (Tk) <br> Salem (Dt), Tamil Nadu 636502 <br> Mobile: TBC <br> Email id: TBC |

| Field | Value |
|---|---|
| Document type | Scope |
| Project | Chit Fund Management (P007) |
| Client | TZ Customer |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | BA |
| Reviewers (roles) | SA, PM, QA, SEC, OPS; then CLIENT |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | — (first version) |
| Sources | Requirement Register v0.2 (Stage 1, approved in portal); Understanding Document v0.1 (Stage 2, approved in portal); HLD v0.1 (Stage 3, approved in portal); SRC-001 BRD v1.0. No signed proposal exists yet. |

> Owner: BA · Skill: `scope-document-generation` · Gate: G2 (Stage 4) · Saved as `docs/roles/ba/scope/scope-document.md`

**How this scope is organised.** Every requirement in the approved register is in scope, in one of two increments:
- **Increment 1 (MVP):** every requirement the register tags *MVP*. It is fully designed in HLD v0.1.
- **Increment 2:** the seven requirements the register tags *Later* (REQ-FR-019, REQ-FR-027, REQ-FR-030 mobile part, REQ-FR-031, REQ-FR-055, REQ-FR-057, REQ-FR-061). The BA placed them in scope as Increment 2. HLD v0.1 does not design them yet. How they will be designed is open with the SA (**Q-52**), and their effort and timeline are open with the PM (**Q-53**). Under Rule 02, Increment 2 needs its own approved design (G3) and plan (G4) before its build starts.

---

## 1. Project Overview

The client runs a chit fund business in **Tamil Nadu** and wants to digitise it end to end (SRC-001 §1). Members pay a fixed installment each cycle (monthly or quarterly). Each cycle, an auction awards the pot to one eligible member who has not yet won. The lowest requested prize amount wins. The discount, less the foreman's commission, goes back to all members as a dividend.

The solution has three parts:
- a **web portal** for the chit fund owner, Managers and Collection staff/Accountants, including the collection screen;
- a **customer mobile app** (Android and iOS), where customers sign in with mobile number and OTP;
- a **backend** that holds the rules, the ledger and the audit trail, and sends SMS and push notifications.

In **Increment 1**, auctions happen physically and a Manager enters the bids in the portal. All money (collections and prize payouts) moves through the business's own bank account outside the system, and staff record it in the system. **Increment 2** adds online installment payment and online customer bidding in the app, bank reconciliation, support tickets, a Manager dashboard and further financial reports.

The solution serves **one company** (single tenant), in **English and Tamil**, and must support the Chit Funds Act, 1982 and the Tamil Nadu Chit Funds Rules (REQ-NFR-009, 015, 018).

## 2. Project Objectives

The primary objectives of Chit Fund Management are:

| # | Objective | Measure of success | REQ |
|---|---|---|---|
| 1 | Run the full chit lifecycle in one system: onboarding → group → collection → auction → prize payment → closure | Each step is recorded in the system for every group, through to closure (AC-024, AC-054, AC-055) | REQ-FR-004 – 046 |
| 2 | Keep a correct, auditable money trail | Every posting, reversal and correction can be traced to user, time and reason. No posted entry can be changed (AC-030, AC-072) | REQ-NFR-005, 006 |
| 3 | Run auctions fairly and transparently | The server validates every bid and selects the winner. All bids and minutes are recorded (AC-037 – AC-041, AC-045) | REQ-FR-032 – 036; REQ-NFR-012 |
| 4 | Control prize payments | No prize is paid without the three-step approval. No prize is paid twice (AC-050 – AC-053) | REQ-FR-041 – 044 |
| 5 | Give customers self-service visibility | Customers see their own dues, receipts, dividends, auctions and payout status in the app and get SMS and push notifications (AC-056 – AC-063) | REQ-FR-047 – 054 |
| 6 | Let the owner configure schemes without software changes | New scheme types and all rule values are set by configuration, with no built-in defaults (AC-015, AC-018) | REQ-FR-012, 015; REQ-NFR-013 |

## 3. Scope of Work

| S.NO | Module | Scope | Platform(s) | REQ IDs | Increment |
|---|---|---|---|---|---|
| 1 | M1 Users, roles & settings | Four roles, staff and permission management, business settings, customer OTP sign-in, staff sign-in | WEB, MOB, SYS | REQ-FR-001, 002, 003, 011; REQ-NFR-001, 002, 018 | 1 |
| 2 | M2 Customer onboarding & KYC | Registration, manual KYC verification, Manager approval, customer ID, agreement acceptance | WEB, MOB | REQ-FR-004, 005, 006, 007, 008; REQ-NFR-003, 004 | 1 |
| 3 | M3 Scheme & group administration | Scheme types and rules (no defaults), groups, membership and tickets, eligibility, activation checks | WEB, SYS | REQ-FR-009, 010, 012 – 017; REQ-NFR-013 | 1 |
| 4 | M4 Collections | Dues, staff-recorded payments, verified receipts, status tracking, late payment rules, duplicate prevention, reversals, cash settlement | WEB, MOB (view), SYS | REQ-FR-018, 020 – 026 | 1 |
|   |   | Online installment payment in the app; bank reconciliation | MOB, WEB | REQ-FR-019, 027 | 2 |
| 5 | M5 Auction & dividend | Scheduling, staff-entered bids, server validation, automatic winner, exceptions decided by the owner, minutes, dividend calculation and credit | WEB, SYS | REQ-FR-028, 029, 030 (WEB), 032 – 039, 064; REQ-NFR-012 | 1 |
|   |   | Auction view and online bidding for customers in the app | MOB | REQ-FR-030 (MOB), 031 | 2 |
| 6 | M6 Prize payment & group closure | Prize statement, pre-payment checks, three-step approval, manual payout record, payout tracking, cycle repetition, closure | WEB, MOB (view), SYS | REQ-FR-040 – 046; REQ-NFR-011 | 1 |
| 7 | M7 Notifications & self-service | SMS and push notifications, customer app views | MOB, SMS, push | REQ-FR-047 – 054; REQ-NFR-015, 019 | 1 |
|   |   | Support tickets | MOB, WEB | REQ-FR-055 | 2 |
| 8 | M8 Reports & audit | Owner dashboard, statements, member lists, daily reports, Excel/PDF export, activity log | WEB, MOB (statements) | REQ-FR-056, 058, 059, 060, 062, 063; REQ-NFR-005 | 1 |
|   |   | Manager dashboard; bank reconciliation, dividend and commission reports | WEB | REQ-FR-057, 061 | 2 |
| — | Cross-cutting NFRs | Security, audit, maker-checker, backup, retention, compliance, platforms, localisation, capacity | All | REQ-NFR-001 – 016, 018, 019 | 1 |

## 4. Functional Scope

### 4.1 M1 Users, roles & settings — REQ: REQ-FR-001, 002, 003, 011; REQ-NFR-001, 002, 018

**Objective**
Give each of the four roles exactly the access it needs. Let the owner manage staff, permissions and business settings.

**Functional Flow**
Owner creates staff user → assigns role and permissions (e.g. prize approval) → staff signs in to the portal → customer signs in to the app with mobile number + OTP → each user sees only what their role allows

**Features**

| Component | Subcomponent / Feature | Remarks | REQ |
|---|---|---|---|
| Roles | Owner, Manager, Customer/Subscriber, Collection staff/Accountant | "Prize payment approver" is a permission, not a role | REQ-FR-001 |
| Staff management | Create, change, deactivate staff; set permissions, including prize-approval delegation | Owner only | REQ-FR-002 |
| Business settings | Company profile; receipt numbering | Owner only | REQ-FR-003 |
| Customer sign-in | Registered mobile number + OTP; customer sees own memberships and tickets only | OTP by SMS | REQ-FR-011; REQ-NFR-002 |
| Staff sign-in | Portal sign-in | Method open: **Q-47(3)** | REQ-NFR-002 |
| Access control | Role-based permission on every function and data item, deny by default | — | REQ-NFR-001 |
| Tenancy | Single company with its own branding and data | — | REQ-NFR-018 |

**Scope**
- Four roles with role-limited access; owner-managed staff and permissions; company profile and receipt numbering; customer OTP sign-in.

**Dependencies**
- SMS provider account and DLT registration for OTP (**Q-50**).

### 4.2 M2 Customer onboarding & KYC — REQ: REQ-FR-004, 005, 006, 007, 008; REQ-NFR-003, 004, 006

**Objective**
Register and approve customers with verified identity, bank and nominee details, before they join a group.

**Functional Flow**
Manager registers customer → uploads identity documents → marks each document verified (manual) → Manager approves customer → unique customer ID issued → customer accepts scheme agreement (date and time recorded)

**Features**

| Component | Subcomponent / Feature | Remarks | REQ |
|---|---|---|---|
| Registration | Mobile number, name, address, contact details, identity documents, bank details, nominee details | Manager, web portal | REQ-FR-004 |
| KYC | Document upload; manual verified flag per document | No e-KYC service | REQ-FR-005 |
| Approval | Manager approves before the customer can join a group | — | REQ-FR-006 |
| Agreement | Customer acceptance recorded with date and time | MOB, WEB | REQ-FR-007 |
| Customer ID | Unique ID per customer | System-generated | REQ-FR-008 |
| Bank-detail change | Applied only after a second, different authorised user approves | Maker-checker | REQ-NFR-006 |
| Data protection | Identity and bank data encrypted; access limited to authorised roles and logged | — | REQ-NFR-003, 004 |

**Scope**
- Customer registration, manual KYC verification, Manager approval, unique customer ID and agreement acceptance.

### 4.3 M3 Scheme & group administration — REQ: REQ-FR-009, 010, 012, 013, 014, 015, 016, 017; REQ-NFR-006, 013

**Objective**
Let the owner define scheme types and rules by configuration, and run many groups at the same time, each activated only when compliant.

**Functional Flow**
Owner creates scheme type → configures scheme rules → owner creates group → Manager assigns approved customers' tickets (up to member limit) → agreements and Tamil Nadu regulatory approval recorded → owner activates group

**Features**

| Component | Subcomponent / Feature | Remarks | REQ |
|---|---|---|---|
| Scheme types | Chit value, number of tickets/rounds, frequency (monthly or quarterly), gross installment | No software change needed | REQ-FR-012; REQ-NFR-013 |
| Scheme rules | Commission %, min/max bid limits, dividend allocation and credit timing, security/guarantor requirements, late payment rules | **No built-in defaults**; changes need maker-checker | REQ-FR-015; REQ-NFR-006, 013 |
| Groups | Unique group ID, member limit, chit value, installment, duration, frequency, auction schedule | — | REQ-FR-013 |
| Concurrency | Several groups run at the same time, independently | — | REQ-FR-014 |
| Membership | Assign customers and tickets up to the member limit; several groups and several tickets per customer where the scheme permits | — | REQ-FR-009, 016 |
| Eligibility | Per ticket: active, prized/non-prized, eligible to bid | — | REQ-FR-010 |
| Activation | Blocked until membership, signed agreements and the regulatory approval record (Tamil Nadu) are in place | — | REQ-FR-017 |

**Scope**
- Configurable scheme types and rules with no defaults; groups; membership; ticket eligibility; activation checks.

**Dependencies**
- Client supplies the regulatory approval details for each group before activation.

### 4.4 M4 Collections — REQ: REQ-FR-018, 020 – 026 (Increment 1); REQ-FR-019, 027 (Increment 2)

**Objective**
Raise every due, record every payment once, issue verified receipts, and keep outstanding balances accurate.

**Functional Flow**
Cycle starts → due raised for every active ticket (prized included) → customer pays cash or bank transfer → collection staff records payment → accountant verifies → receipt issued and sent → status updated (paid / pending / overdue / partial) → day-end cash settlement

**Features**

| Component | Subcomponent / Feature | Remarks | REQ | Inc |
|---|---|---|---|---|
| Dues | Installment due per active ticket per cycle, prized tickets included | — | REQ-FR-018 | 1 |
| Payment recording | Cash and bank-transfer payments against a ticket on the portal collection screen | — | REQ-FR-020 | 1 |
| Receipts | Unique receipt only after accountant verification | — | REQ-FR-021 | 1 |
| Status tracking | Paid, pending, overdue, partially paid; outstanding balance; collection history per ticket | — | REQ-FR-022 | 1 |
| Late payment | Scheme's grace period, penalty/interest and bid eligibility applied to overdue dues | As configured per scheme | REQ-FR-023 | 1 |
| Duplicate prevention | The same payment cannot be posted twice | — | REQ-FR-024 | 1 |
| Reversals / corrections | Only after maker-checker approval; original entry and reason kept | — | REQ-FR-025 | 1 |
| Cash settlement | Reconcile the day's cash collections | — | REQ-FR-026 | 1 |
| Online payment | Customer pays in the app through an authorised payment provider; receipt issued automatically on provider confirmation | Provider and design open: **Q-52** | REQ-FR-019 | 2 |
| Bank reconciliation | Accountant reconciles bank collections against bank statements | Design open: **Q-52** | REQ-FR-027 | 2 |

**Scope**
- Increment 1: staff-recorded manual collections with verified receipts. Increment 2: online payment and bank reconciliation.

**Dependencies**
- Increment 2: an authorised payment provider account (REQ-FR-019; **Q-52**).

### 4.5 M5 Auction & dividend — REQ: REQ-FR-010, 028, 029, 030 (WEB), 032 – 039, 064; REQ-NFR-012 (Increment 1); REQ-FR-030 (MOB), 031 (Increment 2)

**Objective**
Run each round's auction fairly on the server, pick the winner automatically, and calculate and credit dividends.

**Functional Flow**
Manager schedules round → members notified → Manager opens round → Manager enters each bid called out at the physical auction → server validates and accepts or rejects it → round closed → lowest valid bid wins (or the result is held for the owner's decision) → dividend calculated → members notified

**Features**

| Component | Subcomponent / Feature | Remarks | REQ | Inc |
|---|---|---|---|---|
| Scheduling | Schedule and run the auction for each group round | Manager | REQ-FR-028 | 1 |
| Participation | Only eligible non-prized tickets | — | REQ-FR-029 | 1 |
| Auction screen | Chit value, permitted bid range, timing, current lowest valid amount | Web portal | REQ-FR-030 | 1 |
| Bid entry | Manager enters each requested prize amount against the bidding ticket; it must be lower than the current lowest; the entering user is recorded | Staff-entered | REQ-FR-064 | 1 |
| Validation | Eligibility, bid limits and timing checked on the server; invalid bids rejected with a reason | Server time | REQ-FR-032; REQ-NFR-012 | 1 |
| Winner | Lowest valid requested amount selected automatically at close; a ticket can win only once | — | REQ-FR-033, 034 | 1 |
| Exceptions | Equal lowest bids, no bids, interrupted auction → flagged and held; owner records decision and reason in the minutes | — | REQ-FR-035 | 1 |
| Records | Every bid with timestamp, result, owner decision, minutes | — | REQ-FR-036 | 1 |
| Dividend | Discount, commission, distributable dividend, dividend per ticket; credited against installment where the scheme allows | BR-004 – BR-007 | REQ-FR-037, 038 | 1 |
| Prized status | Winning ticket marked prized; payment follows a separate approval | BR-010 | REQ-FR-039, 010 | 1 |
| Customer auction view | Chit value, bid range, timing and current lowest shown in the app | Design open: **Q-52** | REQ-FR-030 (MOB) | 2 |
| Customer online bidding | Eligible customers submit progressively lower amounts in the app | Design open: **Q-52** | REQ-FR-031 | 2 |

**Scope**
- Increment 1: staff-entered auctions with server validation and automatic winner selection. Increment 2: online customer bidding and the customer auction view.

### 4.6 M6 Prize payment & group closure — REQ: REQ-FR-040 – 046; REQ-NFR-006, 011

**Objective**
Pay each prize only after checks and a three-step approval. Record the bank payout. Repeat the cycle until the group closes.

**Functional Flow**
Prize statement generated → pre-payment checks recorded → accountant prepares request → Manager submits → owner/delegate approves or rejects with reason → payout made via business bank account → bank reference recorded → settlement confirmed → completed → next cycle … → final reconciliation and recovery → owner closes group

**Features**

| Component | Subcomponent / Feature | Remarks | REQ |
|---|---|---|---|
| Prize statement | Winning amount and adjustments applied | WEB, MOB | REQ-FR-040 |
| Pre-payment checks | Winner's bank details, configured security/guarantor documents, remaining installment liability | Required before submission | REQ-FR-041 |
| Approval | Accountant prepares → Manager submits → owner or delegate approves/rejects with reason; the approver differs from the preparer and the submitter | BR-014 | REQ-FR-042; REQ-NFR-006 |
| Payout record | Bank transaction reference plus settlement confirmation before the payout is marked completed | Money moves outside the system | REQ-FR-043; REQ-NFR-011 |
| Payout tracking | Pending, failed, reversed; no double payout | — | REQ-FR-044 |
| Cycle | Collection → auction → payment repeats each period until every ticket has won and every liability is settled | BR-009 | REQ-FR-045 |
| Closure | Only after final reconciliation, recovery of outstanding amounts and owner's closure approval | BR-016 | REQ-FR-046 |

**Scope**
- Prize statement, checks, approval, manual payout recording and tracking, cycle progression and group closure.

### 4.7 M7 Notifications & customer self-service — REQ: REQ-FR-047 – 054; REQ-NFR-015, 019 (Increment 1); REQ-FR-055 (Increment 2)

**Objective**
Keep customers informed by SMS and push, and let them see their own position in the app.

**Functional Flow**
Business event (due, overdue, receipt, auction, bid, result, payout) → notification by SMS and push → customer opens app → views agreements, payments, dividends, dues, auctions, statements

**Features**

| Component | Subcomponent / Feature | Remarks | REQ | Inc |
|---|---|---|---|---|
| Reminders | Before the installment due date | Lead time open (**Q-54**) | REQ-FR-047 | 1 |
| Overdue | Overdue notice to the customer; staff follow-up list | — | REQ-FR-048 | 1 |
| Receipts | Payment receipts sent to the customer | — | REQ-FR-049 | 1 |
| Auction | Invitation to all members; bid confirmation to the ticket holder; outcome and winner to all members | — | REQ-FR-050, 051, 052 | 1 |
| Payout | Winner notified of each prize-payment status change | — | REQ-FR-053 | 1 |
| Self-service | Agreements, payment history, dividend credits, future dues, auction history | Own data only | REQ-FR-054 | 1 |
| Channels | SMS and mobile push | — | REQ-NFR-019 | 1 |
| Language | English and Tamil, user-selectable, on app and portal | — | REQ-NFR-015 | 1 |
| Support tickets | Customer raises a ticket in the app; staff reply and close it; customer sees status and replies | Design open: **Q-52** | REQ-FR-055 | 2 |

**Dependencies**
- SMS provider with DLT registration; Firebase/APNs accounts (**Q-50**).

### 4.8 M8 Reports & audit — REQ: REQ-FR-056, 058, 059, 060, 062, 063; REQ-NFR-005 (Increment 1); REQ-FR-057, 061 (Increment 2)

**Objective**
Give the owner, Managers and accountants oversight, statements and exportable reports, plus a full activity log.

**Features**

| Component | Subcomponent / Feature | Remarks | REQ | Inc |
|---|---|---|---|---|
| Owner dashboard | Active schemes, subscribers, expected vs actual collections, overdue amounts, prize payments, commission | — | REQ-FR-056 | 1 |
| Statements | Scheme-wise, customer-wise, ticket-wise | WEB, MOB | REQ-FR-058 | 1 |
| Member lists | Prized and non-prized members per group | — | REQ-FR-059 | 1 |
| Daily reports | Daily collection, cash settlement, outstanding | — | REQ-FR-060 | 1 |
| Export | Excel and PDF | — | REQ-FR-062 | 1 |
| Activity log | User actions, viewable by the owner | — | REQ-FR-063; REQ-NFR-005 | 1 |
| Manager dashboard | Assigned customers, collection performance, upcoming auctions, pending approvals | — | REQ-FR-057 | 2 |
| Financial reports | Bank reconciliation, dividend and commission reports | — | REQ-FR-061 | 2 |

## 5. Platform / Protocol / Integration Support

| Item | Scope |
|---|---|
| Customer mobile app | Android and iOS (Kotlin Multiplatform) — REQ-NFR-014 |
| Web portal | Browser single-page app (React) for owner, Manager, Collection staff/Accountant; supported browsers open: **Q-47(4)** — REQ-NFR-014 |
| Backend | NestJS API and worker, PostgreSQL, hosted on AWS Mumbai (ap-south-1) — HLD v0.1 ADR-001 – 003 |
| SMS | India DLT-compliant SMS provider for OTP and notifications; provider and account owner open: **Q-50** — REQ-NFR-019 |
| Push | Firebase Cloud Messaging (Android; iOS via APNs) — REQ-NFR-019 |
| Payment provider | **Increment 2 only** (REQ-FR-019); provider and design open: **Q-52** |
| Bank account | Not integrated. Staff record collections and payouts made through the business bank account — REQ-NFR-011 |
| Languages | English and Tamil — REQ-NFR-015 |

## 6. Acceptance Criteria

Values from SRC-001 §8 appear below as **test examples only** (A-001). Real values are configured per scheme.

| AC | Module / REQ | Given | When | Then |
|---|---|---|---|---|
| AC-001 | M1 / REQ-FR-001, REQ-NFR-001 | A Manager, Collection staff/Accountant or customer is signed in | They try to open a function or data item that their role does not allow (e.g. staff management, business settings) | Access is refused and no data from that function is returned |
| AC-002 | M1 / REQ-FR-002 | The owner is signed in | The owner creates a staff user with a role, then later deactivates that user | The user can sign in with that role's access after creation, and can no longer sign in after deactivation |
| AC-003 | M1 / REQ-FR-002 | A staff user has not been given prize-approval permission | The user tries to approve a prize payment request | The approval is refused; once the owner grants the permission, the same user can approve |
| AC-004 | M1 / REQ-FR-003 | The owner has set the company profile and receipt numbering | The next receipt is issued | The receipt carries the configured company profile and the next number in the configured series |
| AC-005 | M1 / REQ-FR-011, REQ-NFR-002 | An approved customer with a registered mobile number | The customer enters the number and the correct OTP in the app | The customer is signed in and sees only their own memberships and tickets |
| AC-006 | M1 / REQ-FR-011 | A customer has requested an OTP | The customer enters a wrong OTP | Sign-in is refused |
| AC-007 | M1 / REQ-NFR-018 | The system is deployed for the client | Any user opens the portal or app, or a receipt is issued | Only the one company's branding and data are shown |
| AC-008 | M2 / REQ-FR-004 | A Manager is signed in | The Manager registers a customer with mobile number, name, address, contact details, identity documents, bank details and nominee details | The customer record is saved with all these details |
| AC-009 | M2 / REQ-FR-005 | A customer's identity document has been uploaded | A Manager marks it verified | The document shows as verified; documents not marked show as not verified |
| AC-010 | M2 / REQ-FR-006 | A registered customer is not yet approved | A Manager tries to assign the customer a ticket in a group | The assignment is refused until a Manager approves the customer |
| AC-011 | M2 / REQ-FR-007 | A customer has a scheme agreement to accept | The customer accepts it | The acceptance is recorded with its date and time |
| AC-012 | M2 / REQ-FR-008 | Customers are registered | Each is created | Each gets a customer ID that no other customer has |
| AC-013 | M2 / REQ-NFR-006 | A customer's bank details are on record | A staff user changes them | The change stays pending and takes effect only when a second, different authorised user approves it |
| AC-014 | M2 / REQ-NFR-003, 004 | Identity documents and bank details are stored | An authorised user views or downloads them | Data is encrypted in transit and at rest, and the access is logged; a user without the permission is refused |
| AC-015 | M3 / REQ-FR-012, REQ-NFR-013 | The owner is signed in | The owner creates a new scheme type with chit value, number of tickets/rounds, frequency (monthly or quarterly) and gross installment | The scheme type is available for new groups with no software change |
| AC-016 | M3 / REQ-FR-015, REQ-NFR-013 | A scheme has any of commission %, bid limits, dividend allocation/timing, security requirements or late payment rules not set | The owner tries to activate a group under it | Activation is refused; the system offers no default values for these rules |
| AC-017 | M3 / REQ-FR-015, REQ-NFR-006 | A scheme's rules are configured | A user changes a rule value | The change takes effect only after a second, different authorised user approves it |
| AC-018 | M3 / REQ-FR-013 | The owner creates a group under a scheme type | The group is saved | It has a unique group ID and the member limit, chit value, installment, duration, frequency and auction schedule entered |
| AC-019 | M3 / REQ-FR-014 | Two groups are active | A payment or auction is recorded in one group | Nothing changes in the other group |
| AC-020 | M3 / REQ-FR-016 | A group has reached its member limit | A Manager assigns one more ticket | The assignment is refused |
| AC-021 | M3 / REQ-FR-009 | An approved customer | A Manager assigns them tickets in two groups, and a second ticket in one group | Both groups are accepted; the second ticket in one group is accepted only where the scheme permits it, otherwise refused |
| AC-022 | M3 / REQ-FR-010 | A customer holds two tickets in a group and one of them wins | Eligibility is checked for the next round | The winning ticket is prized and not eligible to bid; the other ticket stays non-prized and eligible |
| AC-023 | M3 / REQ-FR-017, REQ-NFR-009 | A group lacks required membership, signed agreements or the Tamil Nadu regulatory approval record | The owner tries to activate it | Activation is refused with the missing item named; when all are present, the group activates |
| AC-024 | M4 / REQ-FR-018 | An active group with prized and non-prized tickets | A new cycle starts | A due is raised for every active ticket, prized tickets included |
| AC-025 | M4 / REQ-FR-020 | Collection staff is signed in | They record a cash or bank-transfer payment against a ticket | The payment is saved as awaiting verification and no receipt is issued yet |
| AC-026 | M4 / REQ-FR-021 | A recorded payment awaits verification | An accountant verifies it | A receipt with a unique number is issued and the customer can view it in the app |
| AC-027 | M4 / REQ-FR-022 | A ticket has a due | Part of it is paid / none of it is paid by the due date / all of it is paid | Status shows partially paid with the outstanding balance / overdue / paid; collection history lists each payment |
| AC-028 | M4 / REQ-FR-023 | A scheme has a configured grace period, penalty/interest and overdue bid-eligibility rule | A due stays unpaid past the grace period | The configured penalty/interest is applied and the ticket's bid eligibility follows the configured rule |
| AC-029 | M4 / REQ-FR-024 | A payment has been recorded | The same payment is submitted again | It is posted only once |
| AC-030 | M4 / REQ-FR-025, REQ-NFR-006 | A verified payment | A user requests a reversal or correction with a reason | It takes effect only after a second, different authorised user approves; the original entry and the reason are kept |
| AC-031 | M4 / REQ-FR-026 | Cash payments were recorded during the day | Collection staff/accountant performs the day's cash settlement | The system shows the day's recorded cash collections and records the settlement |
| AC-032 | M4 / REQ-FR-019 (Inc 2) | A customer has a due and pays in the app through the payment provider | The provider confirms / does not confirm the payment | A receipt is issued automatically on confirmation; without confirmation, no receipt is issued and the due is not marked paid |
| AC-033 | M4 / REQ-FR-027 (Inc 2) | Bank-transfer collections are recorded | An accountant reconciles them against the bank statement | Each bank collection's reconciliation result is recorded (detailed method set in the Increment 2 design, Q-52) |
| AC-034 | M5 / REQ-FR-028 | An active group | A Manager schedules the round's auction | The round is created with its date and time |
| AC-035 | M5 / REQ-FR-029 | A ticket is prized or not eligible | A bid is entered for it | The bid is rejected with a reason |
| AC-036 | M5 / REQ-FR-030 (WEB) | An auction round is open | A Manager opens the auction screen | It shows chit value, permitted bid range, auction timing and the current lowest valid requested amount |
| AC-037 | M5 / REQ-FR-064, 032 | An auction round is open | A Manager enters a bid that is not lower than the current lowest, is outside the bid limits or is outside the auction timing | The bid is rejected with the reason; a valid bid is accepted with a server timestamp and the entering user |
| AC-038 | M5 / REQ-FR-033 | A round has a single lowest valid bid | The round is closed | That ticket is selected as winner automatically |
| AC-039 | M5 / REQ-FR-034 | A ticket has already won | Any later round closes | That ticket cannot be selected as winner |
| AC-040 | M5 / REQ-FR-035 | A round has equal lowest bids, no bids, or was interrupted | The round is closed | The result is held, not decided automatically; the owner records a decision and reason, which appear in the auction minutes |
| AC-041 | M5 / REQ-FR-036 | A round is closed | The auction record is opened | Every bid with its timestamp, the result, any owner decision and the minutes are shown |
| AC-042 | M5 / REQ-FR-037 | Test example: chit value 1,00,000, winning amount 75,000, commission 5 %, 20 tickets | The round closes | Discount 25,000; distributable dividend 20,000; dividend per ticket 1,000 |
| AC-043 | M5 / REQ-FR-038 | Test example: installment 5,000, dividend per ticket 1,000, scheme allows crediting | The configured credit time is reached | Effective installment due 4,000 is shown, including in the app; where the scheme does not allow crediting, no credit is applied |
| AC-044 | M5 / REQ-FR-039 | A winner is selected | The round closes | The ticket is marked prized and the outcome recorded; no prize payment is approved automatically |
| AC-045 | M5 / REQ-NFR-012 | A bid is entered | It is stored | The stored timestamp is the server's, and the winner is decided only on the server |
| AC-046 | M5 / REQ-FR-030 (MOB, Inc 2) | A customer participates in an open auction | They open the auction in the app | It shows chit value, permitted bid range, timing and the current lowest valid amount |
| AC-047 | M5 / REQ-FR-031 (Inc 2) | An eligible customer in an open auction | They submit a requested amount in the app | An amount lower than the current lowest valid amount is accepted under the same server validation; any other is rejected with a reason |
| AC-048 | M6 / REQ-FR-040 | An auction has a winner | The result is final | A prize statement with the winning amount and adjustments is produced and visible on the portal and to the winner in the app |
| AC-049 | M6 / REQ-FR-041 | Bank details, security/guarantor documents or remaining liability checks are not recorded | A Manager tries to submit the payment request | Submission is refused |
| AC-050 | M6 / REQ-FR-042 | An accountant has prepared and a Manager has submitted a request | The owner or a delegate approves, or rejects with a reason | The request moves to approved, or to rejected with the reason; a rejection without a reason is refused |
| AC-051 | M6 / REQ-FR-042, BR-014 | A user prepared or submitted a request | The same user tries to approve it | The approval is refused |
| AC-052 | M6 / REQ-FR-043 | A request is approved | Staff record the bank transaction reference and confirm settlement | Only then is the payment marked completed |
| AC-053 | M6 / REQ-FR-044 | A prize has a payment that is completed or in progress | A second payout is attempted for the same prize | It is blocked; pending, failed and reversed statuses are shown for each payout |
| AC-054 | M6 / REQ-FR-045 | A group with N tickets | Rounds complete | The collection → auction → payment cycle repeats each period until every ticket has won and every liability is settled |
| AC-055 | M6 / REQ-FR-046 | Final reconciliation, recovery of outstanding amounts or the owner's closure approval is not recorded | The owner tries to close the group | Closure is refused; when all three are recorded, the group closes |
| AC-056 | M7 / REQ-FR-047 | A due date is approaching | The reminder time is reached (lead time Q-54) | The customer gets a reminder by SMS and push before the due date |
| AC-057 | M7 / REQ-FR-048 | A due becomes overdue | Overdue status is set | The customer gets an overdue notice by SMS and push, and the item appears on the staff follow-up list |
| AC-058 | M7 / REQ-FR-049 | A receipt is issued | — | The customer gets the receipt by SMS and push and can view it in the app |
| AC-059 | M7 / REQ-FR-050 | An auction is scheduled | — | Every member of the group is notified by SMS and push |
| AC-060 | M7 / REQ-FR-051 | A bid is recorded | — | The customer holding the bidding ticket gets a confirmation by SMS and push |
| AC-061 | M7 / REQ-FR-052 | An auction outcome is final | — | Every member of the group is notified of the outcome and the winner |
| AC-062 | M7 / REQ-FR-053 | A prize payment changes status | — | The winner is notified of each change |
| AC-063 | M7 / REQ-FR-054 | A signed-in customer | They open their account in the app | They see their agreements, payment history, dividend credits, future dues and auction history, and no other customer's data |
| AC-064 | M7 / REQ-NFR-015 | A user on the app or the portal | They choose English or Tamil | The interface is shown in the chosen language |
| AC-065 | M7 / REQ-FR-055 (Inc 2) | A signed-in customer | They raise a support ticket; staff reply and then close it | The customer sees the ticket, each reply and its status through to closed |
| AC-066 | M8 / REQ-FR-056 | The owner is signed in | They open the dashboard | It shows active schemes, subscribers, expected and actual collections, overdue amounts, prize payments and commission |
| AC-067 | M8 / REQ-FR-058 | Data exists for a scheme, customer and ticket | A user requests a scheme-wise, customer-wise or ticket-wise statement | The statement is produced; a customer can get only their own in the app |
| AC-068 | M8 / REQ-FR-059 | A group has prized and non-prized tickets | The owner or a Manager opens the member lists | Prized and non-prized members are listed separately |
| AC-069 | M8 / REQ-FR-060 | Collections were recorded on a date | The owner or accountant runs the daily collection, cash settlement or outstanding report | The report is produced for that date |
| AC-070 | M8 / REQ-FR-062 | A report is shown | The user exports it to Excel or PDF | The file is produced with the same data as on screen |
| AC-071 | M8 / REQ-FR-063 | A staff user performs an action | The owner opens the activity log | The action appears with user and time |
| AC-072 | M8 / REQ-NFR-005 | A financial entry is posted | Any user tries to edit or delete it | It cannot be changed; a correction is a new entry with user, time and reason, linked to the original |
| AC-073 | M8 / REQ-FR-057 (Inc 2) | A Manager is signed in | They open their dashboard | It shows assigned customers, collection performance, upcoming auctions and pending approvals |
| AC-074 | M8 / REQ-FR-061 (Inc 2) | Financial data exists | The owner or accountant runs the bank reconciliation, dividend or commission report | The report is produced |
| AC-075 | NFR / REQ-NFR-011 | Increment 1 release | Any collection or payout is handled | The system only records it; it never receives, holds or sends subscriber funds |
| AC-076 | NFR / REQ-NFR-014 | Release build | The app is installed on Android and iOS, and the portal is opened in the supported browsers | All in-scope functions work on each (browser list: Q-47(4)) |
| AC-077 | NFR / REQ-NFR-016 | Test data: 1,000 customers, 50 active groups, 50 bidders in one auction | The capacity test runs | All transactions and bids are processed correctly (response-time pass mark: Q-47(4)) |
| AC-078 | NFR / REQ-NFR-019 | Any customer notification event | — | It is sent by SMS and by push |

**ACs that cannot be written yet** (no measurable value in the register):
- REQ-NFR-002 (staff sign-in) — pending **Q-47(3)**.
- REQ-NFR-007 (uptime, backup frequency, RPO/RTO) and REQ-NFR-008 (retention period) — pending **Q-47(1)**, blocking.
- REQ-NFR-010 (pre-launch legal validation) — pending **Q-47(2)**, blocking for launch.

## 7. End-to-End User Journey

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

Increment 2 adds two online paths: customers pay installments in the app at step G and bid in the app at step H.

## 8. Scope Summary

| Module | In Scope | Key Deliverables | REQ IDs |
|---|---|---|---|
| M1 Users, roles & settings | Yes (Inc 1) | Roles, staff management, settings, sign-in | REQ-FR-001 – 003, 011; REQ-NFR-001, 002, 018 |
| M2 Customer onboarding & KYC | Yes (Inc 1) | Registration, KYC, approval, agreement | REQ-FR-004 – 008 |
| M3 Scheme & group administration | Yes (Inc 1) | Schemes, rules, groups, activation | REQ-FR-009, 010, 012 – 017 |
| M4 Collections | Yes (Inc 1 + Inc 2) | Manual collections and receipts; online payment, bank reconciliation (Inc 2) | REQ-FR-018 – 027 |
| M5 Auction & dividend | Yes (Inc 1 + Inc 2) | Staff-entered auctions, dividend; customer online bidding (Inc 2) | REQ-FR-028 – 039, 064 |
| M6 Prize payment & closure | Yes (Inc 1) | Prize approval, payout record, closure | REQ-FR-040 – 046 |
| M7 Notifications & self-service | Yes (Inc 1 + Inc 2) | SMS/push, customer app views; support tickets (Inc 2) | REQ-FR-047 – 055 |
| M8 Reports & audit | Yes (Inc 1 + Inc 2) | Dashboard, statements, reports, export, activity log; Manager dashboard and financial reports (Inc 2) | REQ-FR-056 – 063 |

Coverage check: all 64 functional requirements (REQ-FR-001 – 064) and 18 NFRs (REQ-NFR-001 – 016, 018, 019) are in scope. REQ-NFR-017 (accessibility) is closed in the register with no requirement and is listed in §13.

## 9. Proposed Project Timeline / Milestones

Every duration and date comes from the PM. They have been requested in **Q-53** and are not filled in yet.

**Estimated Duration:** TBC — PM (Q-53)

| Phase / Milestone | Activities | Estimated duration / target date | Gate |
|---|---|---|---|
| Phase 1 | Requirement Analysis & Scope Finalization | TBC (Q-53) | G1–G2 |
| Phase 2 | Solution Architecture & Technical Feasibility (Increment 1) | TBC (Q-53) | G3 |
| Phase 3 | UX/UI Design (Increment 1) | TBC (Q-53) | G3 |
| Phase 4 | Build — Increment 1 (M1 – M8 MVP) | TBC (Q-53) | G4–G5 |
| Phase 5 | Integration & QA — Increment 1 | TBC (Q-53) | G6 |
| Phase 6 | UAT & Client Feedback — Increment 1 | TBC (Q-53) | G7 |
| Phase 7 | Production Release — Increment 1 | TBC (Q-53) | G7 |
| Phase 8 | Design, build, QA, UAT and release — Increment 2 | TBC (Q-52, Q-53) | G3–G7 (Increment 2) |

## 10. Key Assumptions

| ID | Assumption | Acceptance evidence |
|---|---|---|
| A-001 | The scheme values in SRC-001 §5 and §8 are test examples only. Every real value is configured per scheme. | Q-43 answer; Requirement Register v0.2 approved at G1 in the portal |
| A-002 | The MVP/Later phasing removes no requirement from the client's scope. *Later* items are delivered as Increment 2. | Q-42 answer; Requirement Register v0.2 approved at G1 in the portal; BA decision in this session (Increment 2) |
| — | Any new requirement identified after scope freeze is treated as a change request unless it is already covered by the agreed scope. | Company standard term (Rule 02) |

A-003 (prized tickets keep paying until closure; a defaulting prized ticket is recovered at closure) is **not yet accepted** by the client and is listed in §20.

## 11. Dependencies (client and third-party)

The PM sets need-by dates (**Q-53**) and logs these as `D-###` in the RAID log.

| ID | Dependency | Owner | Needed by |
|---|---|---|---|
| — | SMS provider account and TRAI DLT registration (entity, sender header, templates in English and Tamil); provider choice | Client / TBC (**Q-50**) | Before OTP sign-in testing — date TBC (Q-53) |
| — | AWS, Firebase, Apple Developer and Google Play account ownership | Client / TBC (**Q-50**) | Before environment set-up and store submission — date TBC (Q-53) |
| — | Uptime, backup frequency, RPO/RTO and retention values | Client / legal advisor (**Q-47(1)**) | Before OPS sign-off on hosting — date TBC (Q-53) |
| — | Pre-launch legal validation of auction procedure, registration, commission, discount limits and payment arrangements | Client (**Q-47(2)**) | Before production launch — date TBC (Q-53) |
| — | Staff sign-in method; supported browsers; response-time target | Client (**Q-47(3), (4)**) | Before LLD — date TBC (Q-53) |
| — | Tamil Nadu regulatory approval details for each group | Client | Before each group is activated |
| — | Scheme rule values (commission, bid limits, dividend, security, late payment) for each live scheme | Client (owner) | Before UAT / go-live — date TBC (Q-53) |
| — | Authorised payment provider account (Increment 2, REQ-FR-019) | Client / SA (**Q-52**) | Before the Increment 2 build — date TBC (Q-53) |

## 12. Constraints

- **Regulatory:** Chit Funds Act, 1982 and its amendments, the Tamil Nadu Chit Funds Rules and data protection obligations (REQ-NFR-009).
- **Custody of funds:** money moves only through the business's own bank accounts (and, in Increment 2, through an authorised payment provider). The vendor never holds subscriber funds (REQ-NFR-011).
- **Tenancy:** one company only (REQ-NFR-018).
- **Configurability:** no built-in default rule values. Every scheme rule is configured (REQ-NFR-013).
- **Maker-checker:** prize payouts, reversals, corrections, scheme-rule changes and bank-detail changes need a second, different authorised user (REQ-NFR-006).
- **Capacity:** up to 1,000 customers, 50 active groups and 50 bidders per auction (REQ-NFR-016).
- **Technology and hosting (HLD v0.1):** React portal, NestJS API, Kotlin Multiplatform app, PostgreSQL, AWS ap-south-1, so data stays in India.

## 13. Out of Scope / Change Control

The following items are not part of the baseline scope unless specifically approved:

| # | Item | Reason |
|---|---|---|
| 1 | Online payment and online customer bidding **in Increment 1** | Deferred to Increment 2 (Q-42) |
| 2 | Automated prize payout through a bank or payout API | Not requested; payouts are recorded manually (REQ-FR-043, Q-42) |
| 3 | e-KYC or automated identity verification service | Not requested; verification is manual (REQ-FR-005, Q-46) |
| 4 | Automatic bank-statement feed or bank API integration | Not requested (HLD §1). Increment 2 reconciliation method is subject to Q-52 |
| 5 | Multi-company / multi-tenant operation, franchise or branch hierarchy | Not requested; single company (REQ-NFR-018) |
| 6 | Customer web portal or web self-service | Not requested; customers use the mobile app (REQ-NFR-014) |
| 7 | Languages other than English and Tamil | Not requested (REQ-NFR-015) |
| 8 | Accessibility conformance standard (e.g. WCAG) | Closed in the register: no requirement (REQ-NFR-017) |
| 9 | Notification channels other than SMS and push (e.g. e-mail, WhatsApp, voice) | Not requested (REQ-NFR-019) |
| 10 | Offline mode for the app or portal | Not requested |
| 11 | Migration of existing data or legacy records | Not requested |
| 12 | Integration with accounting software (e.g. general ledger, tax filing) or GST invoicing | Not requested |
| 13 | A second, backup SMS provider | Not proposed; would need a CR (HLD §9) |
| 14 | Legal validation, regulatory registration and DLT registration themselves | Client responsibility (REQ-NFR-010; Q-47(2), Q-50) |
| 15 | Hosting, SMS, payment-provider and store fees; training, warranty, maintenance and support terms; source-code and data ownership terms | Commercial terms for the proposal stage (register §8) |
| 16 | Auction video/live streaming or a public auction display | Not requested |

Any new requirement that affects scope, timeline, resources, architecture or third-party dependencies goes through the change-control process (Rule 02): CR candidate → impact assessment → client decision → new scope version.

## 14. Expected Project Deliverables

At project completion, Chit Fund Management is expected to deliver:

| # | Deliverable | Format / location | Gate |
|---|---|---|---|
| 1 | Low-level design, database design and API contract (`openapi.yaml`) | `docs/roles/sa/architecture/` | G3 |
| 2 | Application flows and UI/UX design (web portal and mobile app, EN/TA) | `docs/roles/sa/`, `docs/roles/ux/ui-ux/` | G3 / Stage 9 |
| 3 | User stories and acceptance criteria | `docs/roles/ba/` | Stage 7 |
| 4 | Test cases and traceability (RTM) | `docs/roles/qa/` | Stage 8 / 10 |
| 5 | Web portal (owner, Manager, Collection staff/Accountant) | Deployed on AWS | G5–G7 |
| 6 | Customer mobile app — Android and iOS | Google Play and Apple App Store builds (accounts: Q-50) | G7 |
| 7 | Backend API and worker | Deployed on AWS ap-south-1 | G5–G7 |
| 8 | Environments: dev, staging, production | AWS (HLD §7.2) | G4–G7 |
| 9 | QA/UAT build | Staging environment | G6 |
| 10 | Production release build and release notes | Production; `REL-x.y.z` | G7 |
| 11 | Deployment, rollback and operations documentation | `docs/roles/ops/` | G7 |

Items 5 – 10 are delivered for Increment 1, then again for Increment 2.

## 15. High-Level Architecture

The SA's binding design is HLD v0.1 (Increment 1). Increment 2 design is open (**Q-52**).

```mermaid
architecture-beta
    group people(internet)[Users]
    service staff(internet)[Owner Manager Accountant] in people
    service customer(internet)[Customer] in people

    group cfm(cloud)[Chit Fund Management on AWS ap-south-1]
    service portal(internet)[React web portal] in cfm
    service app(internet)[KMP mobile app] in cfm
    service api(server)[NestJS API M1 to M8] in cfm
    service worker(server)[Worker jobs and outbox] in cfm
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

## 16. Requirement Traceability

Every item in this document is traced in the requirement register (`docs/roles/ra/requirements/requirement-register.md`) using the pod IDs `REQ-FR-###` / `REQ-NFR-###` (Rule 03). This document does not assign its own requirement IDs. Acceptance criteria `AC-001` – `AC-078` each cite their REQ.

## 17. Terms & Conditions

- Tamilzorous Private Limited will develop the modules and features as specified in the approved project proposal / scope document.
- Any additional requirements outside the agreed scope will be considered new requests and will be subject to additional charges.
- Payments will be made upon delivery, and payment must be released within 15 days of work completion.
- A support period of one month will be provided for bug fixes within the agreed scope. Any additional changes or enhancements will be charged separately.
- Tamilzorous Private Limited will maintain the confidentiality of client data. Any delays caused by client dependencies may impact the agreed timelines.
- Either party may terminate this agreement by providing a 30-day written notice.
- This agreement is governed by and shall be interpreted in accordance with the laws of India.

## 18. Sign-offs

| Role | Name | Decision | Date | APPROVALS_LOG ref |
|---|---|---|---|---|
| SA (feasibility) | | | | |
| PM (effort/timeline) | | | | |
| QA (testability) | | | | |
| SEC (security NFRs) | | | | |
| OPS (hosting/environments) | | | | |
| Client | | | | |

## 19. Revision History

| S. No | MODIFICATIONS | AUTHOR | DATE | Version / reason (Q-### / CR-###) |
|---|---|---|---|---|
| 1 | Initial Scope | BA (name TBC) | 12-12-2026 | v0.1 |

## 20. Open Questions

| ID | Question | Owner | Blocking? | Status |
|---|---|---|---|---|
| Q-47(1) | Uptime, backup frequency, RPO/RTO and data retention period (REQ-NFR-007, 008) | Client / legal advisor (via BA) | Yes — OPS sign-off and the related ACs | Open |
| Q-47(2) | Who performs the pre-launch legal validation (REQ-NFR-010) | Client (via BA) | Yes — launch | Open |
| Q-47(3) | Staff portal sign-in method (REQ-NFR-002) | Client (via BA) | No | Open |
| Q-47(4) | Supported browsers and response-time target (REQ-NFR-014, 016) | Client (via BA) | No | Open |
| Q-50 | SMS provider and DLT registration owner; ownership of the AWS, Firebase, Apple and Google accounts | Client (via BA) | Yes — go-live | Open |
| Q-52 | How Increment 2 is designed (HLD addendum now, or at Increment 2's own G3); payment provider for REQ-FR-019 | SA | Yes — SA feasibility sign-off for Increment 2 | Open |
| Q-53 | Duration, milestones and need-by dates for Increments 1 and 2 | PM | Yes — PM sign-off; §9 and §11 | Open |
| A-003 | Prized tickets keep paying installments until closure; a defaulting prized ticket is recovered at closure, not excluded (REQ-FR-018, 046) | Client (via BA) | No | Pending client acceptance |
| Q-54 | How many days before the due date the installment reminder is sent (REQ-FR-047), and whether this is set per scheme | Client (via BA) | No | Open |
