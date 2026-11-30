# Relay

An action-first concept in periwinkle, citrus, guava, and berry. The shapes show the relative priority of the actions, with a small focus on the time together beneath the portraits.

[Home](home.png) · [Us](us.png) · [Memories](memories.png) · [Low tide](low-tide.png) · [Four-screen board](overview.jpg)

[Original generation](generated/first-pass.png) · [Refined generation](generated/refinement.png)

## What the screens show

New memory is the first large tap target. Dates and Notes are available without competing for the same visual weight. The hub puts two frequent routes side by side and isolates Places below. The collection uses full-width chronological bands with right-hand thumbnails, and detail leads with the user's words in a readable foreground. The ledge uses a larger rectangle behind the selected tab while the center Us button remains round. These relationships stay legible in grayscale.

The original ultramarine dominated the board, and the corner accents looked arbitrary on multiple screens. The second pass softened the blue, quieted the decoration, and used the same green for adjacent, similarly weighted hub actions. This feels like a real app built for frequent use. The trade-off is that its block geometry and large feature buttons can still recall a utility dashboard. It is playful and direct, with less coziness or emotional character than Dayroom and Nook. Its visual organization is driven by actions, which separates it from the original round.

## Limitations and sparse states

A large create-first action assumes people open Home to record things. It may push visiting or looking back into the background. Use colored initials and a short count even when there are no photos, and keep the create action visible in an empty Memories view. Text-only memories can sit naturally in the grouped list with a small tinted media glyph or no image.

Flat backgrounds, one lazy sectioned list, and small thumbnail decodes make the graphics straightforward to reproduce. Large text needs to reflow the Home mosaic. The Us tiles and selected nav treatment must provide shape, text, and programmatic state rather than relying on color.

**Decision:** Keep as the most task-oriented option. I would favor its capture flow over its overall visual identity for this brief.
