# Client Requirement Document — Requirement Register

| Field | Value |
|---|---|
| Project | Chit Fund Management (P007) |
| Version | v0.2 |
| Status | Approved — v2, 2026-12-12 (onboarding app) |
| Author (role) | RA |
| Reviewers (roles) | BA; then Client (G1 confirmation) |
| Approval ref | — (recorded by the portal on approval) |
| Change reason | v0.2: applied the BA answers to Q-42, Q-43, Q-44, Q-45 and Q-46; raised follow-up Q-47 |

> Owner: RA · Skill: `requirement-analysis` · Gate: G1 · Save as `docs/roles/ra/requirements/requirement-register.md`

### About the "Phase" column
SRC-001 states no priorities or phases. The BA has accepted the RA's proposed MVP/Later phasing on the client's behalf (**Q-42**). The client's confirmation is recorded by the BA at G1. Nothing from the source has been dropped: items tagged *Later* stay in the register.

Q-42 shaped the **MVP** as follows:
- **Single company** (one chit fund business).
- **Staff-entered auctions only.** Staff record bids from the physical auction on the web portal. Customers bid online in a later phase.
- **Manual payments only.** Staff record cash and bank-transfer collections and prize payouts. No payment gateway and no payout API in the MVP. Online payment comes in a later phase.
- **Customer mobile app** (Android + iOS) for self-service, statements, receipts and notifications. **Web portal** for owner, manager and accountant. The collection interface is a screen in the web portal (Q-46).

## 1. Sources analysed
| SRC | Title | Received | Analysed in this version? |
|---|---|---|---|
| SRC-001 | Chit Fund Management Application — Business Requirements Document v1.0 (`SRC-001-Chit_Fund_Customer_Requirements.docx`, read from its extracted text `.docx.md`) | Stored by BA (approved in portal) | Yes — fully, §1–§15 |
| Q-42 – Q-46 | BA answers to the RA clarification queries (answered by the BA) | 2026-12-12 | Yes — they clarify SRC-001; they add no new scope |

## 2. Functional requirements

Platform key: **MOB** = customer mobile app (Android + iOS); **WEB** = web portal for the owner, manager and accountant, which includes the collection screens (Q-46); **SYS** = server / central system.
**Phase** = MVP or Later, as accepted by the BA in Q-42. The client did not state priorities.

### 2.1 Users, access and onboarding
| ID | Requirement ("The system shall…") | Actor | Platform(s) | Phase | Source (SRC § + quote) | Status |
|---|---|---|---|---|---|---|
| REQ-FR-001 | The system shall provide four user roles: Chit fund owner, Manager, Customer/subscriber and Collection staff/accountant. Each role gets only the access listed for it in SRC-001 §3. There is no separate finance approver role (see REQ-FR-002). | All | WEB, MOB | MVP | SRC-001 §3 table "Role / Required access"; Q-45 "Permission, not a role" | Draft |
| REQ-FR-002 | The system shall let the owner manage staff users (create, change and deactivate them) and set their permissions. This includes giving another user the right to approve prize payments. | Owner | WEB | MVP | SRC-001 §3 "Manage schemes, staff, approvals…"; §9 "owner or authorized finance approver"; Q-45 | Draft |
| REQ-FR-003 | The system shall let the owner maintain business settings: the company profile and receipt numbering. | Owner | WEB | MVP | SRC-001 §3 "…business settings."; Q-46 "Settings means company profile and receipt numbering" | Draft |
| REQ-FR-004 | The system shall let a Manager register a customer with mobile number, name, address, contact details, identity documents, bank details and nominee details. | Manager | WEB | MVP | SRC-001 §4 "Register customers using mobile number, name, address, contact details, identity documents, bank details and nominee details."; §3 Manager "Onboard customers" | Draft |
| REQ-FR-005 | The system shall let staff upload a customer's identity documents and record, by hand, whether each one is verified. There is no e-KYC service. | Manager | WEB | MVP | SRC-001 §4 "Support document verification"; Q-46 "Manual" | Draft |
| REQ-FR-006 | The system shall require a Manager to approve a customer before the customer can join a group. | Manager | WEB | MVP | SRC-001 §4 "customer approval"; Q-46 "Manager approves onboarding" | Draft |
| REQ-FR-007 | The system shall record that the customer has accepted the scheme agreement, with the date and time. | Customer | MOB, WEB | MVP | SRC-001 §4 "agreement acceptance" | Draft |
| REQ-FR-008 | The system shall give each customer a unique customer ID. | SYS | SYS | MVP | SRC-001 §4 "unique customer ID" | Draft |
| REQ-FR-009 | The system shall let one customer join more than one group and hold more than one ticket in a group where the scheme permits it. | Manager | WEB | MVP | SRC-001 §4 "join multiple schemes and hold multiple tickets where permitted" | Draft |
| REQ-FR-010 | The system shall track eligibility separately for each ticket: active, prized/non-prized, and eligible to bid. | SYS | SYS | MVP | SRC-001 §4 "Track eligibility separately for each ticket." | Draft |
| REQ-FR-011 | The system shall let customers sign in to the mobile app with their registered mobile number and a one-time password (OTP), and see only their own memberships and tickets. | Customer | MOB | MVP | SRC-001 §3 "View memberships"; §13 "secure authentication"; Q-44 "OTP login" | Draft |

