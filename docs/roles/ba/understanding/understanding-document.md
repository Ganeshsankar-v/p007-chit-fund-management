# Understanding Document — Chit Fund Management (MVP)

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Client | TZ Customer |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | BA |
| Reviewers / Approvers (roles) | RA, CLIENT |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | — (first version) |
| Sources | Requirement Register v0.2 (Stage 1, approved in portal); SRC-001 Chit Fund Management Application — BRD v1.0; Q-42 – Q-46 (BA answers) |

> Owner: **BA** · Skill: `understanding-document-generation` · Stage: **2 — Understanding** · Approved by: **RA + CLIENT** · Save as: `docs/roles/ba/understanding/understanding-document.md`

**Scope of this document — MVP only.** This document describes our understanding of the **MVP** release as phased in the Requirement Register (Q-42). The following requirements are tagged *Later* in the register, stay in the client's overall scope, and are **not** described here: REQ-FR-019 (online payment in the app), REQ-FR-027 (bank statement reconciliation), REQ-FR-030 mobile part (auction view for customers), REQ-FR-031 (customer online bidding), REQ-FR-055 (support tickets), REQ-FR-057 (Manager dashboard), REQ-FR-061 (bank reconciliation, dividend and commission reports).

---

## 1. Business Context & Problem Statement

The client runs a chit fund business in **Tamil Nadu** and wants to digitise it (SRC-001 §1). A chit fund pools a fixed installment from every member each cycle (monthly or quarterly). Each cycle one member who has not yet won receives the pot through an auction: the member who asks for the **lowest prize amount** wins, and the difference (the discount), less the foreman's commission, is shared back to all members as a dividend (SRC-001 §7–§8).

Today this business needs reliable control over: customer onboarding and KYC, group set-up, installment collection, auction conduct, dividend calculation, prize payment approval and payout, and statutory record-keeping (SRC-001 §2, §13).

**What the MVP must achieve** (Q-42):
- **One company** (single chit fund business, its own branding and data) — REQ-NFR-018.
- **Web portal** for the owner, managers and accountants/collection staff, including the collection screen — REQ-NFR-014, Q-46.
- **Customer mobile app** (Android and iOS) for self-service viewing: memberships, dues, receipts, statements, auction history and notifications — REQ-FR-011, REQ-FR-054.
- **Physical auctions recorded by staff**: bids are called out at the physical auction and a Manager enters them in the portal; the system validates them and picks the winner — REQ-FR-064, REQ-FR-033.
- **Manual money movement**: cash and bank-transfer collections and prize payouts happen through the business's own bank account and are *recorded* in the system. No payment gateway and no payout API — REQ-NFR-011.

**What success looks like:** every installment, bid, dividend, prize payment and correction is recorded once, approved by the right person, traceable to who did it and why, and visible to the customer — in line with the Chit Funds Act, 1982 and the Tamil Nadu Chit Funds Rules (REQ-NFR-005, REQ-NFR-009).

## 2. Target Users, Personas & Roles

There are four roles. "Prize payment approver" is a **permission** the owner can grant, not a separate role (Q-45).

| Persona / Role | Description & Responsibilities | Key Goals | Related REQ IDs |
|---|---|---|---|
| **Chit fund owner** | Runs the business. Sets up scheme types, groups and rules; manages staff and permissions; activates and closes groups; decides auction exceptions; approves prize payments; views the dashboard and activity log. | Control the business, stay compliant, see collections and payouts at a glance. | REQ-FR-001, 002, 003, 012, 013, 015, 017, 035, 042, 046, 056, 063 |
| **Manager** | Onboards and approves customers, manages group membership, schedules and runs auctions (enters physical bids), submits prize payment requests. | Fill groups with approved customers, run auctions correctly, move prize payments forward. | REQ-FR-004, 005, 006, 009, 016, 028, 030, 041, 042, 064 |
| **Collection staff / Accountant** | Records cash and bank-transfer payments, verifies entries so receipts can be issued, reconciles daily cash, prepares prize payment requests, records payouts. | Accurate collections, no duplicates, cash that balances every day. | REQ-FR-020, 021, 025, 026, 041, 042, 043, 060 |
| **Customer / Subscriber** | Member holding one or more tickets in one or more groups. Signs in to the app with mobile number + OTP. Accepts the scheme agreement; views dues, receipts, statements, dividends, auction history and prize payment status. | Know what is due, proof of what was paid, know auction results and when the prize will be paid. | REQ-FR-007, 011, 038, 040, 047–054, 058 |
| **Owner-delegated approver** (permission) | Any staff user the owner grants prize-approval permission to. Cannot approve a request they prepared or submitted. | Approve or reject prize payments with a reason. | REQ-FR-002, 042; BR-014 |

