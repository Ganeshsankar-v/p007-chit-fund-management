# User Stories and Acceptance Criteria — Chit Fund Management (Basic MVP)

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Document | User Stories and Acceptance Criteria |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author (role) | BA |
| Reviewers (roles) | RA, SA, UX, QA, PM (Stage 7 approver: BA) |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | — (first version) |
| Sources | Requirement Register v0.2; Understanding Document v0.1 (journeys J1–J6); HLD v0.1; Scope Document v0.1 (AC-001 – AC-078); Proposal v0.1; LLD v0.2 (operations §6, roles §7, validation §8, error codes §9). All approved in the portal. |

> Owner: BA · Skill: `user-story-and-acceptance-criteria` · Stage 7 · Saved as `docs/roles/ba/scope/user-stories.md`

## 1. What this story set covers

This is the **basic MVP story set**. On the BA's instruction in this session it covers the **core happy path** of Increment 1, written as **one epic story per module**:

customer onboarding → scheme and group set-up → installment collection → auction and dividend → prize payment and next cycle.

| US | Epic | Module | Journey | REQ covered |
|---|---|---|---|---|
| US-001 | Onboard and approve a customer | M2 | J1 steps 3–4 | REQ-FR-004, 005, 006, 007, 008 |
| US-002 | Set up a scheme and activate a group | M3 | J1 | REQ-FR-009, 010, 012, 013, 014, 015, 016, 017; REQ-NFR-006 (scheme rules), 009, 013 |
| US-003 | Collect and verify an installment | M4 | J2 | REQ-FR-018, 020, 021, 022, 024; REQ-NFR-005 |
| US-004 | Run an auction round and calculate the dividend | M5 | J3 | REQ-FR-010, 028, 029, 030 (WEB), 032, 033, 034, 036, 037, 038, 039, 064; REQ-NFR-012 |
| US-005 | Pay the prize and move to the next cycle | M6 | J4 | REQ-FR-040, 041, 042, 043, 045; REQ-NFR-006 (prize payouts), 011 |

**Increment 1 requirements not in this story set** are listed in §8. They stay in the approved scope; they need their own stories before Stage 11 sprint planning (see §9, coverage gap).

