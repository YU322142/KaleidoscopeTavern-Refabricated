# Development Status

This repository is a frozen snapshot of the Fabric 1.21.11 port. No further feature development is planned for this snapshot.

## Included in this snapshot

- Fabric 1.21.11 source migration and registration wiring.
- Dedicated-server startup smoke test with the mod, Create, Jade, and Reliable Recipe Viewer loaded.
- Bar cabinet, glass bar cabinet, cellar cabinet, circular rack, tilted rack, holder, and glassware-holder display fixes.
- Three-dimensional block-state rendering for block items displayed inside storage blocks.
- Transparent cutout registration for the glassware holder and empty glassware models.
- Cellar cabinet block properties restored to the upstream hardness and wood behavior.

## Not developed

- There is no automated unit or game-test suite in this branch; Gradle reports `test NO-SOURCE`.
- The dedicated-server smoke test does not validate client-only rendering, shaders, GUI layout, or visual parity. Those require a client launch and manual or screenshot-based QA.
- No release automation, CI workflow, changelog, or versioned publication process has been added.
- Optional integrations were not exhaustively tested. The smoke test only confirmed server-side initialization for the integrations available in the development runtime.
- Existing TODO/FIXME markers, compatibility edge cases, and null-return branches inherited from the port remain for future review; they were not expanded in this frozen snapshot.
- Other Minecraft versions and loaders are outside this branch's completed scope. Do not assume that the 1.21.11 Fabric result applies to 1.20.1, 1.21.1, NeoForge, or later versions.

## Verification

The final source compiled with Gradle, and the dedicated server reached `Done` and shut down cleanly after saving all dimensions. The server log contained no ERROR, FATAL, exception, or crash report entries.

## Licensing and redistribution

- Source code is distributed under the BSD 3-Clause License in `LICENSE-CODE`.
- Resource files are distributed under CC BY-NC-SA 4.0 in `LICENSE-ASSETS`.
- Keep the original copyright notices, license files, and upstream attribution when redistributing. The CC BY-NC-SA resource license prohibits commercial use and requires ShareAlike for adaptations.
- This snapshot is an unofficial Fabric port and is not the official upstream project.
