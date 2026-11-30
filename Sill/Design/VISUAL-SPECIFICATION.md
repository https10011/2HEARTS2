# Sill reconstruction and expansion specification

This preparation records known relationships and a reproducible procedure for settling the remaining values. Phase 1 establishes the measured visual specification. Phase 2 reconstructs assets and proves their quality in isolation. Phase 3 determines responsive, navigation, and native foundation decisions. Phase 4 checks them together in real Compose rendering. A sample value below is an observation in one flattened plate. It does not set a production token.

## Registering the reference viewport

- Verify the six originals with [checksums and dimensions](../References/REFERENCE-INDEX.md). Capture the app-owned viewport as a separate region, retaining the full frame as evidence. Document density, logical width/height, font scale, system bars, nav mode, and content origin. Status and gesture artwork in the original plates is illustrative.
- Compare anchors initially as percentages of the usable extent and by relationships to surface and baselines. Resolve a shared logical comparison viewport in Phase 1, considering the 342–376 px differences between generated crops. Choose and record reference target widths before comparing prototypes. Preserve original aspect ratios; use a uniform registration transform or coordinate correspondence. Do not stretch an artboard to hide layout mismatches.
- Measure native hot zones separately from painted bounds. Record each feature's x/y extent, baseline, padding, border, radius, crop, and alignment. Use the two Home states to reconcile avatars, labels, logo, count, ledge, and anniversary without locking the entire screen to a photo-dependent height.
- Record overrides at compact and wide widths, large type and IME. Favor content reflow, preserved reading order, and scrolling. Celebrate through optional, restrained motion. Keep unlocked/locked states, focus cues, keyboard, and system insets correct.

## Material and color relationships

| Reference observation | Initial pixel samples | Decision and evidence |
| --- | --- | --- |
| Home garnet upper and lower field | `home.png` at (11,309) `#450819`, (172,352) `#470919`, (15,588) `#440818` | Measure clean patches and distributions separately from light or texture. Derive a wine family and record role-to-surface pairings after reference comparison. Phase 1. |
| Warm ledge and top olive Places control | `home.png` (58,509) `#775F33`; `us.png` (55,348) `#907847`, (31,397) `#735F33` | Olive is tactile and varies with light, rather than a flat accent for every destination. Confirm ink, border, shape, and contrast under a native gradient. Phases 1–4. |
| Apricot and rose functional accents | `us.png` (33,515) `#F7B490`, (266,466) `#E5998B`; `low-tide.png` (292,69) `#FFB269` | Use the warm range for roles such as Dates, Timeline and Edit. Derive pressed, disabled, error and focus colors against the actual surface. Phase 1 and state expansion. |
| Caption and dock | `low-tide.png` (312,470) `#FBAC75`, (302,586) `#F9A971`, (288,661) `#501227`; `home.png` (20,655) `#F0B883` | Stable burgundy dock and apricot selected state, light photo-adjacent surface, dark reading ink. Protect edges and text contrast from photo content. Phases 1–4. |

Use small sRGB patch medians and multiple locations for flat controls. Fit broad gradients separately from grain or vignette; record orientation, normalized stops, falloff, opacity, and representative native color deltas. Define paired background and foreground colors across actual supported appearance modes. The approved plates establish the default visual target. Day/light, dark, and system mode must preserve user preference and visual character. A light mode artboard or a palette inversion needs its own evidence.

## Typography, geometry, and assets

