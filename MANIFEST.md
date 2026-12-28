# Project Manifest

Manifest version: 0.2.1
Change ID: VL-002
Repository: PhilColbert/Volume-Lock-Android
Implementation head at manifest update: pending final commit verification

| Path | Purpose | Status | Version | Verification |
|---|---|---|---|---|
| README.md | Project overview and build/use notes | Updated | 0.2.1 | Commit to be verified |
| SPEC.md | Requirements and platform constraints | Updated | 0.2.1 | Commit to be verified |
| CHANGELOG.md | Change register and version history | Updated | 0.2.1 | Commit 319d645 confirmed |
| MANIFEST.md | File inventory | Updated | 0.2.1 | Commit to be verified |
| settings.gradle.kts | Gradle project setup | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| build.gradle.kts | Android/Kotlin plugin versions | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| gradle.properties | Gradle/Android build properties | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/build.gradle.kts | Android app module configuration | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/main/AndroidManifest.xml | App permissions, activity, service, boot receiver | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/main/java/uk/co/pixelprops/volumelock/MainActivity.kt | Main settings UI | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/main/java/uk/co/pixelprops/volumelock/VolumeSettings.kt | Persisted target and enabled state | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/main/java/uk/co/pixelprops/volumelock/VolumeMonitorService.kt | Foreground ringtone volume monitor | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/main/java/uk/co/pixelprops/volumelock/BootReceiver.kt | Best-effort restart after boot | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001 |
| app/src/test/java/uk/co/pixelprops/volumelock/VolumeTargetTest.kt | Target percentage unit tests | CARRIED FORWARD | 0.2.0 | Unchanged from VL-001; tests not rerun yet |
| .github/workflows/android.yml | CI build and APK artifact workflow | Updated | 0.2.1 | Commit to be verified |
| gradlew | POSIX Gradle wrapper launcher | Created | 0.2.1 | Repository tree to be verified |
| gradlew.bat | Windows Gradle wrapper launcher | Created | 0.2.1 | Repository tree to be verified |
| gradle/wrapper/gradle-wrapper.jar | Gradle 8.13 wrapper bootstrap JAR | Created | 0.2.1 | Source: Gradle v8.13.0 tag |
| gradle/wrapper/gradle-wrapper.properties | Pins Gradle 8.13 and distribution checksum | Created | 0.2.1 | Values reviewed |

No application source, tests, or manifest files were modified in VL-002. No device test has been performed.
