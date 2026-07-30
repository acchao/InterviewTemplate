# Interview Template

A bare Android coding-interview starter. It gives you a compiling Jetpack Compose
(Material 3) app and nothing else — no dependency injection, no networking, no
repository layer. You stand up whatever architecture the problem calls for.

## Stack

- **Language / build:** Kotlin 2.1, AGP 8.9, Gradle 8.11, Java 17
- **SDK:** `compileSdk`/`targetSdk` 36 (Android 16), `minSdk` 27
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

Requires an Android SDK with API 36 installed and a `local.properties` pointing
at it (`sdk.dir=...`, git-ignored).
