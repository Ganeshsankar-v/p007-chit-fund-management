# UI Design — Chit Fund Management (P007)

| Field | Value |
|---|---|
| Document | UI Design (Stage 9) — cover page |
| Version | v0.1 |
| Status | Approved — v1, 2026-12-12 (onboarding app) |
| Author role | UX |
| Reviewers | BA (scope and story alignment), Client (UI approval) |
| Inputs | Requirement register, Understanding document, HLD, Scope document, Proposal, LLD, User stories (all Approved in the portal) |
| Date | 2026-12-12 |

Figma file: https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/Chit-Fund-Management-UI-Design

The file has three pages:
- **Cover**.
- **Foundations & Components**:
  - colour primitives and semantic variables, plus spacing and radius variables;
  - English and Tamil text styles, and effect styles;
  - an icon set;
  - 17 component sets with their states.
- **Screens**, in four sections: Mobile app — English, Mobile app — Tamil, Web staff portal — English, Web staff portal — Tamil.

Every screen is built from component instances bound to the variables. All data shown is synthetic.

## Screens

The links below open the English frame. Each English frame has a Tamil twin with the same name ending "— TA", in the matching Tamil section.

### Customer mobile app (390 × 844)

| SCR-ID | Screen (state) | Stories / ACs | English frame | Tamil frame |
|---|---|---|---|---|
| SCR-001 | Customer sign-in | Module M1 sign-in, REQ-FR-011 (story deferred, see Q-B) | [5-2](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-2) | [5-390](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-390) |
| SCR-002 | Verify OTP (wrong OTP state) | Module M1 sign-in (story deferred) | [5-36](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-36) | [5-424](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-424) |
| SCR-003 | Home — my tickets | US-003, US-004, US-005 (customer views) | [5-88](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-88) | [5-471](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-471) |
| SCR-004 | Ticket detail — effective installment | US-004 (AC-043), US-003 | [5-213](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-213) | [5-587](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-587) |
| SCR-005 | Scheme agreement — accept | US-001 (AC-011, AC-083) | [5-282](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-282) | [5-656](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-656) |
| SCR-005 | Scheme agreement — accepted state | US-001 (AC-011) | [5-338](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-338) | [5-711](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=5-711) |
| SCR-006 | Payments and receipts | US-003 (AC-025, AC-026) | [6-390](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-390) | [6-897](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-897) |
| SCR-006 | Payments and receipts — loading state | US-003 | [6-521](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-521) | [6-1026](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-1026) |
| SCR-007 | Receipt detail | US-003 (AC-025, AC-026) | [6-609](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-609) | [6-1114](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-1114) |
| SCR-008 | Auctions | US-004 (REQ-FR-054 view) | [6-666](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-666) | [6-1171](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-1171) |
| SCR-008 | Auctions — empty state | US-004 | [6-755](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-755) | [6-1260](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-1260) |
| SCR-009 | Prize statement and payment status | US-005 (AC-048) | [6-820](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-820) | [6-1325](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=6-1325) |

### Web staff portal (1440 × 900+)

| SCR-ID | Screen (state) | Stories / ACs | English frame | Tamil frame |
|---|---|---|---|---|
| SCR-101 | Staff sign-in | Module M1 sign-in (story deferred; method per Q-47(3)) | [7-905](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-905) | [7-1461](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-1461) |
| SCR-102 | Customers list | US-001 (AC-008) | [7-948](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-948) | [7-1504](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-1504) |
| SCR-103 | Register customer — validation errors | US-001 (AC-008, AC-079, AC-080) | [7-1221](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-1221) | [7-1769](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=7-1769) |
| SCR-104 | Customer detail — KYC and approval (self-approval refused) | US-001 (AC-081, AC-009, AC-082) | [8-1443](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-1443) | [8-2151](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-2151) |
| SCR-105 | Scheme type and rule set — pending second approval | US-002 (AC-015, AC-085, AC-086, AC-017, AC-087) | [8-1658](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-1658) | [8-2366](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-2366) |
| SCR-106 | Group detail — activation check (blocked) | US-002 (AC-018, AC-020, AC-023, AC-089, AC-090), US-001 (AC-083) | [8-1876](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-1876) | [8-2582](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=8-2582) |
| SCR-107 | Collections — record payment | US-003 (AC-025, AC-093, AC-094) | [9-1930](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-1930) | [9-2678](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-2678) |
| SCR-108 | Collections — verify payments (self-verification refused) | US-003 (AC-026, AC-095, AC-096, AC-097) | [9-2153](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-2153) | [9-2899](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-2899) |
| SCR-109 | Auction round — live bid entry (bid rejected) | US-004 (AC-035, AC-036, AC-037, AC-045, AC-101) | [9-2382](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-2382) | [9-3128](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=9-3128) |
| SCR-110 | Auction round — closed, winner and dividend | US-004 (AC-038, AC-041, AC-042, AC-044, AC-109) | [11-2617](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=11-2617) | [11-3039](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=11-3039) |
| SCR-111 | Prize payment — approval decision | US-005 (AC-003, AC-048, AC-049, AC-050, AC-051, AC-052) | [11-2805](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=11-2805) | [11-3227](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=11-3227) |

