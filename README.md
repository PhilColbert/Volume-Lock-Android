# Volume Lock for Android

A small, offline-first Android app intended to prevent accidental loss of ringtone audibility, initially targeting the Blackview FORT 5.

## Project status

- Project version: 0.1.0 (planning baseline)
- Change ID: VL-000
- Status: repository verified; specification baseline being established
- Target: Blackview FORT 5 / Android 16 (device build details to be verified on-device)
- Language: Kotlin
- UI: native Android
- Network: none required

## Important Android limitation

Android does not provide an unrestricted, guaranteed background hook for every volume change. A foreground service can monitor and correct the ringtone stream while it is allowed to run, but manufacturer battery management can stop it. Do Not Disturb / silent-mode changes are separate from ringtone stream volume and require separate permissions or user actions. The app must describe these limits honestly and must never claim an absolute lock.

## Planned first release

- User-selected ringtone volume target.
- Explicit enable/disable protection.
- Foreground-service notification while protection is active.
- Reapply target ringtone volume when the service detects a mismatch.
- Optional startup after reboot, subject to Android background-start rules.
- Clear setup guidance for Blackview battery/background restrictions.
- No internet permission and no analytics.

## Records

- [SPEC.md](SPEC.md) — requirements and decisions.
- [CHANGELOG.md](CHANGELOG.md) — change register and version history.
- [MANIFEST.md](MANIFEST.md) — project file inventory and verification status.

No application implementation is included in this planning baseline.
