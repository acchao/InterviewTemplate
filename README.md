# Interview Template

A bare Android coding-interview starter. It gives you a compiling Jetpack Compose
(Material 3) app and nothing else — no dependency injection, no networking, no
repository layer. You stand up whatever architecture the problem calls for.

## Stack

- **Language / build:** Kotlin 2.4, AGP 9.5 (built-in Kotlin), Gradle 9.9, Java 17
- **SDK:** `compileSdk` 37.2 / `targetSdk` 37 (Android 17), `minSdk` 27
- **UI:** Jetpack Compose (Material 3)

## What's here

| File | Role |
| --- | --- |
| `MainActivity.kt` | Compose entry point (a Material 3 `Scaffold` + greeting). |
| `ui/theme/` | Compose theme (colors, typography). |

That's it. Add DI, networking, ViewModels, and navigation yourself as needed.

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