## 3. High-Level Solution Understanding (Modules & Flows)

| # | Module / Capability | Business Purpose | Primary Actors | Related REQ IDs |
|---|---|---|---|---|
| M1 | Users, roles & settings | Four roles with role-limited access; staff management and permissions; company profile and receipt numbering. | Owner | REQ-FR-001, 002, 003; REQ-NFR-001, 002 |
| M2 | Customer onboarding & KYC | Register customers, upload identity documents, mark them verified by hand (no e-KYC), Manager approval, unique customer ID, agreement acceptance. | Manager, Customer | REQ-FR-004, 005, 006, 007, 008 |
| M3 | Scheme & group administration | Owner-defined scheme types and per-scheme rules (no built-in defaults); groups with their own IDs and schedules; membership and multiple tickets; activation only after membership, agreements and regulatory approvals are recorded. | Owner, Manager | REQ-FR-009, 012, 013, 014, 015, 016, 017; REQ-NFR-013 |
| M4 | Collections | Installment dues for every active ticket each cycle; staff record cash/bank-transfer payments; accountant verifies before a receipt is issued; status tracking (paid, pending, overdue, partial); late payment rules; duplicate prevention; maker-checker reversals; daily cash settlement. | Collection staff / Accountant | REQ-FR-018, 020, 021, 022, 023, 024, 025, 026 |
| M5 | Auction & dividend | Schedule and run the round; only eligible non-prized tickets bid; Manager enters physical bids; server-side validation; lowest valid amount wins automatically; exceptions held for owner decision; bids and minutes recorded; discount, commission and dividend calculated; dividend credited against installments where the scheme allows. | Manager, Owner, System | REQ-FR-010, 028, 029, 030 (web), 032, 033, 034, 035, 036, 037, 038, 039, 064; REQ-NFR-012 |
| M6 | Prize payment & group closure | Prize statement; pre-payment checks (bank details, security/guarantor documents, remaining liability); three-step approval; record the bank payout and confirm settlement; track pending/failed/reversed payouts without double payment; repeat the cycle; owner closes the group after final reconciliation. | Accountant, Manager, Owner / delegate | REQ-FR-040, 041, 042, 043, 044, 045, 046 |
| M7 | Notifications & customer self-service | SMS and push messages for reminders, overdue notices, receipts, auction invitations, bid confirmations, results and payout updates; customer app views. | Customer, System | REQ-FR-047 – 054; REQ-NFR-019 |
| M8 | Reports & audit | Owner dashboard; scheme/customer/ticket statements; prized/non-prized lists; daily collection, cash settlement and outstanding reports; Excel and PDF export; activity log. | Owner, Manager, Accountant | REQ-FR-056, 058, 059, 060, 062, 063 |

### 3.1 End-to-End Business Journeys

**J1 — Onboard a customer and set up a group** (M2, M3)
1. The owner creates a scheme type (chit value, number of tickets/rounds, monthly or quarterly, gross installment) and configures its rules: commission %, bid limits, dividend allocation and credit timing, security/guarantor requirements and late payment rules (REQ-FR-012, 015).
2. The owner creates a group under that scheme with its member limit and auction schedule (REQ-FR-013).
3. A Manager registers a customer, uploads identity documents and marks each as verified; the Manager approves the customer, who gets a unique customer ID (REQ-FR-004, 005, 006, 008).
4. The Manager assigns the customer and ticket(s) to the group, up to the member limit (REQ-FR-009, 016). The customer accepts the scheme agreement; the date and time are recorded (REQ-FR-007).
5. The owner activates the group only once required membership, signed agreements and the Tamil Nadu regulatory approval record are in place (REQ-FR-017).

