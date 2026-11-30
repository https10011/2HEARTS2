# Sill master implementation roadmap

**Current authorization:** Preparation only. **All 17 implementation phases below are pending.** Phase 0 is the first executable phase after explicit owner activation. Run the [execution protocol](EXECUTION-PROTOCOL.md) at every checkpoint and keep the [coverage checklist](Inventory/MASTER-VISUAL-COVERAGE-CHECKLIST.md), [status](CURRENT-STATUS.md), and [handoff](CONTINUATION-HANDOFF.md) in sync.

## Shared requirements in every phase

Read the [directive](MASTER-DIRECTIVE.md), the listed inputs, and the previous relevant checkpoint. Preserve the [functional, privacy and native contracts](Implementation/NATIVE-REQUIREMENTS.md) and the [verification protocol](Verification/VERIFICATION-PROTOCOL.md). The [approved originals](References/REFERENCE-INDEX.md) govern anchor visuals; finalized expansions or shared specs govern their labeled surfaces. Record the phase's starting SHA, respective owners, in/out scope, creative and technical work, meaningful decisions and deviations, deliverables, coverage IDs, verification commands/results, evidence links and limitations in the [phase record](Phases/PHASE-RECORD-TEMPLATE.md).

Apply the phase's visual and functional gates plus responsive, accessibility, security, and performance checks where the changes touch them. Record a reason for inapplicability. Design-only outputs require inspected visual evidence and functional/state traceability via the source audit. App changes require actual native captures and functional evidence. Pending, inaccessible or failed work stays labeled and cannot be promoted from compilation or a planning artifact. Issue practical fallback checks, fix discrepancies, review diff, update linked records, commit, push, verify the remote commit and working tree, and proceed to the next phase. Phases with dependencies can revisit earlier work and document updated evidence. Review and integrate concurrent remote changes safely.

## Phase 0 — Activate and confirm the baseline

- **Inputs/dependency.** Explicit activation, preparation checkpoint, approval and hash manifests, [project context](PROJECT-CONTEXT.md), [source inventory](Inventory/APPLICATION-INVENTORY.md), [workflow](../.github/workflows/build-android.yml) and existing tests.
- **Work.** Fetch/configure verified branch, preserve uncommitted or unrelated work, confirm authorization and hashes, trace actual routes and runtime journeys including off-nav gates and shared overlays. Reconcile inventory and all IDs. Verify JDK/Gradle, SDK/emulator availability, capture pipeline, safe synthetic fixtures and baseline APK/signing/API. Record the visual references as frozen. Measure available native rendering and baseline performance and package size, or identify genuine unavailable settings.
- **Evidence and exit.** Exact source/remote SHA, reference integrity results, an enumerated baseline of app-owned and OS handoffs, test/build results, baseline normal/missing/secure samples where available, verified capture method and documented blockers. An unresolved coverage mismatch or unverified reference identity fails the gate. Checkpoint and enter **1**.

## Phase 1 — Measure and reconstruct the design specification

- **Inputs/dependency.** 0, frozen original artboards and [reconstruction spec](Design/VISUAL-SPECIFICATION.md).
- **Work.** Register viewport and exclude OS regions. Measure type and optical baselines, numerals, spacing, radii and shape geometry, profile/dock/Us, title and caption geometry. Sample color and fit tonal stops, trim photo bounds, separate lighting from grain, texture and shadow. Compare licensed specimens with generated typography. Establish reference type/appearance roles, material colors, gradient recipes, and candidate comparison tolerances. Derive how to adapt without weakening the base composition.
- **Evidence and exit.** Annotated overlays, color samples, font specimens, dimensions and sRGB roles tied to actual sources, uncertainty/fallback ledger, approved-original fit and legibility assessment. Document font rights candidates and responsive scope. Reject unexplained defaults, invented exact generated values, or unresolved scale registration. Checkpoint and enter **2**.

## Phase 2 — Reconstruct and qualify assets

- **Inputs/dependency.** 1, approved artboards/brand assets and [asset plan](Assets/ASSET-PLAN.md).
- **Work.** Reuse exact logo, derive matching icon strokes, isolate or build the ledge light, Us aperture and empty-window artwork; model wine/olive/apricot layers, shadows and grain. Prepare clean synthetic comparison crops, compact static alpha assets, and local font options. Use original drawing/generation or verified free alternatives when isolation fails. Check consistent packaging without embedding screenshot UI. Maintain license and derivation records.
- **Evidence and exit.** Individually rendered matte surfaces, shapes and icons at target density, transparency and comparison overlays, sRGB/crop records, exact official contour test, provenance and size/decoded-memory table. Reject unidentified rights, controls mixed with decoration, visible edge defects, and unsubstantiated substitutions. Checkpoint and enter **3**.