### 2.2 Scheme and group administration
| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-012 | The system shall let the owner create scheme types with chit value, number of tickets/rounds, collection frequency (monthly or quarterly) and gross installment, without any software change. | Owner | WEB | MVP | SRC-001 §1 "monthly or quarterly cycles"; §4 "Owner shall create scheme types"; §5 "configure additional scheme types without software changes" | Draft |
| REQ-FR-013 | The system shall let the owner create groups under a scheme type, each with a unique group ID, member limit, chit value, installment amount, duration, collection frequency and auction schedule. | Owner | WEB | MVP | SRC-001 §4 "individual groups with unique IDs, member limits, chit value, installment amount, duration, collection frequency and auction schedule" | Draft |
| REQ-FR-014 | The system shall run more than one group at the same time, each independently. | SYS | SYS | MVP | SRC-001 §1 "support multiple chit schemes running simultaneously" | Draft |
| REQ-FR-015 | The system shall let the owner configure, for each scheme, the commission %, the minimum and maximum bid limits, the dividend allocation and when the dividend is credited, the security/guarantor requirements for prize payment, and the late payment rules. The system shall have no built-in default values for these. | Owner | WEB | MVP | SRC-001 §4 "Configure commission, bid limits, dividend allocation, late payment rules, security requirements and tie-breaking rules in accordance with the approved agreement."; Q-43 "Configurable, no defaults" | Draft |
| REQ-FR-016 | The system shall let Managers manage group membership: assign customers and tickets to a group up to its member limit. | Manager | WEB | MVP | SRC-001 §3 Manager "manage groups"; §4 "member limits" | Draft |
| REQ-FR-017 | The system shall block a group from being activated until it has the required membership, signed agreements and a record of the applicable regulatory approvals (Tamil Nadu). | Owner | WEB | MVP | SRC-001 §4 "Activate a group only after required membership, agreements and applicable regulatory approvals are verified."; Q-43 "Tamil Nadu" | Draft |