**Conventions used in this document**
- **AC numbering.** AC-001 – AC-078 are the acceptance criteria already approved in Scope v0.1 §6; they are reused unchanged under the story they belong to. **AC-079 onward are new** and add the validation, error and permission cases from LLD v0.2. Every new AC cites the LLD rule or error code it comes from.
- **Roles** are the four roles in REQ-FR-001 as named in LLD §2.2: `OWNER`, `MANAGER`, `ACCOUNTANT` (the register's "Collection staff/Accountant"), `CUSTOMER`. Permission boundaries follow the LLD §7 roles matrix.
- **Error codes** are the LLD §9 codes. User-facing wording and screen labels are final only after the UX design specification (Stage 9).
- **FLOW / SCR.** `application-flow.md` and the UX design do not exist yet, so stories trace to the approved Understanding journeys J1–J4. `FLOW-###` and `SCR-###` are **Pending design** and will be added in a minor version once assigned.
- **Test values** from SRC-001 §8 are test examples only (A-001). Real scheme values are configured per scheme.
- **Common precondition.** Staff users act on the web portal while signed in with their role. Staff sign-in and role management (M1) are outside this story set (§8); for testing, staff users are assumed to exist.

## 2. Happy-path overview

```mermaid
flowchart TD
    A[US-002 Owner creates scheme type and proposes rules] --> B[US-002 Second authorised user approves rules]
    B --> C[US-002 Owner creates group, uploads agreement, records TN approval]
    C --> D[US-001 Manager registers customer, uploads KYC, verifies, approves]
    D --> E[US-002 Manager assigns tickets; agreements accepted]
    E --> F[US-002 Owner activates group; cycle 1 dues raised]
    F --> G[US-003 Staff record payment; accountant verifies; receipt issued]
    G --> H[US-004 Manager schedules, opens, enters bids, closes round]
    H --> I[US-004 Winner prized; dividend calculated and credited]
    I --> J[US-005 Checks, prepare, submit, approve, payout recorded and confirmed]
    J --> K{Last round paid?}
    K -- No --> G
    K -- Yes --> L[Group COMPLETED; closure is in the deferred set]
```

---

## 3. US-001 — Onboard and approve a customer

| Field | Value |
|---|---|
| Story ID | US-001 |
| Module / Increment | M2 Customer onboarding & KYC / Increment 1 |
| Priority | Must (core happy path) |
| REQ | REQ-FR-004, REQ-FR-005, REQ-FR-006, REQ-FR-007, REQ-FR-008 |
| Journey / FLOW / SCR | J1 steps 3–4 / FLOW Pending design / SCR Pending design |
| Platform | WEB (registration, KYC, approval); MOB (agreement acceptance); API |
| LLD | §4.2; operations `createCustomer`, `createKycUploadUrl`, `addKycDocument`, `setKycVerification`, `approveCustomer`, `recordAgreementAcceptance`, `acceptMyAgreement` |

**Story.** As a **Manager**, I want to register a customer with their identity, bank and nominee details, verify their identity documents and approve them, so that only approved customers with a unique customer ID can be given tickets in a group.

**Business rules**
- All REQ-FR-004 fields are required: mobile number, name, address, contact details, identity document (type and number), bank details, at least one nominee (LLD §4.2 rule 1).
- KYC verification is manual: each document starts `NOT_VERIFIED`; a Manager or Owner sets it `VERIFIED` (REQ-FR-005).
- Approval needs at least one `VERIFIED` identity document. Customer states: `REGISTERED → APPROVED` (LLD §4.2).
- The customer code (e.g. `CUS-000001`) is issued at registration (REQ-FR-008).
- Agreement acceptance is per ticket: by the customer in the app, or recorded by staff from the signed paper copy; it cannot be repeated or withdrawn (LLD §4.2 rule 7).

**Preconditions.** A Manager or Owner is signed in to the portal.

**Out of this story.** Bank-detail change with maker-checker (AC-013), masked/unmasked sensitive data and the data-access log (AC-014) — deferred, §8.

### Acceptance criteria

| AC | REQ | Given | When | Then |
|---|---|---|---|---|
| AC-008 | REQ-FR-004 | A Manager is signed in | The Manager registers a customer with mobile number, name, address, contact details, identity documents, bank details and nominee details | The customer record is saved with all these details |
| AC-012 | REQ-FR-008 | Customers are registered | Each is created | Each gets a customer ID that no other customer has |
| AC-079 *(new)* | REQ-FR-004 | A customer with mobile number M, or with identity document type T and number N, already exists | A Manager registers another customer with the same mobile number, or the same identity type and number | The record is not saved; the response is `CUST_MOBILE_EXISTS` or `CUST_ID_DOC_EXISTS` respectively (LLD §4.2 rule 1, §9) |
| AC-080 *(new)* | REQ-FR-004 | A Manager is registering a customer | Any of these is true: mobile number does not match `^\+91[6-9]\d{9}$`; IFSC does not match `^[A-Z]{4}0[A-Z0-9]{6}$`; bank account number is not 9–18 digits; PIN code is not 6 digits starting 1–9; name is not 2–120 allowed characters; no nominee is given | The record is not saved; the response is `COMMON_VALIDATION` naming each invalid field (LLD §8) |
| AC-081 *(new)* | REQ-FR-005 | A registered customer | A Manager uploads an identity document file | A PDF, JPEG or PNG of 5 MB or less is accepted and listed as `NOT_VERIFIED`; any other type is refused with `FILE_TYPE_NOT_ALLOWED`; a larger file is refused with `FILE_TOO_LARGE` (LLD §2.7, §8) |
| AC-009 | REQ-FR-005 | A customer's identity document has been uploaded | A Manager marks it verified | The document shows as verified; documents not marked show as not verified |
| AC-082 *(new)* | REQ-FR-006 | A `REGISTERED` customer has no `VERIFIED` identity document | A Manager approves the customer | Approval is refused with `CUST_KYC_NOT_VERIFIED` and the customer stays `REGISTERED`; once one identity document is `VERIFIED`, approval succeeds and the status becomes `APPROVED`; approving an `APPROVED` customer again returns `CUST_ALREADY_APPROVED` (LLD §4.2 rule 4) |
| AC-010 | REQ-FR-006 | A registered customer is not yet approved | A Manager tries to assign the customer a ticket in a group | The assignment is refused until a Manager approves the customer |
| AC-011 | REQ-FR-007 | A customer has a scheme agreement to accept | The customer accepts it | The acceptance is recorded with its date and time |
| AC-083 *(new)* | REQ-FR-007 | A ticket's agreement is already accepted, or the ticket's group has no agreement file | The customer accepts in the app, or a Manager records acceptance from the signed paper copy | A repeat acceptance is refused with `AGREEMENT_ALREADY_ACCEPTED`; recording without a group agreement file is refused with `GROUP_AGREEMENT_MISSING`; a first, valid staff record stores the date of the signed copy and the server time (LLD §4.2 rule 7, §6.3) |
| AC-084 *(new)* | REQ-FR-001, REQ-NFR-001 | An `ACCOUNTANT` is signed in to the portal, or a customer holds an app token | They call customer registration, KYC verification or customer approval | The action is refused with `AUTH_PERMISSION_DENIED` and nothing is changed (LLD §7) |

---

## 4. US-002 — Set up a scheme and activate a group

| Field | Value |
|---|---|
| Story ID | US-002 |
| Module / Increment | M3 Scheme & group administration / Increment 1 |
| Priority | Must (core happy path) |
| REQ | REQ-FR-009, 010, 012, 013, 014, 015, 016, 017; REQ-NFR-006 (scheme-rule changes), REQ-NFR-009, REQ-NFR-013 |
| Journey / FLOW / SCR | J1 / FLOW Pending design / SCR Pending design |
| Platform | WEB; API |
| LLD | §4.3; operations `createSchemeType`, `proposeSchemeRules`, `decideApprovalRequest`, `createGroup`, `setGroupAgreement`, `addRegulatoryApproval`, `assignTicket`, `getActivationCheck`, `activateGroup` |

**Story.** As the **Owner**, I want to define scheme types and their rules by configuration, create groups, have Managers fill them with approved customers' tickets, and activate a group only when it is compliant, so that each group runs under its agreed rules and the Tamil Nadu requirements without any software change.

**Business rules**
- `gross installment × number of tickets = chit value` (LLD §4.3 rule 1).
- Scheme rules (commission %, bid limits, dividend allocation and credit timing, security/guarantor requirements, late payment rules) have **no built-in defaults** (REQ-FR-015, BR-008). A rule set becomes `ACTIVE` only after a second, different user with `approval.scheme_rule` approves it.
- A group copies chit value, installment, duration and frequency from its scheme type; member limit = number of tickets (LLD §4.3 rule 4).
- Tickets are assigned only while the group is `DRAFT`. Group states: `DRAFT → ACTIVE → COMPLETED → CLOSED`.
- Activation requires: an `ACTIVE`, complete rule set; tickets assigned = member limit; an agreement acceptance for every ticket; at least one Tamil Nadu regulatory approval record; the group agreement file (LLD §4.3 rule 6; BR-012).

**Preconditions.** The Owner is signed in. For ticket assignment, at least one `APPROVED` customer exists (US-001).

### Acceptance criteria

| AC | REQ | Given | When | Then |
|---|---|---|---|---|
| AC-015 | REQ-FR-012, REQ-NFR-013 | The owner is signed in | The owner creates a new scheme type with chit value, number of tickets/rounds, frequency (monthly or quarterly) and gross installment | The scheme type is available for new groups with no software change |
| AC-085 *(new)* | REQ-FR-012 | The owner is creating a scheme type | Gross installment × number of tickets is not equal to the chit value, or the name is already used | The scheme type is not saved; the response is `SCHEME_VALUES_INCONSISTENT` or `SCHEME_NAME_EXISTS` (LLD §4.3 rule 1, §9) |
| AC-086 *(new)* | REQ-FR-015 | The owner proposes a rule set | Any of these is true: commission % is not greater than 0 and at most 100; minimum bid is above maximum bid; maximum bid is above the chit value (basis `AMOUNT`) or above 100 (basis `PCT_OF_CHIT_VALUE`); grace period is negative; penalty value is negative | The rule set is not stored; the response is `SCHEME_RULE_INVALID` naming each invalid field (LLD §4.3 rule 3) |
| AC-017 | REQ-FR-015, REQ-NFR-006 | A scheme's rules are configured | A user changes a rule value | The change takes effect only after a second, different authorised user approves it |
| AC-087 *(new)* | REQ-FR-015, REQ-NFR-006 | A rule set proposed by user A is `PENDING_APPROVAL` | User A approves it; then user B, who holds `approval.scheme_rule`, approves it | User A's decision is refused with `APPROVAL_SELF_DECISION`; after user B's approval the rule set is `ACTIVE` and the previous one is `SUPERSEDED`; a second proposal while one is pending is refused with `APPROVAL_ALREADY_PENDING` (LLD §2.4, §4.3 rule 2) |
| AC-018 | REQ-FR-013 | The owner creates a group under a scheme type | The group is saved | It has a unique group ID and the member limit, chit value, installment, duration, frequency and auction schedule entered |
| AC-088 *(new)* | REQ-FR-013 | A scheme type has no `ACTIVE` rule set | The owner creates a group under it | The group is not created; the response is `SCHEME_NOT_ACTIVE`. With an active rule set, the new group is `DRAFT`, with chit value, installment, duration and frequency copied from the scheme type and member limit equal to its number of tickets (LLD §4.3 rule 4, §6.4) |
| AC-020 | REQ-FR-016 | A group has reached its member limit | A Manager assigns one more ticket | The assignment is refused |
| AC-021 | REQ-FR-009 | An approved customer | A Manager assigns them tickets in two groups, and a second ticket in one group | Both groups are accepted; the second ticket in one group is accepted only where the scheme permits it, otherwise refused |
| AC-089 *(new)* | REQ-FR-016 | A group is `ACTIVE`, or ticket number X is already assigned in the group | A Manager assigns a ticket to the group, or assigns ticket number X again | The assignment is refused with `GROUP_NOT_DRAFT` or `GROUP_TICKET_NUMBER_TAKEN` respectively (LLD §4.3 rule 5, §9) |
| AC-016 | REQ-FR-015, REQ-NFR-013 | A scheme has any of commission %, bid limits, dividend allocation/timing, security requirements or late payment rules not set | The owner tries to activate a group under it | Activation is refused; the system offers no default values for these rules |
| AC-023 | REQ-FR-017, REQ-NFR-009 | A group lacks required membership, signed agreements or the Tamil Nadu regulatory approval record | The owner tries to activate it | Activation is refused with the missing item named; when all are present, the group activates |
| AC-090 *(new)* | REQ-FR-017, REQ-FR-018 | A `DRAFT` group meets every activation check | The owner opens the activation check, then activates the group | The check lists each of the five checks with passed = true; on activation the group is `ACTIVE`, its rule set is pinned, the current cycle is 1, and cycle 1 dues are queued for generation (LLD §4.3 rule 6, §5.7) |
| AC-019 | REQ-FR-014 | Two groups are active | A payment or auction is recorded in one group | Nothing changes in the other group |
| AC-022 | REQ-FR-010 | A customer holds two tickets in a group and one of them wins | Eligibility is checked for the next round | The winning ticket is prized and not eligible to bid; the other ticket stays non-prized and eligible |
| AC-091 *(new)* | REQ-FR-001, REQ-NFR-001 | A `MANAGER` or `ACCOUNTANT` is signed in | They create a scheme type, propose rules, create or activate a group, or record a regulatory approval; or an `ACCOUNTANT` assigns a ticket | The action is refused with `AUTH_PERMISSION_DENIED` (LLD §7) |

---

## 5. US-003 — Collect and verify an installment

| Field | Value |
|---|---|
| Story ID | US-003 |
| Module / Increment | M4 Collections / Increment 1 |
| Priority | Must (core happy path) |
| REQ | REQ-FR-018, REQ-FR-020, REQ-FR-021, REQ-FR-022, REQ-FR-024; REQ-NFR-005 |
| Journey / FLOW / SCR | J2 / FLOW Pending design / SCR Pending design |
| Platform | WEB (collection screen); MOB (receipt view); API; worker (dues job) |
| LLD | §4.4; operations `listDues`, `recordPayment`, `verifyPayment`, `rejectPaymentEntry`, `getReceipt`; job `GenerateDuesJob` |

**Story.** As a **Collection staff/Accountant**, I want to record each cash or bank-transfer installment against a ticket and have a different accountant verify it before a receipt is issued, so that every due is tracked accurately, each payment is posted only once, and customers get a verified receipt.

**Business rules**
- One due per active ticket per cycle, prized tickets included (BR-001).
- A recorded payment is `PENDING_VERIFICATION`: no ledger posting and no receipt yet. Payment states: `PENDING_VERIFICATION → VERIFIED | REJECTED` (LLD §4.4).
- Receipts are issued only after an accountant verifies (BR-015). The verifier must not be the user who recorded the payment (Q-58).
- Due states shown here: `PENDING`, `PARTIALLY_PAID`, `PAID` (overdue handling is deferred, §8).
- Ledger entries are insert-only; a posted entry is never edited (REQ-NFR-005).
- **SA assumptions in LLD §14, pending PM/CLIENT confirmation:** a payment may not exceed the due's outstanding balance; `recordPayment` is also open to Manager and Owner; a wrong entry can be rejected before verification. AC-092 and AC-095 depend on them.

**Preconditions.** An `ACTIVE` group with dues raised (US-002); an active receipt series exists in Settings.

### Acceptance criteria

| AC | REQ | Given | When | Then |
|---|---|---|---|---|
| AC-024 | REQ-FR-018 | An active group with prized and non-prized tickets | A new cycle starts | A due is raised for every active ticket, prized tickets included |
| AC-092 *(new)* | REQ-FR-018 | Cycle N dues are already raised for a group | The dues job runs again for cycle N | No second due is created for any ticket in cycle N (unique ticket and cycle; LLD §4.4 rule 1) |
| AC-025 | REQ-FR-020 | Collection staff is signed in | They record a cash or bank-transfer payment against a ticket | The payment is saved as awaiting verification and no receipt is issued yet |
| AC-093 *(new)* | REQ-FR-020 | Staff are recording a payment against a due | Any of these is true: amount is 0 or less; amount is more than the due's outstanding balance; mode is bank transfer with no bank reference; the paid-on date is in the future; the due is already paid | The payment is not saved; the response is `COMMON_VALIDATION`, `COLL_AMOUNT_EXCEEDS_OUTSTANDING`, `COLL_BANK_REFERENCE_REQUIRED`, `COMMON_VALIDATION` or `COLL_DUE_NOT_OPEN` respectively (LLD §4.4 rule 2, §8) |
| AC-029 | REQ-FR-024 | A payment has been recorded | The same payment is submitted again | It is posted only once |
| AC-094 *(new)* | REQ-FR-024 | A live payment exists with bank reference R, or a request was sent with idempotency key K | Staff record another payment with reference R, or resend key K with a different body | The payment is not saved; the response is `COLL_DUPLICATE_BANK_REFERENCE` or `COMMON_IDEMPOTENCY_CONFLICT`; resending key K with the same body returns the first result without a new payment (LLD §2.1, §4.4 rule 2) |
| AC-026 | REQ-FR-021 | A recorded payment awaits verification | An accountant verifies it | A receipt with a unique number is issued and the customer can view it in the app |
| AC-095 *(new)* | REQ-FR-021 | A payment recorded by user A | User A verifies it; or anyone verifies a payment that is not `PENDING_VERIFICATION`; or no receipt series is active | Verification is refused with `COLL_SELF_VERIFICATION`, `COLL_PAYMENT_NOT_PENDING` or `SETTINGS_RECEIPT_SERIES_NOT_SET` respectively, and no receipt is issued (LLD §4.4 rule 3) |
| AC-096 *(new)* | REQ-FR-021, REQ-NFR-005 | A payment recorded by user A is `PENDING_VERIFICATION` | A different `ACCOUNTANT` verifies it | In one step: the payment is `VERIFIED`; a `PAYMENT_RECEIVED` ledger entry is posted; the due's paid amount and status are updated; the receipt takes the next number in the receipt series (LLD §4.4 rule 3) |
| AC-097 *(new)* | REQ-FR-020 | A payment is `PENDING_VERIFICATION` and was entered wrongly | An `ACCOUNTANT` rejects the entry with a reason of 5–255 characters | The payment is `REJECTED`, no ledger entry and no receipt are created; a rejection with no reason is refused (LLD §4.4 rule 4, §8; SA assumption) |
| AC-027 | REQ-FR-022 | A ticket has a due | Part of it is paid / none of it is paid by the due date / all of it is paid | Status shows partially paid with the outstanding balance / overdue / paid; collection history lists each payment |
| AC-098 *(new)* | REQ-FR-001, REQ-NFR-001 | A `MANAGER` is signed in, or a customer holds an app token | The Manager verifies or rejects a payment; the customer records a payment | The action is refused with `AUTH_PERMISSION_DENIED` (LLD §7) |

Note: the "overdue" branch of AC-027 depends on the late-payment job (REQ-FR-023), which is deferred (§8). For this story set, AC-027 is tested for the partially paid and paid branches only.

---

## 6. US-004 — Run an auction round and calculate the dividend

| Field | Value |
|---|---|
| Story ID | US-004 |
| Module / Increment | M5 Auction & dividend / Increment 1 |
| Priority | Must (core happy path) |
| REQ | REQ-FR-010, 028, 029, 030 (WEB), 032, 033, 034, 036, 037, 038, 039, 064; REQ-NFR-012 |
| Journey / FLOW / SCR | J3 / FLOW Pending design / SCR Pending design |
| Platform | WEB (auction screen); MOB (effective installment view); API; worker (dividend credit job) |
| LLD | §4.5; operations `scheduleAuctionRound`, `getAuctionRound`, `openAuctionRound`, `placeBid`, `listBids`, `closeAuctionRound`, `getAuctionMinutes`; job `DividendCreditJob` |

**Story.** As a **Manager**, I want to schedule and open each round's auction, enter every requested prize amount called out at the physical auction and close the round, so that the server picks the lowest valid amount as the winner, the dividend is calculated by the group's rules, and every bid is on record.

**Business rules**
- Only eligible non-prized tickets may bid; a ticket can win only once (BR-002).
- Every bid is validated on the server with server time: round open, inside the window, ticket eligible, within min/max bid limits, strictly lower than the current lowest accepted bid (REQ-FR-032, REQ-NFR-012).
- Accepted and rejected bids are stored with server time and the entering user (REQ-FR-036, REQ-FR-064).
- Winner = lowest valid requested prize amount at close (BR-003). Winning does not approve payment (BR-010).
- Dividend: discount = chit value − winning amount; distributable dividend = discount − commission; per ticket = distributable ÷ number of tickets (BR-004 – BR-006). Credited against the installment only when the scheme allows it, in the cycle the owner set (BR-007; Q-58).
- Round states shown here: `SCHEDULED → OPEN → CLOSED`.

**Preconditions.** An `ACTIVE` group (US-002) with at least one eligible ticket; a Manager or Owner is signed in.

**Out of this story.** Ties, no-bid rounds, interrupted auctions and the owner's decision (REQ-FR-035, AC-040) — deferred, §8. If a round closes with no accepted bids or a recorded tie, it is held (LLD §4.5 rule 5) and handled under the deferred story.

### Acceptance criteria

| AC | REQ | Given | When | Then |
|---|---|---|---|---|
| AC-034 | REQ-FR-028 | An active group | A Manager schedules the round's auction | The round is created with its date and time |
| AC-099 *(new)* | REQ-FR-028 | A Manager schedules a round | The group is not `ACTIVE`; or the group already has a scheduled or open round; or the start is not in the future or the end is not after the start; or the group has no eligible ticket | Scheduling is refused with `GROUP_NOT_ACTIVE`, `AUCTION_ROUND_EXISTS`, `AUCTION_SCHEDULE_INVALID` or `AUCTION_NO_ELIGIBLE_TICKETS` respectively (LLD §4.5 rule 1, §6.6) |
| AC-100 *(new)* | REQ-FR-028, REQ-NFR-012 | A round is `SCHEDULED` | A Manager opens it before its scheduled start by server time | Opening is refused with `AUCTION_NOT_STARTED`; at or after the start it opens and the round is `OPEN` (LLD §4.5 rule 2) |
| AC-036 | REQ-FR-030 (WEB) | An auction round is open | A Manager opens the auction screen | It shows chit value, permitted bid range, auction timing and the current lowest valid requested amount |
| AC-035 | REQ-FR-029 | A ticket is prized or not eligible | A bid is entered for it | The bid is rejected with a reason |
| AC-037 | REQ-FR-064, 032 | An auction round is open | A Manager enters a bid that is not lower than the current lowest, is outside the bid limits or is outside the auction timing | The bid is rejected with the reason; a valid bid is accepted with a server timestamp and the entering user |
| AC-101 *(new)* | REQ-FR-032, REQ-FR-036 | A round is not `OPEN`, or server time is after its scheduled end | A Manager enters a bid | The bid is refused with `AUCTION_NOT_OPEN` or `AUCTION_WINDOW_CLOSED`; every rejected bid (any reason) is stored with server time and the entering user and is listed with the accepted bids (LLD §4.5 rule 3) |
| AC-045 | REQ-NFR-012 | A bid is entered | It is stored | The stored timestamp is the server's, and the winner is decided only on the server |
| AC-038 | REQ-FR-033 | A round has a single lowest valid bid | The round is closed | That ticket is selected as winner automatically |
| AC-039 | REQ-FR-034 | A ticket has already won | Any later round closes | That ticket cannot be selected as winner |
| AC-044 | REQ-FR-039 | A winner is selected | The round closes | The ticket is marked prized and the outcome recorded; no prize payment is approved automatically |
| AC-042 | REQ-FR-037 | Test example: chit value 1,00,000, winning amount 75,000, commission 5 %, 20 tickets | The round closes | Discount 25,000; distributable dividend 20,000; dividend per ticket 1,000 |
| AC-102 *(new)* | REQ-FR-037 | An open round whose lowest accepted bid leaves a discount smaller than the commission | The Manager closes the round | Closing is refused with `AUCTION_DIVIDEND_NEGATIVE` and no winner is recorded (LLD §6.6, §9) |
| AC-043 | REQ-FR-038 | Test example: installment 5,000, dividend per ticket 1,000, scheme allows crediting | The configured credit time is reached | Effective installment due 4,000 is shown, including in the app; where the scheme does not allow crediting, no credit is applied |
| AC-041 | REQ-FR-036 | A round is closed | The auction record is opened | Every bid with its timestamp, the result, any owner decision and the minutes are shown |
| AC-103 *(new)* | REQ-FR-001, REQ-NFR-001 | An `ACCOUNTANT` is signed in | They schedule, open or close a round, or enter a bid | The action is refused with `AUTH_PERMISSION_DENIED`; they can still view rounds, bids and minutes (LLD §7) |

---

## 7. US-005 — Pay the prize and move to the next cycle

| Field | Value |
|---|---|
| Story ID | US-005 |
| Module / Increment | M6 Prize payment & group closure / Increment 1 |
| Priority | Must (core happy path) |
| REQ | REQ-FR-040, REQ-FR-041, REQ-FR-042, REQ-FR-043, REQ-FR-045; REQ-NFR-006 (prize payouts), REQ-NFR-011 |
| Journey / FLOW / SCR | J4 / FLOW Pending design / SCR Pending design |
| Platform | WEB; MOB (prize statement view); API |
| LLD | §4.6; operations `getPrize`, `recordPrePaymentChecks`, `preparePrizePaymentRequest`, `submitPrizePaymentRequest`, `decidePrizePaymentRequest`, `recordPayoutReference`, `confirmPayoutSettlement` |

**Story.** As the **Owner** (or a user the owner has given prize-approval permission), I want each prize to be paid only after the checks are recorded, an accountant prepares the request, a Manager submits it and a different user approves it, and only after the bank reference and settlement are recorded, so that no prize is paid without control and the group moves on to its next cycle.

**Business rules**
- Three steps: `ACCOUNTANT` prepares → `MANAGER` submits → user with `prize.approve` approves or rejects with a reason. The approver must be neither the preparer nor the submitter (BR-014).
- Submission needs the three pre-payment checks recorded and true: winner's bank details, the scheme's security/guarantor documents, remaining installment liability (REQ-FR-041).
- Payout is made outside the system through the business bank account; a payout is `COMPLETED` only after the bank reference is recorded and settlement is confirmed (BR-011, REQ-NFR-011).
- Request states shown here: `PREPARED → SUBMITTED → APPROVED | REJECTED`, `APPROVED → PAID`. Payout states shown here: `REFERENCE_RECORDED → COMPLETED`.
- The next round can be scheduled once the previous round is `CLOSED`; prize payment runs in parallel (LLD §4.6 rule 8).

**Preconditions.** A round is `CLOSED` with a winner (US-004).

**Out of this story.** Failed and reversed payouts (REQ-FR-044, AC-053) and group closure (REQ-FR-046, AC-055) — deferred, §8.

### Acceptance criteria

| AC | REQ | Given | When | Then |
|---|---|---|---|---|
| AC-048 | REQ-FR-040 | An auction has a winner | The result is final | A prize statement with the winning amount and adjustments is produced and visible on the portal and to the winner in the app |
| AC-104 *(new)* | REQ-FR-041 | An `ACCOUNTANT` or `MANAGER` records the pre-payment checks for a prize | The scheme requires security documents and the linked documents do not match that requirement | The checks are not saved; the response is `PRIZE_SECURITY_DOCS_MISMATCH`. When saved, the record shows the remaining liability calculated by the system from the ticket's future dues and current balance (LLD §4.6 rule 2) |
| AC-105 *(new)* | REQ-FR-042 | A prize is awaiting payment | An `ACCOUNTANT` prepares a payment request; then prepares another while the first is live; or prepares one for a prize already paid | The first request is `PREPARED` with the amount equal to the statement's net payable; the second is refused with `PRIZE_REQUEST_EXISTS`; the paid prize is refused with `PRIZE_ALREADY_PAID` (LLD §4.6 rule 3) |
| AC-049 | REQ-FR-041 | Bank details, security/guarantor documents or remaining liability checks are not recorded | A Manager tries to submit the payment request | Submission is refused |
| AC-050 | REQ-FR-042 | An accountant has prepared and a Manager has submitted a request | The owner or a delegate approves, or rejects with a reason | The request moves to approved, or to rejected with the reason; a rejection without a reason is refused |
| AC-051 | REQ-FR-042, BR-014 | A user prepared or submitted a request | The same user tries to approve it | The approval is refused |
| AC-003 | REQ-FR-002 | A staff user has not been given prize-approval permission | The user tries to approve a prize payment request | The approval is refused; once the owner grants the permission, the same user can approve |
| AC-106 *(new)* | REQ-FR-042 | A request is `REJECTED` | An `ACCOUNTANT` prepares a new request for the same prize | The rejected request stays `REJECTED` (final) and the new request is `PREPARED` (LLD §4.6 rule 3) |
| AC-052 | REQ-FR-043 | A request is approved | Staff record the bank transaction reference and confirm settlement | Only then is the payment marked completed |
| AC-107 *(new)* | REQ-FR-043 | A prize payment request | An `ACCOUNTANT` records a payout reference while the request is not `APPROVED`; or with an amount different from the approved amount; or with a bank reference already recorded | The payout is refused with `PRIZE_NOT_APPROVED`, `PRIZE_AMOUNT_MISMATCH` or `PRIZE_DUPLICATE_BANK_REFERENCE` respectively (LLD §6.7) |
| AC-108 *(new)* | REQ-FR-043, REQ-NFR-005 | A payout is `REFERENCE_RECORDED` | An `ACCOUNTANT` confirms settlement | The payout is `COMPLETED`, the request `PAID`, the prize `PAID`, and a `PRIZE_PAYOUT` ledger entry is posted (LLD §4.6 rule 4) |
| AC-075 | REQ-NFR-011 | Increment 1 release | Any collection or payout is handled | The system only records it; it never receives, holds or sends subscriber funds |
| AC-109 *(new)* | REQ-FR-045 | A round is `CLOSED` and its prize payment is still in progress | A Manager schedules the next round | The next round is scheduled. After the last round's prize is `PAID` and the last cycle's dues are raised, the group becomes `COMPLETED` (LLD §4.6 rule 8) |
| AC-054 | REQ-FR-045 | A group with N tickets | Rounds complete | The collection → auction → payment cycle repeats each period until every ticket has won and every liability is settled |
| AC-110 *(new)* | REQ-FR-001, REQ-NFR-001 | Staff users are signed in | A `MANAGER` prepares a request; an `ACCOUNTANT` submits one; a `MANAGER` records a payout reference or confirms settlement | Each action is refused with `AUTH_PERMISSION_DENIED` (LLD §7) |

---

## 8. Increment 1 requirements not in this story set

These are approved, in-scope Increment 1 requirements. They are left out of this basic MVP set only by the BA's choice of a core happy path; nothing is removed from scope. Their approved scope ACs are listed so the next story set can pick them up unchanged.

| Module | REQ | What is deferred | Approved ACs (Scope v0.1) |
|---|---|---|---|
| M1 Users, roles & settings | REQ-FR-001, 002, 003, 011; REQ-NFR-001, 002, 018 | Staff management and permissions, business settings and receipt numbering, staff sign-in, customer OTP sign-in, tenancy | AC-001, 002, 004, 005, 006, 007 |
| M2 Onboarding | REQ-NFR-003, 004, 006 (bank details) | Bank-detail change with maker-checker; encryption, masking and data-access log | AC-013, 014 |
| M4 Collections | REQ-FR-023, 025, 026 | Late payment rules and overdue status; reversals and corrections; cash settlement | AC-028, 030, 031 |
| M5 Auction | REQ-FR-035 | Ties, no bids, interrupted auctions and the owner's decision | AC-040 |
| M6 Prize & closure | REQ-FR-044, 046 | Failed and reversed payouts; group closure | AC-053, 055 |
| M7 Notifications & self-service | REQ-FR-047 – 054; REQ-NFR-015, 019 | SMS and push notifications; customer app views; English/Tamil | AC-056 – 064, 078 |
| M8 Reports & audit | REQ-FR-056, 058, 059, 060, 062, 063 | Owner dashboard, statements, member lists, daily reports, export, activity log | AC-066 – 072 |
| Cross-cutting NFRs | REQ-NFR-007, 008, 010, 014, 016 | Backup/recovery, retention, legal validation, platforms, capacity | AC-076, 077 (others pending Q-47) |

Increment 2 requirements (REQ-FR-019, 027, 030 mobile part, 031, 055, 057, 061) are not part of Increment 1 and are not in this document.

## 9. Coverage check

| Check | Result |
|---|---|
| Every REQ named in §1 maps to a US and at least one AC | Yes — 5 stories cover 34 REQ-FR and 6 REQ-NFR (REQ-FR-001 and 002 are also exercised by the permission ACs, but their own stories are deferred) |
| Every AC cites its REQ and parent US | Yes — 38 reused ACs from Scope v0.1 and 32 new ACs (AC-079 – AC-110) |
| ACs in Given / When / Then with observable pass/fail | Yes; outcomes are states, ledger entries or LLD §9 error codes |
| No invented rules, values, labels or SLAs | Yes; every new AC cites LLD v0.2. No response-time or UI-label criteria are written (Q-47(4); UX Stage 9) |
| **100 % of Increment 1 REQs covered** | **No — gap.** 24 Increment 1 REQ-FR and several NFRs are in §8. The skill's quality checklist and the G4 exit criterion ("every in-scope REQ maps to a TASK and a TC") need them covered before Stage 11 sprint planning. A follow-up story set (or a v0.2 of this document) is needed. |
| FLOW / SCR trace | Pending: `application-flow.md` and the UX design (Stage 9) do not exist yet |

## 10. Open questions, assumptions and dependencies

| ID | Item | Affects | Blocking? | Status |
|---|---|---|---|---|
| Coverage gap | §8 Increment 1 REQs need stories before sprint planning | Stage 8 test-case completeness; Stage 11 (G4) | Yes for G4, not for this draft | Open — BA |
| SA assumption (LLD §14) | A payment may not exceed the due's outstanding balance | AC-093 | No | Pending PM/CLIENT confirmation |
| SA assumption (LLD §14) | `rejectPaymentEntry` exists to close a wrong entry before verification | AC-097 | No | Pending PM/CLIENT confirmation |
| SA assumption (LLD §14) | `recordPayment` is also open to Manager and Owner | US-003 actors | No | Pending PM/CLIENT confirmation |
| A-003 | Prized tickets keep paying until closure; defaults recovered at closure | US-003 (AC-024), US-005 (AC-054) | No | Pending client acceptance |
| Q-47(3) | Staff sign-in method (LLD designs password only) | Common precondition (M1 deferred) | No | Open — to BA |
| Q-47(4) | Supported browsers and response-time target | No performance ACs written | No | Open — to BA |
| — | `FLOW-###` and `SCR-###` IDs | All stories | No | Added in a minor version after the flow document and Stage 9 |

## 11. Revision history

| Version | Date | Author | Change | Reason |
|---|---|---|---|---|
| v0.1 | 2026-12-12 | BA | First version: basic MVP story set, 5 epic stories (US-001 – US-005), 38 reused scope ACs and 32 new ACs (AC-079 – AC-110) | Stage 7 — BA request for a core happy-path MVP set |
