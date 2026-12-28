# Volume Lock for Android

A small, offline-first Android app intended to prevent accidental loss of ringtone audibility, initially targeting the Blackview FORT 5.

## Current status

- Version: 0.2.1
- Change ID: VL-002
- Target: Blackview FORT 5 / Android 16 (exact handset build still to be verified)
- Language: Kotlin
- UI: native Android
- Network: none required; no INTERNET permission is declared.

## What it does

- Lets you choose a minimum ringtone stream volume (default 80%).
- When protection is enabled, a foreground service checks the ringtone stream every two seconds.
- If the ringtone stream is below the chosen target, the service raises it to the target.
- Shows a persistent notification with a stop action.
- Saves the target and enabled preference.
- Attempts to restart protection after reboot if it was enabled.

## What it does not do

- Does not change media, alarm, or notification stream volumes.
- Does not turn off Silent, Vibrate, or Do Not Disturb mode.
- Cannot guarantee protection if Android or Blackview stops the service.
- Does not guarantee correction before an incoming call if the volume is changed between checks.

## Build

Use Android Studio with Android SDK 36 installed and JDK 17. The repository includes the Gradle Wrapper pinned to Gradle 8.13, compatible with the Android Gradle Plugin 8.13.2. Android Studio should use the **Gradle Wrapper** distribution; do not use a locally installed Gradle 9.x.

On Windows:

```bat
gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

On macOS/Linux:

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

The wrapper downloads the pinned Gradle distribution on first use. GitHub Actions uses the same wrapper and uploads the debug APK as an artifact when successful.

## Blackview setup

After installation, enable protection and allow Volume Lock unrestricted/background activity in the phone's battery or app-management settings if those controls are available. Keep its notification enabled so you can see whether protection is active.

See [SPEC.md](SPEC.md), [CHANGELOG.md](CHANGELOG.md), and [MANIFEST.md](MANIFEST.md).