## Phase 3 — Specify the native foundation and navigation behavior

- **Inputs/dependency.** 1–2, [navigation spec](Design/NAVIGATION-SPECIFICATION.md), app router, persisted preferences and source contracts.
- **Work.** Design patterns for dock/back/insets plus nested selection and visibility, keyboard, save and canceled action. Confirm Home/More or contextual Yuki routes, all aliases, links from search/notifications and locked routes. Set foundation package boundaries, token roles, symbol set, portrait and layout rules, modular surfaces, motion, light/dark/system and semantic adaptation. Map typical phone heights/widths/densities, large type and fallbacks for long content. Preserve route IDs, offline data and touch semantics in proposed plans.
- **Evidence and exit.** Every route has a declared owner/selection, Back, IME, safety policy, including Low tide dock. Draw geometry proofs and interaction/state diagrams or artboard annotations; document which components can reuse semantics and where native custom visual work is needed. No missing Yuki route or invalid reference change. Checkpoint and enter **4**.

## Phase 4 — Establish the native fidelity prototype

- **Inputs/dependency.** 1–3, assets and [native prototype requirements](Implementation/NATIVE-REQUIREMENTS.md#prototype-contract-for-phase-4).
- **Work.** Build isolated native representative Home with photos/initials, Us, memory detail, and any list/empty/dock state needed to prove the system. Add real controls, text, navigation/selection, photo framing, bounded cached light, and deterministic fixture data. Render at reference viewport and alternate widths, inset, scale and reduced motion. Compare, refine and reopen measurements/assets when needed.
- **Evidence and exit.** Actual native captures, region overlays, measured alignment/type/shape/color and qualitative visual review versus the six sources within prototype scope, functional actions and Back/insets, device/effect cost and semantic evidence. No flattened screens, unmatched hierarchy, inaccessible controls or meaningful reference deviations. Prototype closure is an autonomous internal gate. Checkpoint and enter **5**.

## Phase 5 — Finalize the expanded visual references

- **Inputs/dependency.** 0–4, [expansion method](Design/VISUAL-SPECIFICATION.md#expanding-sill), all original anchors and the coverage checklist.
- **Work.** Resolve app-wide feature compositions and high-risk state artboards before feature production work. Generate/inspect distinct entry, notes/editing, chronologies/calendars, Places, Yuki, utilities and private views and meaningful overlays/interaction states. Deliberately extend warm light, surface and icon roles without generic layout duplication. Finalize specific visuals and precise shared state specs, with justifications for platform-owned visuals and responsive options. Link asset, behavior, motion, privacy, and accessibility decisions to coverage IDs.
- **Evidence and exit.** Traceable approved-internal reference or shared precise spec for each non-anchor UI family/state, hashes and realistic sightline and target-size review, explained rejected variants, confirmation that features fit the existing data and security model. Untracked or generic missing treatment fails. Checkpoint and enter **6**.

## Phase 6 — Integrate shared foundation, shell, Home, Us, and More

- **Inputs/dependency.** 3–5, approved Home/initials/Us, dock, expanded More and Sill theme/interaction specs. Coverage A05–A08, A26, A29.
- **Work.** Implement shared asset/type/color/material components into the existing app, new navigation order and policy, theme/appearance/edge-to-edge/adjusted safe areas, Home ledge/anniversary and Us routes, and More discovery. Keep Yuki easy to reach and existing available feature entry points. Enable compatible selected state for memory detail via root ownership policy, tested again in Phase 8. Keep backdrop and content layout mobile-native.
- **Evidence and exit.** Home/initials and Us overlays, expanded More and real tab/selection/RTL/cold entry screenshots, normal and missing portrait/date cases, focus and long text, no serialization/back/draft regressions, Yuki and 11 redirects, navigation/animation/frame sanity. No ordinary route drops or visible generic scaffold. Checkpoint and enter **7**.

## Phase 7 — Startup, onboarding, profiles at entry, and permission handoffs

- **Inputs/dependency.** 5–6, finalized entry/lock/onboarding references, official marks. Coverage A01–A04, A27–A29.
- **Work.** Implement platform-constrained splash and app startup wait/retry, onboarding steps and resume, pair portrait setup, crop/permission selection, date, personalization, capabilities, App Lock setup and completion. Preserve draft staging and commit behavior, UI system bar mode, source fallback, valid/deferred/denied choices, time to entry. Return-lock implementation aligns with Phase 11.
- **Evidence and exit.** Real APK splash where supported, native complete and interrupted flow with permission and crop sample, real fresh/return/recreate/retry startup, draft restore/cancel and PIN setup gate tests, accessibility and keyboard on forms. No artificial wait, data loss, missing capability path or unexpected chrome. Checkpoint and enter **8**.

## Phase 8 — Memories, record editing, and media

- **Inputs/dependency.** 4–7, approved populated/detail/empty Memories and expansion for editors/media. Coverage A09–A10, A27–A29.
- **Work.** Reproduce lead memory, rows, empty window and call to action, photo/caption/detail and dock. Implement add/edit and viewing, text-only and independent empty/missing images, multiple media selection, canceled/failed transfer and deletion. Keep data links and writer transaction/cancellation behavior and native photo/video lifecycle. Verify scroll behavior for large collections, media orientation and bounded decode.
- **Evidence and exit.** Comparisons for all three approved Memories artboards and the editor/viewer, alternate layouts and long captions. CRUD from actual router, restore and attachment/media/video/cancel/busy checks, selected detail chrome, motion and decoding. Refine mismatched framing or type, or any incomplete app-native behavior. Checkpoint and enter **9**.

## Phase 9 — Notes, Timeline, and Places

- **Inputs/dependency.** 5–8, finalized collection, reading/writing, date group, and Places/editor specs. Coverage A11–A13, A28–A29.
- **Work.** Apply separate visual hierarchies for notes, chronology and optional place imagery. Implement underlying list/read/add/edit/delete and category/search/group transitions from each entry, matching every relevant state. Preserve callbacks, date and sort semantics, offline operation, media writer cleanup and validation. Check small forms, long title/bodies, and a missing/deleted record in navigation.
- **Evidence and exit.** Native reference comparisons and collection/detail/editor captures per family, empty/error/delete and category/IME proof, file media and data read/write/cancel/restore tests, independent focus and accurate labels. Validate long scrolling and safe compact structure. Checkpoint and enter **10**.

## Phase 10 — Dates, Reminders, Notifications, Mood, and Period

- **Inputs/dependency.** 5–9, finalized density-calendar, log, reminders and alert references; scheduler and local/permission contracts. Coverage A14–A19, A27–A29.
- **Work.** Install distinct date/agenda and private logging treatments for important dates, milestone recurrence, reminders, notifications, mood and period. Preserve date/time/day zones, future versus logged indicators, pending/complete agenda, alarm opt-in/out, permission and local center behavior. Include editor/confirmation, error/invalid, and empty states. Keep user-visible information focused without exposing sensitive data in evidence.
- **Evidence and exit.** Compare compact and large type layouts for date grid, forms, agenda, log, history and alerts, including errors/validation and approval handoffs. Verify scheduling, delivery, permission Settings/back states, recurrence, delete/edit/history and accessibility labels. Missing or wrong time/date, color-only status or broken alerts fail the gate. Checkpoint and enter **11**.

## Phase 11 — Search, Settings, App Lock, data transfer, and Vault

- **Inputs/dependency.** 5–10, utility/lock/vault/status/transfer specs including prior entry overlap. Coverage A03–A04, A18, A20–A24, A27–A29.
- **Work.** Implement Search, Settings/profile/relationship/appearance/notifications/security/storage/import-export/About, returning lock and Vault list/editor/viewer, including file picker and export safeguards. Preserve persistence/upgrade, stable hints/disclosures, confirm/cancel, invalid and partial previews, cache/reset and lock semantics. Style and test keyboards, results, recoverable errors and OS-owned UI handoffs.
- **Evidence and exit.** Native comparisons across utilities, forms, lock, PIN states, private viewer/empty and transfer review. Synthetic privacy evidence; PIN retry/relock, cancel/permission/incorrect media, search with encoded IDs, backup-compatible format/readable export warning, clear versus reset, no unauthorized data exposure. Accessibility, scroll, and ordinary resource usage checked. Checkpoint and enter **12**.

## Phase 12 — Yuki and companion interactions

- **Inputs/dependency.** 5–11, Yuki references, source atlas/license and care state model. Coverage A25–A26, A28–A29.
- **Work.** Apply Sill's warm light, compact usable control surfaces, stage, keepsakes/shelf, wardrobe/toys, mood/care feedback and availability. Preserve character, animations, care math, storage, lifecycle pause/resume, progression, reduced motion, and legacy redirects. Use efficient static room art and bounded local asset loading.
- **Evidence and exit.** Native room/care/keepsake displays and responsive checks, supported care actions and refusals, unlock/local retention/control semantics, smoothness and memory, background idle release and reduced-motion evidence. Link performance environment. No inaccessible or hidden care and no old catalog recreated. Checkpoint and enter **13**.

## Phase 13 — Complete shared and uncommon screen states

- **Inputs/dependency.** 6–12, shared exact states and final coverage audit. Coverage A28–A29 plus all owners.
- **Work.** Sweep actual route and Compose overlay call sites for unreached states. Finalize design before wiring newly discovered unique surfaces. Resolve shared menus/modals/pickers/crop/date/recurrence/form control variants, empty/error/loading/success/disabled/focus/press and celebration, permission and system boundary. Integrate motion, insets and feedback without regressions. Resolve remaining theme/screen consistency without flattening feature-specific design.
- **Evidence and exit.** Coverage ledger shows all reachable UI classified with render or planned final capture. Compare multi-state matrix and common surfaces in actual callers, including high font scale, expanded content, error and modal focus, cancel/retry, security and reduced motion. Reopen the responsible phase for meaningful differences. Checkpoint and enter **14**.

## Phase 14 — Device, accessibility, performance and full-journey audit

- **Inputs/dependency.** 6–13, baseline results, [verification protocol](Verification/VERIFICATION-PROTOCOL.md), native renders and source hashes. Coverage A01–A30.
- **Work.** Walk all complete cross-feature journeys, including startup/lock/onboarding, home/secondary transitions, forms/alerts, media, Yuki, data transfer and settings. Look for visual drift, legacy patterns, understated or missing roles, hierarchy mismatch and long-term usability. Test real app iterations at compact/wide, fonts, gesture/3-button and modes, RTL, TalkBack where possible, reduced motion, no-network use and dynamic content.
- **Evidence and exit.** Reference comparison of accepted old and new anchors, state checklist across actual app; rerun targeted regressions and broader suite; emulator/handset method and repeated start/scroll/memory/frame/media package checks with reported limits. Correct discovered issues and recapture. No untracked deficiencies, lost data/security guarantees or avoidable performance regressions. Checkpoint and enter **15**.

## Phase 15 — Package, install, and rehearse upgrades

- **Inputs/dependency.** 14 accepted evidence, actual packaged source SHA, workflow/upgrade fixtures, app and signing identity. Coverage A27 and A30.
- **Work.** Run debug and release unit tests/lint and APK/instrumentation assembly, confirm hosted build and API 26/33/35 rehearsal, install and verify relevant cold/warm/return journeys, app package/signature, notification/integration and upgrade retention. Inspect compiled assets and actual installed visual evidence. Compare APK and resource sizes. Handle real CI failures before closure.
- **Evidence and exit.** Verification link/receipt with source SHA, APK and artifact digest/id, package/API/signing check, runtime screenshots/results and explicit handset limits. Reconcile run SHA to changes and repeat after corrective changes. Failed or unverified applicable release gates stay open. Checkpoint and enter **16**.

## Phase 16 — Final acceptance, publication and maintenance handoff

- **Inputs/dependency.** 14–15, [final acceptance](Verification/VERIFICATION-PROTOCOL.md#final-acceptance), phase evidence and coverage ledger.
- **Work.** Review full product cohesion, final native reference overlays for the six scenes and representative expansions, complete coverage/scope, visual/behavior/accessibility/performance/privacy and runtime results. Verify exact APK, archive/maintenance notes and assets/licenses. Resolve outstanding correctable issues and refresh affected evidence. Record remaining external limits with no unsupported claims.
- **Evidence and exit.** Final report lists every phase and coverage outcome, original-reference fidelity, expanded reference coverage, representative native screenshots/comparisons, functional and accessibility/security/performance checks, provenance, verified workflow and signed APK, exact tested revision and final publication SHA, and continuation/maintenance guidance. Push and verify final checkpoint and clean or understood worktree. If a report-only publication follows the verified APK, record both SHAs and prove no app code changed. Finish only when final gates support acceptance or a genuine blocker is accurately reported.
