# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis tail-whip pose.** During either existing tail-whip clip, the model now runs the existing RUN cycle as its base body/limb pose before applying the tail-only animation. This prevents the stationary default T-pose without editing the historical tail keyframes. Source is updated; client playback still needs in-world confirmation.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** The current patch is committed and its GitHub-hosted `windows-2022` / Java 17 build is running. No in-game behavior is considered accepted until tested in Minecraft.

## Explicit species decisions

- **Coelophysis — active; source and package build-verified.** It hunts rabbits, retaliates only against an eligible player attacker, and randomly selects either existing mirrored tail-whip animation. Both attack states are connected to the entity and model; damage, hit timing, recovery, pathing and chase limits are documented in `UP3_COELOPHYSIS_COMBAT_AUDIT.md`. Build #209 and all five focused combat tests passed; only client/server runtime acceptance remains.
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
