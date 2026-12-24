# Interview Template

An Android coding-interview starter. It boots straight into a Jetpack Compose
(Material 3) UI with **Hilt** dependency injection and a **Retrofit / Jackson**
networking stack already configured — so you can focus on the problem instead of
project setup. The business logic is left for you to write.

## Stack

- **Language / build:** Kotlin 2.4, AGP 9.5 (built-in Kotlin), Gradle 9.9, Java 17
- **SDK:** `compileSdk` 37.2 / `targetSdk` 37 (Android 17), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Navigation 3
- **DI:** Hilt, processed with KSP
- **Networking / serialization:** Retrofit 3, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil 3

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

Requires JDK 17 or newer and an Android SDK with platform 37.2 (Android 17 QPR2),
found through `ANDROID_HOME` or a git-ignored `local.properties`
(`sdk.dir=...`). Gradle downloads the platform on first build if the SDK
licenses are accepted.

`AGENTS.md` describes this layout and the toolchain rules for AI coding
assistants; `CLAUDE.md` just imports it.
