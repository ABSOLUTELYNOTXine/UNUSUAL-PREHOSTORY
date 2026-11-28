# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis attack transition.** The existing RUN cycle remains the body/limb base during either original tail-whip clip. A separate five-tick stationary pause now occurs before the attack state starts; horizontal motion, navigation and the move-control destination are stopped during the pause and strike, while the existing hit timing and historical keyframes remain unchanged. The new pause is source-integrated but not yet exact-HEAD build-verified.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** Build #209 verified the earlier source state. The new Coelophysis and Hesperornis edits are committed but have not yet been sent through a new exact-HEAD build. No in-game behavior is considered accepted until tested in Minecraft.

7. **Hesperornis ground turning.** Land wandering now uses a 10-degree-per-tick maximum body-yaw change instead of the shared controller's 90-degree default. The adjustment is local to Hesperornis; in-world turning still needs verification.

## Explicit species decisions

- **Coelophysis — active.** The historical source, seven original animation definitions, species-local target rules and initial combat extension passed Build #209. The new five-tick stationary pre-attack phase is source-integrated but not yet covered by an exact-HEAD build. Dedicated-server startup, launched-client animation playback and in-world combat remain separate acceptance gates.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #209 (run `46081186883`, source commit `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The Coelophysis combat regression suite passed 5/5 tests; Forge DataGen, strict resource/model/sound validation, ModelPart UV audit, Gradle build, distributable JAR integrity/checksum validation, Actions artifact upload and private test Release publication all succeeded. In-world client/server AI and animation acceptance remain separate.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46081186883
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46081186883-attempt-1

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
