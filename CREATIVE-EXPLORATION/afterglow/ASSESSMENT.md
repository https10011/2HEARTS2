# Afterglow

A couples photo album viewed at dusk. Bleed photography carries the emotion, and espresso surfaces keep navigation and secondary destinations quiet.

[Home](home.png) · [Us](us.png) · [Memories](memories.png) · [Low tide](low-tide.png)

[Four-screen board](overview.jpg) · [First generation](generated/first-pass.png) · [Generated revision](generated/refinement.png)

## Visual assessment

Home connects the couple portraits with a single uninterrupted view of a memory. The three edge-to-edge photos in Memories read like consecutive film stills. The amber portrait on Us gives way to a quieter relationship index, and detail gives the photo room to hold both scene and caption. This is the warmest and most immersive of the five directions.

The revision clarified the Us and Memories headers, and the final composition restored the lead memory label on Home. Home still names the couple twice. The same low-light beach appears across several screens and accounts for much of the continuity. A bright, narrow, or missing image changes the composition substantially. Overlaid type needs a stronger scrim on some user photos, and collection tiles need separable hit areas even with bleed imagery.

## Native feasibility

Use bounded decode sizes, image placeholders, subject-aware cropping where available, and a scrim per photo role. Support long titles and captions with an opaque text treatment when the photo cannot sustain contrast. A lazy list of single image layers can produce the effect without live blur, video, or animated backdrops.

**Decision:** Keep as the photography-led alternative. Test with ordinary and missing photos before relying on its emotional effect.
