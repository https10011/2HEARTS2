# TwoHearts Sill master directive

## Authorization and purpose

Deliver Sill throughout the existing TwoHearts Android app with the closest achievable match to the approved artboards, coherent design on every remaining surface, and verified preservation of existing functionality. The current authorization covers repository inspection, references, preparation, and the publication of this package. Actual reconstruction work, generated expansion artboards, the native prototype, production assets, and application changes begin after a distinct, explicit instruction to implement Sill. [Owner directive as supplied](References/OWNER-DIRECTIVE.md)

After activation, execute the [master roadmap](MASTER-IMPLEMENTATION-ROADMAP.md) autonomously, starting at Phase 0 or the actual verified continuation point. Internal reviews are evidence gates for the agent. A successful prototype, a new artboard, or a completed feature family proceeds through its documented checkpoint and into the next eligible phase. A genuine external blocker or an execution interruption may require a documented pause. [Execution and recovery](EXECUTION-PROTOCOL.md)

## Authority and conflict resolution

1. The owner's latest explicit instructions govern authorization, scope, and changes to requirements.
2. This master directive governs the program's standing visual, engineering, and acceptance requirements.
3. The frozen approved Sill artboards govern their six corresponding compositions. The approved overview is the guide to their relationship.
4. Finalized expanded artboards and state specifications govern previously unrepresented screens. Preserve the parent Sill anchors and record decisions when finalizing references.
5. The master roadmap sequences work. Measured specifications translate references to implementation and establish adaptable geometry. Each yields to its upstream authority.
6. Phase reports document decisions and evidence. Current status and handoff record what happened and where to resume.
7. Existing repository engineering requirements, security and data contracts, and platform constraints apply throughout. Where a visual requirement meets an accessibility, security, or platform constraint, verify a faithful adaptation and record the conflict and resolution.
8. Historical visual directives and unapproved generations provide context and comparison. They confer no current visual acceptance. [Reference rules](References/REFERENCE-INDEX.md) · [Project context](PROJECT-CONTEXT.md)

## Approved screens and the rest of the app

- **Faithful reproduction.** Reconstruct populated Home, Home with initials, Us, populated Memories, memory detail, and empty Memories from the frozen plates. Match typography, shape, position, scale, weight, line height, spacing, contrast, layering, grain, lighting, framing, and the relationships between content, surface, and chrome at the reference viewport. Review each in context. Necessary responsive, accessible, dynamic, and Android-owned adaptations require a stated trigger and paired evidence.
- **Creative expansion.** For previously unrepresented screens use the approved anchors to develop purpose-specific compositions. Use image generation and visual iteration for distinctive layouts and key states, plus precise state specs for shared or minor variants. Inspect every candidate against the original artboards, record what is finalized, and preserve the resulting source inside Sill. The agent may resolve individual creative and technical choices independently after activation.
- **Native implementation.** Keep Kotlin and Compose, live text, interactive accessible controls, dynamic media and records, current services, and an offline, local-first app. Use original drawing, vector, or bounded raster layers for the decoration. A reference screenshot is evidence and cannot serve as a rendered application screen.
- **Verification.** Evaluate actual native renders against the reference or finalized expansion. Record measured and qualitative results separately from build, functional, privacy, accessibility, and performance checks. Variations across density, system chrome, text rendering, and user data require controlled comparisons and justified tolerances. [Visual specification](Design/VISUAL-SPECIFICATION.md) · [Verification protocol](Verification/VERIFICATION-PROTOCOL.md)

## Non-negotiable product identity

Burgundy leads. Warm cream, muted olive, apricot, and dusty rose have defined roles. Quiet directional window light, soft depth, intimate portraits, clear typography, and disciplined surface geometry carry the warmth. Keep the app contemporary, playful in small details, comfortable in ordinary use, and visually coherent without relying on large photos or repetitive card layouts. Do not redesign approved compositions for implementation convenience.

Home has two profile picture positions with the actual official TwoHearts mark between, including fallback states. Primary navigation is exactly **Home · Memories · Us · Notes · More**. Home is leftmost and Us is the slightly larger circular branded center. Keep Yuki discoverable and functional. Preserve route and back-stack contracts, resolve route-specific dock and selection behavior, and test legacy destinations. Floral artwork is optional, with Stargazer Lily preferred if used. [Approved design decision](APPROVED-DESIGN-DECISION.md) · [Navigation specification](Design/NAVIGATION-SPECIFICATION.md)

## Scope and protection

Cover every reachable app-owned page and layer, including entry, onboarding, app lock, overlays, forms, transient feedback, unavailable data, settings, and all feature families. Account for Android-owned screens and handoffs under their actual constraints. Extend the source audit whenever a new surface is found. Existing games are compatibility redirects to Yuki and belong in verification. [Inventory](Inventory/APPLICATION-INVENTORY.md) · [Coverage checklist](Inventory/MASTER-VISUAL-COVERAGE-CHECKLIST.md)

Preserve identifiers, persisted data, schema migration behavior, local files, offline capability, profile staging, PIN/lock behavior, Vault boundaries, data transfers and disclosures, notification delivery, privacy, and Yuki progression. A genuine functional correction or necessary integration change requires a narrow scope, explicit rationale, and regression evidence. Keep real data out of logs, captures, fixtures, and documentation. Existing security and platform requirements govern prototype and production evidence. [Native and functional requirements](Implementation/NATIVE-REQUIREMENTS.md)

Use fit-to-size local art, static or cached effects, bounded image decoding, lazy collections, accessible text, adequate touch and focus, appropriate insets, and reduced motion. Measure performance where possible and separate emulator from hardware observations. Check the existing supported Android range and lower-end hardware such as the TECNO Spark 10 Pro when available. Verification gaps stay visible.

## Asset authority

After activation, reconstruct missing visuals using image analysis, lawful extraction of isolated assets, vector recreation, native drawing, or standalone image generation and refinement. Free external alternatives are within scope only with verified rights for use, modification, bundling, and distribution. Record attribution and disposition before integration. Use local assets and fonts. Paid services, paid assets, and financial commitments require explicit authorization. [Asset inventory and licensing policy](Assets/ASSET-PLAN.md)

## Completion and checkpoints

Every phase has explicit inputs, deliverables, verification, and failure conditions. Inspect the work and refine until its applicable gate passes. Record incomplete or unavailable checks honestly. Update the roadmap, coverage checklist, status, and handoff; document the phase and its evidence; review, commit, push, verify the remote checkpoint and working tree, then continue. A later defect can reopen any earlier phase. Roadmap changes require rationale and updated dependencies and coverage without reducing agreed scope.

Final acceptance requires faithful anchor screens, coherent expanded screens, all applicable states and journeys accounted for, preserved behavior and data, measured or accurately qualified accessibility and performance, verified packaged APK, complete evidence and asset provenance, and synchronized Git history. A native screenshot is required for a visual fidelity claim. Passing tests, a compiled APK, or a marked roadmap alone fails that claim. Close with the actual release report and a maintenance handoff. [Phase record](Phases/PHASE-RECORD-TEMPLATE.md) · [Final acceptance](Verification/VERIFICATION-PROTOCOL.md#final-acceptance)
