# Interview Template

An Android coding-interview starter with a **complete example feature** to
pattern-match against. It boots into a Jetpack Compose (Material 3) UI backed by
Hilt DI and a Retrofit/Jackson networking stack, and ships a fully worked
vertical slice from data layer to a tested `ViewModel` to the screen.

## Stack

- **Language / build:** Kotlin 2.1, AGP 8.9, Gradle 8.11, Java 17
- **SDK:** `compileSdk`/`targetSdk` 36 (Android 16), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Compose Navigation
- **DI:** Hilt
- **Networking / serialization:** Retrofit, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil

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
| Navigation | `MainActivity.kt` | `NavHost` hosting the screen. |
| Test | `app/src/test/.../MainViewModelTest.kt` | Verifies success + error paths with a fake repository. |

The repository returns sample data rather than hitting the network, so the app
runs offline and the test is deterministic. To go live, inject `ItemApi` into
`DefaultMainRepository` and return `api.getItems()`.

## Building & testing

```bash
./gradlew :app:assembleDebug   # build
./gradlew :app:testDebugUnitTest   # run unit tests
```

Requires an Android SDK with API 36 installed and a `local.properties` pointing
at it (`sdk.dir=...`, git-ignored).
