# Unit test report — TASK-023 (Component library part 2: remaining components)

| Field | Value |
|---|---|
| Task | TASK-023 (Workspace #9573) |
| Branch | `feature/TASK-023-component-library-2` (stacked on `feature/TASK-012-component-library-1`) |
| Area | DEV-WEB (`apps/web`) |
| Requirement | REQ-NFR-018, AC-007; Figma design system file `PymRUITRcR7EKNHBNGx2VN` |
| Test case baseline | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved) |
| Author | DEV-WEB — Mohanraj Sundaram |
| Date | 2026-12-12 |

## Scope delivered in this change
These six components are under `src/shared/components/ui/`, in Figma design order:

| # | Component | File(s) | Figma |
|---|---|---|---|
| 1 | Bottom nav item (Default / Active; active state follows the route) | `BottomNavItem.tsx`, `BottomNavItem.css` | 4:44 (Default 4:30, Active 4:37) |
| 2 | Tab (Default / Active) | `Tab.tsx`, `Tab.css` | 4:51 (Default 4:45, Active 4:48) |
| 3 | Stepper step (Done / Current / Upcoming) | `StepperStep.tsx`, `StepperStep.css` | 4:65 (Done 4:52, Current 4:57, Upcoming 4:61) |
| 4 | List row | `ListRow.tsx`, `ListRow.css` | 4:74 |
| 5 | Table cell (Header / Body / Body Strong / Numeric) | `TableCell.tsx`, `TableCell.css` | 4:95 (4:87, 4:89, 4:91, 4:93) |
| 6 | Mobile app bar (Back = true / false) | `MobileAppBar.tsx`, `MobileAppBar.css` | 4:117 (Back=true 4:102, Back=false 4:111) |

`DsIcon.tsx` gains two icons, `chevron-left` (Figma icon 2:276, used by the app bar back button) and `chevron-right` (2:273, used by the list row). Each path is inlined from the Figma SVG export and drawn in the existing 20×20 viewBox. No other TASK-012 component is changed.

All styling uses the design tokens (CSS variables) from TASK-010's `src/app/tokens.css`. There are no hard-coded colours.

**Not in this change:**
- **KPI card (4:66).** Not built. Its design context could not be read: the Figma MCP returned the Starter-plan tool-call limit before 4:66 was fetched. Only its frame size (260×130) is known, so building it would mean inventing the layout. See A2.
- **Status bar (4:96).** Not built. It is mobile OS chrome: a fixed "9:41" clock and three decorative system rectangles, with no content or behaviour a web screen supplies. See A3.
- No screens use these components yet. Route replacement is blocked by Q-004.

## Test case mapping

| TC | Area | Coverage here | Tests |
|---|---|---|---|
| TC-023 | Web | **Indirect (component level only).** Brand colours come from tokens only, so a company re-brand changes the tokens, not the components. The TC's portal screens (SCR-101/102), company profile and `getReceiptPdf` need the API and screens, so the TC is **not** covered. Branding is still a placeholder (design Q-D). | `navigation.test.tsx`, `dataDisplay.test.tsx`: each component renders its token-driven variant class. |
| TC-024 | Mobile | Not applicable to web. It belongs to TASK-014. | — |

Accessibility behaviour covered by these tests (AC-007):
- Bottom nav item shows `aria-current="page"` on the active route; the icon pill is `aria-hidden`.
- Tabs use `role="tab"`, `aria-selected` and a roving `tabindex` (0 for the active tab, -1 otherwise).
- The current stepper step has `aria-current="step"`. The done state replaces the number with a check (shape, not colour alone), and an optional `stateLabel` is read by screen readers (`.sr-only`).
- Table header cells are `<th scope="col">`.
- The app bar title is a level-1 heading; the back button has an accessible name from props.
- Decorative icons (list row tile and chevron, step dot) are `aria-hidden`.

## Commands and results (run in `apps/web`)

| Command | Result |
|---|---|
| `npm run lint` | Pass: 0 errors (exit 0) |
| `npm run typecheck` | Pass (exit 0) |
| `npx vitest run --coverage` | Pass: 10 files, 59 tests. Thresholds met (exit 0). |
| `npm run build` | Pass (`tsc -b && vite build`, exit 0) |

## Coverage

**Whole suite:**

| Metric | Result | Threshold |
|---|---|---|
| Statements | 74.19% (414/558) | 71 |
| Branches | 68.31% (235/344) | 62 |
| Functions | 69.3% (140/202) | 65 |
| Lines | 76.05% (397/522) | 73 |

**Changed files (from `coverage/lcov.info`):**

| File | Lines | Branches |
|---|---|---|
| `BottomNavItem.tsx` | 2/2 | 2/2 |
| `DsIcon.tsx` | 2/2 | 1/1 |
| `ListRow.tsx` | 1/1 | — |
| `MobileAppBar.tsx` | 1/1 | 4/4 |
| `StepperStep.tsx` | 1/1 | 6/6 |
| `Tab.tsx` | 4/4 | 7/7 |
| `TableCell.tsx` | 4/4 | 2/2 |

## New dependencies
None. The icons are inlined SVG paths, and the tests use the existing `@testing-library/react` (`fireEvent`).

## Assumptions and open points (to confirm)
- **A1.** The board does not name the "remaining 9". The design specification lists 16 named components and says the file has 17 component sets. After TASK-012's eight, Figma has eight named component frames left: Bottom nav item, Tab, Stepper step, KPI card, List row, Table cell, Status bar and Mobile app bar. The ninth is not identifiable. This is the same 8/9 split already raised to the PM as Q-008 (open, non-blocking).
- **A2.** KPI card (4:66) is **not built** because its Figma design context was unavailable (Figma MCP Starter-plan rate limit). It needs a follow-up once Figma access is restored, or a spec from UX.
- **A3.** Status bar (4:96) is **not built**. It is a phone OS status bar (fixed time and decorative system shapes), not an app component. Building it for web would display placeholder content. Please confirm under Q-008 whether it is in scope for web.
- **A4.** The tokens come from TASK-010, which is not merged yet. Until it merges, the CSS variables on this branch do not resolve, and the components render unstyled.
- **A5.** Tab is a single `role="tab"` button. The surrounding `role="tablist"`, arrow-key movement and the linked tab panel belong to the screen that composes the tabs.
- **A6.** List row is a link to the item (the Figma row has a trailing chevron). Its icon is supplied by the screen; the Figma default is the `ticket` icon.
- **A7.** Mobile app bar: the trailing 44×44 action slot (a bell in Figma) is a slot the screen fills. The back button is shown only when `onBack` is given, which matches the Figma Back = true / false variants. The title renders as `<h1>`.
- **A8.** Table cell takes no fixed width (Figma frame 160px). Column widths are set by the table that uses it, as the design specification notes table columns are one-off fixed widths.
- **A9.** No copy is invented. Labels, titles, amounts, `stateLabel` and `backLabel` are all props supplied by the screens from the i18n bundles. Test strings are synthetic.
