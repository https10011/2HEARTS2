# Phase 04 · Collections, readers and forms

Starting revision `65a547d8285938883d91ce43634cc9ab94e281a6`. Find the published implementation with `git log --diff-filter=A --format=%H -- VISUAL-REINVENTION/Phase-04/REPORT.md`. GitHub Actions records delivery for that revision.

## Implementation

Memories opens on the photograph with date and caption attached to the image. Notes uses a correspondence index and generous reading area. Timeline uses a day gutter with month breaks. Places gives the photograph and location caption room. Cameras, letters, timelines and maps each have an original empty-state illustration. Ruled text fields carry focus and error color through the shared editors.

## Native review

Reviewed empty collections at 320 dp and 200% type, along with the gallery, dark media reader, narrow memory form, note index and long reader, timeline and places. The illustrated first-use scenes render complete creation actions on the short viewport. The memory editor scrolls to attachments and save.

- [Collections](evidence/collections.jpg)
- [First use](evidence/first-use.jpg)

## Verification

`./gradlew :app:testDebugUnitTest :app:assembleDebug` passed. JUnit reported 260 tests, 0 failures, 0 errors and 0 skipped. The local debug APK was 27,778,450 bytes. The added native test verifies all four first-use creation callbacks. Existing gallery, unavailable video, note filtering, timeline date fallback, place filtering and restored attachment suites still pass.

## Changed files

- M · app/src/main/java/com/twohearts/app/ui/components/EmptyState.kt
- M · app/src/main/java/com/twohearts/app/ui/components/Input.kt
- M · app/src/main/java/com/twohearts/app/ui/components/RecordReadingLayout.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/memories/MemoriesHome.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/memories/MemoryDetail.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/memories/MemoryMedia.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/notes/NotesHome.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/places/PlacesHome.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/timeline/TimelineHome.kt
- M · app/src/test/java/com/twohearts/app/TransformationJournalUiTest.kt
- A · app/src/main/res/drawable/print_camera.xml
- A · app/src/main/res/drawable/print_letters.xml
- A · app/src/main/res/drawable/print_places.xml
- A · app/src/main/res/drawable/print_timeline.xml

## Continuation

Next implement Phase 05 for reminders, notifications, important dates, mood and period. Physical device, TalkBack and frame pacing require separate evidence.
