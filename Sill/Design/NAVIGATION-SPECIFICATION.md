# Sill navigation specification

## Established shape and routes

The approved dock reads **Home · Memories · Us · Notes · More**. Use the exact logo in the larger round Us control in position three. Use coherent thin line icons, distinct labels, selected-state shape and/or indicator, and programmatic selection. Home also places the real logo between both avatar positions. Reference the individual frames for proportions and matte wine dock, with apricot selection and quiet divider. Insets belong to Android. The dock surface follows its available width and safe area.

The actual app currently lists **Home · Notes · Us · Yuki · More**. The dock is drawn on root destinations while the keyboard is closed. `selectPrimaryRoute` saves/restores state with Home as the root and single-top selection. Tab change is a real integration job. Keep route identifiers and the existing data and compatibility contracts. The approved Low tide reference explicitly shows the dock with Memories selected. [NavConfig](../../app/src/main/java/com/twohearts/app/ui/navigation/NavConfig.kt) · [ShellLayout](../../app/src/main/java/com/twohearts/app/ui/navigation/ShellLayout.kt) · [Sill detail reference](../References/Approved-Sill/low-tide.png)

## Pending design and integration decisions

Phase 3 creates the exact dock/Back/selection matrix for every reachable route. Record the owner tab, visible Back and Up behavior, dock visibility, departure policy while saving, keyboard rules, inset behavior, and screen-reader control labels. Roots and the approved detail keep Sill's dock. For editors, search, overlays, lock, onboarding, media playback and Android-owned surfaces decide how to contain focus and avoid masking controls or losing drafts. Record every deviation for source-state scope, security, usability, or accessibility. Phase 4 proves the hard cases, and Phase 6 integrates and verifies real routes.

Yuki remains directly reachable from a dedicated, clearly labeled More entry. Assess an additional quiet contextual Home or Us route against the approved Home pose; use a scrollable continuation or another documented hierarchy if needed. Confirm users can find Yuki without changing its care progression or removing existing functionality. Eleven historical game paths continue replacing themselves with Yuki. Preserve current search result IDs/URIs, notification entry, app-lock gating, lifecycle/back stack, drafts, and current system integrations. Reproduce root and nested selected state for deep entry or a return from a dialog. Key transitions and drawer or tab feedback use existing reduced-motion preferences and platform scaling.

## Verification cases

Test every tab and internal launch, repeated taps, preserved scroll, memory detail from list or search, editing then Back and save/failure, Home ledge and anniversary routes, resumed onboarding, focus restoration, gestures and three buttons, IME, notifications after cold and warm start, and compatibility redirects. Check RTL, long labels, font scale, TalkBack, minimum hit areas, and selected state without relying on hue. Verify Home and actual center Us location on all reference-width evidence. [Journey and route inventory](../Inventory/APPLICATION-INVENTORY.md)
