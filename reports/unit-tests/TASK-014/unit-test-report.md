# Unit test report — TASK-014 (App theme and components from the Figma library)

| Field | Value |
|---|---|
| Task | TASK-014 (Workspace #9564) |
| Branch | `feature/TASK-014-mobile-theme` (cut from `feature/TASK-013-kmp-scaffold`) |
| Area | DEV-MOB (`apps/mobile`) |
| Requirement | REQ-NFR-018; AC-007 |
| Design source | Figma file `PymRUITRcR7EKNHBNGx2VN` ("Foundations & Components"), mirrored through the web tokens and components (see A1) |
| Test case baseline | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved) |
| Author | DEV-MOB — Mohanraj Sundaram |
| Date | 2026-12-13 |

## Scope delivered in this change
All files are under `apps/mobile/shared/src/commonMain/`.

| # | Item | File(s) |
|---|---|---|
| 1 | Colour primitives and semantic colour tokens (light, single mode) | `kotlin/.../core/theme/AppColors.kt` |
| 2 | Type scale: display, h1–h4, body, body-strong, supporting, label, button, caption, overline, amount-l, amount-m. EN uses Inter. TA uses Noto Sans Tamil with the taller Tamil line heights. Amounts stay in Inter in both languages | `kotlin/.../core/theme/AppTypography.kt` |
| 3 | Spacing scale (0–64) and radius scale (0, 6, 10, 14, 20, 999) | `kotlin/.../core/theme/AppDimens.kt` |
| 4 | `AppTheme(language)`. It provides `AppTheme.typography` and maps the tokens onto the Material 3 colour scheme, typography and shapes. `App` now uses `AppTheme` instead of the default `MaterialTheme` | `kotlin/.../core/theme/AppTheme.kt`, `kotlin/.../App.kt` |
| 5 | Fonts: Inter (latin subset) and Noto Sans Tamil (tamil subset), weights 400/500/600/700, OFL-1.1. These are the same families the web loads through `@fontsource` | `composeResources/font/*.ttf` |
| 6 | Stroke icons used by the components: Info, Check, AlertTriangle, ChevronLeft, ChevronRight (Figma 2:225) | `core/composable/AppIcons.kt` |
| 7 | Button: Primary, Secondary, Ghost and Danger variants; sizes M (44) and S (36); disabled state (Figma 3:51) | `core/composable/AppButton.kt` |
| 8 | Input: label, placeholder, helper and error states; border 1dp normally, 2dp on focus or error (Figma 3:79) | `core/composable/AppTextField.kt` |
| 9 | Status chip (Figma 3:119) and inline alert (Figma 3:147). Alerts are a live region, assertive for warning and danger | `core/composable/AppStatusChip.kt`, `AppAlert.kt`, `AppTones.kt` |
| 10 | Checkbox (Figma 3:156) | `core/composable/AppCheckbox.kt` |
| 11 | OTP digit (Figma 3:165). Accepts digits only and keeps the last one | `core/composable/AppOtpDigit.kt` |
| 12 | List row (Figma 4:74) | `core/composable/AppListRow.kt` |
| 13 | Mobile app bar (Figma 4:117) | `core/composable/AppMobileAppBar.kt` |
| 14 | Bottom nav item (Figma 4:44) and tab (Figma 4:51) | `core/composable/AppNavigation.kt` |
| 15 | Stepper step: done, current and upcoming (Figma 4:65) | `core/composable/AppStepperStep.kt` |

**UI copy:** no new copy has been added. Every label, title, message and accessible name is a parameter supplied by the caller.

## Test case mapping

| TC / AC | Coverage here | Tests |
|---|---|---|
| AC-007 / REQ-NFR-018 (design-system consistency) | Token values (colours, spacing, radius, EN/TA type scale) and the Material mapping are asserted against the design values. Component state styling is asserted through the pure style resolvers. Visual and on-device checks are **not** covered (no Compose UI tests; see A4). | `AppThemeTokensTest` (6), `ComponentStylesTest` (10) |
| TC-216 (Tamil rendering) | Partial: TA selects Noto Sans Tamil and the Tamil line heights, and amounts stay in Inter. Rendering on a device is not covered. | `AppThemeTokensTest` |

## Commands and results (run in `apps/mobile`, Windows 11, JDK 17, Gradle 8.14.3)
`ANDROID_HOME` was set to the local SDK path in the shell environment because the worktree has no `local.properties`. No `local.properties` file was created.

| Command | Result |
|---|---|
| `./gradlew ktlintCheck detekt :shared:allTests :androidApp:assembleDebug` | Pass: `BUILD SUCCESSFUL in 3m 20s` (197 actionable tasks: 108 executed, 71 from cache, 18 up-to-date). `testDebugUnitTest` and `testReleaseUnitTest` each ran 33 tests with 0 failures and 0 skipped. |
| `./gradlew koverLog koverXmlReport` | Pass: `BUILD SUCCESSFUL`. Application line coverage 50.06%. |

The build also printed one informational message, "Unable to strip the following libraries … libandroidx.graphics.path.so". It comes from a library already in the TASK-013 build and did not fail the build.

Test suites (each run on the debug and release unit-test variants):

