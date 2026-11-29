# Visual coverage checklist

Source root is app/src/main/java/com/twohearts/app/ui. Status **A** means inventoried at baseline. **I** means implementation exists, **T** tests passed, **V** named renders inspected, and **C** accepted across all applicable checks. Each open row requires default, empty/partial/populated, loading, failure/retry, pressed/focused/selected/disabled, light/dark, narrow/standard, 200% type, semantics and functional review where applicable. Record inapplicable states with a reason. A baseline image does not close a redesign row.

| Phase | Experience | Source | States and interactions | Design treatment | Implementation / verification |
|---|---|---|---|---|---|
| 01 | Startup | MainActivity | System splash → bootstrap / retry → first destination | Dedicated vector field; hydrate settings without a delay | T/V · Phase-01/evidence and Phase-08/evidence |
| 01 | Welcome | onboarding/WelcomeScreen | Fresh / resumed / large type | Book cover and a single Begin action | T/V · Phase-01/evidence and Phase-08/evidence |
| 03 | Setup | onboarding | Owner, partner, relationship date, personalization, capabilities, PIN, completion, draft restore | Page by page inscription, inline validation, optional photo and skip | I/T · inspected samples in Phase-03/evidence |
| 02 | Shell | navigation | Five roots, system Back, keyboard, notifications, search, long-label and selected state | Flush dock with a round center seal and measured safe area | I/T · inspected samples in Phase-02/evidence |
| 02 | Home | screens/home | Missing / one / two portraits, long names, upcoming, notes, mood, Yuki | Portrait frontispiece and timely actions | I/T · inspected samples in Phase-02/evidence |
| 03 | Us | screens/us | First visit, dated, populated, missing records and feature links | Relationship contents with date gutter and grouped chapter links | I/T · inspected samples in Phase-03/evidence |
| 03 | More | screens/more | Search, notification, settings and feature entry points | Scannable functional index | I/T · inspected samples in Phase-03/evidence |
| 04 | Memories | screens/memories | Gallery, text only, detail, add, edit, photo / video preview, delete, failed media | Contact sheet, captioned photo plate and media-first editor | I/T · inspected samples in Phase-04/evidence |
| 04 | Notes | screens/notes | List, favorite/shared/category, search, add/edit, reader, delete, missing | Letter index, writing surface and quiet reader | I/T · inspected samples in Phase-04/evidence |
| 04 | Timeline | screens/timeline | Month groups, empty, add/edit/detail, unknown date, deletion | Date gutter with a continuous chronology | I/T · inspected samples in Phase-04/evidence |
| 04 | Places | screens/places | Category selector, new/edit/detail, missing photo, delete | Travel folio, local photo and location caption | I/T · inspected samples in Phase-04/evidence |
| 05 | Important dates | screens/importantdates | Upcoming, repeat, add/edit, date picker, deletion, empty | Calendar leaf and subsequent entries | I/T · inspected samples in Phase-05/evidence |
| 05 | Reminders | screens/reminders | Pending/completed, overdue, detail, editor, repeat, opt out, delete | Agenda with due column, explicit completion action | I/T · inspected samples in Phase-05/evidence |
| 05 | Notifications | screens/notifications | Read/unread, empty, clear, open target, settings | Grouped delivery log with accessible status | I/T · inspected samples in Phase-05/evidence |
| 05 | Mood | screens/mood | Quick check-in, choices, edit, private note, history, remove | Emotion chooser and dated journal | I/T · inspected samples in Phase-05/evidence |
| 05 | Period | screens/period | Home, calendar estimated/logged, history, new/edit, settings, invalid range | Calendar first with native accessible day cells | I/T · inspected samples in Phase-05/evidence |
| 06 | Search | screens/search | Idle, loading, empty query, no hit, results, failure, clear | Search field plus grouped results | I/T · inspected samples in Phase-06/evidence |
| 06 | Preferences | screens/settings | Index, profile/partner photo, birthday, relationship date, appearance, permissions, busy/error | Personal details and live appearance specimen | I/T · inspected samples in Phase-06/evidence |
| 06 | Data transfer | screens/settings | Storage, counts, remove temp, erase, import preview, invalid/partial file, export cancelled/saved | Explicit file summary and distinct danger region | I/T · inspected samples in Phase-06/evidence |
| 06 | About | screens/about | Version, local privacy and credits | Colophon with official mark | I/T · inspected samples in Phase-06/evidence |
| 06 | Security | screens/security | Locked, rejected PIN, enable/change/disable, cancel, reopening | Single-focus private access prompt | I/T · inspected samples in Phase-06/evidence |
| 06 | Vault | screens/vault | List, add, note/photo/video/document, preview, export warning, deletion, missing file | Private archive with explicit reveal/save controls | I/T · inspected samples in Phase-06/evidence |
| 07 | Yuki | screens/yuki | Loading/retry, room, idle, play, sleep, feed, drink, pet, accessory, toy, refusal, background | Room fills stage, care controls at its foot and keepsake drawer | I/T · inspected samples in Phase-07/evidence |
| 06 | Shared states | components | Date picker, crop, sheets, confirmation, toast, banner, fields, switch, tabs, video, loading, invalid record | Contextual action hierarchy, safe scrolling, clear recovery | I/T · inspected samples in Phase-06/evidence |

