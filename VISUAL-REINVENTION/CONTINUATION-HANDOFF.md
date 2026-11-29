# Continuation

The authority for this initiative is [the visual directive](MASTER-DIRECTIVE.md) and [the roadmap](TWOHEARTS-MASTER-VISUAL-REINVENTION-ROADMAP.md). The implementation and exact local test results are documented in [the final audit](FINAL-AUDIT.md) and [Phase 08](Phase-08/REPORT.md). The screen index and phase reports retain the route and rendered state evidence.

Fetch master and compare local and remote Git state. The commit that introduced FINAL-AUDIT.md is the candidate to match against the [Build Android APK workflow](https://github.com/https10011/2HEARTS2/actions/workflows/build-android.yml). Retrieve its delivery receipt, APK and API 33 evidence to confirm packaging and startup details. When a physical handset is available, verify the actual splash, notification permission lifecycle and Home and Us with long names or missing photos. Exercise TalkBack and measure Yuki frame pacing on hardware.

For local verification use `./gradlew :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug :app:testReleaseUnitTest`. In the managed workspace, the Android setup script lives at `/workspace/scratch/twohearts-android/env.sh`. Give Java a private temporary directory and use a single Gradle worker when constrained. Native captures are under app/build.