- Measure the TwoHearts title, large `709`, relationship date, Places, memory title, captions, and nav labels at equal cap height. Compare glyph shape, proportions, digit metrics, tracking, weight, baseline, line height and wrapping. Noto Sans was used by the Round 4 composition for dock labels; large artwork text is generated and its font identity is unknown. Compare bundled Inter and DM Serif Display and other licensed faces by specimen renders. Record final font files, licenses, role sizes in sp, weights, letter spacing and line heights. Preserve real text and dynamic font scaling.
- Measure the avatar masks, optical ring, medial logo and central Us round control. Reuse the official vector. Recreate decorative and functional icons from clear geometry (view box, stroke, cap, join, optical center, inactive and selected state), then proof at small physical size. Use the appropriate existing icon only when it matches role and rendition.
- Separate the Home light at the ledge, the Us wall aperture, and the empty Memories window as distinct assets or draw layers. Measure local light footprint, hue and edge softness. Extract only if an isolated region contains no interface text, chrome or unrelated content. Prefer static gradients and bounded transparent artwork to dynamic blur. Compare the crest of the beam, the midpoint streak, grain and contrast on the intended surface. [Asset workflow](../Assets/ASSET-PLAN.md)
- Preserve the Home ledge as two real targets, Us hierarchy with Places distinct from Dates/Timeline, Memories lead image plus smaller entries, and the upper photo/app-owned caption plate in detail. Native measure is required for font baselines, tap/FAB or inline action sizes, dock selection, and scroll extent. Contrast and visual size remain separately measurable.

## Expanding Sill

After activation, use the six originals as recurring image-generation and design anchors. Each new screen brief starts from the user's job, the appropriate anchor elements and the actual contract. Generate several candidates for distinct compositions and difficult states; inspect directly, reject drift, refine, and finalize the selected artifact. Use visual state specifications for routine changes where exact placement and state feedback can be described precisely. Keep an identified source of truth per [coverage ID](../Inventory/MASTER-VISUAL-COVERAGE-CHECKLIST.md), including overlays, light/dark roles, and responsive variants. A new generation should refer back to the original anchors even if a nearby finalized extension is also useful.

- **Entry and personalization.** Use quiet light and the official mark to establish arrival, then translate to paired portrait and photo selection. Let visual continuity survive skip, resume, permissions, drafts, and no-photo states.
- **Notes, Timeline, dates, Places.** Give Notes comfortable reading and writing rhythm, Timeline date-led scan order, calendars selective functional color, and Places bounded optional imagery. Reference the Sill caption panel and Places geometry without forcing the same layout on every feature.
- **Yuki.** Render a warm light environment around the existing companion. Keep the room legible at small sizes, with clear care actions and motion that respects preferences and lifecycle.
- **Private or technical surfaces.** Use calmer ink and layers, clear foreground for a PIN, warning or validation, compact surface geometry, visual distinction for destructive actions, and no intimate proof data. Separate read, edit, entry, and review compositions.
- **Overlays and feedback.** Define menu, modal, picker, focused form, disabled, loading, failure/retry, success and appropriate celebration appearances, with shared hierarchy and exact triggers. Functions should work with reduced or zero motion.

Finalize expanded references in batches before their production features. Include current source behavior, dynamic content and system handoffs in the visual brief. The [coverage checklist](../Inventory/MASTER-VISUAL-COVERAGE-CHECKLIST.md) records which states get full artboards and which get precise shared specifications. Inspect new references alongside Sill. A large repeated decoration, generic panel stack, or color-only resemblance cannot close a design gate.

## Decisions still open

| Work | Owner | What closes it |
| --- | --- | --- |
| Logical reference viewports, masks, geometry measurements, typography/appearance tokens and tolerances | Phases 1 and 4 | Measured specimens and reference-to-render overlays with independently justified tolerances |
| Licensed fonts, light/texture/art assets, and icons | Phases 1–2 and 4 | Rights entries, offline assets, flat/gradient renders and native review |
| Dock visibility, keyboard and Back behavior, portrait reflow and Yuki entry | Phases 3–4 and 6 | Route-state matrix, actual navigation/semantics proof and anchor screenshots |
| The remainder of the product and all uncovered states | Phase 5 and relevant family phases | Final visual reference with hash or verifiable shared state spec per checklist row |
| Hardware behavior, accessibility in use, and bundled asset cost | Phases 4, 14–16 | Reproducible device evidence or accurately qualified gaps |
