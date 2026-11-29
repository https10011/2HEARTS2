# Phase 07 · Yuki’s room and care

Starting revision `6ba3c3609a63d090073fa24d553a028aba8b89dd`. Find the published implementation with `git log --diff-filter=A --format=%H -- VISUAL-REINVENTION/Phase-07/REPORT.md`. GitHub Actions records delivery for that revision.

## Implementation

Yuki’s room frames the original orange-tabby animation in an illustrated alcove. It uses paper and warm clay by day and deep blue tones at night. Care actions have individual symbols, labels and large targets. They move from three columns to two with enlarged text. Keepsakes use the shared modal structure and keep unlock requirements next to the item.

## Native review

Reviewed the light room, dark room at 200% type, clothing and toys, a resumed nap, wake and keepsake states. Inspected canvas frames from idle, feeding, drinking, play, grooming, sleep and wake. The motion sheet crops the blank test canvas below the scene. The dark short screen scrolls to the remaining controls.

- [Care and idle](evidence/care-and-idle.jpg)
- [Room and keepsakes](evidence/room-and-keepsakes.jpg)

## Verification

`./gradlew :app:testDebugUnitTest :app:assembleDebug` passed. JUnit reported 260 tests, 0 failures, 0 errors and 0 skipped. The local debug APK was 27,778,524 bytes. The tests exercise elapsed-time restoration, competing actions, persisted care, solo and accessible pet actions, background pause, reduced motion and saved accessory selection. Hardware frame pacing remains outside the native render harness.

## Changed files

- M · app/src/main/java/com/twohearts/app/ui/screens/yuki/YukiActions.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/yuki/YukiCharacter.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/yuki/YukiRoomDecor.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/yuki/YukiScreen.kt

## Continuation

Next implement Phase 08 and run the cross-app Android, accessibility and release checks. Physical device, TalkBack and frame pacing require separate evidence.