### 2.3 Fund collection
| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-018 | The system shall generate an installment due for every active ticket in every cycle, prized tickets included. | SYS | SYS | MVP | SRC-001 §6 "Generate installment dues for every active ticket, including tickets that have already won."; §9 | Draft |
| REQ-FR-019 | The system shall let customers pay installments online in the mobile app through an authorised payment provider, and issue the receipt automatically once the provider confirms the payment. | Customer | MOB | **Later** | SRC-001 §6 "Support online payment"; §3 Customer "pay installments"; Q-42 "Manual only in MVP"; Q-45 "Auto for online" | Draft |
| REQ-FR-020 | The system shall let collection staff/accountants record cash and bank-transfer payments against a ticket on a web portal collection screen. | Collection staff | WEB | MVP | SRC-001 §2 "Collection interface for authorized staff to record payments"; §6 "authorized cash or bank-transfer recording"; Q-46 "Web portal screen" | Draft |
| REQ-FR-021 | The system shall issue a unique receipt for a cash or bank-transfer payment only after an accountant has verified the entry. | Accountant | WEB, MOB (receipt view) | MVP | SRC-001 §6 "issue unique receipts after verification"; Q-45 "accountant for manual" | Draft |
| REQ-FR-022 | The system shall track each due as paid, pending, overdue or partially paid, and keep outstanding balances and collection history for each ticket. | SYS | SYS, WEB, MOB | MVP | SRC-001 §6 "Track paid, pending, overdue and partial payments, outstanding balances and collection history." | Draft |
| REQ-FR-023 | The system shall apply each scheme's configured late payment rules to overdue dues: the grace period, the penalty or interest, and whether an overdue ticket may still bid. | SYS | SYS | MVP | SRC-001 §4 "late payment rules"; Q-43 "Configurable per scheme" | Draft |
| REQ-FR-024 | The system shall stop the same payment from being posted twice. | SYS | SYS | MVP | SRC-001 §6 "Prevent duplicate payment posting"; §15 "duplicate prevention" | Draft |
| REQ-FR-025 | The system shall record payment reversals and corrections only after maker-checker approval (REQ-NFR-006), and keep the original entry and the reason. | Staff / approver | WEB | MVP | SRC-001 §6 "maintain approved reversal or correction records"; §13 "Financial corrections must be traceable."; Q-45 | Draft |
| REQ-FR-026 | The system shall let collection staff/accountants reconcile the day's cash collections (cash settlement). | Collection staff | WEB | MVP | SRC-001 §3 "Record and reconcile collections"; §6 "reconcile cash and bank collections" | Draft |
| REQ-FR-027 | The system shall let accountants reconcile bank collections against bank statements. | Accountant | WEB | Later | SRC-001 §6 "reconcile cash and bank collections"; §12 "bank reconciliation" | Draft |

### 2.4 Auction and winner selection
| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-028 | The system shall let a Manager schedule and run the auction for each group round. | Manager | WEB | MVP | SRC-001 §3 Manager "manage … auctions"; §4 "auction schedule" | Draft |
| REQ-FR-029 | The system shall let only eligible non-prized tickets take part in an auction. | SYS | SYS | MVP | SRC-001 §7 "allow eligible non-prized tickets to participate"; §9 "Only eligible non-prized tickets may bid in the next round." | Draft |
| REQ-FR-030 | The system shall show the chit value, the permitted bid range, the auction timing and the current lowest valid requested prize amount on the auction screen in the web portal (MVP). From the later phase, it shall also show them to participating customers in the mobile app. | Manager; Customer (Later) | WEB (MVP); MOB (Later) | MVP (WEB) / Later (MOB) | SRC-001 §7 "Display chit value, permitted bid range, auction timing and current lowest valid requested prize amount."; Q-42 "Staff-entered only (MVP)" | Draft |
| REQ-FR-031 | The system shall let eligible customers submit, in the mobile app, requested prize amounts during the auction, each lower than the current lowest valid amount. | Customer | MOB | **Later** | SRC-001 §7 "Allow eligible customers to submit progressively lower requested prize amounts during the auction."; Q-42 "Staff-entered only (MVP)" | Draft |
| REQ-FR-064 | The system shall let a Manager enter each requested prize amount bid at the physical auction against the bidding ticket. Each entry must be lower than the current lowest valid amount, and the system records the user who entered it. | Manager | WEB | MVP | SRC-001 §7 "submit progressively lower requested prize amounts"; Q-42 "Staff record the bids from a physical auction." | Draft (new in v0.2) |
| REQ-FR-032 | The system shall check eligibility, bid limits and auction timing on the server for every bid, whether staff-entered or customer-entered, and reject invalid bids with a reason. | SYS | SYS | MVP | SRC-001 §7 "Validate eligibility, bid limits and timing on the server" | Draft |
| REQ-FR-033 | The system shall pick the lowest valid requested prize amount as the winner automatically when the auction closes. | SYS | SYS | MVP | SRC-001 §7 "Automatically select the lowest valid requested prize amount at closing (equivalent to the highest permitted discount)." | Draft |
| REQ-FR-034 | The system shall stop a ticket from winning more than once. | SYS | SYS | MVP | SRC-001 §7 "prevent duplicate winning for the same ticket" | Draft |
| REQ-FR-035 | When an auction has equal lowest bids or no bids, or is interrupted (including by a connectivity failure), the system shall flag it, hold the result, and let the owner record a decision with a reason. The decision is logged in the auction minutes. | SYS / Owner | SYS, WEB | MVP | SRC-001 §7 "Handle equal bids, no bids, connectivity failures and interrupted auctions using approved rules."; Q-43 "Owner decides per auction" | Draft |
| REQ-FR-036 | The system shall record every bid with its timestamp, the auction result, any owner decision and the auction minutes. | SYS | SYS | MVP | SRC-001 §7 "Record all bids, timestamps, results and auction minutes." | Draft |
| REQ-FR-037 | The system shall calculate, for each auction, the discount, the commission, the distributable dividend and the dividend per ticket, using the group's configured rules. | SYS | SYS | MVP | SRC-001 §8 example table; "Actual commission, taxes, deductions and credit timing shall follow the approved agreement"; Q-43 | Draft |
| REQ-FR-038 | The system shall credit each ticket's dividend against its installment when the scheme configuration allows it, at the configured time, and show the effective installment due. | SYS | SYS, MOB | MVP | SRC-001 §8 "If the agreement permits crediting the dividend against an installment, the effective amount is INR 4,000."; Q-43 | Draft |
| REQ-FR-039 | The system shall mark the winning ticket as prized and record the outcome. Prize payment then follows its own separate approval (REQ-FR-042). | SYS | SYS | MVP | SRC-001 §7 "update the winning ticket status; payment approval remains a separate process." | Draft |

