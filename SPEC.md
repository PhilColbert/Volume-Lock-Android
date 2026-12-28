# Volume Lock — Specification

Version: 0.1.0
Status: planning baseline
Change ID: VL-000

## Purpose
Prevent the ringtone stream from remaining unintentionally at zero or below the user's chosen minimum on the Blackview FORT 5.

## Fixed requirements
- Native Android application written in Kotlin.
- Initial target device: Blackview FORT 5.
- Initial OS target: Android 16; verify actual device build before device-specific claims.
- Offline operation; no account, cloud service, analytics, or network dependency.
- User controls the target ringtone volume and can disable protection.
- When protection is active, show a persistent foreground-service notification.
- Explain required permissions and manufacturer battery settings.
- Keep ringtone/media/alarm/notification streams distinct; only modify ringtone volume in the initial release.
- Never silently change Do Not Disturb policy or override an intentional user action without clear opt-in.

## Proposed requirements
- Restore ringtone volume to the configured target when a running monitor detects it below target.
- Restore protection after reboot where Android permits.
- Optional grace period / pause control for intentional temporary silence.
- Show last detected and last corrected volume in the app.

## Unresolved technical questions
- Verify exact Android API level, build fingerprint, DokeOS version and Blackview power-management behaviour on the actual handset.
- Decide whether the first implementation uses foreground polling only or offers an optional AccessibilityService to observe volume-key interactions. Accessibility use must be opt-in, clearly explained, and must not be used for unrelated purposes.
- Confirm notification permission and foreground-service type requirements for the device's Android build.
- Determine whether DND/silent-mode protection is wanted. This is not part of the initial fixed scope.

## Android platform constraints
- Android does not guarantee an app can observe every third-party volume change in the background.
- A foreground service is more persistent than ordinary background work, but OEM battery management may still interfere.
- Setting ringtone stream volume is distinct from changing ringer mode or Do Not Disturb policy.
- Do not claim the app can guarantee an audible ringtone if the device is powered off, muted by a separate policy, disconnected from its speaker, or the service has been stopped.
- Do not request Accessibility or Notification Policy Access unless the chosen feature genuinely requires it and the user explicitly enables it.

## Acceptance criteria for first implementation
1. App builds as a debug APK with a documented Gradle/Android Gradle Plugin toolchain.
2. User can set a ringtone target and enable/disable protection.
3. While the foreground monitor is active, a ringtone stream below target is detected and corrected.
4. The notification accurately reports whether protection is running.
5. App can be stopped cleanly and does not restart protection when disabled.
6. No internet permission is present.
7. Unit tests cover target-volume clamping and correction decisions.
8. Device-specific behaviour is labelled unverified until tested on the Blackview FORT 5.
