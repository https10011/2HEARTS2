# Master visual coverage checklist

**Baseline status:** Every item below is source-audited for preparation and **pending native Sill implementation/verification**. Only A06, A07 and specified A09 states have approved original plates. Original reference, finalized expansion, precise shared spec, and platform-owned handoff are different reference kinds. Phase 0 reconciles the list against actual reachable behavior; Phase 5 pairs every expansion row with an actual approved-internal design or a sufficient state specification.

## Required state fields per entry

For each applicable variant record exposure and coverage ID, actual route/owner, reference path/hash, type of reference, phase, implemented commit, viewport/font/theme and fixture, visual/functional/accessibility/performance/privacy evidence, deviations and outcome. Keep separate states for audited, designed, implemented, visually verified, behaviorally verified, accepted, reopened, and blocked/unverified. Enumerate default, no/partial/full data, loading, no result/invalid result, error/retry, cancel and success; selected/pressed/disabled/focused and celebration where applicable; theme, text scale, compact/wide, RTL, insets, gestures and reduced motion. Mark inapplicable cases with reasons. See the [verification protocol](../Verification/VERIFICATION-PROTOCOL.md) for matrix and comparison rules.

| ID | Surface and state families to cover | Reference or required design | Native phase |
| --- | --- | --- | --- |
| A01 | Launcher/adaptive treatment, Android splash, bootstrap load, retry/failure, cold/warm/resumed and incoming alert | Platform boundaries + new splash/entry reference | 7 |
| A02 | Welcome, relationship date, personalization, capabilities explainer, complete, skip, resume, draft restore, commit retry | Distinct onboarding and welcome references, shared stage and error specs | 7 |
| A03 | Owner and partner names, profile create/edit, birth/date, photo add/remove/crop/stage/cancel/failure | New editor/crop references plus original portrait geometry; verify settings counterparts | 7, 11 |
| A04 | App Lock setup/skip, locked return, wrong PIN/retry, change/enable/disable, cancellation and privacy recovery | Separate onboarding gate and returning security references; shared PIN states | 7, 11 |
| A05 | Dock five positions, tabs, Chrome ownership, Back/up, keyboard and insets, route/selected restore, safe transitions, search/alert entries | Original anchor dock + route/state spec | 4, 6 |
| A06 | Home with two photos and with initials, one photo missing, long names, date/anniversary missing/present, contextual Yuki, exposed existing data/actions | Original [Home](../References/Approved-Sill/home.png) and [initials](../References/Approved-Sill/home-no-photos.png); shared variants and expansion below the anchor where necessary | 4, 6 |
| A07 | Us date and aperture, Places/Dates/Timeline routes, unknown date, sparse/dynamic relationship data, existing hub feature entries | Original [Us](../References/Approved-Sill/us.png) + expanded reachable states | 4, 6 |
| A08 | More destinations, Yuki discovery, alerts/search/settings, easy Back and long labels | New hub reference | 6 |
| A09 | Memories populated, empty, partial, text-only, large list, photo detail, missing record, bounded caption and dock | Original [populated](../References/Approved-Sill/memories.png), [empty](../References/Approved-Sill/empty-memories.png), [detail](../References/Approved-Sill/low-tide.png) + empty/missing variants | 4, 8 |
| A10 | Memories add/edit, attachment order and replacement, media selector return/cancel, photo/video preview, deletion, failed read/save | New editor/media artboards and shared interaction specs | 8 |
| A11 | Notes index, categories, search, reading, add/edit, delete, empty, long body, invalid/missing | New text-focused index, reader/editor and category states | 9 |
| A12 | Timeline groups, event date, image-independent reads, add/edit/detail, empty and missing, confirm delete | New chronology and editor/detail states | 9 |
| A13 | Places collection/category, missing photo, photo add/edit and cancel, place detail, remove and storage errors | New bounded photo collection, detail and editor plus category spec | 9 |
| A14 | Important Dates and milestones, upcoming/empty, add/edit modal, recurrence, invalid or missing, delete/confirm, day change | New date hierarchy, editor and date/recurrence reference | 10 |
| A15 | Reminders agenda and history states, detail, create/edit date/time and recurrence, late/done/toggle/delete, alerts enabled/disabled/denied | New agenda and form/detail, shared scheduler states | 10 |
| A16 | Mood state chooser, quick or full entry, private note, edit/delete, history and empty/error | New calm check-in and history references | 10 |
| A17 | Period home, log/edit, calendar logged/estimated/empty, history, preferences, invalid range, delete | New private calendar and input/reference states | 10 |
| A18 | Notification preferences, opt-in/out, permission denied and Settings return, offline scheduler states | New preferences reference + system handoff | 10, 11 |
| A19 | Notification center read/unread, blank, grouped, clear/open and missing destination | New notification inbox plus platform tray handoff | 10 |
| A20 | Search IME/idle, loading/error/no hits, results/open, clear/missing destination | New search reference and shared result/recovery states | 11 |
| A21 | Settings index, relationship and profile, system/light/dark appearance, text size/motion, About, status | New utility/appearance references and mode/state specs | 11 |
| A22 | Storage and private file counts, clear temp, erase confirmation, reset, progress/errors/canceled | New storage and dangerous-action confirmation | 11 |
| A23 | Import/export Notes/Reminders, document chooser, invalid/partial preview, cancel, write/save/success/error, reader disclosure | New transfer/review/status references and Android handoff | 11 |
| A24 | Vault list/empty/private, add note/media/document, missing/corrupt, viewing and video, export warning/save/cancel, delete | New Vault scenes and secure viewer/overlays | 11 |
| A25 | Yuki room/environment, loading/retry, idle/feed/drink/pet/play/sleep/refusal, motion pause/resume, toys, wardrobe, keepsakes and unlocked states | New room and meaningful care/overlay states, local sprite provenance | 12 |
| A26 | Eleven historical games → Yuki, Back without loops or lost state | Compatible route behavior and A25 destination | 6, 12 |
| A27 | Android system prompts, document and photo selection, tray, system bars, gesture/3-button, keyboard and relevant media surfaces | Platform-owned boundary and verified app handoffs, no fake system artboards | 7, 8, 10, 11, 14 |
| A28 | App dialogs, menu/sheet/popups/inline choice, crop, date, recurrence/time input, confirm, retry/edit, viewer and focus | Shared visual specs and distinct sensitive/dense overlays | 7–13 |
| A29 | Forms, input/key feedback, dividers/footers, pressed/focused/selected/busy/disabled/error/success states, meaningful celebration/reduced motion | State sheets and inspect through real screen owners | 6–13 |
| A30 | Full product journeys, appearance consistency, nav/overlay transitions, sensitive and other rare states, signed package, app upgrade | Complete comparison/accountability ledger, actual runtime proof | 14–16 |

See [route, component, and journey ledger](APPLICATION-INVENTORY.md) for source ownership. Any new feature or mode discovered at activation must receive an ID, reference requirement, implementation owner and evidence before acceptance. Keep no private data in this ledger or its proofs.