### 2.5 Prize payment, recurring cycle and closure
| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-040 | The system shall produce a prize statement after each auction, showing the winning amount and the adjustments applied. | SYS | WEB, MOB | MVP | SRC-001 §9 "Generate a prize statement after the auction, showing the winning amount and applicable adjustments." | Draft |
| REQ-FR-041 | Before a payment request can be submitted, the system shall require a record that the winner's bank details, the scheme's configured security/guarantor documents and the remaining installment liability have been checked. | Accountant / Manager | WEB | MVP | SRC-001 §9 "Verify customer bank details, required security or guarantor documents and remaining installment liability."; Q-43 | Draft |
| REQ-FR-042 | The system shall run the prize payment request in three steps: an accountant prepares the request, the Manager submits it, and the owner (or a user the owner has given approval permission) approves or rejects it with a reason. The approver must not be the user who prepared or submitted the request. | Accountant, Manager, Owner / delegate | WEB | MVP | SRC-001 §3; §9 "Manager submits payment request; owner or authorized finance approver approves or rejects it."; Q-45 "Accountant prepares, Manager submits"; "Permission, not a role" | Draft |
| REQ-FR-043 | The system shall let staff record an approved prize payout made outside the system through the business bank account: the transaction reference, plus confirmation of settlement before the payment is marked completed. | Accountant / Owner | WEB | MVP | SRC-001 §9 "Release payment through an approved banking channel, record transaction reference and confirm settlement before marking payment completed."; Q-42 "Manual only in MVP" | Draft |
| REQ-FR-044 | The system shall track pending, failed and reversed prize payments, and stop the same prize from being paid out twice. | SYS | SYS, WEB | MVP | SRC-001 §9 "Track pending, failed and reversed payments without allowing duplicate disbursement." | Draft |
| REQ-FR-045 | The system shall repeat the collection → auction → payment cycle each period (monthly or quarterly) until every ticket has won and every liability is settled. | SYS | SYS | MVP | SRC-001 §9 "Repeat collection, auction and payment each month or quarter until all tickets have been awarded and all liabilities settled."; §10 | Draft |
| REQ-FR-046 | The system shall let the owner close a group only after final reconciliation, recovery of outstanding amounts and the owner's closure approval are recorded. | Owner | WEB | MVP | SRC-001 §9 "Close the group after final reconciliation, outstanding recovery and required closure approvals."; Q-46 "owner approves closure" | Draft |

### 2.6 Notifications and customer self-service
Notification channels for all rows below: **SMS** and **mobile push** (Q-44).

| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-047 | The system shall remind customers of installments before the due date. | SYS | SMS, push | MVP | SRC-001 §6 "Provide reminders before due dates"; §11 "installment reminders" | Draft |
| REQ-FR-048 | The system shall send overdue notices to customers, and give staff a list of overdue items to follow up. | SYS / Staff | SMS, push, WEB | MVP | SRC-001 §6 "overdue follow-up"; §11 "overdue notices" | Draft |
| REQ-FR-049 | The system shall send customers their payment receipts. | SYS | SMS, push, MOB | MVP | SRC-001 §11 "payment receipts" | Draft |
| REQ-FR-050 | The system shall notify all group members of an upcoming auction. | SYS | SMS, push | MVP | SRC-001 §7 "Notify all group members of upcoming auctions"; §11 "auction invitations" | Draft |
| REQ-FR-051 | The system shall confirm each recorded bid to the customer who holds the bidding ticket. | SYS | SMS, push | MVP | SRC-001 §11 "bid confirmations" | Draft |
| REQ-FR-052 | The system shall notify all group members of the auction outcome and the winner. | SYS | SMS, push | MVP | SRC-001 §7 "Notify members of the outcome"; §11 "winner announcements" | Draft |
| REQ-FR-053 | The system shall notify the prize winner of each change in the status of their prize payment. | SYS | SMS, push | MVP | SRC-001 §11 "disbursement updates"; §3 Customer "track prize payments" | Draft |
| REQ-FR-054 | The system shall let customers view their agreements, payment history, dividend credits, future dues and auction history in the mobile app. | Customer | MOB | MVP | SRC-001 §11 "Customers shall be able to view their agreements, payment history, dividend credits, future dues, auction history…" | Draft |
| REQ-FR-055 | The system shall let customers raise a support ticket in the app, let staff reply to it, and let staff close it. The customer can see the ticket's status and replies. | Customer, Staff | MOB, WEB | Later | SRC-001 §11 "…and support requests."; Q-46 "Simple ticket log" | Draft |

### 2.7 Reports and administration
| ID | Requirement | Actor | Platform(s) | Phase | Source | Status |
|---|---|---|---|---|---|---|
| REQ-FR-056 | The system shall give the owner a dashboard showing active schemes, subscribers, expected and actual collections, overdue amounts, prize payments and commission. | Owner | WEB | MVP | SRC-001 §12 "Owner dashboard: …" | Draft |
| REQ-FR-057 | The system shall give each Manager a dashboard showing assigned customers, collection performance, upcoming auctions and pending approvals. | Manager | WEB | Later | SRC-001 §12 "Manager dashboard…" | Draft |
| REQ-FR-058 | The system shall produce scheme-wise, customer-wise and ticket-wise statements. | Owner, Manager, Customer | WEB, MOB | MVP | SRC-001 §12 "Scheme-wise, customer-wise and ticket-wise statements"; §2 "statements" | Draft |
| REQ-FR-059 | The system shall list prized and non-prized members for each group. | Owner, Manager | WEB | MVP | SRC-001 §12 "prized and non-prized member lists" | Draft |
| REQ-FR-060 | The system shall produce daily collection, cash settlement and outstanding reports. | Owner, Accountant | WEB | MVP | SRC-001 §12 "Daily collection, cash settlement … and outstanding reports." | Draft |
| REQ-FR-061 | The system shall produce bank reconciliation, dividend and commission reports. | Owner, Accountant | WEB | Later | SRC-001 §12 "bank reconciliation, dividend, commission … reports" | Draft |
| REQ-FR-062 | The system shall export reports to Excel and to PDF. | Owner, Manager, Accountant | WEB | MVP | SRC-001 §12 "Export reports in Excel and PDF" | Draft |
| REQ-FR-063 | The system shall keep an activity log of user actions that the owner can view. | Owner | WEB | MVP | SRC-001 §2 "audit history"; §12 "activity logs" | Draft |

