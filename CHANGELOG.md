# Change Register and Version History

## VL-000 — 0.1.0 — 2026-12-28
- Request: create an Android volume-lock app because the user's ringtone keeps going silent.
- Baseline: verified empty repository; default branch main.
- Scope: establish project charter, requirements, constraints, and file inventory before implementation.
- Files created: README.md, SPEC.md, CHANGELOG.md, MANIFEST.md.
- Preserved functions: none; implementation did not exist.
- Checks: repository metadata and write permissions inspected; documentation commits accepted by GitHub.
- Testing: no application code existed at this baseline.

## VL-001 — 0.2.0 — 2026-12-28
- Request: begin the first native Android implementation for the Blackview FORT 5.
- Baseline: VL-000 / 0.1.0; documentation-only repository, commit 7e4719cae72f0021c6f044ec4faa0f0ea0c28583.
- Scope: native Kotlin app, ringtone target slider, enable/disable control, foreground monitor notification, persisted settings, and a best-effort boot restart. Only STREAM_RING may be modified.
- Files created: settings.gradle.kts, build.gradle.kts, gradle.properties, app/build.gradle.kts, AndroidManifest.xml, MainActivity.kt, VolumeSettings.kt, VolumeMonitorService.kt, BootReceiver.kt, VolumeTargetTest.kt, .github/workflows/android.yml. Project records updated.
- Preserved functions: none; no application source existed.
- Checks: repository tree confirms source/config/test/workflow files are committed; GitHub Actions workflow is active.
- Testing: static source review only; CI and handset verification are tracked separately.
- Known limitations: monitor polls every 2 seconds while foreground service remains alive; it cannot guarantee detection before an incoming call if volume is reduced between checks. It does not override Silent, Vibrate, or Do Not Disturb. Android/OEM background restrictions may stop the service or block boot restart.

## VL-002 — 0.2.1 — 2026-12-28
- Request: fix Android Studio sync failure caused by local Gradle 9.6.0 being used with Android Gradle Plugin 8.13.2.
- Baseline: VL-001 / 0.2.0; repository main head 3f859ad43c19a8a76abf12ae46820e0e5be4f6bb; project had no Gradle Wrapper files.
- Scope: add the official Gradle 8.13 Wrapper files and pin the distribution checksum; update build instructions. No application source or dependencies changed.
- Preserved functions: all existing app source, tests, manifest, and workflow are unchanged.
- Checks: wrapper files and project records to be verified in GitHub after commit.
- Testing: wrapper execution and Android build to be verified by GitHub Actions; local Android Studio sync and FORT 5 device behaviour remain unverified.
