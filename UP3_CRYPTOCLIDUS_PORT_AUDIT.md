# Cryptoclidus — current Forge port audit

Last reconciled: 2026-11-22  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Donor: UP2 2.0.0 / Minecraft 1.21.1 / NeoForge 21.1.235  
Pinned donor source: original-mods/Unusual-Prehistory-2-old-main/ (read-only), subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69.

## Current status

**Source integration is present. Build acceptance is failed/pending. Runtime acceptance has not started.**

The entity, AI/land-water behavior, model, animation definitions, renderer and emissive glow layer are in the Forge target. The target also contains entity/attribute/model-layer/client renderer/sound registrations, spawn egg, Cryptic Fossil, embryo, tags, transmogrification recipe, advancements, Paleopedia, language and donor-derived sound/texture assets.

The latest downloadable test build is run 45015849915 on source HEAD a67862b95a836c582b90e527d05491e246b7eaff. It failed at compileJava. No JAR or private test Release was published. The full compiler log is available from the Actions run.

## Confirmed compiler diagnostics

Five unresolved-symbol errors came from three causes:

1. Cryptoclidus.java imports com.barlinc.unusual_prehistory.entity.utils.SmoothAnimationState. That package does not contain the class. The existing Forge target class is com.barlinc.unusual_prehistory.utils.SmoothAnimationState, as used by the target mob bases.
2. Cryptoclidus.java imports net.minecraft.world.level.pathfinder.PathType. That is the donor-side type name; the Forge 1.20.1 target uses BlockPathTypes.
3. CryptoclidusGlowLayer.java imports com.barlinc.unusual_prehistory.utils.UP2ColorUtils. That utility does not exist in the target source tree. Inspect available target color/render conventions and use an appropriate target-side equivalent; do not add a broad utility solely to retain the donor call.

The wrong SmoothAnimationState import also causes unresolved symbols for both animation-state fields. That accounts for the five diagnostics.

The runData task did not complete because compileJava failed in its task graph. Do not treat this as a generated JSON/data issue.

## Donor behavior and content inventory

- Entity: unusual_prehistory:cryptoclidus; MobCategory.WATER_CREATURE; donor dimensions 1.7 x 1.25; eye height 1.1; tracking range 10.
- Attributes: 20 health, 0.15 movement speed, 6 attack damage, donor step height 1.1 (verify the target Forge attribute mapping during the source fix).
- Amphibious navigation/control switching: land ground navigation with WATER malus 8; water smooth amphibious navigation with WATER malus 0; donor swimming controls and water travel behavior.
- Day/night water entry/exit preferences and player aggression; inspect the actual donor goal conditions rather than relying on Paleopedia wording.
- Aquatic target filter: squid, glow squid, cod and tropical fish. Player targeting is conditional on daylight and attackability.
- Piscivore diet/temptation; breeding with donor variant inheritance.
- Species attack sequence: movement speed 1.5, attack sound at tick 1, strike check at tick 10 and 2.0 range, 20-tick sequence and cooldown 5. Preserve exact donor semantics.
- Model atlas is 128 x 128. Model parts and animations cover land idle/walk, swim idle/swim/fast swim and bite.
- Renderer has an emissive glow layer.
- Nine custom OGGs: attack1, death1, hurt1, hurt2 and idle1-idle5. Step sound reuses vanilla frog step sounds at pitch 0.8; no dedicated step OGG.
- Seven target PNG resources: body/glow textures, Paleopedia icon/render/unknown-render images, embryo icon and Cryptic Fossil sprite. Verify every exact path from the renderer/item models.
- Spawn egg, Cryptic Fossil, embryo and recipe: fossil -> one embryo, 1.0 XP, 1,200 ticks.
- Target/recipe mapping tags, Mesozoic egg/fossil/mob categories, obtain/revive advancements, creative-tab placement, translations and Paleopedia page are present in source.
- The pinned donor has no Cryptoclidus biome spawn placement rule. Do not invent one.
- Donor Paleopedia entry points to obtain_cryptoclidus_egg, while the actual donor advancement is obtain_cryptoclidus_embryo. The target corrects the dangling reference to the real embryo advancement; do not restore the broken ID.

## Required next steps

1. Fix the three compiler causes above.
2. Re-audit the whole Cryptoclidus source for 1.21.1-only APIs and compare each adaptation with working Forge 1.20.1 examples in the current target. Do not assume the five reported diagnostics are the only possible next issues.
3. Run the full downloadable test build on the exact current main HEAD, windows-2022 only.
4. Inspect the published JAR contents and checksums; verify the direct downloadable Release asset.
5. Run dedicated-server startup and Forge client/model-layer bake.
6. Complete every Cryptoclidus runtime item in UP3_RUNTIME_AUDIT_TASKS.md.

Do not call Cryptoclidus complete after source integration or compilation alone.