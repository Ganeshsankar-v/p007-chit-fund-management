# Unit test report — TASK-012 (Component library part 1: tokens and first 8 components)

| Field | Value |
|---|---|
| Task | TASK-012 (Workspace #9562) |
| Branch | `feature/TASK-012-component-library-1` |
| Area | DEV-WEB (`apps/web`) |
| Requirement | REQ-NFR-018, AC-007; Figma design system file `PymRUITRcR7EKNHBNGx2VN` |
| Test case baseline | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved) |
| Author | DEV-WEB — Mohanraj Sundaram |
| Date | 2026-12-12 |

## Scope delivered in this change
These eight components are under `src/shared/components/ui/`, in Figma design order:

| # | Component | File(s) | Figma |
|---|---|---|---|
| 1 | Button (primary / secondary / ghost / danger; sizes M, S) | `Button.tsx`, `Button.css` | Button |
| 2 | Text input (label, helper, error) | `TextField.tsx`, `Field.css`, `FieldMessage.tsx` | 3:79 |
| 3 | Select | `SelectField.tsx`, `Field.css`, `FieldMessage.tsx` | 3:97 |
| 4 | Status chip (7 tones) | `StatusChip.tsx`, `StatusChip.css` | Status chip |
| 5 | Alert (info / success / warning / danger) | `Alert.tsx`, `Alert.css` | Alert |
| 6 | Checkbox | `Checkbox.tsx`, `Checkbox.css` | Checkbox |
| 7 | OTP digit | `OtpDigit.tsx`, `OtpDigit.css` | OTP digit |
| 8 | Sidebar item (active state follows the route) | `SidebarItem.tsx`, `SidebarItem.css` | 4:29 |

There is also a supporting icon set, `DsIcon.tsx`: info, check, alert-triangle, chevron-down and home. Each path is inlined from the Figma SVG export.

All styling uses the design tokens (CSS variables) from TASK-010's `src/app/tokens.css`. There are no hard-coded colours.

**Not in this change:**
- The remaining 9 components belong to TASK-023 (#9573).
- No screens use these components yet. Route replacement is blocked by Q-004.
- The template-era `src/shared/ui/StatusChip.tsx` is not touched.

## Test case mapping

| TC | Area | Coverage here | Tests |
|---|---|---|---|
| TC-023 | Web | **Indirect (component level only).** Brand colours come from tokens only, so a company re-brand changes the tokens, not the components. The TC's portal screens (SCR-101/102), company profile and `getReceiptPdf` need the API and screens, so the TC is **not** covered. Branding is still a placeholder (design Q-D). | `display.test.tsx`, `formControls.test.tsx`: each component renders its token-driven variant class. |
| TC-024 | Mobile | Not applicable to web. It belongs to TASK-014. | — |

Accessibility behaviour covered by these tests (AC-007):
- Errors are announced in text, not colour alone (`aria-invalid` and `aria-describedby`).
- Every control is labelled.
- Alert roles are `alert` for warning and danger, `status` for the others.
- Decorative icons are `aria-hidden`.
- The sidebar shows `aria-current="page"`.

## Commands and results (run in `apps/web`)

| Command | Result |
|---|---|
| `npm run lint` | Pass: 0 errors |
| `npm run typecheck` | Pass |
| `npx vitest run --coverage` | Pass: 8 files, 51 tests. Thresholds met. |
| `npm run build` | Pass (`vite build`) |

## Coverage

**Whole suite:**

| Metric | Result | Threshold |
|---|---|---|
| Statements | 73.48% | 71 |
| Branches | 66.25% | 62 |
| Functions | 68.2% | 65 |
| Lines | 75.44% | 73 |

**Changed files (from lcov):**

| File | Lines | Branches |
|---|---|---|
| `Alert.tsx` | 3/3 | 6/6 |
| `Button.tsx` | 3/3 | 5/5 |
| `Checkbox.tsx` | 1/1 | 2/2 |
| `DsIcon.tsx` | 2/2 | 1/1 |
| `FieldMessage.tsx` | 5/5 | 4/4 |
| `OtpDigit.tsx` | 3/3 | 2/2 |
| `SelectField.tsx` | 5/5 | 8/8 |
| `SidebarItem.tsx` | 2/2 | 2/2 |
| `StatusChip.tsx` | 1/1 | — |
| `TextField.tsx` | 4/4 | 6/6 |

## New dependencies
None. The icons are inlined SVG paths, and the tests use the existing `@testing-library/react` (`fireEvent`).

## Assumptions (to confirm)
- **A1.** The board does not list the "first 8 components". I took them in Figma design-system order: Button, Input, Select, Status chip, Alert, Checkbox, OTP digit, Sidebar item. Raised to the PM as Q-008 (non-blocking).
- **A2.** The components live in `src/shared/components/ui/`, as `react-coding-standards` requires. The template `src/shared/ui/` is left as is (Q-004).
- **A3.** The tokens come from TASK-010, which is not merged yet. Until it merges, the CSS variables on this branch do not resolve, and the components render unstyled.
- **A4.** The OTP digit may be used only on mobile. The staff sign-in method is still open (design Q-C).
- **A5.** The `brand` tone and brand tokens are provisional (design Q-D).
- **A6.** The status-to-tone mapping (for example, which chit status is `accent`) is left to the feature screens that use the chip. It is not hard-coded in the component.
- **A7.** No copy is invented. Labels, placeholders and `aria-label`s are all props supplied by the screens from the i18n bundles.