```mermaid
flowchart LR
    A[Owner creates scheme type and rules] --> B[Owner creates group]
    C[Manager registers customer and uploads KYC] --> D[Manager marks documents verified]
    D --> E[Manager approves customer - customer ID issued]
    E --> F[Manager assigns customer tickets to group]
    B --> F
    F --> G[Customer accepts agreement]
    G --> H{Membership, agreements and regulatory approval recorded?}
    H -- Yes --> I[Owner activates group]
    H -- No --> F
```

**J2 — Collect an installment** (M4, M7)
1. Each cycle the system raises a due for every active ticket, prized tickets included, and reminds the customer before the due date by SMS and push (REQ-FR-018, 047).
2. The customer pays in cash or by bank transfer to the business account. Collection staff record the payment against the ticket in the portal; the system blocks duplicate postings (REQ-FR-020, 024).
3. An accountant verifies the entry; only then is a unique receipt issued and sent to the customer (REQ-FR-021, 049).
4. Dues move between paid, pending, overdue and partially paid. Overdue dues get the scheme's late payment rules, an overdue notice to the customer and appear on staff's follow-up list (REQ-FR-022, 023, 048).
5. At day end, staff reconcile the cash collected (REQ-FR-026). Any reversal or correction needs a second user's approval and keeps the original entry and reason (REQ-FR-025, REQ-NFR-006).

**J3 — Run an auction round** (M5, M7)
1. The Manager schedules the round; all group members are notified (REQ-FR-028, 050).
2. At the physical auction the portal shows the chit value, permitted bid range, timing and current lowest valid amount (REQ-FR-030).
3. The Manager enters each called-out bid against the bidding ticket. The server checks eligibility (only eligible non-prized tickets), bid limits and timing, and rejects invalid bids with a reason. Each accepted bid is confirmed to the ticket holder (REQ-FR-029, 032, 051, 064).
4. At close, the system picks the lowest valid requested prize amount as winner and marks the ticket prized; a ticket can never win twice (REQ-FR-033, 034, 039).
5. Ties, no bids or interrupted auctions are flagged and held; the owner records a decision and reason in the auction minutes (REQ-FR-035).
6. The system records all bids, timestamps, result and minutes; calculates discount, commission, distributable dividend and dividend per ticket; credits dividends against installments where allowed; and notifies all members of the result (REQ-FR-036, 037, 038, 052).

```mermaid
sequenceDiagram
    actor M as Manager
    participant S as System
    actor O as Owner
    actor C as Group members
    M->>S: Schedule auction round
    S-->>C: Auction invitation (SMS + push)
    loop Each bid called at the physical auction
        M->>S: Enter requested prize amount for ticket
        S->>S: Validate eligibility, bid limits, timing
        S-->>M: Accept or reject with reason
        S-->>C: Bid confirmation to ticket holder
    end
    M->>S: Close auction
    alt Single lowest valid bid
        S->>S: Select winner, mark ticket prized
    else Tie, no bids or interrupted
        S-->>O: Flag and hold result
        O->>S: Record decision and reason in minutes
    end
    S->>S: Calculate discount, commission, dividend per ticket
    S-->>C: Result and winner announcement
```

**J4 — Pay the prize and close the cycle** (M6, M7)
1. The system produces the prize statement with the winning amount and adjustments (REQ-FR-040).
2. Staff record that the winner's bank details, the scheme's security/guarantor documents and remaining installment liability have been checked (REQ-FR-041).
3. The accountant prepares the payment request, the Manager submits it, and the owner (or a delegated approver who did not prepare or submit it) approves or rejects with a reason (REQ-FR-042).
4. The payout is made through the business bank account outside the system; staff record the transaction reference and confirm settlement before it is marked completed. Pending, failed and reversed payouts are tracked and double payment is blocked. The winner is notified at each status change (REQ-FR-043, 044, 053).
5. Collection → auction → payment repeats each cycle until every ticket has won and every liability is settled; then the owner closes the group after final reconciliation and recovery (REQ-FR-045, 046).

