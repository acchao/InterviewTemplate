# AGENTS.md

Guidance for AI coding assistants working in this repository.

## What this is

A bare Android starter for a timed coding interview: one Compose activity and a
theme. There is no dependency injection, networking, repository layer, or
navigation. Add only what the problem in front of you needs.

## Commands

```bash
./gradlew :app:assembleDebug      # build
./gradlew :app:testDebugUnitTest  # JVM unit tests
./gradlew :app:lintDebug          # Android lint
```

Needs JDK 17+ and an Android SDK located through `ANDROID_HOME` or
`local.properties`.

## Layout

All code is in `app/src/main/java/com/acchao/interviewtemplate/`.

| Path | Role |
| --- | --- |
| `MainActivity.kt` | Compose entry point: a Material 3 `Scaffold` and a placeholder composable. |
| `ui/theme/` | Compose theme (colors, typography). |
| `app/src/test/` | JVM unit tests (JUnit 4). |

## Toolchain rules

These differ from most older examples, so check before copying a snippet:

- **AGP 9 with built-in Kotlin.** Do not apply `org.jetbrains.kotlin.android`
  and do not add a `kotlinOptions {}` block. The JVM target comes from
  `compileOptions`.
- **KSP, never kapt.** The kapt plugin does not work with built-in Kotlin.
- **Version catalog.** Dependencies are declared in `gradle/libs.versions.toml`,
  which already has entries for Hilt, Retrofit 3, Jackson, Navigation 3, Coil 3,
  DataStore and kotlinx-serialization. Reference those with
  `implementation(libs....)` instead of adding new coordinates.
- **Plugins are not applied yet.** To use Hilt or `@Serializable`, add the
  `ksp`, `hilt-plugin` and `kotlin-serialization` plugin aliases to both
  `build.gradle.kts` (with `apply false`) and `app/build.gradle.kts`. Hilt also
  needs an `@HiltAndroidApp` `Application` class registered in the manifest.
- **Keep Kotlin on 2.4.x.** Hilt 2.61 cannot read Kotlin 2.5 metadata.
- **Navigation 3**, not `navigation-compose`. Coil 3 imports are `coil3.*`.

## Conventions

- Screen state lives in a `ViewModel` and is exposed as a `StateFlow`; collect
  it with `collectAsStateWithLifecycle()`.
- Composables take state and callbacks as parameters and hold no business logic.
- Put logic where a JVM unit test can reach it, and add that test.
- Build and run the unit tests before reporting a change as done.
- Keep changes small enough to explain line by line.
