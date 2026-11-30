# TwoHearts blank-canvas exploration

Five art directions for the same four-screen journey. Each board reads left to right as **Home → Us → Memories → Low tide**, the detail for the newest memory. Open a board at full size or select an individual screen in its assessment.

[Compare in color](compare-color.jpg) · [Compare in grayscale](compare-grayscale.jpg)

| Direction | Four-screen board | Where the design differs | Assessment and individual screens |
| --- | --- | --- | --- |
| **Threadline** | [Open board](threadline/overview.jpg) | A drawn route links the couple, relationship landmarks, and memories in reading order. | [Review Threadline](threadline/ASSESSMENT.md) |
| **Side by Side** | [Open board](side-by-side/overview.jpg) | Two facing planes organize the couple and split photography from text. | [Review Side by Side](side-by-side/ASSESSMENT.md) |
| **Afterglow** | [Open board](afterglow/overview.jpg) | Photography fills the screen and the memory list reads like a sequence of stills. | [Review Afterglow](afterglow/ASSESSMENT.md) |
| **Margin Notes** | [Open board](margin-notes/overview.jpg) | A narrow date rail gives each entry a place in an editorial journal. | [Review Margin Notes](margin-notes/ASSESSMENT.md) |
| **Viewfinder** | [Open board](viewfinder/overview.jpg) | A single photograph gets the stage and a filmstrip chooses what is in view. | [Review Viewfinder](viewfinder/ASSESSMENT.md) |

## Recommendation

**Take Threadline forward for design finalization.** Us and Memories are its strongest pair. The same line groups relationship landmarks on one and sets the reading order on the other. The compositions are recognizable in grayscale, and the identity can survive a change in photo quality or a missing photo. Its main design problem is making a route useful with real content lengths and ensuring the tiny nodes read as decoration within full touch targets. Side by Side is the strongest alternative for a bolder graphic identity. Afterglow is the strongest alternative if immersive photography should lead the experience.

![Threadline Home, Us, Memories, and Low tide detail](threadline/overview.jpg)

## Comparison brief

- Current routes established which journeys could be shown. Home and Us lead to genuine relationship features. Memories has a populated collection and a detail view with the photo, title, date, caption, and edit action. Historical screens and layouts were excluded from generation input.
- The sample content is fictional. Mira and Jules have been together since June 14, 2024. The fixture is set on May 24, 2026, 709 days later. The collection has *Low tide*, *Sunday oranges*, and *The night train*. The exact people and crops vary across compositions.
- All five share **Home · Memories · Us · Notes · More** for a fair comparison. Memories takes the second slot because it is the featured journey and Notes stays directly reachable. The final boards carry the official logo between the Home portraits and in the larger round center Us button, with burgundy as the common brand anchor. The selected tab is underlined and its label has more weight. No floral decoration was chosen.

## Generation, visual review, and provenance

1. The image generator produced five separate 4-up boards from written briefs with different composition and interaction rules. The generator supplied the fictional portraits, memory photography, typography in the screen bodies, and texture and line work.
2. Each first pass was inspected and fed back as a visual reference only within its own direction. Each second pass addresses a visible shortcoming. The assessments document the change, remaining weaknesses, and the decision for each direction.
3. The original first pass and revision are saved unaltered in each `generated/` directory. Final boards use the selected revision. Each final screen was cropped to a 436 × 881 portrait artboard. Static image composition reinstated missing photo labels where needed and aligned the five navigation targets. The brand placements use the exact contour paths and intrinsic proportions from the [official Android mark](../app/src/main/res/drawable/twohearts_mark.xml), tinted for their backgrounds. The common navigation uses original outline icons and local DejaVu typography in the composited proofs. No actual customer content or third-party imagery was used.
4. The final boards were inspected at phone proportions and Home and Memories were compared in grayscale. The images illustrate composition and visual hierarchy. Real touch targets, text scaling, contrast across user photos, screen reader order, UI states beyond this sample, and on-device rendering cost remain to be validated if a direction advances. The generated screen typography is illustrative. Production fonts and assets would require a separate selection and license review.

The design approval checkpoint follows this gallery. All production screens, assets, and behavior remain as they were.
