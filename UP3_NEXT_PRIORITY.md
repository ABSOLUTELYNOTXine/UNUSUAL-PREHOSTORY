# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis aggro/attack T-pose.** Build #252 showed the previous attack-only IDLE overlay did not cover the aggressive approach and recovery. `idleAnimationState` now remains active on every non-sleeping tick, and the model applies RUN/WALK plus complementary IDLE whenever `isRunning()` is true or an attack state is active. The locomotion weight matches `animateWalk()` and becomes zero when the walk phase cannot apply, so IDLE supplies the full base pose during acceleration/braking/stop frames. Original tail-only clips remain last and their keyframes are unchanged. Source correction commit `6e0c0fbb30cfadf2a38c6f09bc1749d86b0c3830`; exact-HEAD build and in-game acceptance are pending.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** Build #252 (run `46155506246`, source `24e28c988faec6a6c99469fa70de9202d5e19044`) passed the Windows 2022 / Java 17 source, regression, DataGen, resource, UV, Forge compilation, JAR and Release gates. It predates the newest Coelophysis chase/IDLE fix in commit `6e0c0fbb30cfadf2a38c6f09bc1749d86b0c3830`; that commit still needs a fresh build. In-world animation acceptance remains pending.

7. **Hesperornis land behavior.** The original `PrehistoricMoveControl` / `PrehistoricLookControl` pair and inherited `PrehistoricBodyRotationControl` have been restored and passed Build #252. The user's newer report is limited to sharp turns during wandering; leave that separate issue untouched during the current Coelophysis fix.

## Explicit species decisions

- **Coelophysis — active.** Historical source and all seven original animation definitions are preserved. Build #236 verified the chase-during-strike behavior and seven focused combat tests. Commit `c8eb0d2` restores that goal behavior. The broader chase/attack RUN/IDLE base and always-active non-sleeping IDLE state are now in `6e0c0fbb30cfadf2a38c6f09bc1749d86b0c3830`; exact-HEAD CI and in-world animation acceptance are pending.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #252 (run `46155506246`, tested source `24e28c988faec6a6c99469fa70de9202d5e19044`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline and published the last package before the newest Coelophysis correction. In-game testing found its IDLE overlay only covered active tail-whip ticks, not the entire aggressive chase/recovery. The current source now keeps IDLE active whenever Coelophysis is not sleeping and applies the complementary IDLE base whenever RUNNING or attacking. Hesperornis' rejected yaw-lock was removed in the same prior source line; its restored land controls remain unchanged here. The current Coelophysis source change still needs exact-HEAD build and in-game acceptance.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46155506246
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46155506246-attempt-1
Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46155506246-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46155506246-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

## General port gate
## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