```mermaid
flowchart LR
    A[Prize statement generated] --> B[Checks recorded: bank details, security documents, liability]
    B --> C[Accountant prepares request]
    C --> D[Manager submits]
    D --> E{Owner or delegate approves?}
    E -- Rejected with reason --> C
    E -- Approved --> F[Payout via business bank account]
    F --> G[Record transaction reference]
    G --> H[Confirm settlement - mark completed]
    H --> I{All tickets won and liabilities settled?}
    I -- No --> J[Next cycle: collection and auction]
    I -- Yes --> K[Final reconciliation and recovery]
    K --> L[Owner approves group closure]
```

**J5 — Customer self-service** (M7, M8)
The customer signs in with mobile number + OTP and sees only their own memberships and tickets: agreements, payment history and receipts, dividend credits, effective installment due, future dues, auction history, prize statement and payout status, and ticket-wise statements, in English or Tamil (REQ-FR-011, 038, 040, 054, 058; REQ-NFR-015).

**J6 — Owner oversight** (M8)
The owner sees a dashboard of active schemes, subscribers, expected vs actual collections, overdue amounts, prize payments and commission; runs statements and daily collection, cash settlement and outstanding reports; exports to Excel or PDF; and reviews the activity log of user actions (REQ-FR-056, 058, 059, 060, 062, 063).

## 4. Key Business Rules & Constraints

| Rule / Constraint ID | Summary | Source (`REQ-*` / `SRC-###`) | Clarifications (`Q-###`) |
|---|---|---|---|
| BR-001 | Every active ticket pays every cycle, including prized tickets. | REQ-FR-018, 045; SRC-001 §6, §9 | — |
| BR-002 | Only eligible non-prized tickets bid; a ticket wins only once. | REQ-FR-029, 034; SRC-001 §7, §9 | — |
| BR-003 | Winner = lowest valid requested prize amount at close (highest permitted discount). | REQ-FR-033; SRC-001 §7 | — |
| BR-004 – BR-006 | Discount = chit value − winning prize; distributable dividend = discount − commission; dividend per ticket = dividend ÷ number of tickets. (Illustration from SRC-001 §8: 1,00,000 − 75,000 = 25,000; − 5,000 = 20,000; ÷ 20 = 1,000.) | REQ-FR-037; SRC-001 §8 | Q-43 |
| BR-007 | Where the scheme allows, dividend is credited against the installment (illustration: 5,000 − 1,000 = 4,000 effective). | REQ-FR-038; SRC-001 §8 | Q-43 |
| BR-008 | Commission, bid limits, dividend allocation and timing, security requirements and late payment rules are configured per scheme. **No built-in defaults**; SRC-001 figures are examples only. | REQ-FR-015, 023, 037; REQ-NFR-013 | Q-43 |
| BR-009 | One prize per round; a group of N tickets runs N rounds. | REQ-FR-045; SRC-001 §10 | — |
| BR-010 | Winning does not authorise payment; payment needs its own request and approval. | REQ-FR-039, 042; SRC-001 §7, §9 | — |
| BR-011 | A payout is completed only after the bank reference is recorded and settlement confirmed. | REQ-FR-043; SRC-001 §9 | Q-42 |
| BR-012 | A group is activated only after membership, agreements and regulatory approvals are verified. | REQ-FR-017; SRC-001 §4 | Q-43 |
| BR-013 | Ties, no-bid rounds and interrupted auctions are decided by the owner case by case, with a recorded reason. | REQ-FR-035 | Q-43 |
| BR-014 | Prize payment: accountant prepares → Manager submits → owner/delegate approves; approver must differ from preparer and submitter. | REQ-FR-042; REQ-NFR-006 | Q-45 |
| BR-015 | Cash/bank-transfer receipts are issued only after accountant verification. | REQ-FR-021 | Q-45 |
| BR-016 | Manager approves customer onboarding; owner approves group closure. | REQ-FR-006, 046 | Q-46 |
| Maker-checker | Prize payouts, payment reversals, financial corrections, scheme-rule changes and customer bank-detail changes need a second, different authorised user. | REQ-NFR-006 | Q-45 |
| Custody of funds | Money moves only through the business's own bank accounts; the vendor never holds subscriber funds. | REQ-NFR-011 | Q-42 |
| Audit trail | Every financial posting, reversal and correction is traceable to user, time and reason; posted entries are never overwritten. | REQ-NFR-005 | — |

## 5. Integrations, Data & NFR Understanding

