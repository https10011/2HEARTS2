# Phase 06 · Settings, privacy and utility screens

Starting revision `82fe0dcaddb7487d9c1c644301fff6849b9a3007`. Find the published implementation with `git log --diff-filter=A --format=%H -- VISUAL-REINVENTION/Phase-06/REPORT.md`. GitHub Actions records delivery for that revision.

## Implementation

Settings uses a ruled index. Profiles and system permissions put the information and action in reading order. Storage reports the media share of actual local usage. Search orders the result title ahead of its trailing feature icon. App Lock uses the official mark over a simple PIN page. Vault uses a sealed folio in its empty state. Modal dividers and status rules distinguish overlays and feedback without changing window ownership.

## Native review

Reviewed settings, large photo editing, appearance controls, denied notifications, search, storage, transfer review and About. For security reviewed the short PIN gate, PIN change, Vault list, editor and export. Confirmation remains scrollable with both buttons visible on the short, enlarged dark scene. While busy its disabled Cancel remains legible.

- [Security and vault](evidence/security-and-vault.jpg)
- [Settings and search](evidence/settings-and-search.jpg)

## Verification

`./gradlew :app:testDebugUnitTest :app:assembleDebug` passed. JUnit reported 260 tests, 0 failures, 0 errors and 0 skipped. The local debug APK was 27,778,524 bytes. Native tests cover locking and re-locking, creating and replacing PINs, private file routing, photo selection, search scope, JSON preview and invalid records, reset consent and busy confirmation semantics.

## Changed files

- M · app/src/main/java/com/twohearts/app/ui/components/Modal.kt
- M · app/src/main/java/com/twohearts/app/ui/components/StatusBanner.kt
- M · app/src/main/java/com/twohearts/app/ui/components/UtilityIndex.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/about/AboutScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/search/SearchScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/security/AppLockGate.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/security/SecuritySettingsScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/settings/AppearanceSettingsScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/settings/ImportScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/settings/NotificationSettingsScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/settings/ProfileSettingsScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/settings/StorageSettingsScreen.kt
- M · app/src/main/java/com/twohearts/app/ui/screens/vault/VaultHome.kt
- A · app/src/main/res/drawable/print_vault.xml

## Continuation

Next implement Phase 07 for Yuki’s room, care controls and keepsakes. Physical device, TalkBack and frame pacing require separate evidence.
