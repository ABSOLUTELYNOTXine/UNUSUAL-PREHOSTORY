# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis attack transition.** The existing RUN cycle remains the body/limb base during either original tail-whip clip. A separate five-tick stationary pause now occurs before the attack state starts; horizontal motion, navigation and the move-control destination are stopped during the pause and strike, while the existing hit timing and historical keyframes remain unchanged. The new pause passed the exact-HEAD Build #224 source-pair, regression and Forge build gates; in-world timing and animation playback still need verification.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** Build #224 (run `46133410251`, source `171616b5fcee7a4b371779f06dab1a57bc3396d4`) passed the Windows 2022 / Java 17 source, regression, DataGen, resource, UV, Forge compilation, JAR and Release gates. Coelophysis and Hesperornis in-world behavior remains unaccepted until tested in Minecraft.

7. **Hesperornis ground turning.** Land wandering now uses a 10-degree-per-tick maximum body-yaw change instead of the shared controller's 90-degree default. The adjustment is local to Hesperornis; in-world turning still needs verification.

## Explicit species decisions

- **Coelophysis — active; exact-HEAD Build #224 passed.** The historical source, all seven original animation definitions, species-local target rules, randomized tail whips and the five-tick stationary preparation phase passed strict source-pair, regression and Forge build gates. Dedicated-server startup, launched-client animation playback and in-world combat remain separate acceptance gates.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #224 (run `46133410251`, exact source commit `171616b5fcee7a4b371779f06dab1a57bc3396d4`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The Coelophysis combat suite passed 6/6; user-reported regression tests passed 5/5, including Hesperornis ground turning; strict model/renderer/atlas source-pair validation passed 27/27; packaged-texture checks passed 5/5; UV regression tests passed 5/5. Forge DataGen, strict generated-resource/JSON checks, the full Forge build, JAR validation/checksums, Actions artifact upload and private Release publication all succeeded. In-world acceptance remains separate.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46133410251
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46133410251-attempt-1
Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46133410251-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46133410251-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
Main JAR SHA-256: `10b6fc09ee0a4fb35e1235e8fde09b3ce246da18e78d60af433500da7606d77c`
All-in-one JAR SHA-256: `2bc1e6b9cbf715a7872faa3a4ada35a068aebd22ab17d28e64fd1f91c408803d`

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
