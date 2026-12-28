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
- Checks: repository tree confirms source/config/test/workflow files are committed; GitHub Actions workflow is active and build run 1 was queued.
- Testing: static source review only so far. Gradle assemble and unit tests are pending CI execution. No handset installation or device test has been performed.
- Known limitations: monitor polls every 2 seconds while foreground service remains alive; it cannot guarantee detection before an incoming call if volume is reduced between checks. It does not override Silent, Vibrate, or Do Not Disturb. Android/OEM background restrictions may stop the service or block boot restart.
- Status: first implementation committed; build and device verification remain outstanding.
