# Change Register and Version History

## VL-000 — 0.1.0 — 2026-12-28
- Request: create an Android volume-lock app because the user's ringtone keeps going silent.
- Baseline: verified empty GitHub repository `PhilColbert/Volume-Lock-Android`, default branch `main`; no prior source files or commits.
- Scope: establish project charter, requirements, constraints, and file inventory before implementation.
- Files created: `README.md`, `SPEC.md`, `CHANGELOG.md`, `MANIFEST.md`.
- Preserved functions: none; implementation did not exist.
- Checks: repository metadata and write permissions inspected; initial commit and subsequent record commits accepted by GitHub.
- Testing: no application code exists; no build or device tests performed.
- Issues: exact handset Android build and OEM background behaviour remain unverified; see SPEC.md.
- Status: planning baseline established; implementation not yet started.

## VL-001 — 0.2.0 — 2026-12-28
- Request: begin the first native Android implementation for the Blackview FORT 5.
- Baseline: VL-000 / 0.1.0; documentation-only repository at commit 7e4719cae72f0021c6f044ec4faa0f0ea0c28583.
- Scope: create a minimal Kotlin Android app with a ringtone target slider, enable/disable control, foreground monitor notification, persisted settings, and an opt-in boot receiver attempt. Only STREAM_RING may be modified.
- Out of scope: changing Do Not Disturb, changing ringer mode, accessibility-service interception, internet/network features, analytics, and claiming guaranteed protection.
- Planned files: Gradle wrapper/build configuration, manifest, Kotlin activity/service/receiver, XML resources, unit tests, and CI build workflow.
- Preserved functions: none; no app implementation existed.
- Checks planned: static review and CI Gradle assemble/test. Device testing remains pending until installed on the FORT 5.
