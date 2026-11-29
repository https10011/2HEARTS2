# Phase 08 · Application-wide audit and Android delivery

Starting revision `5a47df79536f59319d5c6dc16d7e51360c3de5d7`. Find the published implementation with `git log --diff-filter=A --format=%H -- VISUAL-REINVENTION/Phase-08/REPORT.md`. GitHub Actions records delivery for that revision.

## Implementation

Final responsive checks widened the name area at the app’s Extra Large setting and placed the upcoming date above its caption at enlarged type. The application follows the selected theme when choosing system bar ink. The official splash artwork uses a measured smaller optical inset. Home uses open date, mood and companion groups. Redundant portrait and counter helpers were removed. The Android permission check, API-qualified bar attribute and three lifecycle-keyed Compose loads resolved the lint errors found during review.

## Native review

Reviewed the frontispiece with two photos and one missing photo, dark Home and Us with long names, the important date at 200% type, both startup drawable variants, both Welcome compositions, permissions and cropping, and recovery messages. The date refresh and compact Yuki label regressions passed on rerun. The two Us names no longer split midword in the 360 dp Extra Large capture. Resource previews show the compiled mark. Android emulator captures are published by the delivery job.

- [Native startup resources](evidence/native-startup-resources.jpg)
- [Paired portraits and large type](evidence/paired-portraits-and-large-type.jpg)
- [Recovery and confirmation](evidence/recovery-and-confirmation.jpg)
- [Setup permissions](evidence/setup-permissions.jpg)

## Verification

`./gradlew :app:testDebugUnitTest :app:assembleDebug` passed. JUnit reported 261 tests, 0 failures, 0 errors and 0 skipped. The local debug APK was 27,778,524 bytes. The same run passed 261 release unit tests with zero failures or skips, built the debug instrumentation APK and ran Android lint with zero errors and 23 warnings. The reminder test fixture grants the API 34 permission before checking opt-in delivery. The tests still exercise denial, an early clock, exactly-once posting and the notification route. The paired content contrast checks require at least 4.5:1 in both themes.

## Changed files

- M · app/src/main/java/com/twohearts/app/MainActivity.kt
- M · app/src/main/java/com/twohearts/app/services/notification/ReminderScheduler.kt
- M · app/src/main/java/com/twohearts/app/ui/components/CouplePortrait.kt
- M · app/src/main/java/com/twohearts/app/ui/components/NotificationPermissionControl.kt
- M · app/src/main/java/com/twohearts/app/ui/components/SurfaceCard.kt
- M · app/src/main/java/com/twohearts/app/ui/navigation/AppRouter.kt
- M · app/src/main/java/com/twohearts/app/ui/navigation/BottomNav.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/home/HomeScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/importantdates/ImportantDatesScreen.kt
- D · app/src/main/java/com/twohearts/app/ui/screens/shared/CouplePair.kt
- D · app/src/main/java/com/twohearts/app/ui/screens/shared/RelationshipCounter.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/vault/AddVaultContent.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/yuki/YukiPortrait.kt
- M · app/src/main/res/drawable/print_camera.xml
- M · app/src/main/res/drawable/print_letters.xml
- M · app/src/main/res/drawable/print_places.xml
- M · app/src/main/res/drawable/print_timeline.xml
- M · app/src/main/res/drawable/twohearts_launch_mark.xml
- M · app/src/main/res/values-v31/themes.xml
- M · app/src/main/res/values/themes.xml
- M · app/src/test/java/com/twohearts/app/TransformationBrandingTest.kt
- M · app/src/test/java/com/twohearts/app/TransformationProductAuditTest.kt
- M · app/src/test/java/com/twohearts/app/TransformationReminderDeliveryTest.kt
- A · app/src/main/res/values-v27/themes.xml

## Continuation

Use the exact-SHA workflow receipt for emulator and public artifact verification. See FINAL-AUDIT.md for the application-wide report and coverage. Physical device, TalkBack and frame pacing require separate evidence.