## 3. Non-functional requirements
| ID | Category | Requirement (measurable) | Source | Status |
|---|---|---|---|---|
| REQ-NFR-001 | Security — access control | Every function and every piece of data shall be limited by role-based permissions (REQ-FR-001). No user shall reach data or actions outside their role. | SRC-001 §12, §13 "Role-based permissions" | Draft · MVP |
| REQ-NFR-002 | Security — authentication | Customers shall sign in with their mobile number and an OTP. Staff portal sign-in method: TBC. | SRC-001 §13 "secure authentication"; Q-44 | Draft — staff method pending Q-47 |
| REQ-NFR-003 | Security — encryption | Data, including identity documents and bank details, shall be encrypted. | SRC-001 §13 "encryption"; "Protect customer identity and banking data" | Draft — scope (in transit / at rest) to be set in the SA's HLD |
| REQ-NFR-004 | Security — data protection | Only authorised roles shall access customer identity and banking data, and all access shall be logged. | SRC-001 §13 | Draft · MVP |
| REQ-NFR-005 | Auditability | Every financial posting, reversal and correction shall be traceable to the user, the time and the reason. Posted entries shall never be overwritten. | SRC-001 §2; §13 "auditable financial ledgers… Financial corrections must be traceable." | Draft · MVP |
| REQ-NFR-006 | Security — maker-checker | The following shall need a second, different authorised user to approve them before they take effect: prize payouts, payment reversals, financial corrections, changes to scheme rules and changes to customer bank details. | SRC-001 §13 "maker-checker approval for sensitive transactions"; Q-45 "Payouts, reversals, corrections" (the selected option also covers scheme-rule and bank-detail changes) | Draft · MVP |
| REQ-NFR-007 | Availability — backup & recovery | Data shall be backed up and recoverable. Uptime, backup frequency and RPO/RTO: TBC by the client or their legal advisor. | SRC-001 §13 "backups and recovery"; Q-44 "Client / legal specifies" | Draft — values pending Q-47 |
| REQ-NFR-008 | Data retention | Financial and KYC records shall be kept for the period applicable requirements demand. Period: TBC by the client or their legal advisor. | SRC-001 §13; Q-44 | Draft — period pending Q-47 |
| REQ-NFR-009 | Compliance — regulatory | The system shall support the Chit Funds Act, 1982, its applicable amendments, the **Tamil Nadu** Chit Funds Rules and data protection obligations. | SRC-001 §13; Q-43 "Tamil Nadu" | Draft · MVP |
| REQ-NFR-010 | Compliance — pre-launch validation | Before launch, the auction procedure, registration, commission, discount limits and payment arrangements shall be validated against the applicable law. | SRC-001 §13 "Validate online auction procedures… before launch." | Draft — the validator is pending Q-47 |
| REQ-NFR-011 | Compliance — custody of funds | Collections and payouts shall go only through the business's own bank accounts (and, from the later phase, through authorised payment providers). The vendor shall never hold subscriber funds. | SRC-001 §13; Q-42 "Manual only in MVP" | Draft · MVP |
| REQ-NFR-012 | Integrity — auction fairness | All auction validation and winner selection shall be done on the server, using server timestamps. This applies to staff-entered and customer-entered bids. | SRC-001 §7 "Validate eligibility, bid limits and timing on the server" | Draft · MVP |
| REQ-NFR-013 | Configurability | New scheme types and all rule values shall be set up through configuration, not code changes. There are no built-in default rule values. | SRC-001 §5 "without software changes"; Q-43 "Configurable, no defaults" | Draft · MVP |
| REQ-NFR-014 | Platforms | Customer mobile app on **Android and iOS**. Web portal for the owner, manager and accountant, including the collection screens. Supported browsers: TBC. | SRC-001 §2; Q-44 "Android + iOS, web"; Q-46 "Web portal screen" | Draft — browsers pending Q-47 |
| REQ-NFR-015 | Localisation | The mobile app and the web portal shall be available in **English and Tamil**, and the user shall be able to choose the language. | SRC-001 §15 "languages"; Q-44 "EN+Tamil" | Draft · MVP |
| REQ-NFR-016 | Capacity | The MVP shall support up to 1,000 customers, up to 50 active groups at the same time, and up to 50 bidders in one auction. Response-time targets: not stated. | Q-44 "Small (< 1,000 customers) — up to 50 groups and up to 50 concurrent bidders per auction" | Draft — response time pending Q-47 |
| REQ-NFR-017 | Accessibility | No accessibility requirement stated by the client. | Q-46 "None stated" | Closed — no requirement |
| REQ-NFR-018 | Tenancy | **Single company**: one chit fund business, with its own branding and data. | SRC-001 §15; Q-42 "Single company" | Draft · MVP |
| REQ-NFR-019 | Notification channels | Customer notifications shall go by SMS and by push notification on the mobile app. | SRC-001 §11; Q-44 "SMS + push" | Draft · MVP (new in v0.2) |

