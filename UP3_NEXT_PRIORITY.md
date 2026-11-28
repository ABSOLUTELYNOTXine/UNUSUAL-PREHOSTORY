# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Coelophysis attack animation layering.** The Build #236 chase-during-strike and locked 17-tick tail-whip behavior remain. During an active attack, RUN is selected while RUNNING and WALK otherwise. IDLE is applied with an explicit weight of `1 - locomotionWeight`, where locomotionWeight uses the same `limbSwingAmount * 2.5` clamp as `animateWalk()` and is forced to zero when `limbSwing` is zero. This bypasses the smoothed IDLE factor ramp during attacks: RUN/WALK and IDLE always sum to a complete base pose, and IDLE is 100% at a full stop or whenever the walk phase cannot apply. Original tail-only clips remain last in the animation order and their keyframes are unchanged. Exact-HEAD CI and in-game animation acceptance for this correction are pending.
2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID is preserved and now uses Talpanas' `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. A hit creates a baby Hesperornis using the common projectile egg lifecycle. This does not add a placeable incubation block.
3. **Footprint Fossil.** The relic now uses common rarity (no blue rarity name) and its English display name is "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Added five Ammonite records mapped to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. All use the variant codec's default equal weight and no extra biome/time/weather restrictions. The user's latest working 1.20.1 JAR was not available in the current conversation/Library, so these entries restore functional random selection but do not claim exact legacy spawn weighting.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` manually registers `ClientForgeEvents`; the no-shader report still needs client runtime diagnosis.
6. **Exact-HEAD CI.** Build #231 (run `46143565672`, source `819eeadf75f5871946e5676e67d9d7b6b4be50fc`) passed the Windows 2022 / Java 17 source, regression, DataGen, resource, UV, Forge compilation, JAR and Release gates. In-world Coelophysis animation and Hesperornis path behavior remains unaccepted until tested in Minecraft.

7. **Hesperornis original land behavior.** Restore `new PrehistoricMoveControl(this)` and `new PrehistoricLookControl(this)` on land. Remove `HesperornisLandMoveControl`, `HesperornisLandLookControl` and the custom body-yaw lock so Hesperornis inherits the standard `PrehistoricBodyRotationControl`. Leave water-specific controls unchanged.

## Explicit species decisions

- **Coelophysis — active.** Historical source and all seven original animation definitions are preserved. Build #236 verified the chase-during-strike behavior and seven focused combat tests. Commit `c8eb0d2` restores that goal behavior and adds the two-state RUN/IDLE attack base; exact-HEAD CI and in-world animation acceptance are pending.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #248 (run `46150796107`, exact source `0cd6c4826e3e5888ca0a5bad1913c1d6732fce02`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline and published a JAR. The user's in-game check rejected the Hesperornis body-yaw lock and exposed the Coelophysis stop-transition T-pose. The current source reverts the custom land/body rotation controls and restores the standard controller pair, while Coelophysis receives the complementary IDLE layer under attack locomotion; exact-HEAD validation for these corrections is pending. In-world acceptance remains separate.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46143565672
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46143565672-attempt-1
Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46143565672-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46143565672-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

## General port gate
## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
