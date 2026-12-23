# AGENTS.md

Guidance for AI coding assistants working in this repository.

## What this is

An Android starter for a timed coding interview. Compose, Hilt and a
Retrofit/Jackson stack are wired up; the feature code is deliberately missing.
The job is to add a feature on top, not to restructure the scaffold.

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
| `InterviewApplication.kt` | `@HiltAndroidApp` application. |
| `MainActivity.kt` | `@AndroidEntryPoint` Compose entry point with a Material 3 `Scaffold`. |
| `data/MainRepository.kt` | Empty repository stub. Data methods go here. |
| `di/RepositoryModule.kt` | Hilt module that provides the repository. |
| `ui/theme/` | Compose theme (colors, typography). |
| `app/src/test/` | JVM unit tests (JUnit 4). |

There is no `ViewModel`, screen, Retrofit service or navigation graph yet.

## Toolchain rules

These differ from most older examples, so check before copying a snippet:

- **AGP 9 with built-in Kotlin.** Do not apply `org.jetbrains.kotlin.android`
  and do not add a `kotlinOptions {}` block. The JVM target comes from
  `compileOptions`.
- **KSP, never kapt.** Hilt's compiler is declared with `ksp(...)`. The kapt
  plugin does not work with built-in Kotlin.
- **Version catalog.** Dependencies are declared in `gradle/libs.versions.toml`
  and are already on the classpath: Hilt, Retrofit 3, Jackson, Navigation 3,
  Coil 3, DataStore, kotlinx-serialization. Use what is there before adding a
  library.
- **Keep Kotlin on 2.4.x.** Hilt 2.61 cannot read Kotlin 2.5 metadata.
- **Navigation 3**, not `navigation-compose`: a `NavDisplay` over a back stack
  of `@Serializable` `NavKey`s. Add `rememberViewModelStoreNavEntryDecorator()`
  so ViewModels are scoped per destination.
- **`hiltViewModel()`** is imported from
  `androidx.hilt.lifecycle.viewmodel.compose`.
- **Coil 3** imports are `coil3.*`, for example `coil3.compose.AsyncImage`.
- **Jackson** versions come from the Jackson BOM. Do not pin individual modules.

## Conventions

- `MainRepository` is a concrete stub today. When you add data methods, extract
  an interface and provide the implementation from `RepositoryModule`, so tests
  can substitute a fake.
- Screen state lives in a `@HiltViewModel` and is exposed as a `StateFlow`;
  collect it with `collectAsStateWithLifecycle()`.
- Composables take state and callbacks as parameters and hold no business logic.
- Put logic where a JVM unit test can reach it, and add that test.
- Build and run the unit tests before reporting a change as done.
- Keep changes small enough to explain line by line.
