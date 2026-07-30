# Interview Template

An Android coding-interview starter. It boots straight into a Jetpack Compose
(Material 3) UI with **Hilt** dependency injection and a **Retrofit / Jackson**
networking stack already configured — so you can focus on the problem instead of
project setup. The business logic is left for you to write.

## Stack

- **Language / build:** Kotlin 2.1, AGP 8.9, Gradle 8.11, Java 17
- **SDK:** `compileSdk`/`targetSdk` 36 (Android 16), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Compose Navigation
- **DI:** Hilt
- **Networking / serialization:** Retrofit, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil

## What's here

| File | Role |
| --- | --- |
| `MainActivity.kt` | Compose entry point (a Material 3 `Scaffold` + greeting). |
| `InterviewApplication.kt` | `@HiltAndroidApp` application. |
| `data/MainRepository.kt` | Repository stub — add your data methods here. |
| `di/RepositoryModule.kt` | Hilt module providing the repository. |

Wire your feature by adding methods to `MainRepository`, injecting it into a
`ViewModel`, and rendering state in a composable.

## Building

```bash
./gradlew :app:assembleDebug
```

Requires an Android SDK with API 36 installed and a `local.properties` pointing
at it (`sdk.dir=...`, git-ignored).
