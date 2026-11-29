# TwoHearts visual reinvention audit

The redesign started at `036ddfd75544ae99db9a7ef393352b0d436b4055`. The earlier app had a four-item dock with Us in the second position, small initials around a generic heart, floral overlays, an enlarged raster startup mark and similar boxed sections across unrelated features. The new direction uses a shared photo annual with distinct treatments for collection, diary, date, utility and companion screens. [Baseline and evidence](Phase-00/REPORT.md) · [Creative direction](CREATIVE-DIRECTION.md)

## Product and visual decisions

- **Brand and entry.** Burgundy anchors the cover, official mark and primary actions. Warm paper and deep blue ink give light and dark modes different depth. The startup drawable traces the official contour as a native vector. The original packaged mark on API 33 and 35 spanned roughly 504 pixels of a 1,080-pixel screen. The final correction adjusts the optical inset and retains the independent launch surface. The first Compose screen uses a bound cover with the official seal and a single Begin action. [Entry implementation](Phase-01/REPORT.md)
- **Home and navigation.** Both local photos or initials are mounted in the upper composition with the official logo between them. Wide layouts show the portraits in a pair and narrow enlarged layouts put each name beside its photo. Home leads with a date and the rest of the page uses open sections. The dock has Home, Notes, Us, Yuki and More. Daily overview and writing precede the central round Us seal. Direct care and the settings index follow it. The bar uses native selection, keyboard behavior and measured space above system navigation. [Navigation and portraits](Phase-02/REPORT.md)
- **Type, composition and interaction.** The bundled DM Serif Display introduces title and reading hierarchy. Inter supports instructions and controls, with a condensed Android face for enlarged dock labels. Hairline dividers organize content, while a trailing symbol identifies full-width primary actions. Settings use a regular index, writers get ruled fields, and destructive choices use explicit verbs and separated confirmation. Native ripple, short tab color transitions, and existing reduced-motion handling govern feedback. The design uses no persistent decorative animation. [Shared foundation](Phase-03/REPORT.md)
- **Collections, agendas and personal records.** Memories and Places lead with media, Notes puts the title and letter text first, and Timeline groups moments along a day gutter. Important Dates and Period use day leaves. Reminders and Notifications give scheduling information its own position. Mood uses open choices, with a rule and radio semantics for selection. Logged and projected period dates have different markers. [Collections](Phase-04/REPORT.md) · [Dates and journals](Phase-05/REPORT.md)
- **Privacy and special states.** Search and Settings adopt readable typographic lists. Storage uses actual local metrics. App Lock places the masked PIN field under the brand seal. Vault uses a sealed folio illustration, separate private actions and explicit consent for exporting. Shared status messages have symbols and a leading rule. Confirmation sheets retain the modal window, accessible title, and reachable Cancel and confirm controls. [Privacy and utilities](Phase-06/REPORT.md) · [Recovery states](Phase-08/evidence/recovery-and-confirmation.jpg)
- **Yuki and art.** The orange tabby and its registered pose frames sit in a daylight or evening alcove. Named care controls and a keepsakes drawer provide access to controls and progress. The existing idle and care controller continues using its pause, resume and reduced-motion rules. Original collection artwork and locally bundled fonts preserve offline operation. The old floral assets remain in the historical archive. [Yuki](Phase-07/REPORT.md) · [Asset sources and licenses](ASSET-PROVENANCE.md)

## Regression and accessibility review

The route inventory includes entry, personalization, every collection/list/editor/reader, dated organizers, utility screens, locked and unlocked paths, Yuki and the historical game redirects. The illustrations and native renders use synthetic fixture records. Room, DataStore, repositories and existing schema migrations continue to handle persistence. Android API 33 and later now check notification permission immediately before delivery. The API 27 theme overlay sets the light navigation-bar attribute where Android supports it. Android continues to own system selection and permission prompts. The test suite covers data round trips, private storage, startup, back-stack restoration, scheduling, media error states, picker cancellation and Yuki lifecycle decisions. [Route and component coverage](VISUAL-COVERAGE-CHECKLIST.md)

Reviewed representative standard and 320/360 dp phone scenes in both appearances and at enlarged text. Tests cover navigation order, readable text and action contrast, semantics, 48 dp controls, and scrollable forms and overlays. The app follows its persisted appearance when choosing system bar ink. Fonts and images are bundled, vector illustrations avoid runtime network loads, the dock’s font family is shared, and Yuki uses the existing cached atlas. [Onboarding permissions and crop](Phase-08/evidence/setup-permissions.jpg)

## Package and runtime evidence

The published audit commit is discoverable with `git log --diff-filter=A --format=%H -- VISUAL-REINVENTION/FINAL-AUDIT.md`. The existing Build Android APK workflow emits a receipt with its source SHA, artifact ID, ZIP and APK checksums, classifier, and signer fingerprint after the three Android runtime checks match the candidate APK. Use the receipt for that exact commit. [Build Android APK](https://github.com/https10011/2HEARTS2/actions/workflows/build-android.yml)

The baseline hosted APK was 27,812,928 bytes. The baseline API 33 emulator reported 3,433 ms for one fresh cold start and 1,738 ms for one returning cold start. Compare against the corresponding final receipt and emulator samples. Startup timing is sensitive to emulator load. Emulator frame dumps and deterministic native frames do not provide reliable TECNO frame pacing or battery measurements. Physical TECNO validation, TalkBack operation on hardware, and hardware smoothness remain device checks. [Baseline](Phase-00/REPORT.md)

The first lint pass identified the permission and API-qualified theme cases and flagged three Compose producers that assign on dispatcher return. The corrected implementation makes those loads lifecycle-keyed effects. The remaining lint warnings include dependency updates, the platform EXIF implementation and launcher monochrome treatment. [Technical audit](Phase-08/REPORT.md)

## Checkpoints

| Phase | Change | Source checkpoint | Hosted delivery |
|---|---|---|---|
| 00 | Baseline, coverage and creative direction | `b03ffde` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46099073400) |
| 01 | Official vector and Welcome cover | `e03bc2a` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46107166217) |
| 02 | Home portraits and five-tab dock | `67d10c1` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46107926868) |
| 03 | Onboarding, Us and More | `65a547d` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46216698524) |
| 04 | Collections and forms | `c4a0c40` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46217069399) |
| 05 | Dates, reminders, notifications and journals | `82fe0dc` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46217506884) |
| 06 | Utilities, App Lock and Vault | `6ba3c36` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46217879394) |
| 07 | Yuki’s room and care | `5a47df7` | [Passed](https://github.com/https10011/2HEARTS2/actions/runs/46218311565) |
| 08 | App-wide review and release verification | Commit adding this audit | Receipt keyed to the source SHA |

[Roadmap](TWOHEARTS-MASTER-VISUAL-REINVENTION-ROADMAP.md) · [Current status](CURRENT-STATUS.md) · [Continuation](CONTINUATION-HANDOFF.md)