| Suite | Tests | Result |
|---|---|---|
| `AppThemeTokensTest` (new) | 6 | Pass |
| `ComponentStylesTest` (new) | 10 | Pass |
| `AppConfigTest` | 5 | Pass |
| `CoreModuleTest` | 1 | Pass |
| `LanguageStoreTest` | 5 | Pass |
| `ApiClientTest` | 6 | Pass |

Fixes made during this run:
- **ktlint:** `ktlintFormat` fixed indentation. Four `max-line-length` violations were left in the icon path strings. I re-wrapped those strings at path commands, keeping the path data the same. The 120-character rule was not relaxed.
- **detekt `MatchingDeclarationName`:** `AppAlert.kt` declared `AppAlertTone` first. I moved the tone enums and their colour, icon and live-region mappings into `AppTones.kt`, and removed an import that was no longer used. No rule was suppressed.

## Not run
- **iOS framework link and iOS tests.** These need macOS and Xcode, so `linkDebugFrameworkIosArm64` and `iosSimulatorArm64Test` were not run and are not claimed. The iOS-specific output of the `:shared:allTests` run was not inspected. A macOS run (CI or a Mac) is required before the PR is approved.
- **Compose UI and screenshot tests.** No test dependency for these has been agreed yet (TASK-013 A4).
- **Vulnerability scan.** Not run in this session. No dependencies were added.

## Coverage (Kover, root report; generated resources and serializers excluded)

| Metric | Covered / total | % |
|---|---|---|
| Lines | 397 / 793 | 50.06% |
| Branches | 79 / 264 | 29.9% |

| Package | Lines | Branches |
|---|---|---|
| `core.composable` (mostly new in this task) | 115/455 | 38/188 |
| `core.theme` (new) | 177/205 | 6/14 |
| `core.network` | 66/66 | 14/34 |
| `core.config` | 18/18 | 17/18 |
| `core.locale` | 11/19 | 4/4 |
| `core.di` | 10/20 | — |
| root (`App.kt`) | 0/10 | 0/6 |

**Below the Rule 05 target (80% lines, 70% branches on changed code).**
- **Covered:** the theme tokens, and the pure resolvers each component uses for colours, borders, sizes, text styles, icons, live regions and OTP sanitising.
- **Not covered:** the bodies of the `@Composable` functions. Covering them needs Compose UI tests (Compose UI test with Robolectric in `androidHostTest`), which means a new test dependency.
- **Next step:** that dependency decision is still open with REV/SA (TASK-013 A4), so it was not added silently here. REV/SA need to either approve the dependency or accept the gap in writing.

## New dependencies
None. The fonts are bundled resources, not libraries; their licence is noted in A7.

## Assumptions and open items (to confirm)
- **A1. Design source.** The Figma MCP reached its plan's tool-call limit during this task, so the design could not be read directly for every node.
  - **Source used instead:** values were mirrored from the web implementation of the same Figma file. Tokens come from `apps/web/src/app/tokens.css` (TASK-010). Components come from `apps/web/src/shared/components/ui/` (TASK-012, TASK-023).
  - **Citation:** each file cites its Figma node ID.
  - **To confirm:** UX/REV to spot-check against Figma.
- **A2. Palette and Tamil copy.** The palette is still provisional (design Q-D), so the colours follow whatever is in Figma and on the web today. The Tamil copy is a working translation (Q-A). This task adds no copy.
- **A3. Light theme only.** The Figma variables have one mode, so no dark theme was built.
- **A4. Omitted tokens and components.**
  - **Tokens:** elevation (shadow) tokens and the web focus-ring token are not mapped. Mobile uses the 2dp focus border defined on the input.
  - **Web-only items:** table text styles and the Table cell, Select, KPI card and Sidebar item components are not built for mobile.
  - **Status bar:** not built; the OS draws it.
  - **To confirm:** UX, if any of these are needed on mobile.
- **A5. Material 3 mapping.** Tokens are mapped onto the Material 3 colour roles, type roles and shapes (for example primary = action-primary, headlineLarge = h1, bodyMedium = supporting). This lets stock Material components pick up the theme. The mapping is an engineering assumption, not something the design specifies.
- **A6. Touch targets.**
  - **Checkbox and tab:** these use `minimumInteractiveComponentSize`, so the touch area is at least 48dp while the design shows 44.
  - **App-bar icon buttons:** sized at 44, but Material enforces a 48dp touch area.
  - **Unchanged:** the visual sizes follow the design.
- **A7. Fonts.**
  - **Subsets:** only the latin subset of Inter and the tamil subset of Noto Sans Tamil are bundled, so Latin characters inside Tamil text fall back to the system font.
  - **Size:** the fonts add about 430 KB.
  - **Licence:** they are OFL-1.1, and the app's licence notice still needs an owner (SA / legal).
- **A8. Component details mirrored from the web.**
  - **Stepper:** the stepper dot number uses the label text style.
  - **List row:** the leading icon size (22 on web) is left to the caller's icon slot.
  - **Icons:** only the icons the components use were added; home and chevron-down will come with the screens that need them.
- **A9. No `@Preview`.** Previews need the Compose tooling dependency, which has not been agreed.
- **A10. Local SDK path.** `apps/mobile/local.properties` is git-ignored, does not exist in this worktree and is not committed.