| Category | Client Expectation / Known Constraint | Source (`REQ-NFR-*` / `SRC-###`) | Open Questions (`Q-###`) |
|---|---|---|---|
| Integrations (MVP) | SMS and mobile push for customer notifications. No payment gateway, no payout API, no e-KYC service, no bank-statement integration in the MVP. | REQ-NFR-019; REQ-FR-005; Q-42, Q-46 | — |
| Platforms | Customer app on Android and iOS; web portal for owner, manager, accountant/collection staff. Supported browsers not yet stated. | REQ-NFR-014 | Q-47 (4) |
| Languages | English and Tamil, user-selectable, on app and portal. | REQ-NFR-015 | — |
| Tenancy | Single company with its own branding and data. | REQ-NFR-018 | — |
| Access control | Every function and data item limited by role; customers see only their own data. | REQ-NFR-001; REQ-FR-011 | — |
| Authentication | Customers: mobile number + OTP. Staff portal sign-in method not yet decided. | REQ-NFR-002 | Q-47 (3) |
| Data protection & encryption | Identity documents and bank details encrypted; access limited to authorised roles and logged. Encryption scope (in transit / at rest) to be set by SA in the HLD. | REQ-NFR-003, 004 | — (SA, Stage 3) |
| Auditability | Immutable financial records with user, time and reason; owner-viewable activity log. | REQ-NFR-005; REQ-FR-063 | — |
| Auction integrity | All validation and winner selection on the server using server timestamps. | REQ-NFR-012 | — |
| Configurability | New scheme types and all rule values by configuration, not code. | REQ-NFR-013 | — |
| Capacity | Up to 1,000 customers, 50 concurrent active groups, 50 bidders per auction. Response-time targets not stated. | REQ-NFR-016 | Q-47 (4) |
| Availability, backup & retention | Data backed up and recoverable; records kept for the legally required period. Uptime, backup frequency, RPO/RTO and retention period to be specified by client/legal advisor. | REQ-NFR-007, 008 | Q-47 (1) — blocking |
| Regulatory compliance | Chit Funds Act, 1982 and amendments, Tamil Nadu Chit Funds Rules, data protection obligations; auction procedure, registration, commission, discount limits and payment arrangements validated against law before launch. | REQ-NFR-009, 010 | Q-47 (2) — blocking |
| Accessibility | No requirement stated by the client. | REQ-NFR-017 | — |
| Reports export | Excel and PDF. | REQ-FR-062 | — |

## 6. Assumptions, Gaps & Open Questions

| ID (`A-###` / `Q-###`) | Type | Description | Owner | Status |
|---|---|---|---|---|
| A-001 | Assumption | Scheme values in SRC-001 §5 and §8 are examples only; all real values are configured per scheme. | BA (client evidence at G1) | Answered by BA (Q-43); client confirmation pending |
| A-002 | Assumption | MVP/Later phasing removes nothing from the client's overall scope; the Later items listed at the top of this document remain in scope for a later phase. | BA (client evidence at G1) | Answered by BA (Q-42); client confirmation pending |
| A-003 | Assumption | Prized tickets keep paying installments until group closure; a defaulting prized ticket is recovered through the closure recovery step, not by exclusion. | CLIENT (via BA) | Pending client acceptance |
| Q-47 (1) | Gap — blocking | Uptime, backup frequency, RPO/RTO and data retention period. REQ-NFR-007 and REQ-NFR-008 cannot be tested without them. | CLIENT / legal advisor (via BA) | Open |
| Q-47 (2) | Gap — blocking | Who performs the pre-launch legal validation of the auction procedure, registration, commission, discount limits and payment arrangements (REQ-NFR-010). | CLIENT (via BA) | Open |
| Q-47 (3) | Gap | Staff portal sign-in method (REQ-NFR-002). | CLIENT (via BA) | Open |
| Q-47 (4) | Gap | Supported browsers and any response-time target (REQ-NFR-014, 016). | CLIENT (via BA) | Open |
| Note | Hand-over to SA | Encryption scope (in transit / at rest) for REQ-NFR-003 is a design decision for the HLD (Stage 3). | SA | For HLD |

## 7. Sign-off & Review Record

| Role | Reviewer / Approver | Decision | Date | Evidence |
|---|---|---|---|---|
| RA | | | | |
| CLIENT | | | | |
