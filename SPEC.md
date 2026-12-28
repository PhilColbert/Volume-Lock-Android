# Volume Lock — Specification

Version: 0.2.1
Status: Gradle wrapper added; build/device verification pending
Change ID: VL-002

## Purpose
Prevent the ringtone stream from remaining below the user's chosen minimum on the Blackview FORT 5.

## Fixed requirements
- Native Android application written in Kotlin.
- Initial target: Blackview FORT 5; Android 16 is the intended platform, exact build to be verified on-device.
- Offline operation; no account, cloud service, analytics, or network dependency.
- User controls the target ringtone volume and can disable protection.
- When active, show a persistent foreground-service notification.
- Only modify AudioManager.STREAM_RING.
- Do not silently change ringer mode or Do Not Disturb.
- Explain Android and Blackview background limitations honestly.
- Use the checked-in Gradle Wrapper pinned to Gradle 8.13; build with JDK 17.

## Implemented in 0.2.0
- Native activity with 0–100% minimum ringtone slider; default 80%.
- Button to use the current ringtone level as the target.
- Enable/disable protection switch.
- SharedPreferences persistence.
- Foreground service polls every 2 seconds and raises STREAM_RING if below target.
- Notification shows active protection and has a stop action.
- Boot receiver attempts to restart protection if enabled.
- INTERNET permission is not declared.
- Two unit tests cover percentage-to-stream-index mapping.

## Build tooling in 0.2.1
- Official Gradle 8.13 wrapper JAR and launcher scripts added.
- Wrapper distribution URL pinned to Gradle 8.13 binary distribution.
- Gradle distribution SHA-256 pinned in wrapper properties.
- GitHub Actions now builds and tests through the wrapper, not a runner-installed Gradle.
- Android Gradle Plugin remains 8.13.2; Kotlin plugin remains 2.2.21; JDK target remains 17.

## Android platform constraints
- Android does not guarantee an app can observe every third-party volume change in the background.
- The foreground service is a persistent user-visible approach, but Android/OEM battery management may stop it.
- The boot receiver's service restart is best-effort and may be blocked by platform or manufacturer rules.
- Polling every two seconds means an incoming call could begin before a reduced volume is corrected.
- Ringtone stream volume is distinct from ringer mode and Do Not Disturb. Silent/Vibrate/DND remain untouched.
- A 0% target intentionally allows silent ringtone stream volume; users should choose a non-zero target.

## Acceptance criteria
1. App builds as a debug APK.
2. User can set a ringtone target and enable/disable protection.
3. While the foreground monitor is active, a ringtone stream below target is detected and corrected.
4. Notification accurately reflects service state and can stop protection.
5. App does not restart protection after user disables it.
6. No internet permission is present.
7. Unit tests pass.
8. Device-specific behaviour remains unverified until tested on the Blackview FORT 5.

## Remaining verification
- Gradle CI build and tests pending.
- Install and runtime test on the actual FORT 5 pending.
- Confirm exact Android API level, build fingerprint, DokeOS version and Blackview background-management controls.
- Test reboot restart and whether OEM power management keeps the service alive.
- Consider a later opt-in AccessibilityService only if tests show a need to react to hardware volume-key changes more quickly; it is not included in this release.
