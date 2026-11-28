# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis attack rewrite.** A target entering tail reach triggers one immediate transition: stop navigation and horizontal motion, choose one original mirrored tail-whip, then set its synchronized attack state in the same goal tick. The locked clip plays for the full 17 ticks; a target switch or brief range loss does not abort or reselect it. The stored target receives one tick-3 hit if still alive and in reach/LOS; otherwise the swing completes and can miss. Existing IDLE is the stationary body/limb base and the original tail-only clip overlays it. The five-tick pending pause is removed. Source, strict historical pair and regression tests passed exact-HEAD Build #231; in-world playback still needs testing.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** Build #231 (run `46140324323`, source `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed the Windows 2022 / Java 17 source, regression, DataGen, resource, UV, Forge compilation, JAR and Release gates. In-world Coelophysis animation and Hesperornis path behavior remains unaccepted until tested in Minecraft.

7. **Hesperornis ground turning.** The 10-degree cap was the wrong fix: it prevented the land movement controller from turning toward path waypoints quickly enough and caused circle-walking. The special cap is removed and Hesperornis again uses `new PrehistoricMoveControl(this)`; swimming controls are unchanged. This reversion passed Build #231; test ground wandering in Minecraft.

## Explicit species decisions

- **Coelophysis — active; exact-HEAD Build #231 passed.** Historical source and all seven original animation definitions are preserved. The immediate stop/IDLE-base tail-whip sequence, one locked 17-tick clip, one tick-3 hit and recovery passed strict source-pair, regression and Forge build gates. Dedicated-server startup, launched-client animation playback and in-world combat remain separate acceptance gates.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #231 (run `46140324323`, exact source commit `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. Coelophysis tests passed 7/7; user-reported regression tests passed 5/5; strict model/renderer/atlas source-pair validation passed 27/27; packaged-texture and UV tests passed 5/5 each. Forge DataGen, strict resources/JSON, full Forge build, JAR integrity/checksums, Actions artifact upload and private Release publication all succeeded. In-world acceptance remains separate.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46140324323
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46140324323-attempt-1
Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

## General port gate
## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
