# TempleTrip Android

Android app for temple travel planning with real-time crowd predictions.

## Setup

1. Open this project in **Android Studio Ladybug (2024.2.1)** or newer
2. Sync Gradle files
3. Run on emulator or device (API 26+)

## API Configuration

The app connects to the Render backend at:
```
https://yatra-app-1-kx78.onrender.com/api/
```

This is configured in `app/build.gradle.kts`.

## Tech Stack

- **Kotlin** 2.0.21
- **Jetpack Compose** (Material 3)
- **Hilt** for dependency injection
- **Retrofit** + **OkHttp** for networking
- **Coil** for image loading
- **Room** for local caching
- **DataStore** for preferences

## Building

```bash
# Debug build
./gradlew assembleDebug

# Release build (requires signing)
./gradlew assembleRelease
```
