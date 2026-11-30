# Sill reference index and provenance

## Authoritative original artboards

The six finalized individual PNGs and their overview were copied byte-for-byte at the original resolution. For visual decisions, prefer the individual PNG; the overview records screen order and family coherence.

| Reference | Dimensions in PNG pixels | Governs |
| --- | --- | --- |
| [Home with photos](Approved-Sill/home.png) | 344 × 710 | Two profile photos, mark, day count, light, split ledge, anniversary row |
| [Home with initials](Approved-Sill/home-no-photos.png) | 376 × 710 | Initials, the same pair and mark, photo-independent hierarchy |
| [Us](Approved-Sill/us.png) | 342 × 710 | Date and aperture, olive Places, paired Dates and Timeline |
| [Populated Memories](Approved-Sill/memories.png) | 376 × 710 | Featured photo in its own bounded surface, other entries, Add |
| [Memory detail](Approved-Sill/low-tide.png) | 344 × 710 | Back and Edit, upper image, title/date/caption on apricot, selected Memories dock |
| [Empty Memories](Approved-Sill/empty-memories.png) | 342 × 710 | Small lit window and reachable create action |
| [Overview](Approved-Sill/overview.jpg) | 1077 × 1494 | Contact sheet of the same six artboards |

These are the files in [the finalized Round 4 Sill folder](../../CREATIVE-EXPLORATION/round-4/sill) published by source commit `b169b3a9d2a182505bf590702e1799447e789340`. Each original filename matches its copy here. The finalized plates contain a separately composited official mark and dock. Their photos feature fictional adults Mira and Jules. Fixtures include 709 days together as of May 24, 2026, a June 14, 2024 start, and Low tide, Sunday oranges, and The night train. The Low tide caption is “We stayed until the water went silver.” Synthetic fixture details are comparison aids. Actual dates, content, system chrome, and labels use the app's real inputs in production.

From this directory run `sha256sum -c SHA256SUMS`. The [manifest](SHA256SUMS) covers all approved image files and original generation images. The [official brand asset copies](../Assets/Official-Branding) are separately hashed in [the brand manifest](../Assets/BRAND-SHA256SUMS). Preserve the approved image originals. Store masks, crops, overlays, and analyses as derivatives with source hashes. Register to the same logical viewport or compare normalized relationships without distorting the source.

## Supporting material and status

- **Supporting unapproved images.** [First pass](Source-Generations/first-pass.png), [revision](Source-Generations/refinement.png), and [final source generation](Source-Generations/final-refinement.png) are copied from the original `generated/` path. They explain the composition and can aid asset reconstruction. The final source still precedes the official logo and navigation corrections. These images do not govern implementation.
- **Supporting context.** [Sill concept assessment](Source-Generations/ASSESSMENT.md), [Round 4 synthesis](../../CREATIVE-EXPLORATION/round-4/SYNTHESIS.md), and [all twenty proposals](../../CREATIVE-EXPLORATION/round-4/ALL-TWENTY.md). The assessment is copied with its image links adjusted. [Owner preparation directive](OWNER-DIRECTIVE.md) is the supplied text, preserved verbatim.
- **Future expanded references.** Place finalized additions in `References/Expanded-Sill/` only after they exist. Register coverage ID, state, file and SHA, date, decision, rejected variants, fixture, viewport, related approved anchors, and asset sources. Mark drafts clearly. A finalized expansion governs its own coverage IDs and leaves the original plates intact.
- **Future native renders and review.** Store per-phase evidence under `Phases/NN/` or stable artifact links with target commit, reference hashes, fixtures, environment, and crop/mask information. A native render becomes a screenshot regression baseline only after it passes visual review. A render never replaces the approved artboard.