## Route-level ledger

AppRouter and PeriodRoutes bind these destinations. The onboarding paths name flow steps. Capabilities is an additional persisted onboarding step. Eleven /app/games aliases redirect to Yuki and require navigation regression checks. Source names below identify screen implementations within each family.

| Destination | Implementation | Status and evidence |
|---|---|---|
| `/onboarding/welcome` | OnboardingFlow / WelcomeScreen | T/V · Phase-01/evidence and Phase-08/evidence |
| `/onboarding/profile` | OnboardingFlow / ProfileSetupScreen | I/T · Phase-03/REPORT.md |
| `/onboarding/relationship` | OnboardingFlow / RelationshipSetupScreen | I/T · Phase-03/REPORT.md |
| `/onboarding/personalization` | OnboardingFlow / PersonalizationSetupScreen | I/T · Phase-03/REPORT.md |
| `/onboarding/app-lock` | OnboardingFlow / AppLockSetupScreen | I/T · Phase-03/REPORT.md |
| `/onboarding/complete` | OnboardingFlow / SetupCompleteScreen | I/T · Phase-03/REPORT.md |
| `/app/home` | HomeScreen | I/T · Phase-02/REPORT.md |
| `/app/us` | UsScreen | I/T · Phase-03/REPORT.md |
| `/app/more` | MoreScreen | I/T · Phase-03/REPORT.md |
| `/app/notifications` | NotificationCenterScreen | I/T · Phase-05/REPORT.md |
| `/app/search` | SearchScreen | I/T · Phase-06/REPORT.md |
| `/app/notes` | NotesHome NoteEditor NoteDetail | I/T · Phase-04/REPORT.md |
| `/app/notes/add` | NotesHome NoteEditor NoteDetail | I/T · Phase-04/REPORT.md |
| `/app/notes/:noteId/edit` | NotesHome NoteEditor NoteDetail | I/T · Phase-04/REPORT.md |
| `/app/notes/:noteId` | NotesHome NoteEditor NoteDetail | I/T · Phase-04/REPORT.md |
| `/app/memories` | MemoriesHome AddMemory MemoryDetail | I/T · Phase-04/REPORT.md |
| `/app/memories/add` | MemoriesHome AddMemory MemoryDetail | I/T · Phase-04/REPORT.md |
| `/app/memories/:memoryId/edit` | MemoriesHome AddMemory MemoryDetail | I/T · Phase-04/REPORT.md |
| `/app/memories/:memoryId` | MemoriesHome AddMemory MemoryDetail | I/T · Phase-04/REPORT.md |
| `/app/timeline` | TimelineHome AddEvent EventDetail | I/T · Phase-04/REPORT.md |
| `/app/timeline/add` | TimelineHome AddEvent EventDetail | I/T · Phase-04/REPORT.md |
| `/app/timeline/:eventId/edit` | TimelineHome AddEvent EventDetail | I/T · Phase-04/REPORT.md |
| `/app/timeline/:eventId` | TimelineHome AddEvent EventDetail | I/T · Phase-04/REPORT.md |
| `/app/reminders` | RemindersHome CreateReminder ReminderDetail | I/T · Phase-05/REPORT.md |
| `/app/reminders/add` | RemindersHome CreateReminder ReminderDetail | I/T · Phase-05/REPORT.md |
| `/app/reminders/:reminderId/edit` | RemindersHome CreateReminder ReminderDetail | I/T · Phase-05/REPORT.md |
| `/app/reminders/:reminderId` | RemindersHome CreateReminder ReminderDetail | I/T · Phase-05/REPORT.md |
| `/app/places` | PlacesHome CreatePlace PlaceDetail | I/T · Phase-04/REPORT.md |
| `/app/places/add` | PlacesHome CreatePlace PlaceDetail | I/T · Phase-04/REPORT.md |
| `/app/places/:placeId/edit` | PlacesHome CreatePlace PlaceDetail | I/T · Phase-04/REPORT.md |
| `/app/places/:placeId` | PlacesHome CreatePlace PlaceDetail | I/T · Phase-04/REPORT.md |
| `/app/mood` | MoodHome MoodEntry MoodHistory | I/T · Phase-05/REPORT.md |
| `/app/mood/add` | MoodHome MoodEntry MoodHistory | I/T · Phase-05/REPORT.md |
| `/app/mood/:entryId/edit` | MoodHome MoodEntry MoodHistory | I/T · Phase-05/REPORT.md |
| `/app/mood/history` | MoodHome MoodEntry MoodHistory | I/T · Phase-05/REPORT.md |
| `/app/period` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/period/log` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/period/:entryId/edit` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/period/calendar` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/period/history` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/period/settings` | PeriodHome LogPeriod PeriodCalendarScreen PeriodHistoryScreen PeriodSettingsScreen | I/T · Phase-05/REPORT.md |
| `/app/vault` | VaultHome AddVaultContent VaultContentViewer | I/T · Phase-06/REPORT.md |
| `/app/vault/add` | VaultHome AddVaultContent VaultContentViewer | I/T · Phase-06/REPORT.md |
| `/app/vault/content/:contentId` | VaultHome AddVaultContent VaultContentViewer | I/T · Phase-06/REPORT.md |
| `/app/yuki` | YukiScreen | I/T · Phase-07/REPORT.md |
| `/app/games` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/memory-match` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/word-scramble` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/couple-trivia` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/who-knows-who-better` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/would-you-rather` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/this-or-that` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/guess-my-answer` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/casual-trivia` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/riddle-room` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/games/results` | NavigationActions → Yuki | Redirect tested to Yuki · Phase-07/REPORT.md |
| `/app/settings` | SettingsHomeScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/profile` | ProfileSettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/relationship` | RelationshipSettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/appearance` | AppearanceSettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/notifications` | NotificationSettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/security` | SecuritySettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/storage` | StorageSettingsScreen | I/T · Phase-06/REPORT.md |
| `/app/settings/import` | ImportScreen | I/T · Phase-06/REPORT.md |
| `/app/about` | AboutScreen | I/T · Phase-06/REPORT.md |
| `/app/us/important-dates` | ImportantDatesScreen | I/T · Phase-05/REPORT.md |
| Onboarding capabilities step | CapabilitiesSetupScreen | Shared layout and functional tests · Phase-03/REPORT.md |
| Returning-user PIN gate | AppLockGate | I/T · Phase-06/REPORT.md |

## Shared components and overlay owners

Each entry lists the actual component functions to check in their callers. Interactive controls require a touch, focus, disabled, busy and recovery pass as applicable.

| Source file | UI functions | Status |
|---|---|---|
| Aliases.kt | Header, EmptyState, Input, Card, ConfirmDialog, TextThButton | Reviewed through its current header, input and confirmation callers |
| BrandLogo.kt | BrandLogo | I/T · Phase-02/REPORT.md |
| Button.kt | ThButton, ThQuietButton | I/T · Phase-03/REPORT.md |
| ChoiceChip.kt | ThChoiceChip | Inspected appearance and category choices |
| ConfirmDialog.kt | ThConfirmDialog | I/T · Phase-06/REPORT.md |
| CouplePortrait.kt | CouplePortrait, PortraitColumn, PortraitRow, PortraitAvatar, PortraitName | I/T · Phase-02/REPORT.md |
| DatePicker.kt | ThDatePicker, DatePickerSheet, PickerColumn, ThDateValue | I/T · Phase-06/REPORT.md |
| Divider.kt | ThDivider | Inspected throughout the revised index and record pages |
| EmptyState.kt | ThEmptyState | I/T · Phase-04/REPORT.md |
| Header.kt | ThHeader, HeaderSlot | I/T · Phase-03/REPORT.md |
| IconButton.kt | ThIconButton | Inspected editing, search, calendar and return actions |
| Input.kt | ThInput | I/T · Phase-04/REPORT.md |
| LoadingState.kt | ThLoadingState | I/T · Phase-06/REPORT.md |
| Modal.kt | ThModal | I/T · Phase-06/REPORT.md |
| NotificationPermissionControl.kt | rememberNotificationPermissionControl | I/T · Phase-06/REPORT.md |
| ProfileAvatar.kt | ProfileAvatar | I/T · Phase-02/REPORT.md |
| ProfilePhotoEditor.kt | profilePhotoBackAction, ProfilePhotoEditor, ProfilePhotoCropSheet, ProfilePhotoCropContent, CropSlider | I/T · Phase-06/REPORT.md |
| RecordEditorLayout.kt | RecordEditorLayout | I/T · Phase-06/REPORT.md |
| RecordReadingLayout.kt | RecordReadingLayout | I/T · Phase-04/REPORT.md |
| RecurrencePicker.kt | RecurrencePicker | I/T · Phase-06/REPORT.md |
| Screen.kt | ThScreen | Inactive helper with no production or test callers |
| ScreenTopBar.kt | ThTopBarBackAction, ThTopBar | I/T · Phase-06/REPORT.md |
| SectionTabs.kt | ThSectionTabs | I/T · Phase-05/REPORT.md |
| StatusBanner.kt | ThStatusBanner | I/T · Phase-06/REPORT.md |
| SurfaceCard.kt | ThSurfaceCard, ThSectionHeader, ThEyebrow | Reviewed the remaining uses and theme contrast tests |
| Switch.kt | ThSwitch | Inspected reminder scheduling and accessibility labels |
| Toast.kt | ToastProvider, FeedbackBanner, useToast | Reviewed shell, reminder and editor feedback paths |
| UtilityIndex.kt | UtilityGroup, UtilityItem, UtilityPage | I/T · Phase-06/REPORT.md |
| VideoPreviewDialog.kt | VideoPreviewDialog, VideoPreviewDialog | I/T · Phase-06/REPORT.md |

## Evidence and performance

Baseline evidence is in Phase-00/evidence and the baseline report. Attach revised screenshots and commit references to each accepted group. Measure decoded media and visible room lifecycle for photo/video and Yuki. Check long-list scroll and update latency for lists. Measure cold/warm entry and packaged size across the whole application. Track handset-only checks separately.
