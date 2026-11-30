# Asset inventory, rights, and reconstruction

## Existing sources

| Item | Location and rights | Use in Sill |
| --- | --- | --- |
| Official mark and lockup | [Mark XML and owner-supplied SVG copies](Official-Branding). Project artwork for TwoHearts and no separate redistribution license assumed. [Hash manifest](BRAND-SHA256SUMS) | Exact brand source for Home separator and round Us. Keep the launch drawable and adaptive icon treatment compatible. Compare paths and optical placement. |
| Runtime derivatives and launch | [Android drawables](../../app/src/main/res/drawable) and [brand generator](../../tools/generate-brand-assets.mjs). Current generator and previously traced native mark are documented in [visual asset provenance](../../VISUAL-REINVENTION/ASSET-PROVENANCE.md). | Phase 2 inventories source versus shipped shape. Phase 7 validates actual Android splash and proposes any required resources per API. |
| Bundled fonts | [Inter and DM Serif Display notice files](../../app/src/main/assets/licenses), SIL OFL. [Existing resource faces](../../app/src/main/res/font) | Candidate inputs for specimen comparison, with notices preserved. Noto Sans dock lettering is known from Round 4 composition. Confirm actual licensed local source and bundled notices if selected. |
| Yuki | [Source art and layout](../../Yuki%20Assets) and [generator](../../tools/generate-yuki-art.py). Project-supplied orange tabby and registered sprite geometry. | Preserve runtime atlas and care states. Adapt the surrounding room and controls once visual references are finalized. Record art constraints in Phase 12. |
| Existing collections art | `print_camera`, `print_letters`, `print_timeline`, `print_places`, and `print_vault` in [drawable resources](../../app/src/main/res/drawable), original TwoHearts vectors. | Review as engineering examples. Replacement or reuse follows the Sill reference check, associated with the owner surface. |
| Sill studies | [Approved plates and supporting generation records](../References/REFERENCE-INDEX.md) | Exact visual evidence and synthetic fixtures. Exclude complete references from app assets. Verify permitted use and scope before adapting any isolation into a shipped asset. |
| Historic florals and other looks | [Historical artwork](../../Archive/Legacy-React-Vite-Capacitor) and [explorations](../../CREATIVE-EXPLORATION) | Context. None enter Sill by default. Consider small Stargazer Lily only where the approved design or a finalized expansion supports it. |

## Reconstruction work queue

- Phase 1 measures geometry/color and searches font specimens. Phase 2 isolates or redraws the ledge beam, wall aperture, empty window and cast light, surface grain and internal gradients, named dock/feature icons, and synthetic image crops for comparison. Phase 4 tests the same assets at native size and can reopen Phase 2.
- Prefer existing exact brand material and simple native geometry. Extract a clean source if it can be separated without captions, chrome, UI structure or halos. For obscured or fused art, manually reconstruct or generate a standalone layer. Record image-derived versus newly authored, crop bounds, alpha, resolution, and the variant it reproduces.
- Compare candidate assets against the reference at actual size and density. Use vectors for appropriate linework, clear alpha and bounded pixel dimensions for raster effects, static gradients or cached draw for light. Check edge artifacts, color match, and APK/decoded-memory cost. Keep legible content and real touch targets above decoration.
- If a suitable exact asset cannot be recovered, compare original recreation, generation, and free lawful alternatives. Select by fidelity and rights. External reference browsing, modifying, and creating are authorized after activation. Paid resources and obligations require the owner's explicit authorization. Keep visual dependencies and fonts bundled for offline use.

## Asset entry requirements

Record ID, asset purpose and coverage IDs, file/hash and source path or URL, author/provider, date acquired, applicable license and required attribution, permission for modification, local bundling and intended distribution, changes, final resource path, and any issue with using the asset. Save the applicable notice. For generated or project assets record provenance and basis of use. Avoid unclear rights, unauthorized third-party designs, and real private photos. Future mockup assets may be preview-only; mark that clearly. Standalone synthetic comparison fixtures should live outside the packaged app except when an explicit production fallback requires them. These entries and measurements are still pending where reconstruction has not started.
