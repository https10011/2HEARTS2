# Application inventory and ownership

This preparation audit used active navigation registrations, onboarding state, screen and component source, manifest and existing evidence. It is a source baseline. Phase 0 must enumerate live reachable behavior on the actual starting SHA and update this inventory and the [state checklist](MASTER-VISUAL-COVERAGE-CHECKLIST.md) when they diverge. Treat older redesigned screens and creative proposals as history.

## Navigation and lifecycle ownership

- The root entry uses launcher/adaptive icon and API-dependent splash resources, then `MainActivity` bootstraps persisted appearance and services. First entry can wait, fail/retry or resume. It gates the router through seven ordered onboarding states and a returning-user lock gate. Lock/relock, process death, activity/notification start, appearance and edge-to-edge belong in the audit.
- The Compose registration audit found **49 active leaf destinations** (43 in `AppRouter.kt`, six in `PeriodRoutes.kt`), **11 legacy game aliases** in `NavigationActions.kt`, and **seven onboarding steps** in `OnboardingState.kt`. Onboarding constants name steps, separate from the shell graph. Capabilities is a persisted step even though no corresponding constant is declared. No standalone generic calendar appears in the graph. Important Dates and Period Calendar cover the current calendar experiences; reminders currently use an optional typed 24-hour time field. Audit a future custom time picker only if needed and within the existing scheduling contract. [Route constants](../../app/src/main/java/com/twohearts/app/ui/navigation/RoutePath.kt)
- Search links Notes, Memories, Timeline, Places and Reminders using encoded record IDs. Notification entry opens the local center and navigates to the target from there. All eleven old game paths replace themselves with Yuki. Keep backward-compatible route strings and test the concrete behavior rather than infer it from constants.
- The existing shell distinguishes roots, editors, media views, security and other routes through navigation policy, IME and back stack. Phase 3 supersedes the visual dock configuration only as required by the [Sill navigation spec](../Design/NAVIGATION-SPECIFICATION.md).

## Active app routes

Braces denote registered Compose argument patterns. Each ID maps to the implementation stage and state proof in the master checklist.

| Routes | Screen owner | Coverage ID |
| --- | --- | --- |
| `/app/home`, `/app/us`, `/app/more` | HomeScreen, UsScreen, MoreScreen | A06–A08 |
| `/app/notifications`, `/app/search` | NotificationCenterScreen, SearchScreen | A19, A20 |
| `/app/notes`, `/app/notes/add`, `/app/notes/{noteId}`, `/app/notes/{noteId}/edit` | NotesHome, NoteEditor, NoteDetail | A11 |
| `/app/memories`, `/app/memories/add`, `/app/memories/{memoryId}`, `/app/memories/{memoryId}/edit` | MemoriesHome, AddMemory, MemoryDetail | A09, A10 |
| `/app/timeline`, `/app/timeline/add`, `/app/timeline/{eventId}`, `/app/timeline/{eventId}/edit` | TimelineHome, AddEvent, EventDetail | A12 |
| `/app/reminders`, `/app/reminders/add`, `/app/reminders/{reminderId}`, `/app/reminders/{reminderId}/edit` | RemindersHome, CreateReminder, ReminderDetail | A15 |
| `/app/places`, `/app/places/add`, `/app/places/{placeId}`, `/app/places/{placeId}/edit` | PlacesHome, CreatePlace, PlaceDetail, PlaceCategory | A13 |
| `/app/mood`, `/app/mood/add`, `/app/mood/history`, `/app/mood/{entryId}/edit` | MoodHome, MoodEntry, MoodHistory | A16 |
| `/app/period`, `/app/period/log`, `/app/period/calendar`, `/app/period/history`, `/app/period/settings`, `/app/period/{entryId}/edit` | PeriodHome, LogPeriod, PeriodCalendarScreen, PeriodHistoryScreen, PeriodSettingsScreen | A17 |
| `/app/vault`, `/app/vault/add`, `/app/vault/content/{contentId}` | VaultHome, AddVaultContent, VaultContentViewer | A24 |
| `/app/yuki` | YukiScreen, room, portrait, actions, wardrobe and keepsakes | A25 |
| `/app/settings`, `/app/settings/profile`, `/app/settings/relationship`, `/app/settings/appearance`, `/app/settings/notifications`, `/app/settings/security`, `/app/settings/storage`, `/app/settings/import`, `/app/about` | Settings index, profile, relationship, appearance, notification, security, storage, import/export, About | A18, A21–A23 |
| `/app/us/important-dates` | ImportantDatesScreen and in-place editor | A14 |

Source: [AppRouter](../../app/src/main/java/com/twohearts/app/ui/navigation/AppRouter.kt) · [PeriodRoutes](../../app/src/main/java/com/twohearts/app/ui/navigation/PeriodRoutes.kt) · [NavigationActions](../../app/src/main/java/com/twohearts/app/ui/navigation/NavigationActions.kt)

