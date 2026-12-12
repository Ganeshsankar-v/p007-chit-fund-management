# Unit test report — TASK-013 (KMP scaffold: Ktor client, flavours, i18n EN/TA)

| Field | Value |
|---|---|
| Task | TASK-013 (Workspace #9563) |
| Branch | `feature/TASK-013-kmp-scaffold` |
| Area | DEV-MOB (`apps/mobile`) |
| Requirement | REQ-NFR-014, REQ-NFR-015; AC-064, AC-076; LLD §1 (mobile), §2.1 (envelope, `Accept-Language`), §11.3 (mobile build config) |
| Test case baseline | `docs/roles/qa/test-cases/test-cases-frozen.md` v1.0 (Approved) |
| Author | DEV-MOB — Mohanraj Sundaram |
| Date | 2026-12-12 |

## Scope delivered in this change
The Kotlin Multiplatform project follows the `kmp-coding-standards` module layout.

| # | Item | File(s) |
|---|---|---|
| 1 | Gradle build: version catalogue, wrapper (8.14.3), ktlint, detekt, Kover | `build.gradle.kts`, `settings.gradle.kts`, `gradle/libs.versions.toml`, `config/detekt/detekt.yml`, `.editorconfig` |
| 2 | `shared` KMP module: Android, iosArm64 and iosSimulatorArm64 targets, static `Shared` framework | `shared/build.gradle.kts` |
| 3 | Flavours `dev` / `staging` / `prod`. Each reads `shared/env/<flavour>.properties` (placeholder values only, LLD §11.3) through `AppConfig`, which accepts HTTPS URLs only | `androidApp/build.gradle.kts`, `shared/env/*.properties`, `core/config/AppConfig.kt` |
| 4 | Koin DI: `coreModule`, `initKoin`, and an `expect`/`actual` `platformModule` (OkHttp / Darwin engine, settings storage) | `core/di/*` |
| 5 | Ktor client. Base URL comes from config. JSON uses `ignoreUnknownKeys`. Every request sends `Accept-Language`. Logging runs in debug only, with `Authorization` sanitised | `core/network/HttpClientFactory.kt` |
| 6 | `ApiClient` maps the LLD §2.1 success and error envelopes to `AppResult` / `AppError` (`Api`, `Network`, `Unexpected`) | `core/network/*` |
| 7 | Locale: `AppLanguage` (EN, TA) and `LanguageStore`, which persists the choice on the device. `LocalAppLocale` (`expect`/`actual`) switches Compose resources | `core/locale/*` |
| 8 | `AppLanguageToggle` ("English / தமிழ்") and the `App` shell that hosts it. Strings are in `composeResources` (`values`, `values-ta`) | `core/composable/AppLanguageToggle.kt`, `App.kt`, `composeResources/*/strings.xml` |
| 9 | Android shell. Manifest has `allowBackup="false"`, and `network_security_config` blocks cleartext. R8 minification is on for release builds | `androidApp/**` |
| 10 | iOS entry points (`initKoinIos`, `MainViewController`) | `shared/src/iosMain/**` |

**UI copy:** the only strings in the scaffold are the two toggle labels, "English" and "தமிழ்". They are taken from the approved test-case baseline TC-216, which describes the designed SCR-001 toggle as "English / தமிழ்". No other product copy has been added.

**Not in this change:**
- No `iosApp/` Xcode shell. It cannot be created or verified on this Windows machine (see "Not run").
- No auth token plugin or refresh flow. These belong to the sign-in tasks.
- No HTTP timeouts (see A3).
- No SQLDelight.
- No feature screens.

## Test case mapping

| TC | Area | Coverage here | Tests |
|---|---|---|---|
| TC-216 | Mobile | **Partial (infrastructure only).** The language choice persists across relaunch, the default comes from config, and every API call sends `Accept-Language`. The SCR-001 sign-in screen and the end-to-end Tamil rendering of SCR-001–009 are **not** covered; they need later screen tasks and a device run. | `LanguageStoreTest` (5), `ApiClientTest.successEnvelopeReturnsDataAndIgnoresMeta` (`Accept-Language: ta`) |
| TC-217 | API | Client side only. The app sends `Accept-Language` and surfaces the server `message` in `AppError.Api`. Server translation is the API's job. | `ApiClientTest` (error envelope cases) |
| TC-227 | Mobile | **Not covered.** This is a manual device test. Only the Android debug and release builds compiling is shown here. | — |
| TC-228 | Mobile | **Not covered.** The iOS build needs macOS (see "Not run"). | — |
| TC-244, TC-245 | Mobile | Not applicable to this task; no screens yet. | — |

## Commands and results (run in `apps/mobile`, Windows 11, JDK 17.0.12, Gradle 8.14.3)

| Command | Result |
|---|---|
| `./gradlew ktlintCheck detekt --rerun-tasks` | Pass: `BUILD SUCCESSFUL` (`:shared` and `:androidApp` ktlintCheck and detekt all executed) |
| `./gradlew ktlintCheck detekt :shared:allTests` | Pass: `BUILD SUCCESSFUL`. `testDebugUnitTest` and `testReleaseUnitTest` each ran 17 tests with 0 failures and 0 skipped. `iosSimulatorArm64Test` was SKIPPED by Gradle because it needs a macOS host. |
| `./gradlew :androidApp:assembleDebug` | Pass: `BUILD SUCCESSFUL`. APKs built for `dev`, `staging` and `prod` debug. |
| `./gradlew :androidApp:assembleDevRelease` | Pass: `BUILD SUCCESSFUL`, with R8 minification enabled (unsigned). |
| `./gradlew koverLog koverXmlReport` | Pass. Root (filtered) line coverage is 70.95%. |

Test suites (each run on the debug and release unit-test variants):

| Suite | Tests | Result |
|---|---|---|
| `AppConfigTest` | 5 | Pass |
| `CoreModuleTest` | 1 | Pass |
| `LanguageStoreTest` | 5 | Pass |
| `ApiClientTest` | 6 | Pass |

Fixes made during this run:
- `ApiClientTest` was missing the `io.ktor.client.request.url` import, so it failed to compile.
- `ioFailureMapsToNetwork` compared the `IOException` by instance. Coroutines stack-trace recovery returns a copy of the exception, so that comparison fails even when the mapping is correct. The test now checks the `AppError.Network` type, the `IOException` cause type and the message. No assertion was removed.
- Added `-Xexpect-actual-classes` to clear the compiler's Beta warning for the `LocalAppLocale` expect object.

## Not run
- **iOS framework build and iOS tests.** Kotlin/Native compiled the `iosSimulatorArm64` main and test klibs on Windows. Linking the framework and running the simulator tests needs macOS and Xcode, so `linkDebugFrameworkIosArm64` and `iosSimulatorArm64Test` were **not** run. A macOS run (CI or a Mac) is required before the PR is approved.

## Coverage (Kover, root report; generated resources and serializers excluded)

| Metric | Covered / total | % |
|---|---|---|
| Lines | 105 / 148 | 70.9% |
| Branches | 35 / 74 | 47.3% |

| File | Lines | Branches |
|---|---|---|
| `AppConfig.kt` | 18/18 | 17/18 |
| `AppLanguage.kt` | 5/5 | 2/2 |
| `LanguageStore.kt` | 6/6 | 2/2 |
| `ApiClient.kt` | 20/20 | 2/2 |
| `HttpClientFactory.kt` | 15/15 | 2/2 |
| `ApiEnvelope.kt` | 16/16 | 10/30 (generated serializer branches) |
| `AppError.kt` | 11/11 | — |
| `AppResult.kt` | 4/4 | — |
| `CoreModule.kt` | 10/11 | — |
| `InitKoin.kt` | 0/4 | — |
| `PlatformModule.android.kt` | 0/5 | — |
| `LocalAppLocale.android.kt` | 0/8 | — |
| `App.kt` | 0/10 | 0/6 |
| `AppLanguageToggle.kt` | 0/15 | 0/12 |

**Below the 80% line target on changed code.** The non-UI shared logic is at or near 100%. The uncovered lines are Compose UI (`App`, `AppLanguageToggle`) and Android platform glue. These need `androidHostTest` Compose UI tests, which bring a new test dependency (Compose UI test with Robolectric). That dependency choice is left for REV/SA to confirm rather than added silently here (A4).

## New dependencies (all new; this is the first mobile code)

| Dependency | Justification |
|---|---|
| Kotlin 2.2.20 (multiplatform, serialization, compose compiler), AGP 8.13.1, Compose Multiplatform 1.9.0 | The base stack in `kmp-coding-standards` |
| Ktor 3.3.0 (core, content-negotiation, logging, serialization-json, okhttp, darwin; mock for tests) | Networking per the standards |
| kotlinx-serialization-json 1.9.0, kotlinx-coroutines 1.10.2 (core, test) | Serialisation and coroutines per the standards |
| Koin 4.1.1 (core, android, test) | DI per the standards |
| multiplatform-settings 1.3.0 (and its test artifact) | Small key-value store for the language preference, per the standards. Not used for tokens. |
| Turbine 1.2.1 | Flow testing per the standards |
| androidx.activity:activity-compose 1.10.1 | Android Compose entry point |
| ktlint-gradle 13.1.0, detekt 1.23.8, Kover 0.9.2 | Lint, static analysis and coverage required before the PR |

No vulnerability scan was run in this session. The CI dependency scan has to confirm there are no High or Critical findings (Rule 05).

## Assumptions and open items (to confirm)
- **A1.** The toggle labels "English" / "தமிழ்" come from TC-216 (SCR-001). The Tamil copy is still under review (design Q-A, Q-69).
- **A2.** `DEFAULT_LANGUAGE` is `en` in every flavour, per LLD §11.3. `API_BASE_URL` stays as the LLD placeholder until OPS supplies real values. `FIREBASE_CONFIG` files are git-ignored and not committed.
- **A3.** No approved HTTP timeout values were found in the LLD or HLD, so no `HttpTimeout` is configured. An SA query is needed for the values; none are invented here.
- **A4.** Compose UI tests (`androidHostTest`) and their dependency choice are deferred to REV/SA confirmation, as described under Coverage.
- **A5.** The language preference is kept in plain settings (`SharedPreferences` / `NSUserDefaults`). It is not a secret or personal data.
- **A6.** `apps/mobile/local.properties` (machine SDK path) is git-ignored and not committed. `apps/mobile/Team Mode Approval Flow.html` and `apps/mobile/.gitkeep` were already tracked on `develop` and are left unchanged.
