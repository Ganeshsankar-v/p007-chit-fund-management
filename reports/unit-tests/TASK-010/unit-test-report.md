# Unit test report — TASK-010 (Web scaffold: i18n EN/TA, design tokens)

| Field | Value |
|---|---|
| Task | TASK-010 (Workspace #9560) |
| Branch | `feature/TASK-010-web-scaffold` |
| Area | DEV-WEB (`apps/web`) |
| Requirement | REQ-NFR-015 (EN/TA interface); LLD §1 (web i18n bundles), LLD §11.2 (`VITE_DEFAULT_LANGUAGE`) |
| Test case baseline | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved) |
| Author | DEV-WEB — Mohanraj Sundaram |
| Date | 2026-12-12 |

## Scope delivered in this change
- Design tokens (`src/app/tokens.css`, earlier commit on this branch).
- i18n core: `LanguageProvider`, `useI18n`, EN/TA bundles under `src/shared/i18n/locales/`.
- Top-bar `EN / தமிழ்` language toggle in the app shell header.
- Self-hosted fonts Inter and Noto Sans Tamil (400/500/600/700).
- New env var `VITE_DEFAULT_LANGUAGE` (`apps/web/.env.example`).

**Not in this change:** route replacement is blocked by Q-004. Server-side persistence of the language preference (`updateMyPreferences`) waits on `openapi.yaml` (D-003), TASK-008 and TASK-011.

## Test case mapping

| TC | Area | Coverage here | Tests |
|---|---|---|---|
| TC-215 | Web | **Partial (unit level).** Step 2 UI switch covered. Steps 1 and 3 (sign in as MGR-A; preference stored by `updateMyPreferences` and restored after re-login) need the API and are **not** covered. | `LanguageToggle.test.tsx`: switches to Tamil and back; per-option `lang`; initial language; default `en`; hook outside provider throws. `App.test.tsx`: shell shows the toggle. |
| TC-216 | Mobile | Not applicable to web. Belongs to TASK-013. | — |
| TC-217 | API | Not applicable to web. Belongs to TASK-005, which is On Hold (Q-007). | — |

## Commands and results (run in `apps/web`)

| Command | Result |
|---|---|
| `npm run lint` | Pass: 0 errors, 0 warnings |
| `npm run typecheck` | Pass |
| `npx vitest run --coverage` | Pass: 7 files, 39 tests. Thresholds met. |
| `npm run build` | Pass (`vite build`) |
| `npm audit` (after adding dependencies) | 0 vulnerabilities |

## Coverage

**Whole suite:**

| Metric | Result | Threshold |
|---|---|---|
| Statements | 73.08% | 71 |
| Branches | 62.32% | 62 |
| Functions | 67.36% | 65 |
| Lines | 75.04% | 73 |

**Changed files (from lcov):**

| File | Lines | Branches |
|---|---|---|
| `config/env.ts` | 3/3 | 3/4 |
| `LanguageProvider.tsx` | 9/9 | 1/1 |
| `i18nContext.ts` | 4/4 | 2/2 |
| `LanguageToggle.tsx` | 4/4 | — |
| `locales/en.ts` | 1/1 | — |
| `locales/ta.ts` | 1/1 | — |

The uncovered branch in `env.ts` is `VITE_DEFAULT_LANGUAGE=ta`. Vite fixes that value at build time, so it is not set under test.

## New dependencies

| Package | Version | Justification |
|---|---|---|
| `@fontsource/inter` | ^5.3.2 | Self-hosted fonts named by the design tokens. No runtime CDN call. Approved by DEV lead in session ("go ahead"). |
| `@fontsource/noto-sans-tamil` | ^5.3.1 | As above, for the Tamil (TA) interface. |

## Assumptions (to confirm)
- **A1.** Fonts are self-hosted through `@fontsource` rather than loaded from Google Fonts. To be confirmed by SA/UX.
- **A2.** Any `VITE_DEFAULT_LANGUAGE` value other than `ta` falls back to English.
- **A3.** The chosen language is not persisted client-side (no localStorage). Persistence is server-side per TC-215 via `updateMyPreferences`, once the API exists.
- **A4.** The Tamil labels are the working translation from the design file (design Q-A). Only the toggle labels exist so far.