Compatibility aliases: `/app/games` plus `memory-match`, `word-scramble`, `couple-trivia`, `who-knows-who-better`, `would-you-rather`, `this-or-that`, `guess-my-answer`, `casual-trivia`, `riddle-room`, and `results` under `/app/games/`. Coverage A26. Preserve redirection to Yuki without adding an archived game catalog.

Entry and gates (A01–A05): FRESH/Welcome, OWNER/Profile Setup, RELATIONSHIP, PERSONALIZATION, CAPABILITIES, APP_LOCK, COMPLETE, including Back and draft resume; returning-user `AppLockGate` outside the normal app shell. [Onboarding state](../../app/src/main/java/com/twohearts/app/ui/onboarding/OnboardingState.kt) · [Flow](../../app/src/main/java/com/twohearts/app/ui/onboarding/OnboardingFlow.kt)

## Component and overlay ownership

| Owner | Reachable components and overlays | Proof associations |
| --- | --- | --- |
| App shell and presentation primitives | AppShell, BottomNav, ShellLayout/Surfaces, transitions, ShellSearchAction; BrandLogo, CouplePortrait, ProfileAvatar, ThHeader, ThTopBar, ThIcons, ThDivider, ThSurfaceCard and section headers, utility groups/page | A05–A09, A20–A22, A29. Ensure inline actions, selection, title overflow, insets and keyboard. Inspect actual owners before reusing Screen or Aliases helpers. |
| Buttons and fields | ThButton, ThQuietButton, ThIconButton, ThInput, ThChoiceChip, ThSectionTabs, ThSwitch, RecordEditorLayout, RecordReadingLayout, DateLeaf | A10–A18, A21–A24, A28–A29. Include pressed/focused/disabled/checked, form scroll and errors. |
| App-owned modal and pickers | ThModal, ThConfirmDialog, ThDatePicker and sheet, RecurrencePicker, ProfilePhotoEditor/crop/slider, PlaceCategorySheet, NoteCategoryPicker where reached, Important Dates editor, Security PIN edit, onboarding commit retry sheet, Yuki keepsakes and wardrobe | A03–A04, A10–A18, A21–A25, A28. Include scroll, IME, focus, outside-tap policy, cancel, and state restoration. |
| Record/media actions | Memory edit/replacement/media removal, photo and video media preview, Vault add/document/video preview/save-out warnings/deletion, destructive confirmations in Notes/Timeline/Places/Dates/Reminders/Mood/Period, invalid record recovery, storage cache/reset and transfer review | A09–A17, A22–A24, A28. Preserve contained disclosure, use fake inputs, and test save/cancel/missing cases. |
| Transient feedback | ThLoadingState, ThEmptyState, ThStatusBanner, ToastProvider/FeedbackBanner, retry/confirmation UI, validation and busy states, permitted success/celebration such as onboarding completion and Yuki progress | A01–A04, A10–A25, A29. Keep progress announcements and reduced-motion alternatives. |
| Android-owned handoffs | Adaptive launcher masks and system splash; status/gesture/3-button bars and IME, photo picker and multi-select, OpenDocument/CreateDocument, Android notification consent and Settings, Android notification tray, platform media rendering | A01, A05 and A27. Validate appropriate lifecycle and neutral/system visuals where the OS chooses them. Preserve app review before any disclosure. |

[Current components](../../app/src/main/java/com/twohearts/app/ui/components) · [Current screens](../../app/src/main/java/com/twohearts/app/ui/screens) · [Manifest](../../app/src/main/AndroidManifest.xml). Inspect direct Compose widgets, service callbacks, failure branches and feature-specific overlays as well as shared aliases. Rare state discovery updates the coverage checklist.

## User journeys and contracts

| Journey | Verify continuation, recovery and data implications |
| --- | --- |
| Fresh install through setup to Home; returning, process-recreated and locked starts | Splash and cold/warm startup, bootstrap failure/retry, prior setup draft and photos, skip and permission return, wrong/correct PIN, background/relock, full reset behavior with synthetic data only. |
| Home/dock → Us/More → feature; search or notification → record | All five roots, scroll/tab restore, correct selected/Back state, IDs and deleted records, lock gate, legacy aliases, keyboard and system navigation. |
| Create/edit/read/delete memory, note, event, place or private item | Data survives re-entry and restart, media linking and cleanup, denied/canceled picker, upright crops, missing files/invalid record, export warning, video lifecycle, disabled state while writing. |
| Dates, reminders, mood and period | Dates recur across timezone/day boundary, invalid range/time, notification opt-out and platform delivery, schedule and completion toggles, history and calendar grouped states, privacy-aware presentation. |
| Profile, relationship and preferences | Change names/portraits, reflow, local and system appearance, motion/text scaling and notification permission returns, persist without wiping progress. |
| Yuki care and keepsakes | Find via current or compatibility routes and future discoverable entry, care refusal, sleep/idle/play, wardrobe, unlock progress, background/resume, reduced motion and restored care state. |
| Storage and transfer | Existing import/export handles **Notes and Reminders** JSON; retain partial/invalid handling, preview, cancel, and warning that an exported file is readable. Separate Vault save-out guard and cache/reset. Android automatic backup is disabled, and broader backup/restore scope is not assumed. |
