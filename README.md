# Interview Template

An Android coding-interview starter with a **complete example feature** to
pattern-match against. It boots into a Jetpack Compose (Material 3) UI backed by
Hilt DI and a Retrofit/Jackson networking stack, and ships a fully worked
vertical slice from data layer to a tested `ViewModel` to the screen.

## Stack

- **Language / build:** Kotlin 2.4, AGP 9.5 (built-in Kotlin), Gradle 9.9, Java 17
- **SDK:** `compileSdk` 37.2 / `targetSdk` 37 (Android 17), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Navigation 3
- **DI:** Hilt, processed with KSP
- **Networking / serialization:** Retrofit 3, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil 3

## The example slice

A single feature, wired end to end, that you can copy and adapt:

| Layer | File | Role |
| --- | --- | --- |
| Model | `data/Item.kt` | Plain domain model. |
| Network | `data/ItemApi.kt`, `di/NetworkModule.kt` | Retrofit service + provider (reference wiring). |
| Repository | `data/MainRepository.kt` | Interface + `DefaultMainRepository` returning sample data (offline, testable). |
| DI | `di/RepositoryModule.kt` | Binds the repository. |
| State | `ui/main/MainUiState.kt` | `Loading` / `Success` / `Error`. |
| ViewModel | `ui/main/MainViewModel.kt` | `@HiltViewModel`, exposes `StateFlow<MainUiState>`. |
| UI | `ui/main/MainScreen.kt` | Collects state; renders spinner / list / retry. |
| Navigation | `MainActivity.kt` | Navigation 3 `NavDisplay` over a back stack of `NavKey`s. |
| Test | `app/src/test/.../MainViewModelTest.kt` | Verifies success + error paths with a fake repository. |

The repository returns sample data rather than hitting the network, so the app
runs offline and the test is deterministic. To go live, inject `ItemApi` into
`DefaultMainRepository` and return `api.getItems()`.

## Building & testing

```bash
./gradlew :app:assembleDebug   # build
./gradlew :app:testDebugUnitTest   # run unit tests
```

Requires JDK 17 or newer and an Android SDK with platform 37.2 (Android 17 QPR2),
found through `ANDROID_HOME` or a git-ignored `local.properties`
(`sdk.dir=...`). Gradle downloads the platform on first build if the SDK
licenses are accepted.

`AGENTS.md` describes this layout and the toolchain rules for AI coding
assistants; `CLAUDE.md` just imports it.
