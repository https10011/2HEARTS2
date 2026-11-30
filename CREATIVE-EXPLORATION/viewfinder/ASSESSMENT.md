# Viewfinder

A compact photo browser built around a single view and an explicit filmstrip. The dark burgundy stage separates the featured image from the controls.

[Home](home.png) · [Us](us.png) · [Memories](memories.png) · [Low tide](low-tide.png)

[Four-screen board](overview.jpg) · [First generation](generated/first-pass.png) · [Generated revision](generated/refinement.png)

## Visual assessment

Memories is markedly different in grayscale. It shows one image at a time and makes neighboring moments reachable through visible thumbnails and arrows. The centered preview, “1 / 3,” and captioned selection tell the user what the controls do. The result reads more like handling photos than skimming a feed.

The revision removed several viewfinder marks that suggested controls and dropped a duplicate collection list. Home and detail still use similar framing, and the strong photo area can dominate the simpler relationship information. The Us index underlines Dates more heavily without showing a matching selected view. Finding an older memory by filmstrip alone would become slow as the collection grew.

## Native feasibility

Use a pager or bounded horizontal list, small thumbnail decodes, and load the current and next visible frames at display size. Expose explicit previous and next actions in addition to swiping and announce the selected item's position. A date-based overview would help when three steps become hundreds. Place long detail captions below the photo or allow the caption area to scroll.

**Decision:** Set aside as an app-wide direction. The browsing interaction has potential if a future memory collection needs an image-first view.