## 4. Business rules
| ID | Rule | Applies to REQ | Source |
|---|---|---|---|
| BR-001 | Every active ticket pays an installment every cycle, including tickets that have already won. | REQ-FR-018, REQ-FR-045 | SRC-001 §6, §9 |
| BR-002 | Only eligible non-prized tickets may bid. A ticket can win only once. | REQ-FR-029, REQ-FR-034 | SRC-001 §7, §9 |
| BR-003 | The winner is the lowest valid requested prize amount when the auction closes (the highest permitted discount). | REQ-FR-033 | SRC-001 §7 |
| BR-004 | Auction discount = gross chit value − winning requested prize. Example: 1,00,000 − 75,000 = 25,000. | REQ-FR-037 | SRC-001 §8 |
| BR-005 | Distributable dividend = discount − foreman commission (before other adjustments). Example: 25,000 − 5,000 (5% illustrative) = 20,000. | REQ-FR-037 | SRC-001 §8 |
| BR-006 | Dividend per ticket = distributable dividend ÷ number of tickets. Example: 20,000 ÷ 20 = 1,000. | REQ-FR-037 | SRC-001 §8 |
| BR-007 | Where the scheme allows it, the dividend is credited against the installment. Example effective installment: 5,000 − 1,000 = 4,000. | REQ-FR-038 | SRC-001 §8; Q-43 |
| BR-008 | Commission, bid limits, dividend allocation and credit timing, security requirements and late payment rules are all configured per scheme. There are no built-in defaults. The values in SRC-001 §5 and §8 are illustrative only. | REQ-FR-015, REQ-FR-023, REQ-FR-037 | SRC-001 §5, §8; Q-43 |
| BR-009 | One prize per round. A group with N tickets runs N rounds. Paying tickets stay at N every round, and eligible tickets fall by one each round (illustrative: no defaults and no advance settlement). | REQ-FR-045 | SRC-001 §10 |
| BR-010 | Winning an auction does not authorise payment. Prize payment needs a separate request and approval. | REQ-FR-039, REQ-FR-042 | SRC-001 §7, §9 |
| BR-011 | A prize payment is completed only after the bank transaction reference is recorded and settlement is confirmed. | REQ-FR-043 | SRC-001 §9 |
| BR-012 | A group can be activated only after its membership, agreements and regulatory approvals are verified. | REQ-FR-017 | SRC-001 §4 |
| BR-013 | Ties, no-bid rounds and interrupted auctions are not resolved automatically. The owner decides each case and records the reason. | REQ-FR-035 | Q-43 |
| BR-014 | Prize payment flow: the accountant prepares, the Manager submits, and the owner or an owner-delegated approver approves. The approver must be a different user from the preparer and the submitter. | REQ-FR-042, REQ-NFR-006 | SRC-001 §9; Q-45 |
| BR-015 | A cash or bank-transfer receipt is issued only after an accountant verifies the entry. Online payments (Later) get a receipt automatically once the payment provider confirms them. | REQ-FR-019, REQ-FR-021 | Q-45 |
| BR-016 | The Manager approves customer onboarding. The owner approves group closure. | REQ-FR-006, REQ-FR-046 | Q-46 |

