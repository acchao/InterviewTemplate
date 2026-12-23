# AGENTS.md

Guidance for AI coding assistants working in this repository.

## What this is

An Android starter for a timed coding interview. Compose, Hilt and a
Retrofit/Jackson stack are wired up, and one example feature (a list screen) is
implemented end to end as the pattern to copy. New features should follow that
slice rather than introduce a second architecture.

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
| `MainActivity.kt` | `@AndroidEntryPoint` entry point: `Scaffold` plus the Navigation 3 `NavDisplay` and the `NavKey` definitions. |
| `data/Item.kt` | Domain model. |
| `data/ItemApi.kt` | Retrofit service. Wired, but not called by the sample repository. |
| `data/MainRepository.kt` | `MainRepository` interface and `DefaultMainRepository`, which returns sample data after a delay. |
| `di/NetworkModule.kt` | Provides `Retrofit` (Jackson converter) and `ItemApi`. The base URL is a placeholder. |
| `di/RepositoryModule.kt` | Provides `MainRepository`. |
| `ui/main/MainUiState.kt` | `Loading` / `Success` / `Error`. |
| `ui/main/MainViewModel.kt` | `@HiltViewModel` exposing `StateFlow<MainUiState>`. |
| `ui/main/MainScreen.kt` | Stateful `MainScreen` wrapper and stateless `MainContent`. |
| `app/src/test/.../MainViewModelTest.kt` | ViewModel test with a fake repository and a test dispatcher. |

## Adding a feature

1. Model and repository method in `data/`, behind the repository interface.
2. A `UiState` sealed interface and a `@HiltViewModel` in `ui/<feature>/`.
3. A stateful screen composable that collects state, and a stateless content
   composable that renders it.
4. A `@Serializable` `NavKey` and an `entry<...>` in `MainActivity.kt`; navigate
   with `backStack.add(key)`.
5. A ViewModel test modelled on `MainViewModelTest`.

To hit a real endpoint, inject `ItemApi` into `DefaultMainRepository`, change
`BASE_URL` in `NetworkModule`, and keep the fake-based test.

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
- **Navigation 3**, not `navigation-compose`. There is no `NavController` or
  `NavHost`; the back stack is a list you mutate.
- **`hiltViewModel()`** is imported from
  `androidx.hilt.lifecycle.viewmodel.compose`.
- **Coil 3** imports are `coil3.*`, for example `coil3.compose.AsyncImage`.
- **Jackson** versions come from the Jackson BOM. Do not pin individual modules.

## Conventions

- Composables take state and callbacks as parameters and hold no business logic.
- Collect flows with `collectAsStateWithLifecycle()`.
- Put logic where a JVM unit test can reach it, and add that test.
- Build and run the unit tests before reporting a change as done.
- Keep changes small enough to explain line by line.