Library (Foundations & Components page):
- [Foundations board](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=4-118)
- [Icons](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=2-225)
- Components: [Button](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=3-51), [Input](https://www.figma.com/design/PymRUITRcR7EKNHBNGx2VN/?node-id=3-79), Select, Status chip, Alert, Checkbox, OTP digit, Sidebar item, Bottom nav item, Tab, Stepper step, KPI card, List row, Table cell, Status bar and Mobile app bar.

Visual references: `references/pinterest-shortlist.md`.

## Version notes

| Version | Date | Change |
|---|---|---|
| v0.1 | 2026-12-12 | First draft. Built in Figma from the approved inputs:<br>- token-bound foundation (variables, EN/TA text styles, effect styles, icons, 17 component sets);<br>- 9 mobile screens and 11 web screens, each in English and Tamil (46 frames), including empty, loading, error, blocked and refusal states.<br>All data is synthetic. |

## Design checks (v0.1)

| Check | Result | Evidence and limits |
|---|---|---|
| Visual quality | Pass (self-review) | Every frame checked with `get_screenshot` at native size. Overflow and clipping in Tamil and in tables were fixed and re-rendered. No independent reviewer yet. |
| Design-system compliance | Partial | Screens use library instances and bound variables for colour, spacing and radius. Some one-off sizes are fixed widths, not tokens (table columns, side panels). There is no dark theme and only one variable mode (Starter plan). A full property audit was Not Run. |
| Domain fit | Pass (self-review) | Terms come from the scope and LLD: ticket, rule set, dividend, foreman commission, prize, maker-checker. Each amount is shown with how it is worked out. Separation-of-duty refusals are designed explicitly. |
| Requirement coverage | Partial | Every in-scope story US-001 to US-005 has at least one screen. ACs not listed in the screen tables above are not yet designed. Module M1 sign-in has no story (Q-B). |
| Accessibility | Not Run | Text and status colours meet 4.5:1 on their surfaces by design. No contrast tool, screen reader or keyboard test has been run. |
| Usability testing | Not Run | Expert walkthrough only. There has been no user testing. |
| Responsive web (narrow widths) | Not Run | Only desktop 1440 is designed. |

## Open questions

| # | Question | Owner | Effect on design |
|---|---|---|---|
| Q-A | The Tamil copy is a working translation. It needs review by a native speaker or translator before approval. | BA / Client | Tamil frames, text only |
| Q-B | Module M1 sign-in (REQ-FR-011) is in scope, but its user story is deferred (user stories §8). SCR-001, SCR-002 and SCR-101 are designed ahead of their ACs. | BA | Sign-in screens may change |
| Q-C | The staff sign-in method is still open: password only, or with a second factor? (Q-47(3)) | BA / Client | SCR-101 |
| Q-D | The company name, logo and brand colours are not supplied. "[Company name]" and a placeholder mark are used. The palette is provisional. | BA / Client | All screens |
| Q-E | Rule values shown (commission 5%, bid limits, penalties) are example test values (A-001), not the client's rules. | BA | Sample data only |
| Q-F | Related open items Q-54 and Q-47(4), and the SA assumptions in LLD §14, may change the screen content. | BA / SA | SCR-105 to SCR-111 |
| Q-G | The Figma file sits in a Starter team, because the project team plan had no edit permission. Starter allows only 3 pages and one variable mode. The file should be moved to the project team before approval. | PM | File location, dark mode |
| Q-H | Pinterest references are Blocked (login wall), and Dribbble is partial. Icons are original Lucide-style vectors, not third-party assets. | UX | References only |