## 5. Conflicts
| # | Between | Source A (quote) | Source B (quote) | Question raised (Q-###) |
|---|---|---|---|---|
| C-1 | Payment approver role | SRC-001 §3 lists only Owner, Manager, Customer and Collection staff/accountant | SRC-001 §9 "owner or authorized finance approver approves or rejects it" | Q-45 — **Resolved**: an approval permission, not a role (REQ-FR-002) |
| C-2 | Who submits payment requests | SRC-001 §3 Collection staff/accountant "prepare payment requests"; Manager "request payment approval" | SRC-001 §9 "Manager submits payment request" | Q-45 — **Resolved**: the accountant prepares and the Manager submits (REQ-FR-042) |
| C-3 | Full scope vs requested MVP | SRC-001 §1 "digitize our complete chit fund business" (no phasing) | Delivery-side request for a basic MVP | Q-42 — **Resolved**: BA accepted the MVP/Later phasing; client confirmation is recorded by the BA at G1 |

## 6. Assumptions (pending client acceptance until marked)
| ID | Assumption | Related REQ | Accepted by client? (evidence) |
|---|---|---|---|
| A-001 | The scheme values in SRC-001 §5 and §8 are test examples only. Every real value is configured per scheme. | REQ-FR-012, REQ-FR-015, REQ-FR-037 | Answered by BA in Q-43 ("Configurable, no defaults"). Client evidence to be recorded by BA at G1 |
| A-002 | The MVP/Later phasing does not remove any requirement from the client's scope. | All REQ-FR | Answered by BA in Q-42 ("Accept proposed MVP tags"). Client evidence to be recorded by BA at G1 |
| A-003 | Prized tickets keep paying installments until the group closes (SRC-001 §6, §9). A defaulting prized ticket is recovered through the closure recovery step, not by excluding it. | REQ-FR-018, REQ-FR-046 | No — pending client acceptance |

> The PM is asked to copy A-001 to A-003 into the RAID log.

## 7. Open questions
| Q | Question | Options | Blocking? | Status |
|---|---|---|---|---|
| Q-42 | MVP phasing, tenancy, auction mode, payments | — | Yes | Answered (BA): MVP tags accepted; single company; staff-entered auctions only; manual payments only |
| Q-43 | Scheme rules, auction edge cases, late payment rules, jurisdiction | — | Yes | Answered (BA): configurable with no defaults; owner decides per auction; configurable per scheme; Tamil Nadu |
| Q-44 | Volumes, platforms and languages, channels, retention | — | Yes | Answered (BA): fewer than 1,000 customers; Android + iOS + web, English and Tamil; OTP login with SMS and push; retention values to come from client/legal (follow-up in Q-47) |
| Q-45 | Approver, requester, maker-checker, receipt verification | — | Yes | Answered (BA): approval is a permission; accountant prepares and Manager submits; payouts, reversals and corrections need maker-checker; accountant verifies manual entries |
| Q-46 | KYC, collection screen, support requests and settings, accessibility | — | No | Answered (BA): manual KYC with Manager approval (owner approves closure); web portal screen; simple ticket log; no accessibility requirement |
| Q-47 | (1) Uptime, backup, RPO/RTO and retention values. (2) Who does the pre-launch legal validation? (3) How do staff sign in to the portal? (4) Supported browsers and any response-time target. | See query | Yes for (1) and (2) (REQ-NFR-007, 008 and 010 can't be tested); No for (3) and (4) | Open — To BA |

## 8. Mentioned, not requested
These SRC-001 items are requests to the vendor, not requirements on the system. They belong to the proposal stage (BA/PM), not to this register.

| Item | Source | Note |
|---|---|---|
| Module-wise proposal: UI/UX, platforms and architecture, timeline, cost breakup, payment milestones, hosting and third-party charges, testing, deployment, training, warranty, maintenance and support | SRC-001 §14 | Proposal deliverable (BA, with PM and SA input), Stage 5 |
| Source-code ownership, licensing, data ownership, export and handover terms | SRC-001 §14 | Commercial/contract terms (BA) |
| Acceptance: end-to-end testing of onboarding, multiple schemes, collection, lowest-bid selection, prize approval and payment, subsequent rounds, duplicate prevention and closure | SRC-001 §15 | Input for the AC (BA) and test cases (QA). Every listed flow is already covered by a REQ above. |
| Client and vendor to finalise scheme rules, jurisdiction, languages, payment provider, tenancy and detailed acceptance criteria before development | SRC-001 §15 | Resolved through Q-42 to Q-46. The open remainder is in Q-47. |
