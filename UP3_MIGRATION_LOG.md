> **Chronological history only — not a current handoff.** This file preserves the steps, source diffs, donor blob mappings and test evidence recorded at the time of each change. Later entries supersede earlier ones, and even the final historical entry may predate the live main HEAD. Do not take a next task, branch name, runner configuration, build conclusion or species progress count from this journal. For current instructions and status, read AI_START_HERE.md, UP3_NEXT_PRIORITY.md and UP3_PORT_STATUS.md. Before changing code, verify the live main HEAD, current source and latest GitHub Actions result.

# UP3 migration journal

Last updated: 2026-11-22

## Pinned project roles

- Target branch: `main` (post-migration active implementation branch)
- Target source HEAD before batch 001: `d6b686a34b608556b1f7518736b989d39ae9ac6c`
- Target platform: Minecraft 1.20.1, Forge 47.2.x, Java 17
- Target template: official UP2 1.4.3 Forge source, repository `platypushasnohat/Unusual-Prehistory-2-old`, branch `1.20.1`, commit `650280961b9d1c294bb5a2c1d210d977e0be5d09`
- Current donor location: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/original-mods/Unusual-Prehistory-2-old-main/` (read-only)
- Donor commit: `1130eda9daf841486721cdb4c955009e5c3dadb9`
- Donor directory tree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
- Donor platform: UP2 2.0.0, Minecraft 1.21.1, NeoForge 21.1.235, Java 21

The donor directory is a read-only source snapshot. New UP2 2.0.0 species and supporting code are taken from it and adapted to the Forge 1.20.1 target. Do not modify the donor snapshot or copy its NeoForge build configuration.

**Repository migration note (2026-11-22):** the donor snapshot was mirrored from the former `Xinees/up2-recap` repository into this repository's `original-mods` branch without changing the donor source subtree (`534107f09cf3b3ade3b0a29057ef3a5b63389e69`). The current mirror branch commit is `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; the original source import commit `1130eda9daf841486721cdb4c955009e5c3dadb9` remains as historical provenance. Entries below intentionally preserve the repository and branch names that applied when each migration batch was recorded.


## Migration batch 001: Antarctopelta

### Donor Java source and original blob IDs

All paths below are relative to `Unusual-Prehistory-2-old-main/src/main/java/com/barl_inc/unusual_prehistory/`.

| Donor source | Donor blob |
|---|---|
| `entity/mob/mesozoic/Antarctopelta.java` | `ce73c4e0e283b1684a4c045717e019077690a2ee` |
| `entity/ai/goals/PrehistoricPanicGoal.java` | `0fd2480b5648e65a8785682a79e2ba7a7b4e7275` |
| `entity/ai/goals/PrehistoricBabyPanicGoal.java` | `710edfcc5e166f341041450633c5729bc8e2eff9` |
| `entity/ai/goals/PrehistoricWanderGoal.java` | `c628f1d43dc35a4d0d79de0e3b365242f18cf00a` |
| `client/models/entity/mob/mesozoic/AntarctopeltaModel.java` | `70c5a20bae6bf55e0de3986b874ec823869e6fe7` |
| `client/renderer/entity/mob/mesozoic/AntarctopeltaRenderer.java` | `4f13ce60505b0396e62478abcc24673757808d56` |
| `client/animations/entity/mob/mesozoic/AntarctopeltaAnimations.java` | `e22dbbb32535f550017fa38a1a0d8625b5cef6af` |

### Target Java source added

- `entity/mob/mesozoic/Antarctopelta.java`
- `entity/ai/goals/PrehistoricPanicGoal.java`
- `entity/ai/goals/PrehistoricBabyPanicGoal.java`
- `entity/ai/goals/PrehistoricWanderGoal.java`
- `client/models/entity/mob/mesozoic/AntarctopeltaModel.java`
- `client/renderer/entity/mob/mesozoic/AntarctopeltaRenderer.java`
- `client/animations/entity/mob/mesozoic/AntarctopeltaAnimations.java`

### Target code changed

- `registry/UP2Entities.java`: adds the Forge entity registration and a builder-consumer overload so dimensions/tracking can be retained without a parallel fake entity type.
- `registry/UP2Items.java`: adds the donor-coloured spawn egg and `snow_shovel_fossil`.
- `registry/UP2SoundEvents.java`: adds hurt, death, idle and step sound events.
- `registry/UP2ModelLayers.java`: adds the model layer.
- `events/ModEvents.java`: registers the donor attributes.
- `events/ClientModEvents.java`: registers renderer and model layer.
- `client/models/entity/UP2Model.java`: adds the donor's entity-aware `faceTarget` behavior so the head/neck do not track a target while the mob is eepy or sitting.

### Exact behavior preserved

The entity class retains the donor:
- priority/order and parameters of Float, baby panic, herbivore temptation, wander, follow-parent, player-look, random-look and hurt-by-target goals;
- refusal-to-move behavior while eepy/sitting and grounded;
- herbivore diet tag;
- projectile damage immunity;
- idle animation state, baby/adult walk speeds;
- ambient/hurt/death/step sound callbacks;
- offspring creation and variant inheritance;
- fallback texture and spawn-time variant selection.

The three AI goals are copied as their own implementations. Do not substitute target `LargeBabyPanicGoal` or `LargePanicGoal`: their water-search parameters and panic movement semantics differ from the donor.

### Forge 1.20.1 API mappings (not mechanic substitutions)

**Entity dimensions, eye height and tracking**
- Donor dimensions are `1.4F x 1.4F`, eye height `1.1F`, tracking range `10`.
- 1.20.1 Forge does not expose the 1.21.1 `EntityType.Builder.eyeHeight(1.1F)` call.
- The port overrides the protected, non-final `LivingEntity.getStandingEyeHeight(Pose, EntityDimensions)` hook and returns the exact donor value `1.1F`. In Forge 1.20.1, `Entity.getEyeHeight(Pose, EntityDimensions)` is final on `LivingEntity`, so it is not the override point for living mobs.
- Entity type builder retains `sized(1.4F, 1.4F)` and `setTrackingRange(10)`.

**Step height**
- Donor attribute is `Attributes.STEP_HEIGHT = 1.1D`.
- Forge 1.20.1 uses `ForgeMod.STEP_HEIGHT_ADDITION` on top of vanilla's 0.6F base max-up-step.
- Port value: `ForgeMod.STEP_HEIGHT_ADDITION.get() = 0.5D`, yielding total `1.1F`.
- Do not set the Forge addition to 1.1 (that would overstep), and do not drop the attribute.

**Other source mappings**
- Package prefix: `com.barl_inc.unusual_prehistory` -> target `com.barlinc.unusual_prehistory`.
- Client distribution imports: NeoForge `Dist` / `OnlyIn` -> Forge 1.20.1 equivalents.
- Herbivore tag package: donor `tags.UP2ItemTags` -> target `registry.tags.UP2ItemTags`.
- Donor model's partial-tick idle helper call maps to the target's available `UP2Model.animateIdleSmooth` overload.
- Renderer texture path was corrected from the donor renderer's non-existent `textures/entity/mob/antarctopelta.png` to the actual donor/target path `textures/entity/mob/antarctopelta/antarctopelta.png`.

### Resource files and tag integration

| Target resource | Donor blob |
|---|---|
| `assets/unusual_prehistory/textures/entity/mob/antarctopelta/antarctopelta.png` | `e86c96c397d13678c66f5693dc2ff646bb838086` |
| `assets/unusual_prehistory/textures/item/snow_shovel_fossil.png` | `c899568456caa8af6dddf640f688e91ea9422035` |
| `assets/unusual_prehistory/sounds/entity/mob/antarctopelta/death1.ogg` | `04d25cf8931f538f788dc7a3d9a23964c1258305` |
| `assets/unusual_prehistory/sounds/entity/mob/antarctopelta/hurt1.ogg` | `da857609af216daa1a2be7f5cb96ec6caff7ea94` |
| `assets/unusual_prehistory/sounds/entity/mob/antarctopelta/idle1.ogg` | `ed8dcd9cba135ba3945ce3f24caf425cb40bc29c` |
| `assets/unusual_prehistory/sounds/entity/mob/antarctopelta/idle2.ogg` | `a864ef7364e71091bd4f2f0ce76b86ae309a9c94` |
| `assets/unusual_prehistory/sounds/entity/mob/antarctopelta/idle3.ogg` | `7474732f77af4ea0bc26a4d6d42a41c97b7222cf` |
| `assets/unusual_prehistory/models/item/antarctopelta_spawn_egg.json` | `d1aaa9d6efdd855226de4eaa4f770bde2465d5fb` |
| `assets/unusual_prehistory/models/item/snow_shovel_fossil.json` | `e6dc329b5e3732d99705a09c6ba8968f132afba6` |
| `data/unusual_prehistory/tags/items/recipe_mappings/antarctopelta.json` | `2aab6739a0026b818c606de08a119678a832baf6` |
| `data/unusual_prehistory/tags/items/mesozoic_fossils.json` | target list extended with `snow_shovel_fossil` |
| `data/unusual_prehistory/tags/entity_types/mesozoic_mobs.json` | target list extended with `antarctopelta` |

The two tag paths were merged into the target's existing Forge 1.20.1 plural directories (`tags/items`, `tags/entity_types`); unrelated target list entries were retained. The target `lang/en_us.json` was merged, not replaced. Added translations for entity name, spawn egg, fossil item and four sound subtitles. The target `sounds.json` was merged, not replaced. Added four donor definitions; step audio uses the donor's five vanilla pig-step samples at pitch 0.86.

### Donor-side omissions intentionally not fabricated

- The donor `UP2BiomeModifierProvider.bootstrap()` is empty and there is no Antarctopelta biome spawn modifier or custom spawn predicate. No natural spawn rule was invented. The species is registered with the donor spawn egg.
- There are no Antarctopelta `mob_variant` JSON definitions in the pinned donor tree; fallback texture behavior is retained.
- The donor Patchouli page references advancements `obtain_antarctopelta_egg` and `revive_antarctopelta`, but neither advancement JSON exists in the pinned donor tree. The page is not copied until those true progression definitions are located.
- The donor has several `antarctopelta_egg` textures, including a filename with an embedded space, but the pinned donor tree has no matching active registration/use path. They are not copied as active content.

### Verification state

- Source/registry/resource changes: committed in `943c15453dc91e0ab719ff977ddb8285175f2c9e`.
- API audit: the initial species implementation used the correct `LivingEntity.getStandingEyeHeight` hook. A later edit briefly changed it to the final `Entity.getEyeHeight` method; this was reverted. Do not repeat that intermediate incorrect mapping.
- Gradle compile: pending.
- Resource validation: pending.
- JAR inspection: pending.
- Dedicated-server startup: pending.
- Client startup, model bake, renderer and animation: pending.
- In-world AI, breeding, damage immunity, sound and spawn-egg test: pending.

Never conflate "source copied", "registered", "compiled", "server-started", "rendered", and "in-world behavior verified". Mark each only when its evidence exists.



## Migration batch 002: Aquilolamna

### Donor Java source and original blob IDs

All paths are relative to `Unusual-Prehistory-2-old-main/src/main/java/com/barl_inc/unusual_prehistory/`.

| Donor source | Donor blob |
|---|---|
| `entity/mob/mesozoic/Aquilolamna.java` | `119666969a06d9d9b60cdc4b6033788177d98a1f` |
| `entity/ai/goals/PrehistoricSwimGoal.java` | `444d783be1661bdb2625be2fb637d38190b3bca4` |
| `client/models/entity/mob/mesozoic/AquilolamnaModel.java` | `c7a465c840d80f382e3c3d454fcd24a43799843c` |
| `client/renderer/entity/mob/mesozoic/AquilolamnaRenderer.java` | `64f710db2f14f028e865b99661d28631b8a56a0a` |
| `client/animations/entity/mob/mesozoic/AquilolamnaAnimations.java` | `ed241b7ea4709360f3b76ddfc932c8538a1e47ce` |

### Donor resources and original blob IDs

| Donor resource | Donor blob |
|---|---|
| `assets/unusual_prehistory/textures/entity/mob/aquilolamna/aquilolamna.png` | `001c05a52b9f7a855b218dd46628b6bb138fb35e` |
| `models/item/aquilolamna_spawn_egg.json` | `d1aaa9d6efdd855226de4eaa4f770bde2465d5fb` |
| `tags/item/diet/piscivore.json` | `02d8a5b5df68822da8adc49c2ead61f0c5cf8384` |
| `tags/item/recipe_mappings/aquilolamna.json` | `9603d83e4884639eeb390b7f7011b061ca3e6b16` |
| `tags/entity_type/stethacanthus_avoids.json` | `4ddf768e2c49834be7dda98633a3a03d79d8953b` |

### Target Java source and registration

Added:
- `entity/mob/mesozoic/Aquilolamna.java`
- `entity/ai/goals/PrehistoricSwimGoal.java`
- `client/models/entity/mob/mesozoic/AquilolamnaModel.java`
- `client/renderer/entity/mob/mesozoic/AquilolamnaRenderer.java`
- `client/animations/entity/mob/mesozoic/AquilolamnaAnimations.java`

Updated:
- `registry/UP2Entities.java`: `aquilolamna`, `WATER_CREATURE`, dimensions `2.5F x 0.7F`, tracking range `10`.
- `registry/UP2Items.java`: spawn egg colors `0x896a42` / `0xfbf6ea`.
- `registry/UP2ModelLayers.java`: Aquilolamna main layer.
- `events/ModEvents.java`: donor attributes.
- `events/ClientModEvents.java`: renderer and layer definition.
- `registry/tags/UP2ItemTags.java`: `DIET_PISCIVORE` and `AQUILOLAMNA_RECIPE_MAPPINGS`.
- `entity/mob/base/PrehistoricAquaticMob.java`: donor tilt/roll state, interpolation and `tickRotations`.
- `entity/mob/base/PrehistoricMob.java`: donor body-yaw state and parameterized `tickTailYaw(maxYaw, yawMultiplier)`, while leaving the old no-argument tail behavior intact for existing 1.4.3 mobs.
- `utils/SmoothAnimationState.java` and `client/models/entity/UP2Model.java`: partial-tick animation interpolation and donor-compatible idle/swim animation overloads.

### Exact species behavior retained

- Attributes: 16 health and 0.7 movement speed.
- Goal order and values: panic at priority 1 (1.8 speed, radius 16, height 8); piscivore temptation at priority 2 (1.2 speed); avoidance at priority 3 (8-block range, 1.8 speed, using `STETHACANTHUS_AVOIDS`); donor swim goal at priority 4 (1.0 speed, interval 20, radius 16, height 8).
- `PrehistoricSwimGoal` retains the donor stuck detection (40 checks), proximity handling and random-swimmable-position selection. It was not replaced by vanilla `RandomStrollGoal`.
- Water travel retains the donor movement order, 0.9 velocity damping, and the 0.005 upward correction when colliding horizontally while pathfinding with eyes in water. The method was placed on this species because the 1.4.3 target has no matching `UP2MobUtils.travelInWater` helper.
- Rotation values: maximum tilt 45 degrees, maximum roll 45 degrees, roll-per-yaw 2.0; tail yaw maximum 20 degrees and multiplier 0.25.
- The target's normal no-argument tail update is suppressed only for this species; Aquilolamna calls the donor parameterized body/tail update once per tick. Other legacy species retain the old target implementation.
- Swim, fast-swim, idle-swim and flop animation state usage is retained. The model receives the donor partial-tick values and uses matching scale/speed parameters.
- Piscivore diet, avoidance tag, breeding, inherited variant, fallback texture, hurt/death/flop sounds and spawn-time variant selection are retained.

### Forge 1.20.1 mappings and intentional target-platform behavior

**Eye height and render resources**
- Donor entity dimensions are (2.5F 	imes 0.7F), eye height 0.35F and tracking range 10.
- Entity builder dimensions/tracking map directly to the Forge 1.20.1 builder. Eye height is returned from `LivingEntity.getStandingEyeHeight(Pose, EntityDimensions)`.
- The donor renderer points at `textures/entity/mob/aquilolamna.png`, but the pinned donor actually contains the texture under `textures/entity/mob/aquilolamna/aquilolamna.png`. The target renderer uses the existing actual asset path and the entity fallback path agrees with it.

**Aquatic rotation support**
- The 1.4.3 target `PrehistoricAquaticMob` did not have the 2.0.0 tilt/roll state. The donor fields and rotation interpolation are now ported to the shared target aquatic base.
- The target `PrehistoricMob` used a different, no-argument tail-yaw calculation. The donor body-yaw damping fields and overload were added without replacing the legacy method.

**Bucket API**
- Donor Aquilolamna explicitly reports `fromBucket() == false`, ignores `setFromBucket`, returns `STETHACANTHUS_BUCKET`, and uses `BUCKET_EMPTY_FISH` for pickup. Those species-specific semantics are retained; `canBucket()` is enabled because the 1.4.3 target base gates Bucketable pickup behind that method.
- The target aquatic base owns the 1.20.1 CompoundTag bucket serialization, so the donor's 1.21.1 `DataComponents` helper is not copied. The target base preserves age, pacification timer, egg origin, eating cooldown and variant data. Aquilolamna is not tameable, so the donor helper's owner UUID field is not needed for this species.
- **Known donor oddity preserved, not silently redesigned:** the donor explicitly returns the Stethacanthus bucket item for Aquilolamna. Verify intended release behavior with the original developer before changing this registry relationship.

**Tags, language and registration resources**
- Forge 1.20.1 plural tag directories are used: `tags/items/diet/piscivore.json` and `tags/items/recipe_mappings/aquilolamna.json`.
- The donor values for piscivore are raw and cooked fish common tags.
- The target `stethacanthus_avoids` list was merged with the donor list: existing target `mosasaurus` remains and donor `prognathodon` was added.
- Added spawn-egg model and English names for entity and spawn egg.
- Aquilolamna reuses the donor's Stethacanthus hurt/death/flop sounds; no fabricated Aquilolamna sound events or OGG files were added.

### Donor-side omissions intentionally not fabricated

- No Aquilolamna biome modifier, spawn placement or custom spawn predicate exists in the pinned donor tree. No natural spawn rule was invented. The species is available through its registered spawn egg.
- No Aquilolamna-specific sound definitions or sound files exist in the species source path; the class calls the Stethacanthus sound events.
- No additional advancement, Patchouli page or variant JSON was found for this species in the pinned donor tree.

### Verification state

- Source, registration, renderer/model, animation, texture, spawn egg and tag data are integrated into the batch tree.
- Gradle compile: pending.
- Resource/JSON validation: pending.
- JAR inspection: pending.
- Dedicated-server startup: pending.
- Client startup, model bake, renderer and animation: pending.
- In-world swim AI, avoidance, bucket handling, breeding, variant and sound tests: pending.

Do not mark this batch playable until those checks are completed. Source transfer and registration are not runtime verification.



## Forge API correction after the first CI compile

The first controlled build for the initial UP2 species batch (commit `fee1e0060aefb960a7f56d90a745de7e75a5e8c7`, run `44683308668`) reached `compileJava` and exposed two target-base integration omissions:

- The 1.4.3 target tag registry did not yet declare `DIET_HERBIVORE`. Added the tag key and the donor's `diet/herbivore.json` values: common vegetable foods, Minecraft leaves/saplings, and UP2 plant/aquatic-plant tags.
- The target `PrehistoricMob.finalizeSpawn` override has the Forge 1.20.1 signature `finalizeSpawn(ServerLevelAccessor, DifficultyInstance, MobSpawnType, SpawnGroupData, CompoundTag)`. Both Antarctopelta and Aquilolamna now forward that exact fifth argument to `super.finalizeSpawn`. Do not copy the donor's 1.21.1 four-argument override into this target.

The subsequent batch-002 build is associated with commit `8b36f8fb93d076339cccfe1b520e9b9adc2d6677`; its result must not be assumed after this API correction. The correction is staged as a separate source/resource update and requires its own build.



## Partial-tick animation API collision correction

A CI compile of batch 002 exposed duplicate Java signatures because the target `SmoothAnimationState` already used the same float-parameter signatures for animation speed/factor that the donor uses for partial-tick interpolation. Those methods cannot coexist as Java overloads.

The correction preserves the legacy API names and semantics for all existing models, while exposing donor-specific interpolation through distinct names:
- `SmoothAnimationState.animateWithPartialTicks(...)`
- `UP2Model.animateSmoothWithPartialTicks(...)`

Aquilolamna's model now calls the explicit partial-tick method. Its idle animation keeps the separate donor-compatible partial-tick overload. No existing `animate(..., speed)` or `animateSmooth(..., speed)` call was repurposed.

The batch-002 entity had also retained stale donor imports for `tags.UP2EntityTags` and `tags.UP2ItemTags`; these are corrected to the target's `registry.tags` package. This is a namespace mapping only, not a behavior change.

The build for commit `8b36f8fb93d076339cccfe1b520e9b9adc2d6677` failed on the duplicate overloads, wrong tag packages, plus the batch-001 missing herbivore key and old four-argument spawn signatures. The latter two are already fixed in `29e3080044d42f5890fac063f42becf7040da133`; the currently queued build must be checked separately. This correction requires another fresh CI build.



## Shared 2.0.0 behavior alignment discovered during Dire Wolf audit

The direct source comparison for Dire Wolf's inherited/shared systems found two additional 1.4.3-to-2.0.0 divergences. Both are corrected in the shared classes because they are donor-wide behavior, not DireWolf-only workarounds:

1. `PrehistoricMob.doEepyParticles()`: restored donor timing of 60 + random(20) ticks and donor particle position/zero velocity. The 1.4.3 base used 40 + random(20), offset the particle randomly above eye position, and supplied a nonzero X velocity. Dire Wolf's own `getEepyParticleVec()` override is retained and now feeds the donor algorithm.
2. `PrehistoricNearestAttackableTargetGoal`: both `canUse()` and `canContinueToUse()` now also reject tame mobs, matching the pinned UP2 2.0.0 implementation. This prevents tamed creatures from selecting/continuing hostile targets. The target 1.4.3 goal omitted this condition.

The Dire Wolf audit also compared the shared `PrehistoricBabyPanicGoal`, `PrehistoricPanicGoal` and `PrehistoricWanderGoal` against donor blobs `710edfcc5e166f341041450633c5729bc8e2eff9`, `0fd2480b5648e65a8785682a79e2ba7a7b4e7275` and `c628f1d43dc35a4d0d79de0e3b365242f18cf00a`; their behavior/source bodies already match (package/mapping namespace aside). No replacement was needed.

Because these are shared behavior changes, future AI should not revert them to the 1.4.3 implementations when resolving unrelated old-mob regressions. Compare any affected legacy entity behavior against UP2 2.0.0 before changing them again.


### Cenozoic entity tag integration

The donor `data/unusual_prehistory/tags/entity_type/cenozoic_mobs.json` includes `unusual_prehistory:dire_wolf`. The target's existing Forge 1.20.1 `tags/entity_types/cenozoic_mobs.json` was extended with only that migrated entity ID; other donor species remain out of the tag until their own port batches are integrated. The donor `cenozoic_eggs` tag does not include the Dire Wolf spawn egg, so it was not added there.


### Dire Wolf tail-state compatibility correction

The donor 2.0.0 base does not call a generic no-argument tail-yaw update each tick. The 1.4.3 target base does. Dire Wolf itself does not call the donor's parameterized `tickTailYaw(maxYaw, yawMultiplier)`, so allowing the target's automatic legacy update would add tail motion that is absent from the donor implementation.

Dire Wolf now overrides the target's no-argument `tickTailYaw()` with an empty override to suppress only that old automatic update. Its model still reads `getTailYaw(partialTicks)`, which remains zero unless the species implements a donor tail update.

The shared target `getTailYaw(float)` now also returns exactly `0.0F` for passengers, as the donor base does. Non-passenger interpolation is unchanged.


## Legacy UP2 Mosasaurus removed from Forge target (2026-11-20)

Removed the old 1.4.3 Forge Mosasaurus implementation from `up3/forge-1.20.1`, because the final combined project will take Mosasaurus from AP 1.0.0 instead.

Removed as one content unit:
- Entity and multipart classes: `Mosasaurus.java`, `MosasaurusPart.java`.
- Client implementation: model, renderer, held-mob layer and animation definitions.
- Entity, spawn egg and embryo registrations; entity attributes, spawn placement, renderer/model-layer registrations and four sound-event registrations.
- Mosasaurus-specific food, pacification, target/grab and banner-pattern registrations/tags.
- Mosasaurus spawn-egg/embryo models, advancement, embryo recipe, species tags, Patchouli entries in both locales, sound definitions/OGGs, textures (body, banner, shield, Paleopedia icon/image and embryo) and translations.
- The Mosasaurus entry was removed from shared `mesozoic_mobs`, `mesozoic_eggs` and `mesozoic_banner_pattern` tags.

Retained unrelated shared content: the general Mesozoic banner-pattern recipe and `surge_fossil`. The donor UP2 2.0.0 `UP2Items` source labels `SURGE_FOSSIL` as Prognathodon-related, so it is not part of the removed Mosasaurus content.

No AP entity or resource was copied or modified. The future integrated Mob must come from `Average-Prehistory-main/` and keep the `average_prehistory` namespace.


## Mosasaurus removal compile-cleanup follow-up (2026-11-20)

CI run `44738132249` for removal commit `125c5be1a819d59bcb151a875b554d4364deae67` failed at `:compileJava` because the source generators and creative tab still referenced the deleted Mosasaurus entity/item/sound/tag symbols. Corrected the full stale reference set in the 8 affected source files listed in `UP3_PORT_STATUS.md`.

The old Mosasaurus was also removed from:
- sound and translation generation;
- item model, item tag and entity tag datagen;
- old embryo transmogrification recipe generation;
- revival advancement generation (Onchopristis now follows Majungasaurus);
- creative tab spawn egg / embryo listing.

Do not remove `SURGE_FOSSIL`: UP2 2.0.0's donor marks it as Prognathodon-related. The old 1.4.3 recipe that transmogrified it into a Mosasaurus embryo was removed because that embryo is no longer part of UP2.0 and Prognathodon is not yet ported.

The stale DireWolf import was corrected to `com.barlinc.unusual_prehistory.utils.SmoothAnimationState`, the actual class package. Current compile status remains pending until a build of this cleanup commit finishes.


## CI correction after Mosasaurus removal

Workflow run `44739208411` on cleanup commit `5ea85173ff147f555547efc7924777da0fbf625e` failed at `:compileJava` because removing the legacy Mosasaurus advancement line also accidentally removed the declaration of `reviveOnchopristis`, while the Pachycephalosaurus advancement still referenced it. This was a dangling source-generation reference, not an entity migration/API error.

The declaration has been restored from the UP2 2.0.0 donor sequence using the existing Forge 1.20.1 mapping:
`reviveMajungasaurus -> reviveOnchopristis (ONCHOPRISTIS_SAC) -> revivePachycephalosaurus`.
Do not replace this with an invented predecessor or omit the Onchopristis entry.


### Forge 1.20.1 ambient leash API mapping

CI run `44741857690` for batch-003 commit `263a117a981b289bfdc00adf155ca826c052bc20` failed at `:compileJava` on the `AmbientMob.canBeLeashed()` override. The donor's 1.21.1 no-argument signature does not exist on the Forge 47.2 / Minecraft 1.20.1 target. Forge 1.20.1 exposes `Mob.canBeLeashed(Player)`; the target now overrides that exact signature and returns false, preserving donor no-leash behavior without an inert shim. The repeated build must validate this correction before batch 003 is considered compile-clean.


## Species migration batch 004: Saltopus

**Donor source pin:** `Xinees/up2-recap/main/Unusual-Prehistory-2-old-main/`, commit `1130eda9daf841486721cdb4c955009e5c3dadb9`.

### Donor Java sources and original blob IDs

| Donor source (relative to `src/main/java/com/barl_inc/unusual_prehistory/`) | Blob |
|---|---|
| `entity/mob/mesozoic/Saltopus.java` | `862cba23bee24e3c4c47c265403835088a22afa1` |
| `entity/ai/goals/RandomLeapGoal.java` | `b6440245eb1f8a8076923215ee5161e07cd50744` |
| `entity/utils/LeapingMob.java` | `fe60c533803bca8a45a008e4697f115c336e1833` |
| `client/models/entity/mob/mesozoic/SaltopusModel.java` | `4b25615140c1504b2d8385f465d3785f565a7967` |
| `client/renderer/entity/mob/mesozoic/SaltopusRenderer.java` | `8529bfaf1e0eb32d1a6531fe234b3194575d8390` |
| `client/animations/entity/mob/mesozoic/SaltopusAnimations.java` | `77880e5bbbf56e955022bf3fa7eecbb565540c5a` |
| `registry/UP2Entities.java` | `41dfce8c1df83567a59ad0a7eae8e45c2c45e718` |
| `registry/UP2Items.java` | `fc2280175600641b348091e0d176417d065f114c` |
| `datagen/server/UP2ItemTagProvider.java` | `100a5e8297df237d66a838cb3642c8fb7cc1a7a0` |
| `datagen/server/UP2EntityTagProvider.java` | `388b66276b0e5968ce7c99a70053ab30e80d6aa7` |

### Target source and data map

| Target file | Purpose |
|---|---|
| `src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Saltopus.java` | Complete entity state, custom jump/move controllers, leap event synchronization, animations, breeding and variant lifecycle |
| `src/main/java/com/barlinc/unusual_prehistory/entity/ai/goals/RandomLeapGoal.java` | Full donor random leap goal, random land destination, line-of-sight validation, leap velocity and goal flags |
| `src/main/java/com/barlinc/unusual_prehistory/entity/utils/LeapingMob.java` | Adds donor `onLeap()` default, which switches the synchronized `LEAPING` state |
| `src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/SaltopusModel.java` | Original model hierarchy and animation binding |
| `src/main/java/com/barlinc/unusual_prehistory/client/renderer/entity/mob/mesozoic/SaltopusRenderer.java` | Client renderer with corrected path to the real donor texture |
| `src/main/java/com/barlinc/unusual_prehistory/client/animations/entity/mob/mesozoic/SaltopusAnimations.java` | Full donor animation definitions (66,676 source bytes) |
| `src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java` | Entity ID, dimensions 0.8 x 1.2 and tracking range 10 |
| `src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java` | Spawn egg with donor colors `0xbef2ec` / `0x617392` |
| `src/main/java/com/barlinc/unusual_prehistory/registry/tags/UP2ItemTags.java` | `DIET_INSECTIVORE` and `SALTOPUS_RECIPE_MAPPINGS` |
| `src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java` | Insectivore values and spawn-egg recipe mapping |
| `src/main/java/com/barlinc/unusual_prehistory/datagen/UP2EntityTagProvider.java` | Adds Saltopus to `MESOZOIC_MOBS` |
| `src/main/java/com/barlinc/unusual_prehistory/events/ModEvents.java` | Entity attribute creation |
| `src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java` | Renderer and model-layer registration |
| `src/main/java/com/barlinc/unusual_prehistory/registry/UP2ModelLayers.java` | `saltopus#main` model layer ID |
| `src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java` | Spawn egg in the prehistoric creative-tab section |

Generated/asset files:
- `src/main/resources/assets/unusual_prehistory/textures/entity/mob/saltopus/saltopus.png`
- `src/generated/resources/assets/unusual_prehistory/models/item/saltopus_spawn_egg.json`
- `src/generated/resources/assets/unusual_prehistory/lang/en_us.json`
- `src/generated/resources/data/unusual_prehistory/tags/entity_types/mesozoic_mobs.json`
- `src/generated/resources/data/unusual_prehistory/tags/items/diet/insectivore.json`
- `src/generated/resources/data/unusual_prehistory/tags/items/recipe_mappings/saltopus.json`

### Behavior preserved

- Attributes: 8 health, 10 attack damage, 0.3 movement speed and donor step height 1.5.
- Forge 1.20.1 represents the 1.5 total step height as `ForgeMod.STEP_HEIGHT_ADDITION = 0.9D` on top of the vanilla 0.6 baseline.
- Entity size 0.8 x 1.2, eye height 1.1 and tracking range 10.
- Goal selector order/parameters retained: Float (0); panic speed 2.2 (1); RandomLeapGoal chance 80 / max distance 16 / vertical strength 1.0 (5); insectivore Tempt speed 1.0 (6); Wander speed 1.0 (7); player look range 10 and random look (8).
- The dedicated Saltopus jump/move controls, landing delay (9 or 5 ticks based on speed), path-height-sensitive jump power, leap state synchronization, byte-1 jump event, jump sound, direction/body rotation, zero fall damage and no block trampling remain in the copied entity.
- Retains donor Eepy particle offset, idle/jump/leap animation state selection, inherited variant on offspring and spawn variant selection.
- No extra attack mechanic was added. Donor's attack animation state is present as a field but is not activated by the entity or model.
- Food and Tempt behavior use the shared `diet/insectivore` tag. Exact donor items: Spider Eye and Fermented Spider Eye.
- Saltopus reuses donor sound events `DROMAEOSAURUS_IDLE`, `DROMAEOSAURUS_HURT` and `DROMAEOSAURUS_DEATH`; the jump sound is vanilla `RABBIT_JUMP`. No species-only sound event or OGG exists in this feature.
- Donor `UP2BiomeModifierProvider.bootstrap()` is empty and Saltopus has no separate natural-spawn predicate/placement. No biome spawn rule was invented; the species is available through its spawn egg.

### Forge 1.20.1 API mappings

- Donor 1.21.1 `SynchedEntityData.Builder` override was mapped to Forge 1.20.1 `defineSynchedData()` plus `entityData.define(LEAPING, false)`.
- Donor four-argument `finalizeSpawn` was mapped to Forge 1.20.1's five-argument overload including nullable `CompoundTag`, forwarding it to the base.
- Donor `Path.getNextEntityPos(this.self())` became the target 1.20.1 `getNextEntityPos(this)`.
- The target `UP2Model` uses explicit partial-tick animation helpers. The model's three smooth animation calls now use `animateSmoothWithPartialTicks` to avoid treating partial tick as animation speed and to preserve existing 1.4.3 helper overloads.
- `Attributes.STEP_HEIGHT` is not used on the Forge target; it is mapped to the Forge step-height modifier as described above.
- `LeapingMob.onLeap()` is retained as the donor default and is called by the complete `RandomLeapGoal`, not replaced with an entity-specific shortcut.

### Important donor texture-path defect corrected

The donor `SaltopusRenderer` refers to `textures/entity/mob/saltopus.png`, but the actual PNG in the pinned donor tree is at `textures/entity/mob/saltopus/saltopus.png` (blob `142826fe28bfcb0a7769834b3791c2ed0576e940`, 1,881 bytes). The fallback texture path in the donor entity also points to the nested path. The target renderer was corrected to the real nested PNG. Do not reintroduce the renderer's incorrect flat path; doing so would display the missing purple/black texture.

The donor model layer tree and animation part names are copied together. The complete `SaltopusAnimations` class is retained; no animation definition was dropped. Runtime client model bake and in-world visual inspection are still required after CI.

No Saltopus loot table, embryo/egg item, fossil, crafting/transmogrification recipe, advancement or structure is present in the pinned donor content for this entity. The only species recipe-mapping entry is the spawn egg. Do not invent these missing content types.

### Verification state

Source integration and the resource path audit are prepared in this batch. Compile/JAR/dedicated-server/client renderer verification must be recorded after the exact batch commit runs through CI. A successful dedicated-server smoke test does not verify client model bake or texture rendering.


### CI compile correction for batch 004

GitHub Actions run `44747012855` on target commit `ab7351a03d3dd6661f50be4d801104253bd2cbf0` reached `:compileJava` and failed because `Saltopus.java` imported `UP2ItemTags` from the donor package path `com.barlinc.unusual_prehistory.tags`. The target Forge tree declares this class in `com.barlinc.unusual_prehistory.registry.tags`; the import has been corrected to that actual target package. This is a package-path mapping only. The diet tag, temptation goal and entity behavior are unchanged.

The same log reports a `StackOverflowError` after the primary Java compile failure. Treat it as secondary until a fresh build after the import correction confirms whether it persists. Batch 004 remains unverified until the new CI run reaches and passes the JAR, resource and dedicated-server checks. Client renderer/model bake and in-world visual checks are separate and still required.


### Second Saltopus compile correction on 2026-11-20

The verification runs on commit `17b98bb777a83c0f0af1c20861914a982e2b37d3` (`44754119073`, `44754118845`) confirmed two further `:compileJava` errors after the tag import was corrected:

1. Forge 1.20.1 exposes only `LivingEntity.getJumpPower()`; UP2 2.0.0's 1.21.1 source calls the newer `getJumpPower(float)` overload. Saltopus passes `power / 0.42F` to scale the 0.42 base jump strength to the selected 0.4F/0.7F leap. The 1.20.1 equivalent is now `power + this.getJumpBoostPower()`, retaining the vanilla jump-boost contribution without using the unavailable 1.21 overload.
2. Saltopus landing behavior references the separate `gastric_brooding_frog_step` sound event. The donor definition uses four vanilla frog step sounds at pitch `0.93F`; no dedicated OGG files are required. The Forge target now registers the exact event, adds the matching sound-definition provider entry and subtitle translation. This preserves the donor event ID and pitch instead of substituting another sound.

The `StackOverflowError` appeared after the compiler reported source errors and is not yet classified as an independent failure. Re-evaluate it after a clean `:compileJava`. Saltopus is not accepted until the new commit passes compilation, JAR verification, resource-reference validation and dedicated-server smoke. Client model bake and in-world visuals remain separate acceptance checks.


## UP2 2.0.0 species 007: Nihohae

Donor: pinned UP2 2.0.0 source tree `Unusual-Prehistory-2-old-main`.

### Behavior and compatibility mapping

- Uses the existing Forge `PrehistoricAquaticMob` base unchanged, retaining its 1.20.1-compatible water navigation, shallow-water hooks, custom bucket NBT, variant serialization and persistence additions.
- Preserves the donor's species settings: 12 health, 1.25 movement speed, 5 attack damage; swim/random-look/look-at-player goals; aquatic leap; boat-follow goal; dolphin sounds/particles; tilt/roll/tail rotation; animation states; piscivore diet; variant selection and offspring variant inheritance.
- Added isolated `NihohaeSwimmingMoveControl` and `NihohaeLeapGoal`. The donor's leap clearance checks are preserved without overwriting the shared target `AquaticLeapGoal`.
- Mapped donor water travel to its exact movement sequence (`moveRelative`, `MoverType.SELF`, 0.9 velocity damping and 0.005 upward collision correction) without copying unrelated 1.21 bucket component APIs from the donor utility.
- Converted entity synchronized-data registration to Forge 1.20.1's no-argument `defineSynchedData()` form.
- Mapped the donor model's partial-tick smooth animation calls to the target `UP2Model.animateSmoothWithPartialTicks` API; full donor geometry and animation definitions remain.

### Content and resources

- Registered `nihohae` as a `WATER_CREATURE` with donor dimensions, attributes, spawn egg colors, renderer and model layer.
- Added `nihohae_embryo`, `dolphin_fossil`, Cenozoic egg/fossil tags, the Nihohae recipe-mapping tag, the original 1200-tick transmogrification recipe and its recipe advancement.
- Copied the original entity texture, paleopedia icon, embryo texture and dolphin fossil texture. Added spawn egg, embryo and fossil model JSONs.
- The donor uses vanilla dolphin sound events and particles; there are no custom Nihohae OGG files or sound-event registrations.
- No Nihohae biome-modifier/spawn-placement entry, variant JSON, or bucket item was found in the pinned donor tree. None was invented. The inherited Forge base's bucket functionality remains disabled for Nihohae unless the mob explicitly opts in (it does not).

### Verification

Source/resource integration is committed. The new exact-HEAD Forge workflow must pass compile, JAR verification, resource-link validation and dedicated-server smoke before Nihohae is build-verified. Client model bake and in-world swimming/leap/texture checks remain pending.


### Nihohae Forge 1.20.1 compile contract correction (2026-11-20)

CI run `44761882190` and UP3 run `44761881987` on `a09b9c29574a0491604c64ce77a2fb1684d405cc` reached `:compileJava` and reported six Java errors:

- The target Forge `PrehistoricAquaticMob` implements `Bucketable` for legacy aquatic species. Unlike the donor 2.0.0 base, the Forge base therefore needs the required `getBucketItemStack()` method even for species which do not opt into bucket capture. The base now returns `ItemStack.EMPTY` by default while `canBucket()` remains false; species with real bucket items override it. Nihohae does not gain a bucket item or pickup behavior.
- Forge 1.20.1's `PrehistoricMob.finalizeSpawn` signature includes the target `CompoundTag` argument. Nihohae now forwards that argument and keeps donor variant selection unchanged.
- The existing Forge `PrehistoricMoveControl` has a private `prehistoricMob` member and does not declare donor `doStrafing(boolean)`. Nihohae's isolated controller now stores its own entity reference and declares the donor helper overload without an invalid `@Override`; its movement algorithm is unchanged. The existing target control and other mobs remain untouched.

The same Gradle run printed a `StackOverflowError` after the compiler errors. Reassess only after the corrected Java sources compile. Do not count Nihohae as build-verified until the corrected exact HEAD passes JAR verification, resource validation and dedicated-server smoke; client rendering remains separate.


## UP2 2.0.0 species 008: Hesperornis

Donor snapshot: `Xinees/up2-recap/main/Unusual-Prehistory-2-old-main/`, pinned donor commit `1130eda9daf841486721cdb4c955009e5c3dadb9`.

### Entity behavior and Forge 1.20.1 mapping

- Entity type is `WATER_CREATURE`, size `0.8F × 1.9F`, eye height `1.7F`, tracking range 10. Attributes: health 10, movement speed 0.25, attack damage 2, step height 1.2. Forge 1.20.1 represents step-height increase through `ForgeMod.STEP_HEIGHT_ADDITION`; the donor 1.2 value is mapped to +0.6 over the vanilla 0.6 base.
- Preserves the `PrehistoricAmphibiousMob` inheritance and land/water controller switching. The land controller remains the target's Forge `PrehistoricMoveControl`; swimming uses the already ported donor-compatible `NihohaeSwimmingMoveControl` implementation with the donor Hesperornis parameters (85 max X turn, 10 max Y turn, 0.4 water speed). No shared controller was replaced.
- Preserves the 6000-tick default land/water transition thresholds: new isolated `AmphibiousEnterWaterGoal` and `AmphibiousLeaveWaterGoal` are mapped from the donor goals to accept the actual `PrehistoricAmphibiousMob` base. The existing target `EnterWaterGoal` / `LeaveWaterGoal` still operate on legacy `SemiAquaticMob` and were intentionally not changed. `AmphibiousWanderGoal` is added from donor and reuses the already matching `PrehistoricWanderGoal`; `PrehistoricSwimGoal` and `PrehistoricPanicGoal` reuse existing target implementations.
- Donor `UP2MobUtils.travelInWater` is not present in the 1.4.3 Forge target. Its exact movement sequence is mapped inline: move-relative, self move, 0.9 velocity damping, and the 0.005 upward correction on horizontal collision while the eye is in water and pathfinding. This does not add a new approximate helper.
- Preserves the synchronized `SWIM_TYPE` integer (clamped 0..3) and NBT persistence, 4 distinct swim cycles, idle/swim-idle/attack states, bubble particles, water/land dimensions, breeding variant inheritance and piscivore diet. The donor's existing `readAdditionalSaveData` implementation does not call super; it has not been silently rewritten.
- Forge 1.20.1 API mappings: no-argument `defineSynchedData()`; five-argument `finalizeSpawn(..., CompoundTag)`; `UP2ItemTags` uses `registry.tags`; movement control is mapped to the already verified target implementation. The target `PrehistoricAquaticMob` base is retained, including Forge bucket/NBT support for legacy species; Hesperornis itself does not gain bucket pickup.

### Registrations and acquisition

- Added `hesperornis` entity registration, attributes, renderer, `UP2ModelLayers.HESPERORNIS` and the client layer bake.
- Spawn egg uses donor colors `0x24274c` and `0xf09f57`; added `HESPERORNIS_RECIPE_MAPPINGS` containing only that spawn egg. Added the entity to `MESOZOIC_MOBS`.
- No Hesperornis biome modifier, spawn-placement callback, natural spawn rule, egg block/item registration, embryo, transmogrification recipe, recipe advancement, loot table or structure appears in the pinned donor tree. No such content was invented.
- The donor does contain `textures/item/hesperornis_egg.png`, which is preserved as a resource, but does not register a corresponding egg item or item model in `UP2Items`. Do not convert that image into a new item without source evidence.

### Model, animation, texture and sound assets

- Full donor `HesperornisModel` and `HesperornisAnimations` copied; the complete animation source is 253,575 bytes. Existing target `UP2Model` supports the donor partial-tick idle-animation calls used by this model. Renderer uses `entity.getVariantTexture()`.
- Exact texture paths copied: `textures/entity/mob/hesperornis/hesperornis_orange.png` (fallback texture), `textures/entity/mob/hesperornis/hesperornis_red.png`, `textures/gui/paleopedia/icons/hesperornis.png`, and `textures/item/hesperornis_egg.png`. No donor variant JSON exists for Hesperornis, so no custom variant record was fabricated; the fallback remains the orange texture.
- Registered sound events `hesperornis_hurt`, `hesperornis_death`, `hesperornis_idle`, `hesperornis_step`. Copied six donor OGGs: hurt1/hurt2, death1, idle1/idle2/idle3. Step uses the existing frog-step sound set at pitch 0.9, just as the donor does; there are no Hesperornis step OGGs.
- Added matching sound definitions, subtitle translations, generated `sounds.json`, English localization, spawn-egg model JSON and the Forge 1.20.1 plural `tags/items/recipe_mappings/hesperornis.json`. Generated entity tag JSON is updated under `tags/entity_types/mesozoic_mobs.json`.

### Verification state

Source and resource integration is committed; CI for this exact Hesperornis HEAD is pending. Do not count it as build-verified until Forge compile, JAR validation, resource-reference validation and dedicated-server smoke pass. Client model-layer bake and in-world checks (orange fallback, red asset path availability, swimming cycles, land/water switching, vertical movement and sound playback) remain separate requirements.


### Hesperornis compile correction

Forge run `44768790699` on Hesperornis commit `4ed2544ca48644ce89e2c7288278aed5b8de1737` reached `:compileJava` and reported two invalid constructor declarations: the newly renamed classes `AmphibiousEnterWaterGoal` and `AmphibiousLeaveWaterGoal` still had constructor names `EnterWaterGoal` and `LeaveWaterGoal`. The constructors are now renamed to match their new classes. No goal conditions, thresholds, target selection or movement logic changed.

The same Gradle log reported `StackOverflowError` after those Java compiler errors. This remains unclassified; rerun the full build after the constructor correction to see whether it persists independently. Hesperornis is not build-verified until the corrected HEAD passes compile, JAR, resource audit and dedicated-server smoke.


### Second Hesperornis Forge API correction

The corrected-constructor Forge run `44769754324` and UP3 run `44769754225` then exposed two remaining 1.20.1 source-mapping issues in `Hesperornis.java`:
- `SmoothAnimationState` is located in the target port's `com.barlinc.unusual_prehistory.utils` package, not `entity.utils`.
- Forge/Mojmap 1.20.1 names the pathfinding malus enum `BlockPathTypes`, so the donor `PathType.WATER` maps to `BlockPathTypes.WATER`.

These changes preserve the same animation-state class and the exact zero WATER path malus; they change no AI conditions or timings. The two current build logs showed these errors before a trailing Gradle `StackOverflowError`. Rerun exact-HEAD CI after both corrections; Hesperornis is not verified until compile/JAR/resource/dedicated-server checks pass.


### Third Hesperornis Forge 1.20.1 mapping correction

Forge run `44770803496` on `d12e0454` found the following remaining 1.21 API assumptions:
- `EntityType.Builder.eyeHeight`, `EntityDimensions.withEyeHeight`, `Entity.getDefaultDimensions`, `AgeableMob.getAgeScale` are not available in this 1.20.1 target.
- Forge's `ForgeMod.STEP_HEIGHT_ADDITION` is a `RegistryObject<Attribute>`, so the attribute builder must receive `.get()`.

Hesperornis now uses target `getDimensions(Pose)` and `getStandingEyeHeight(Pose, EntityDimensions)`. The swimming box remains `0.8×1.1`, scaled by the target's baby state (0.5 for baby, 1.0 adult); the donor eye heights remain 0.9 in water and 1.7 on land with the same age scaling. Land dimensions continue to come from the registered `0.8×1.9` entity type. The step-height attribute now uses `ForgeMod.STEP_HEIGHT_ADDITION.get()`. These are API translations only; no movement, AI, animation, swim-state, sound or texture behavior changed.

The UP3 run `44770803445` is still checking the prior commit `d12e0454`. The new exact-HEAD runs must complete compilation, JAR verification, resource-reference validation and dedicated-server smoke before Hesperornis can be marked build-verified.


## UP2 2.0.0 species 009: Hynerpeton package

Pinned donor snapshot: `Unusual-Prehistory-2-old-main/`, commit `1130eda9daf841486721cdb4c955009e5c3dadb9`. Target branch: `up3/forge-1.20.1`.

Implemented as a self-contained amphibious species, retaining the current Forge `PrehistoricAmphibiousMob` contract and avoiding changes to shared controllers/goals. Land/water control swaps, path malus, donor water-travel damping/upward correction, panic/avoidance/temptation, enter/leave-water, swimming, amphibious wander, look and randomized bask goals are preserved. Donor AI thresholds and speeds are mapped directly to existing target goals.

Full Hynerpeton model and animation class were copied. Target animation calls were mapped to the Forge 1.20.1 `UP2Model` partial-tick API. The renderer uses `getVariantTexture()`, because the donor renderer's flat texture path is invalid: only `textures/entity/mob/hynerpeton/hynerpeton.png` exists.

Bucket capture uses the current Forge bucket implementation. In addition to the parent's variant/age/from-egg/pacification values, Hynerpeton writes/reads `Pacified` and `Owner`, with legacy string-owner conversion. No new bucket interaction implementation was added.

A dedicated `RaftEggBlock` and persisted timer fields in `ExtraDataBlockEntity` retain the donor raft incubation rules: water-only support, 1.5px layer, 24,000 ticks (12,000 with bubble column), timer pause under `PREVENTS_EGG_HATCHING`, frogspawn hatch sound, one hatchling plus 1-in-5 extra, baby/fromEgg flags, spawn finalization and owner summon criterion. The donor invokes its parent EggBlock constructor with `hasStages=false`; the Forge port intentionally has no crack-stage progression for this block.

Registrations and data:
- Entity category/dimensions/attributes; client renderer and model layer.
- Spawn egg colors `0x292623` / `0xefa32b`; one-stack water bucket item.
- `hynerpeton_eggs` block and water-placement item; block loot/model/state and egg/bucket/spawn-egg item models.
- `COMBUSTIBLE_FOSSIL → HYNERPETON_EGGS` transmogrification, 1,200 ticks; recipe-mapping tag includes spawn egg, fossil, egg block item and bucket.
- Added Paleozoic entity/egg tags and revive/obtain advancement sources and generated JSON.
- Custom sound IDs reuse donor Diplocaulus sound files already present in target (death1, hurt1-2, idle1-4). Step sound is vanilla frog steps at pitch 0.9. No Hynerpeton OGG files exist in donor.
- Added body/block/egg-item/bucket textures and Paleopedia icon using exact donor blobs.

Source discrepancy: donor Paleopedia claims tail autotomy and an explosive detached tail; searching the entire pinned donor tree found no implementation, registration or referenced helper entity. The target entry describes only actual code-backed features. The donor's unregistered `hynerpeton_tail.png` is not converted into an item.

Verification state at time of this log update: source/resource package prepared, exact-HEAD build and static resource audit pending, and in-game client visual/behavior checks pending. The verified species count remains 8/34 until the acceptance checklist is complete.

 
### Hynerpeton raft egg correction after package commit

Follow-up commit `e127c7aec23b2228d3d799a52cfeb94947c6b623` corrects one parity issue found during post-commit source reinspection. The pinned donor constructs `RaftEggBlock` with `hasStages=false`, so the Forge target must not play `SNIFFER_EGG_CRACK` or increment the shared `HATCH` state. Both behaviors were removed. Hatchlings now appear centered at `pos.y + 0.5`, preserving the floating raft layer's placement. The dedicated Forge build and UP3 resource/build workflow must run on the corrected final HEAD; the first build triggered by package commit `b104027` predates this correction and must not be treated as final acceptance.

### Compile correction after the first Hynerpeton CI run

The first CI compile reported an unmatched method/class brace in the new `ExtraDataBlockEntity` hatch-time accessors. Corrected in the follow-up commit after `da7f96c`: `load(CompoundTag)` is closed before the hatch-time getters/setters, and the class now closes after those accessors. Do not treat the earlier build result as accepted. The final exact HEAD must pass compile, JAR verification, static resource validation and dedicated-server smoke.

### Paleopedia target-schema correction

The Hynerpeton entry now follows the live Forge branch's Paleopedia schema (`mob_entry_1` / `mob_entry_2`), matching existing `diplocaulus` and `hibbertopterus` entries. It uses the `revive_hynerpeton` unlock, existing Late Devonian era art, raft-egg clone display, and only code-backed bucket/piscivore/basking features. The older donor `mob_display` / `mob_features` entry format was not retained because it does not match this target branch's current entries.

### Hynerpeton compile fixes and exact fossil registration

The first Forge 1.20.1 compile reported API and missing-registry errors. The package now maps eye height through `getStandingEyeHeight(Pose, EntityDimensions)` instead of the unavailable 1.21+ `EntityType.Builder.eyeHeight`, calls the target one-argument `TamableAnimal#setTame(boolean)`, uses public visibility for the Block API overrides, and uses the existing static item-registry import in the model provider.

The fossil dependency was not replaced with a different existing fossil. Donor UP2 registers the specific `COMBUSTIBLE_FOSSIL` for Hynerpeton; the target branch lacked that registration. Added it through the existing `registerFossilItem("combustible")` helper, its item model provider entry, exact donor texture, generated model, language key, and retained it as the input in the existing 1,200-tick transmogrification recipe and recipe-mapping tag.

The exact source build after these changes remains pending. Do not mark Hynerpeton verified or increase the 8/34 counter until the resulting HEAD passes compile, JAR verification, resource-reference audit and dedicated-server smoke; client model/render checks are also separate.


## User runtime test feedback: Forge navigation remapping (2026-11-20)

The first in-game test of the Hynerpeton package build entered a new world but crashed on the first active Saltopus navigation tick. The JVM raised `AbstractMethodError` for `ExtendedNavigator.getPath()`. The call path was `SmoothGroundNavigation.followThePath()` -> `ExtendedNavigator.attemptShortcut()`.

Cause: `ExtendedNavigator#getPath()` duplicated the vanilla `PathNavigation#getPath()` signature. Forge 1.20.1 reobfuscation remapped the concrete override as a Minecraft method, but the custom interface dispatch still expected the unmapped interface name. This is not a Saltopus-specific AI defect; any mob using the affected smooth navigation can encounter it.

Fix: renamed the interface helper to `getNavigationPath()` and implemented it in all four `ExtendedNavigator` navigation types, delegating to `super.getPath()`. The helper algorithms now call the non-conflicting name. Added a CI source-contract guard. No pathfinding thresholds, node evaluators, shortcut collision checks or species AI were changed.

Do not count the fix accepted until exact-HEAD Forge build, resource audit, JAR verification, dedicated-server smoke and a user-side client/world test have succeeded.

## Generated resource synchronization and user log cleanup (2026-11-20)

The user-side client log showed stale generated JSON even though current Java datagen providers had already been corrected. `UP2AdvancementProvider` links Onchopristis after Majungasaurus; `UP2EntityTagProvider` no longer adds removed Mosasaurus to the relevant avoidance tags; `UP2SoundDefinitionsProvider` defines the gastric-brooding-frog step event. The committed generated JSON had not been refreshed. Both UP3 build and downloadable-test workflows now execute `./gradlew --no-daemon --stacktrace runData` before building, then package the regenerated `src/generated/resources`.

Manual source resource corrections: closed the malformed Simplified Chinese Kaprosuchus Paleopedia `image_tooltip` JSON string; removed vertical up/down blockstate variants from Transmogrifier because the registered facing property is horizontal only.

Do not silently change Lystrosaurus egg's missing fourth model variants based only on current log: the same variant references exist in both the pinned old Forge template and the pinned UP2 2.0.0 donor blockstate, while neither tree provides the corresponding fourth model JSONs. This is a confirmed inherited donor/template inconsistency, not caused by the latest port.

## Lystrosaurus unreachable fourth-egg blockstate cleanup (2026-11-20)

Removed `eggs=4,hatch=0/1/2` from `blockstates/lystrosaurus_egg.json`. The active Forge registration uses `MultipleEggBlock(..., maxEggs=3, ...)`; therefore a four-egg state cannot be placed or reached. All 1/2/3 egg state and hatch selectors remain untouched. This removes missing-model warnings for unreachable states without fabricating model assets or changing gameplay.

## CI runData daemon termination (2026-11-20)

Two separate UP3 jobs ran ForgeGradle 7.5.1 `runData` and all datagen providers completed successfully (`All providers took ...`, `HashCache ... written: 37`, `removed stale: 9`). Immediately afterward Gradle reported `DaemonDisappearedException`. This was not a generator/registry exception. The separate regular Forge 1.20.1 workflow built and dedicated-server smoke-tested the same HEAD successfully. The CI-only runData invocation now has `--max-workers=1` and a 2 GiB Gradle heap (`MaxMetaspaceSize=512m`) to reduce the process memory peak; the repository's normal 4 GiB Gradle configuration is unchanged.

## Data generation output validation after Gradle daemon exit (2026-11-20)

ForgeGradle 7.5.1 `runData` repeatedly writes all generated outputs and logs `All providers took` plus `HashCache` completion, then loses its no-daemon process with `DaemonDisappearedException`. The behavior reproduces with a 2 GiB daemon heap and one worker, so it is not treated as a confirmed heap exhaustion. UP3 workflows now capture the runData log and gate a fallback on both completion markers; `tools/verify_generated_resources.py` then parses every generated JSON and checks the Onchopristis advancement parent, three avoidance tags and gastric-brooding-frog step sound against current Java data providers. If either completion marker or any output check is missing, the workflow fails and does not package.

## Generated output sync for immediate client retest (2026-11-20)

To avoid blocking the fast downloadable test build on the ForgeGradle `runData` daemon shutdown defect, the exact stale generated JSON implicated by the first client log was synchronized directly from current Java providers:

- `revive_onchopristis.json` parent is now `revive_majungasaurus`, matching `UP2AdvancementProvider`.
- `stethacanthus_avoids`, `praepusa_avoids` and `coelacanthus_avoids` now match `UP2EntityTagProvider`, with Dunkleosteus, Drowned and Guardian only.
- `sounds.json` now contains `gastric_brooding_frog_step`, reusing the four vanilla frog step sounds at pitch 0.93, matching `UP2SoundDefinitionsProvider`.

The fast downloadable test workflow now runs `tools/verify_generated_resources.py` directly against the checked-in generated tree and then builds; it no longer waits for `runData`. The full UP3 verification workflow retains runData, completion-marker detection and generated-output validation. This makes the fast build independent of the Gradle daemon shutdown defect without weakening the generated-resource correctness gate.

## Strict source-resource audit correction (2026-11-20)

The first full audit after removing Transmogrifier's invalid vertical variants found that the JSON still had a trailing comma. This is now removed and the file parses as standard JSON. `potted_metasequoia_sapling.json` now uses explicit `minecraft:block/flower_pot` and `minecraft:block/dirt` textures rather than incorrectly resolving them in the mod namespace.

The two orphan item models `clathrodictyon_coral_fan.json` and `dead_clathrodictyon_coral_fan.json` have no corresponding item/block registration, model-provider entry or Java reference anywhere in the active target tree, and their referenced PNG files do not exist. They are removed instead of being given fabricated textures.

Both UP3 build workflows now run `tools/validate_resources.py --strict src/main/resources` before compilation. This enforces valid JSON and resolved target model/texture/sound references, in addition to the generated-resource semantic checks.


## User runtime QA comparison: Transmogrifier, Antarctopelta and Dire Wolf (2026-11-21)

Full task tracking and operator instructions: `UP3_RUNTIME_AUDIT_TASKS.md`.

### Transmogrifier model defect and target fix

Donor and target both used the parent `minecraft:block/orientable` for `models/block/transmogrifier.json` and `models/block/transmogrifier_active.json`, but supplied the directional aliases `down/east/north/south/up/west`. Those aliases do not satisfy the inherited orientable model's `bottom/side/front/top` texture variables. The parent mismatch is present in the pinned 1.21.1 donor too.

The target now uses `minecraft:block/cube` for both models, whose per-face texture variables match the supplied directional aliases. Existing face texture bindings and the valid horizontal-facing blockstate rotations are unchanged. The item model now specifies `"gui_light": "front"` to avoid default side-lighting in item presentation. All six inactive and five active side textures exist in both donor and target and their blob hashes match. This is a source fix only until client/in-world testing confirms block faces, active state, orientations and item lighting.

### Antarctopelta behavior comparison

Donor entity blob: `ce73c4e0e283b1684a4c045717e019077690a2ee`. Target entity at audit time: `76f9bcd15b25784f54ec1e1f685317a7715a9d4d`.

The donor and target goal lists match. Both use `HurtByTargetGoal` but neither installs `MeleeAttackGoal` or a species-specific melee goal; neither inspected `PrehistoricMob` base automatically adds a melee goal. The donor's `ATTACK_DAMAGE=9` is therefore not proof of an attack behavior. This is original donor behavior, not a port omission. Both entity implementations provide a hurt-sound callback, and their damage override excludes projectile damage only. Test valid player melee damage, sound, state interruption and target assignment separately. Do not add retaliation without documenting it as an intentional departure from UP2 2.0.0.

### Dire Wolf behavior and dorsal texture comparison

Donor entity blob: `74d0d25d16e148c832a1f2f13b3f1c3d009e4a62`. Target entity at audit time: `8e06a3fc40865041906fee588029c35ecdbb67bb`. Donor/target model UV and geometry match; the only model source differences are namespace/loader mappings and the partial-tick animation helper calls. The donor and target PNG are byte-identical at blob `2c1d2af431beb6b73ae8caca07d21bc2abfbd533` (128x128).

Both donor and target have a prey-filtered `PrehistoricNearestAttackableTargetGoal`, but no `HurtByTargetGoal` and no melee attack goal. The user-facing no-retaliation behavior is therefore present in the original donor. The donor renderer's flat texture location does not exist; the target renderer correctly uses `textures/entity/mob/dire_wolf/dire_wolf.png`. The remaining dorsal appearance concern is not fixed by changing that path; compare the actual rendered model or remove the complete species.

The user has indicated that Dire Wolf should be removed because the appearance and behavior are unacceptable. Removal is tracked as a complete dependency/resource-closure task in `UP3_RUNTIME_AUDIT_TASKS.md`; do not modify the read-only donor or leave dangling references.

The donor and target generated `dromaeosaurus_targets.json` both contain only `minecraft:chicken` (donor blob `d60366198b82ebde53b41035712dde8bea578c3e`; target blob `bd81d67959dabeb5d9819b0ef92c885327afa28d`). This confirms that Dire Wolf does not select players; moreover, neither source has a melee goal to attack even the selected chicken. The exact value list is part of the Dire Wolf behavior/removal finding above.

## Initial eight-species attack/retaliation source pass (2026-11-21)

A narrow source-level pass has now compared the goal/target declarations for all eight integrated species against the pinned 1.21.1 donor, including the relevant donor/target shared bases (`PrehistoricMob`, `PrehistoricAquaticMob`, `PrehistoricAmphibiousMob`, `AmbientMob`, and `AmbientWaterCrawlingMob`). None of these inspected bases installs a generic melee goal.

- Antarctopelta: `HurtByTargetGoal` + baby-only panic; no melee goal.
- Aquilolamna: panic, avoidance, swim and feeding goals; no target/melee goal.
- Dire Wolf: target tag contains only `minecraft:chicken`; no `HurtByTargetGoal` and no melee goal.
- Ampyx and Setapedites: water-crawl/swim goals only; ambient bases add no combat goals.
- Saltopus: panic and `RandomLeapGoal`; the leap chooses a random land position and applies movement, not damage. No target/melee goal.
- Nihohae: swim/look/aquatic breach/follow-boat goals; no target/melee goal. Its aquatic leap changes movement only.
- Hesperornis: `HurtByTargetGoal` plus panic/amphibious movement goals; no melee goal.

This is a limited answer to the "does it retaliate?" source question, not full behavior approval. The user-facing runtime checks for damage, hurt sounds, fleeing, state changes and visual response remain open. Full AI and per-animal content audits are tracked in `UP3_RUNTIME_AUDIT_TASKS.md`.

## Runtime fixes, content access audit and removal batch (2026-11-21)

### Aquilolamna movement-controller correction

The target species had been using the target's vanilla-backed `PrehistoricSwimmingMoveControl` wrapper around Minecraft's `SmoothSwimmingMoveControl`. The pinned UP2 2.0.0 donor uses the custom `PrehistoricSwimmingMoveControl` algorithm extending its prehistoric move-control base. These are not equivalent: the donor computes pitch toward the path point, limits yaw/pitch turns, applies the in-water speed modifier and scales turning speed. The target now uses a dedicated `AquilolamnaSwimmingMoveControl` adapted from that donor implementation. It is deliberately local to Aquilolamna so the behavior of legacy and other ported aquatic mobs is not changed. Runtime path following, turning and idle behavior still need client-world verification.

### Nihohae land air behavior

The pinned donor and target both override `handleAirSupply(int)` with an empty method. The parent aquatic base's normal air-depletion logic is therefore intentionally bypassed for Nihohae in both versions. Its ability to remain on land without drowning is donor behavior, not a regression. No change was made.

### Transmogrifier explicit block geometry

The first target correction changed the parent to `minecraft:block/cube`, but the user's latest client test still showed the missing-texture checkerboard. The newer target model removes inherited face mapping from the equation: both active and inactive Transmogrifier models now use `minecraft:block/block` as an empty parent and define a complete 16x16x16 cube with explicit north/south/east/west/up/down face bindings, UV rectangles and cull faces. Texture paths remain the existing donor-matched PNGs; the item model remains front-lit. Verify the built JAR and rendered world model before claiming success.

### Mob acquisition-content audit

The active target's missing creative-tab entries are now generated from a comparison of the current registered items/egg blocks and the actual tab contents. Missing content was added only when the item/block already existed in the donor-backed target registry.

- Antarctopelta: spawn egg + Snow Shovel Fossil; no laid egg/egg block in donor.
- Aquilolamna: spawn egg only; no fossil or laid egg/egg block in donor.
- Nihohae: spawn egg + Dolphin Fossil + embryo; no laid egg/egg block.
- Hesperornis: spawn egg only; no fossil or laid egg/egg block.
- Hynerpeton: spawn egg + Combustible Fossil + Hynerpeton water egg block + bucket.
- Ampyx, Setapedites and Saltopus: spawn egg only; no fossil, embryo or laid egg/egg block in donor.
- Existing registered mobs were checked too: previously omitted spawn eggs/fossils/buckets/egg blocks were made accessible in the creative tab. No new registry IDs or fabricated fossils/eggs were introduced.

Snow Shovel Fossil is now part of the Mesozoic fossil tag and Combustible Fossil of the Paleozoic fossil tag. The Java item-tag provider now emits Antarctopelta and Aquilolamna recipe-mapping tags so their already-existing generated mapping data will survive a fresh `runData`.

### Complete removal of Dire Wolf and Grug

Both species have been removed from the active target's entity and spawn-egg registries, entity attributes, renderer/layer registrations, sound events and definitions, damage-type registration, localization, model/animation/renderer/sound Java classes, textures, dedicated OGG files and obsolete generated resources. The Pummel and Snatch music disc is retained as independent content and was not deleted with Grug. Historical donor-comparison notes remain for audit provenance only. The pinned `main/Unusual-Prehistory-2-old-main/` snapshot was not modified.

The exact new commits require the configured full runData/build/resource validation workflow, post-build archive inspection and client tests. A branch source edit alone is not runtime proof.

## CI removal closure correction (2026-11-21)

The first full UP3 run after the removal batch reached `:compileJava` and found one remaining reference in `utils/ClientProxy.java`: a Grug import and `case 4` tickable-sound branch creating `GrugSound`. Those exact references are now removed. This was a compile-time stale-reference failure; DataGen itself did not complete because its task graph invokes `compileJava` before resource generation. The branch's separate generated `cenozoic_mobs.json` also still contained the removed Dire Wolf ID despite the Java entity-tag provider no longer listing it, so the stale generated value has been removed manually as well.

A second content-provider gap was found in the exhaustive fossil-model comparison: `SNOW_SHOVEL_FOSSIL` already had a texture and generated model JSON but was missing from `UP2ItemModelProvider`. It is now an explicit provider entry so future clean DataGen runs preserve it.

### Entity-period tag comparison correction (2026-11-21)

A final donor-vs-target comparison of `UP2EntityTagProvider` found that the target's `MESOZOIC_MOBS` list omitted two already-integrated species that the pinned donor explicitly includes: `ANTARCTOPELTA` and `AQUILOLAMNA`. Both are now added to the Java provider and the checked-in `mesozoic_mobs.json`. This corrects period classification without inventing any spawn, egg or fossil content.

## Final cleanup + validation result (2026-11-21)

Latest code HEAD: `c066eabef9cc16d39404d8969bf891ccee703114`.

Exact-HEAD UP3 verification run `44837031173` passed all steps: ForgeGradle `runData`, generated-resource verification, strict target resource JSON/model/sound validation, Forge 1.20.1 build, archive checks, source/reference asset audit and private release publication. Release: `up3-verified-44837031173-attempt-1`.

A separate standard Forge run `44837031175` passed Java compilation and distributable JAR existence checks; dedicated-server startup/common-Mixin smoke-test remained in progress at the time of the note. Client in-world visual and movement tests are still not verified.

All current active registered acquisition entries are exposed in the creative tab (113 acquisition items and 22 egg blocks); all 51 active fossil items and 22 egg blocks + 9 egg/embryo items are represented in the respective period tags. The target contains 42 active mob entity registrations, each with a registered spawn egg. No fossil/egg content absent from the donor was fabricated.

The Dire Wolf and Grug removal is complete in target code/resources/registries; immutable donor snapshots are untouched. The independent Pummel and Snatch disc remains. Transmogrifier explicit block models and Aquilolamna custom donor-derived movement controller are committed. Nihohae's no-drowning-on-land override matches the pinned donor.

## Aquatic and semi-aquatic movement parity pass (2026-11-21)

Compared the Forge 1.20.1 target against the pinned UP2 2.0.0 / Minecraft 1.21.1 donor for aquatic movement and water-transition AI. This pass was prompted by the user's report that Aquilolamna and other water mobs drift toward the surface and do not match donor behavior.

Target source fixes prepared:
- Replaced the thin vanilla `SmoothSwimmingMoveControl` wrapper with the donor's custom `PrehistoricSwimmingMoveControl` (adapted to the 1.20.1 target API).
- Routed donor-backed aquatic species using vanilla or duplicated swim controllers to the shared controller; preserved species-specific speed parameters and look controls.
- Restored the donor path-evaluation rules in `ExtendedNavigator` and `SmoothAmphibiousNavigation`.
- Rebased the target compatibility `SemiAquaticMob` on `PrehistoricAmphibiousMob` and `SchoolingAquaticMob` on `PrehistoricSchoolingAquaticMob`.
- Restored donor amphibious swim, wander and enter/leave-water goals and their species-specific timing for Diplocaulus, Kaprosuchus, Praepusa and Metriorhynchus.
- Added donor `SurfaceSwimGoal` to Praepusa only while eepy and replaced the target-only `WaterSleepingGoal(this, true)` with donor `EepyGoal(this, false)`. The former goal added an extra upward velocity and was not donor-equivalent.
- Restored Hibbertopterus's donor water movement controller, damping and vertical water impulses.
- Corrected Megalania's donor water behavior: shared pitch controller and look controller, `PrehistoricSwimGoal`, `AmphibiousWanderGoal`, 3000-tick water-exit delay, inherited amphibious navigation, and donor `EepyGoal`.
- Confirmed Brachiosaurus's water sinking impulse and slowdown are already donor-equivalent. Ampyx and Setapedites also retain their donor-matching vanilla swimming controls and water-crawler goals.
- Marked KimmeridgebrachypteraeschnidiumNymph as target-only (no counterpart in the pinned donor), so no parity claim is made for it; preserved its existing 400-tick water-entry behavior with a dedicated target-only goal. Corrected Onchopristis's remaining swimming look controller to the donor implementation.
- Removed Dunkleosteus's target-only downward correction and corrected Tartuosteus/Onchopristis eye-height discrepancies affecting fluid-eye checks.
- Applied the user's intentional Hynerpeton change: water movement modifier reduced from `0.3F` to `0.15F`.

Audited and left unchanged where source already matches:
- `AmbientWaterCrawlingMob` water movement and crawling impulses;
- common water travel damping and collision correction;
- donor-specific vertical behavior which is also present in UP2 2.0.0.

Palaeophis, Wonambi and Eryon have no matching species classes in the pinned 2.0.0 donor tree; they remain target-specific and cannot be marked donor-parity.

This is a source-level correction only. The Forge build, dedicated-server smoke test and client in-world movement retest must pass before accepting the change. See `UP3_RUNTIME_AUDIT_TASKS.md` for the explicit runtime matrix. The read-only donor snapshot was not modified.

## Extended aquatic source-parity sweep (2026-11-21)

A second class-by-class comparison found further divergences missed by the first pass. The following corrections are included in the current source patch:

- Added donor-equivalent `OpenWaterSwimGoal` and assigned it to Aegirocassis. Restored its donor swim-control limits (85/4), look limit (6), shallow-water navigation switching, WATER_BORDER malus, 0.9 water slowdown, day/depth versus night/surface pathfinding preference, and donor movement attributes (250 health / 0.6 movement speed / 8 armor). The target-only eye-height override was removed.
- Hesperornis now uses donor `EnterWaterGoal` and `LeaveWaterGoal` instead of the target wrapper classes, and its swimming dimensions use donor `withEyeHeight(0.9F)` rather than a target-only dynamic eye-height override.
- Replaced target `CustomizableRandomSwimGoal` calls with the donor `PrehistoricSwimGoal` for Dunkleosteus, Coelacanthus, Tartuosteus, Onchopristis, JawlessFish and LobeFinnedFish.
- Corrected LobeFinnedFish's swimming turn limit to donor 1000; corrected Praepusa and Metriorhynchus swimming look limits to donor 10.
- Removed target-only `getStandingEyeHeight` overrides on donor-backed aquatic/water-crawling classes where the pinned donor has no override: Aquilolamna, Dunkleosteus, Coelacanthus, Stethacanthus, Tartuosteus, Onchopristis, JawlessFish, LobeFinnedFish, Aegirocassis, Metriorhynchus, Brachiosaurus, Ampyx and Setapedites. Hesperornis now encodes the donor eye-height value in its swimming dimensions.
- Corrected donor movement-speed attributes for Diplocaulus (0.23) and Praepusa (0.17). Aegirocassis also receives donor speed 0.6 as part of its full donor attribute correction.
- Aligned Megalania's configurable wander-goal field type with the donor's `PrehistoricWanderGoal`, preserving its interval-adjustment behavior while allowing the donor `AmphibiousWanderGoal`.

The donor-equivalent controller/goal settings for the aquatic species are now compared at the class level. This still does not establish actual in-world correctness: the runtime matrix below must be run in a Forge client.

## Base prehistoric movement-control parity (2026-11-21)

A further base-class audit found that the target `PrehistoricMoveControl` was still the older port implementation, despite aquatic controllers having been restored. The donor base class differs in strafing (velocity-based rather than setting vanilla input axes), body rotation (configurable turn limit with wrapped angle), water detection (`isInWaterOrBubble`), and jump threshold handling. Replaced the target base logic with the donor implementation, adapting the 1.21 `maxUpStep()` call to the 1.20.1 Forge `getStepHeight()` API and retaining the donor default 90-degree turn limit. This affects amphibious mobs when moving on land and all donor-backed mobs using the shared base control.

This is source-level parity only. The latest Forge build must compile and the runtime matrix must still be tested in a client.

## Water navigation parity follow-up (2026-11-21)

The final navigation audit found a target-only override in `SmoothWaterNavigation.canPathOnto` that allowed WATER path types, while the pinned donor has no such override and uses the default `ExtendedNavigator.canPathOnto` rules. Removed that override. Also changed the Forge 1.20.1 fluid-state check in `canUpdatePath` from broad `isInFluidType()` to `isInWaterOrBubble()`, the closest target API equivalent for the donor's in-liquid path update condition in this aquatic navigator. This prevents the target from scheduling paths under broader fluid conditions than the donor.

## Forge 1.20.1 eye-height API adaptation

The first build on this commit failed because NeoForge 1.21.1 `EntityDimensions.withEyeHeight(float)` is not present in Forge 1.20.1. Hesperornis now represents the donor's 0.9F swimming eye height with the 1.20.1 `getStandingEyeHeight(Pose, EntityDimensions)` override, scaled for babies; land eye height delegates to the superclass. This is an API adaptation preserving the donor dimensions/eye position, not a behavior change.

## Lorrainosaurus complete species port and acquisition parity (2026-11-21)

Donor baseline: UP2 2.0.0 pinned snapshot, main commit 1130eda9daf841486721cdb4c955009e5c3dadb9, donor tree 534107f09cf3b3ade3b0a29057ef3a5b63389e69. Work was performed only on up3/forge-1.20.1.

### Donor implementation and Forge mappings

| Donor source | Donor blob SHA | Forge target |
|---|---|---|
| entity/mob/mesozoic/Lorrainosaurus.java | 54e586f1ed1e19702282065c0c54b31436f33418 | entity/mob/mesozoic/Lorrainosaurus.java |
| entity/ai/goals/update_6/LorrainosaurusAttackGoal.java | f152da191c82761b81d148ca629cdd5ccf706c90 | entity/ai/goals/update_6/LorrainosaurusAttackGoal.java |
| entity/ai/goals/IdleAnimationGoal.java | cae565238d4617de4f6c1441ddfd40929f2acdce | entity/ai/goals/UP2IdleAnimationGoal.java (renamed to avoid the legacy target class) |
| client/models/entity/mob/mesozoic/LorrainosaurusModel.java | a3358786def203bea6d60f8d6d03550079a7fa44 | client/models/entity/mob/mesozoic/LorrainosaurusModel.java |
| client/renderer/entity/mob/mesozoic/LorrainosaurusRenderer.java | d9d026cb04f47ea66ee2b1d768389f768f281179 | client/renderer/entity/mob/mesozoic/LorrainosaurusRenderer.java |
| client/renderer/entity/mob/mesozoic/layers/LorrainosaurusHeldMobLayer.java | 12cf4c4217eb2730932ee2211197f8d7e657f8a0 | client/renderer/entity/mob/mesozoic/layers/LorrainosaurusHeldMobLayer.java |
| client/animations/entity/mob/mesozoic/LorrainosaurusAnimations.java | a2d103144af1f3c2471ff42b57e08f96a3a7a5d7 | client/animations/entity/mob/mesozoic/LorrainosaurusAnimations.java |

The code is API-adapted for Forge 1.20.1 rather than byte-identical: package names, animation helper calls, 1.20.1 synced-data declaration, Forge accessor names and the step/eye-height APIs are mapped to the existing target framework. The goal logic and values were preserved. The target AttackGoal lacks the donor's two-argument reach overload, so Lorrainosaurus supplies the donor-equivalent width/reach formula locally. The target PrehistoricMob strongKnockback provides the same donor knockback calculation.

### Movement, combat and carried-target behavior

- Land/water navigator and controller switching follows the donor. Land uses PrehistoricMoveControl/PrehistoricLookControl; water uses PrehistoricSwimmingMoveControl(this, 85, 5, 0.8F) and PrehistoricSwimmingLookControl(this, 5).
- Water travel preserves donor relative movement, 0.9 velocity damping and the 0.005 upward correction on horizontal collision while pathfinding with eyes in water.
- Donor rotation values are retained: maximum tilt 45, maximum roll 15 and roll-per-yaw 1.
- Bite and grab state transitions, target eligibility, carried-target position at the mouth, synchronized held entity ID, periodic grab damage, cooldowns and release cleanup were ported from the donor.
- Idle yawn/nip cooldown ranges are retained: yawn 700–1899 ticks and nip 800–1999 ticks. The target base cooldown support now decrements under donor-equivalent alive/AI/non-eepy conditions.
- Entity type dimensions are 2.6 × 2.2, movement speed 0.15, health 60, attack damage 10, knockback resistance 0.25 and follow range 24. Forge uses STEP_HEIGHT_ADDITION=0.5 over the target vanilla step height 0.6 to preserve donor total step height 1.1. The donor eye height 1.1 is represented by getStandingEyeHeight, scaled for babies.
- The target already implements the donor shared grabbing accessor through LivingEntityAccessor; Lorrainosaurus uses its actual Forge accessor method name.

### Content and donor-absent features

The donor provides a spawn egg, Clamp Jaw Fossil, Lorrainosaurus embryo, 2,400-tick transmogrification recipe, recipe-mapping tag, target/cannot-grab tags, Paleopedia entry, sounds and client resources. It does not provide a placed egg block, natural-spawn placement, loot table or species-specific dropped fossil. These absences were preserved; no replacement content was fabricated.

The donor creative-tab order was checked and reproduced for the new items: Lorrainosaurus Spawn Egg remains in the spawn-egg group; Clamp Jaw Fossil is before Dolphin Fossil in the fossil group; Lorrainosaurus Embryo is in the Mesozoic embryo sequence before Metriorhynchus and before the later Cenozoic Leptictidium/Nihohae entries. The target keeps these items in their correct existing groups rather than mixing eggs and fossils.

The donor advancement chain uses revive_leedsichthys, but Leedsichthys is absent from the current UP3 target. The target progression therefore links Lorrainosaurus after the existing revive_kimmeridgebrachypteraeschnidium node and before Metriorhynchus; this avoids a broken parent reference while keeping the surviving Jurassic chain intact. The separate embryo-obtained advancement remains generated through the target advancement provider.

### Exact asset closure

All entries below were compared against the pinned donor tree; donor and target blob SHAs match exactly.

| Target resource | Donor blob SHA |
|---|---|
| textures/entity/mob/lorrainosaurus/lorrainosaurus.png | 4fce3416b10e5876398208bf6a022cb5bb253c18 |
| textures/item/clamp_jaw_fossil.png | cea0677cd80b62df45f06a50afcaa180c865e481 |
| textures/item/lorrainosaurus_embryo.png | ba0b7d7833e9a7788752e073ed724529c05776fb |
| textures/gui/paleopedia/icons/lorrainosaurus.png | 7b2921144e6430682e0c06f5fce190b92172dca6 |
| textures/gui/paleopedia/images/mob_renders/lorrainosaurus.png | 77fe636ceeac12c5ba94b3304e833ed493adbe71 |
| textures/gui/paleopedia/images/mob_renders/lorrainosaurus_unknown.png | 7a0de92f3fbfd2c39cba5d4fbb0e637efd242787 |
| patchouli_books/paleopedia/en_us/entries/mobs/lorrainosaurus.json | 79293e92fbe4f84a69c0d08d714675e3a6a1bb10 |
| sounds/entity/mob/lorrainosaurus/death1.ogg | 1989530b820969ff95a1036fae16f7faae2aaf8c |
| sounds/entity/mob/lorrainosaurus/hurt1.ogg | 2d83e9864b2d3f61f6fe30bc6b852379a8dea7c3 |
| sounds/entity/mob/lorrainosaurus/hurt2.ogg | ad7c81b3140f31e01a05fd9ab78dd4560eb2c5b0 |
| sounds/entity/mob/lorrainosaurus/idle1.ogg | 14045fc46944c5f5b9912bcb5c673e1d2375e757 |
| sounds/entity/mob/lorrainosaurus/idle2.ogg | 4421673c1fa4a3e89a3c9a9993d68367f8b4cd04 |
| sounds/entity/mob/lorrainosaurus/idle3.ogg | 93c729acd66f61f3b791632e7c27dd66c212b12d |
| sounds/entity/mob/lorrainosaurus/idle4.ogg | 6522525909ef859139851330f3e9a4b2f4fb6db5 |
| Reused sounds/entity/mob/prognathodon/attack1.ogg | c36da2c98abbc7ccf3d29faa83ed076c514830a9 |
| Reused sounds/entity/mob/prognathodon/attack2.ogg | 7acffdf1e0ce860735cc8370b532924b3bd4ce9a |

Item models for Clamp Jaw Fossil, Lorrainosaurus embryo and its spawn egg are exact donor generated JSONs. The Lorrainosaurus target/cannot-grab tags and recipe-mapping tag are also byte-identical donor JSONs after relocating the tag folders to Forge 1.20.1's plural tags/entity_types and tags/items paths. Recipe, advancement and localization outputs use Forge 1.20.1's plural recipes/advancements paths and target JSON schema.

### Transmogrifier recipe parity correction

The donor recipe declares 1.5 XP and 2,400 processing ticks. The target recipe serializer originally dropped experience; the target machine also did not track recipe use or award recipe XP/unlock events. Restored the float field in JSON/network serialization, NBT recipe-use counts, player recipe-award triggers and donor-equivalent fractional XP-orb calculation. Lorrainosaurus recipe provider now passes 1.5F / 2,400 explicitly.

A full donor-provider scan found one additional Nihohae recipe that the first 31-entry inventory had missed: the pinned UP2 2.0.0 donor registers Dolphin Fossil -> Nihohae Embryo with 1.0 XP and 1,200 processing ticks. The target already had the fossil, embryo, spawn egg and recipe-mapping tag, but its Java recipe provider had no Nihohae call and its only committed recipe/unlock JSON was in obsolete singular 1.21-style paths. Restored the Java provider call and the Forge 1.20.1 plural-path generated recipe and recipe-unlock advancement; removed the stale singular-path files. The complete target now carries all 32 donor-backed animal recipe XP values: 2.0 for Aegirocassis and Brachiosaurus; 1.5 for Carnotaurus, Dunkleosteus, Hibbertopterus, Kaprosuchus, Kentrosaurus, Lorrainosaurus, Majungasaurus, Megalania, Metriorhynchus, Onchopristis and Ulughbegsaurus; 1.0 for Coelacanthus, Desmatosuchus, Diplocaulus, Dromaeosaurus, Hynerpeton, Kimmeridgebrachypteraeschnidium, Leptictidium, Lystrosaurus, Nihohae, Pachycephalosaurus, Praepusa, Psilopterus, Stethacanthus, Talpanas, Tartuosteus and Telecrex; 0.5 for Jawless Fish, Lobe-Finned Fish and Pterodactylus. Target-only botanical recipes have no matching recipe in the pinned UP2 2.0.0 donor snapshot and retain the target default rather than receiving invented XP.

The target recipe builder now serializes the same recipe-unlocked advancement structure as the donor builder. An unrelated target capacity check that referenced nonexistent slot 3 despite the target and donor having exactly three machine slots was corrected to test only actual output-slot and container capacity.

This is source-level comparison and integration. Exact-HEAD DataGen, strict resource validation, Forge build, JAR inspection, dedicated-server smoke and user-side client/in-world testing remain separate acceptance gates.


### Lorrainosaurus final inherited-base behavior check (2026-11-21)

The Lorrainosaurus subclass inherits the target's legacy Forge `PrehistoricAquaticMob`, which has extra compatibility behavior absent from UP2 2.0.0's donor aquatic base. A species-local override is used rather than changing the shared base and risking regressions to the other ported species:

- Donor aquatic base does not change `MobType`; the target legacy base returns `MobType.WATER`. Lorrainosaurus now explicitly returns `MobType.UNDEFINED`, its effective vanilla default.
- Donor aquatic flop yaw randomization is 0.25; target legacy base used 0.30. Lorrainosaurus overrides `tickFlopping()` with the donor sequence and 0.25 threshold.
- Donor prehistoric mobs are always custom-persistent. Target aquatic base scopes persistence by spawn type and FromEgg state. Lorrainosaurus now overrides `requiresCustomPersistence()` to true, preserving donor behavior.
- Target aquatic base implements legacy Forge `Bucketable`, but Lorrainosaurus has no donor bucket item and `canBucket()` remains false. No bucket pickup path is enabled.

The target's `canBreatheUnderwater()` / `isPushedByFluid()` and default unobstructed-spawn checks were compared to the NeoForge donor API: the first maps donor `canDrownInFluidType(false)`, the second is the same explicit behavior, and the obstruction override is equivalent to the vanilla default. No further Lorrainosaurus-specific override was needed for those points.

This completes this narrow inherited-base source comparison only. It does not replace runtime checks of land/water transitions, collisions, flotation, pathfinding or entity interactions.


### Final recipe criterion and inherited XP/push parity check (2026-11-21)

Compared the donor `TransmogrificationRecipeBuilder` against the Forge 1.20.1 target builder. Donor input criterion names are based on the input item path (for example `has_clamp_jaw_fossil`). The target builder now derives that same name from `Ingredient.getItems()[0]` for the animal item-input recipes, while keeping the target 1.20.1 item-predicate array schema. The companion `has_the_recipe` criterion, recipe-unlocked trigger, OR requirement and recipe reward match the donor structure.

A final inherited base check also compared donor `PrehistoricMob` XP and push behavior: donor base awards zero base XP and does not drop XP; target base already returns zero experience and `shouldDropExperience() == false`. Donor base pushability is `!isEepy()`, but donor Lorrainosaurus overrides it to `isBaby()`; the target subclass already preserves this exact override. No extra methods were added for those already-matching behaviors.


### Generated resource acceptance checks (2026-11-21)

Extended `tools/verify_generated_resources.py` to validate the serialized Lorrainosaurus recipe and advancement data after DataGen, including the 1.5 XP / 2,400 tick values, Clamp Jaw Fossil input, embryo result, donor-style `has_clamp_jaw_fossil` criterion name, reward and OR requirements. It also verifies the Lorrainosaurus obtain/revive advancements, fossil/entity/recipe-mapping tags, and its four sound events. The validator additionally checks all 32 donor-backed animal recipe XP values copied from the pinned UP2 2.0.0 donor, and explicitly asserts the Nihohae recipe-mapping tag and the exact 32-entry inventory. This closes the gap between source-level provider changes and generated JSON acceptance; actual recipe operation and world interaction still require runtime testing.


### Lorrainosaurus feeding, regeneration, tail and combat-heal parity (2026-11-21)

Compared the pinned donor `PrehistoricMobInteractions`, donor `PrehistoricMob` and Lorrainosaurus subclass against the legacy Forge 1.20.1 base. The target had extra automatic eating from the main hand, different manual heal amount, different Eepy hurt cooldown and baby animation speed, and lacked the donor's kill-heal behavior. The species now uses narrow base hooks (defaulting to the pre-existing target behavior for every other species) with these Lorrainosaurus settings:

- Manual food interaction follows donor ordering: food healing/growth first, then STOP_MOB_AGING item, then creative enchanted golden apple pacification. Food healing is 2× nutrition, with the donor 10%-max-health fallback when no FoodProperties component exists. The existing target `feedItemToMob` handles item consumption, sound, food effects and EAT event.
- Target-only automatic consumption of a carnivore-tagged stack sitting in mainhand is disabled for Lorrainosaurus. This does not disable player feeding.
- Donor heal cooldowns are restored: 50 ticks while Eepy and 150 ticks normally (legacy target used 100/200).
- Baby walk-animation speed is restored to 5.0 (legacy target used 3.0); adult speed remains 10.0.
- Donor base `killedEntity` healing is restored: heal 20% of max health after a kill. XP remains disabled exactly as in donor and target base.
- Donor cooldown ticking is applied to this species: base eat/eepy/sit/idle timers only tick while alive and with AI; Eepy damage wakes the mob and sets EepyCooldown=400. The species-specific bite/grab and animation pose timers remain in the same order as donor.
- The target-only no-argument `tickTailYaw()` call is skipped for Lorrainosaurus; donor uses only the explicit tail/rotation behavior and does not invoke that legacy routine.

A compile/source audit also verified that the merged Lorrainosaurus `tickCooldowns()` is a single override combining the donor parent cooldown behavior with the species' bite/grab timers; no duplicate method or duplicate annotation remains. These checks do not replace in-world feeding, sleep/wake, kill-heal or movement-animation tests.


### Nihohae transmogrification recipe restored (2026-11-21)

The pinned donor provider contains the call `transmogrification(output, UP2Items.DOLPHIN_FOSSIL, UP2Items.NIHOHAE_EMBRYO, 1200, 1.0F)`. The target had the item registrations, recipe mapping tag and a stale generated recipe/unlock pair, but no corresponding `UP2RecipeProvider` call. The stale JSON sat under the 1.21-style singular `recipe/` and `advancement/` directories, so it was not a valid Forge 1.20.1 datapack recipe/unlock.

Restored the target provider call with the donor's exact Dolphin Fossil -> Nihohae Embryo, 1.0 XP and 1,200 tick values. Added the plural-path 1.20.1 generated recipe and builder-equivalent recipe-unlock advancement, and removed both obsolete singular-path files. The generated-resource validator now asserts the Nihohae input, output, type, XP, processing time, `has_dolphin_fossil` criterion, recipe-unlocked trigger, OR requirements and recipe reward. It also checks the Nihohae recipe-mapping tag. The animal XP inventory is now 32, not 31.


### Lorrainosaurus embryo mesozoic tag parity (2026-11-21)

The pinned donor's generated `tags/item/mesozoic_eggs.json` includes `unusual_prehistory:lorrainosaurus_embryo`. The Forge target's `MESOZOIC_EGGS` provider and generated plural-path `tags/items/mesozoic_eggs.json` initially omitted it. Added `LORRAINOSAURUS_EMBRYO` to the target provider and generated file after the existing Jurassic/Cretaceous eggs, and added a CI assertion. The general `EGGS` item tag aggregates `MESOZOIC_EGGS` and `CENOZOIC_EGGS`, so this repairs both era classification and the overall eggs tag without introducing new items.
 

### Lorrainosaurus UV-island correction (2026-11-21)

The first in-world screenshots showed transparent/missing texture patches on the neck/jaw, rear flippers and tail fin. The renderer path, 256×256 RGBA body PNG, model-layer registration and animation bindings were valid; the target PNG remains byte-identical to the pinned donor. The problem was the donor model's own UV coordinates: several cuboid UV rectangles landed in transparent atlas areas.

Alpha inspection of the 256×256 PNG identified these bad mappings in the donor-derived model:
- Upper jaw main box: (138, 150), 58×17; 98.9% transparent.
- Upper jaw secondary box: (136, 167), 40×9; 100% transparent.
- Upper front tooth plane: (176, 80), 18×3; transparent; its mapping now targets the existing small tooth marks.
- Lower jaw connector: (176, 72), 40×8; 100% transparent.
- Lower jaw base: (50, 164), 52×20; 91.9% transparent.
- Tail vertical fin: (102, 164), 34×27; 100% transparent.
- Both rear flippers: (72, 150), 66×14; 98.1% transparent.

The initial UV-remap experiment described in this section was superseded by the final atlas-pixel repair. The current target restores the model's donor UV offsets and geometry unchanged and copies existing painted atlas pixels into the transparent destination regions of the target PNG. The target PNG intentionally differs from the donor; neither the pinned donor model nor donor texture was modified.

This establishes a source correction, not runtime acceptance. Run the exact-HEAD Forge build and test the model bake, close-up neck/jaw, all four flippers, tail, and their animations in a Forge client before marking visual acceptance complete.


### Lorrainosaurus final texture atlas and swimming bob corrections (2026-11-21)

#### Final texture repair supersedes the initial UV-remap experiment

The model's original donor UV offsets and geometry are restored and unchanged. The actual defect was repaired in the target 256×256 RGBA PNG by copying existing painted pixels into transparent UV destination rectangles. Final target PNG blob SHA: `631f129cc9ab4fed6fc873049140150b68d55381`; pinned donor PNG SHA: `4fce3416b10e5876398208bf6a022cb5bb253c18`. A per-face alpha audit reports 100% non-transparent pixels on every face of all affected jaw, snout, throat, tail and flipper cuboids. Intentional tooth gaps are preserved. The original donor model and PNG remain immutable.

#### Whole-body vertical bob in water

The reported approximately 0.1-block bob was found in the position animation, not the travel/physics or navigation path. In each of `SWIM`, `SWIM_FAST` and `SWIM_IDLE`, the `body_main` POSITION channel varied Y from 0.0 to 2.0 model pixels (0.125 block). Since `body_main` is parent to the visible body, head, tail and flippers, the entire animal rose and fell. The target now holds the Y component at 1.0 pixel for all 24 `SWIM` keys, 24 `SWIM_FAST` keys and 33 `SWIM_IDLE` keys. Z stroke, rotations and fin movement are preserved. No travel, water physics, swimming control, navigation or shared base code was changed. This is a deliberate visual deviation from the donor's bobbing animation.

Exact-HEAD build and client model bake still need verification. In-world checks must cover stationary water idle, slow swim and fast swim, plus close-up texture continuity on jaws/throat, front/rear flippers and tail.


## Repository migration and latest verification state (2026-11-22)

The active implementation repository is now `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`, branch `main`. Use the live branch ref for the current commit SHA. The donor snapshot is read-only on `original-mods` at branch commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; the UP2 2.0.0 source subtree is still `534107f09cf3b3ade3b0a29057ef3a5b63389e69`.

The current target `src/main/java/com/barlinc/unusual_prehistory/utils/SmoothAnimationState.java` uses the donor-equivalent fade-out stop threshold (`factor < 0.001F`). The accidental root-level duplicate `main/java/com/barlinc/unusual_prehistory/utils/SmoothAnimationState.java` was deleted; no such duplicate remains in the current tree.

The new repository's test-build run #1 (`44971451128`) was cancelled. Run #2 (`44971520953`) is queued at source commit `f9cad5581035d065e578359f4b0243732febe907` and has not executed any job steps. This is not a successful build result. Verify that the self-hosted Runner is registered and online for the new repository.

### Corrected vanilla UV face mapping and audit status (2026-11-22)

`UP3_UV_MAPPING_RULES.md` is the authoritative formula record. The previous exploratory audit had `UP` and `DOWN` labels reversed; do not use its face labels for semantic interpretations. The repository tool `tools/verify_model_uvs.py` now uses the exact vanilla 1.20.1 rectangles, tracks builder mirror toggles, excludes zero-area faces and reports atlas bounds.

Source comparison of the nine currently registered new-species models found identical UV/geometry call sequences to the pinned UP2 2.0.0 donor. The client engine versions do not explain a global conversion shift: `ModelPart.Cube`, `Polygon` and `Vertex` UV constructor behaviour was bytecode-compared between vanilla 1.20.1 and 1.21.1.

The Lorrainosaurus pixel-copy atlas modification is a historical, unaccepted repair. Alpha coverage is not semantic verification. The actual mapping of the mouth, tail body/fin and flippers remains open pending a face-by-face atlas assignment and in-client visual acceptance. Do not describe this as fixed until the target atlas and model UVs show the intended parts on the intended surfaces.

### Lorrainosaurus render-only vertical jitter: partial-tick overload parity (2026-11-22)

The remaining report is specifically a small up/down displacement of the rendered model relative to the entity; movement and hitbox are normal. The earlier static correction that held the `body_main` Y keys at `1.0F` in `SWIM`, `SWIM_FAST` and `SWIM_IDLE` did not identify the cause of the remaining jitter.

A target/donor helper comparison found a concrete overload mismatch:

- The pinned donor `UP2Model` provides the three-float partial-tick convenience overload `animateIdleSmooth(state, definition, ageInTicks, partialTicks, limbSwingAmount)` and forwards to its partial-tick `SmoothAnimationState.animateIdle(..., partialTicks, limbSwingAmount, 1.5F, 1.0F)`.
- The Forge target `UP2Model` does not provide that overload. It has a same-arity non-partial overload whose last two parameters mean `limbSwingAmount` and `animationScaleFactor`.
- The unchanged five-argument call in target `LorrainosaurusModel.setupAnim()` consequently compiled against the wrong helper. It passed render `partialTicks` as the movement amount and the real movement amount as the animation scale. The `SWIM_IDLE` animation weight therefore depended on the changing render partial tick, which could make its POSITION channel move the model up/down even when entity motion remained smooth.
- The call now passes `1.5F` explicitly. That selects the existing target partial-tick overload and restores the donor's intended default scale and parameter meanings.

Only the `SWIM_IDLE` helper call changes. Existing animation keyframes (including the constant `body_main` Y values), model geometry, texture/UV data, renderer, movement controllers, travel and hitbox are untouched. Exact-HEAD build and in-client stationary/slow-swim/fast-swim checks remain required; this source correction is not yet runtime-accepted.


### Lorrainosaurus terrestrial pursuit quality pass (2026-11-22)

A user-side runtime report describes intermittent in-place turning, visible sideways crawling, stopping farther from the player than expected, and abrupt turnarounds during land pursuit.

Source comparison established that target PrehistoricMoveControl, SmoothAmphibiousNavigation, AttackGoal and LorrainosaurusAttackGoal substantially match the pinned UP2 2.0.0 donor. The pursuit issues therefore are not explained by a simple Forge port mismatch; this species receives a deliberate pursuit-quality improvement.

Changes on the Forge target:
- Replaced per-tick re-issuing of navigation.moveTo(target, 1.5D) with a bounded refresh: every 8 ticks, earlier if the target moves at least 2 blocks, or when the current path is nearly complete. This avoids continuously handing a moving player to path creation while still tracking the player.
- Added a line-of-sight gate before entering a bite/grab state. Previously the goal could stop navigation based only on center distance, while the later bite/grab frame separately required line of sight.
- Tightened attack-start multipliers from grab 1.3 to 1.0 and bite 1.6 to 1.3. With the registered 2.6-wide entity and a 0.6-wide player, the old stop thresholds were approximately 3.47 and 4.23 blocks center-to-center; the new thresholds are approximately 2.71 and 3.47 blocks.
- Added LorrainosaurusLandMoveControl, selected only while on land. It caps yaw correction at 30 degrees per tick and reduces forward speed as the current heading diverges from the path direction, avoiding full-speed sideways drift during sharp turns. The common PrehistoricMoveControl remains unchanged for all other species.
- Preserved the donor behavior of carrying a successfully grabbed land target toward water. The 10-sample local-water search now chooses the closest water candidate instead of the first random hit; it may still intentionally turn away from a grabbed target to reach water.

The exact-HEAD Forge build, JAR verification and in-world pursuit/attack tests remain required. Do not mark the behavior as accepted until the stationary/sprinting/cornering cases and successful bite/grab behavior are checked in a Forge client.

### Lorrainosaurus land-controller compile correction (2026-11-22)

The first pursuit test build, run `45012573652` on commit `dd135f50a6744a8258779437a9f85eea858e7c31`, failed at `:compileJava` with one error: `Mth.wrapDegrees(...)` produced a `double` assigned to the `float movementAngle` without an explicit conversion in `LorrainosaurusLandMoveControl.java`. The fix adds the explicit `(float)` cast, matching the existing target movement-control convention. No behavior constants or control flow changed. Re-run the exact-HEAD build before publishing or asking for an in-game test.
### User priority change: Cryptoclidus starts before Lorrainosaurus runtime closure (2026-11-22)

The user explicitly changed the work order: begin Cryptoclidus immediately. The earlier priority note that prohibited starting Cryptoclidus before Lorrainosaurus build/runtime gates are resolved is superseded. The Lorrainosaurus run #12 on commit 43efb0cb23d8504f489c7aa33ac4861e366e082d completed successfully, but in-world tests remain pending; those checks must not be recorded as accepted, and they no longer block source work on Cryptoclidus.

Updated order:
1. Cryptoclidus.
2. Austroraptor.
3. Every other still-unported UP2 2.0.0 active mob species.
4. Archaeology loot tables only, after all mobs.

Archaeology scope is narrowed to adding loot-table entries for the existing archaeology content, with rarity/weighting and the new fossil item pool. The previously described archaeology structure/brushable-block/reveal-block port is postponed and is not current scope.

### Antarctopelta unused egg-resource audit (2026-11-22)

Compared the target main branch and the pinned UP2 2.0.0 donor (original-mods, commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda).

Antarctopelta's active donor/target feature has a registered mob entity, a registered spawn egg, a model layer, Java model, renderer, animation class, entity texture, sound events and its Snow Shovel Fossil recipe-mapping entry. The mob is bred through getBreedOffspring; it does not use an egg-laying/placed-egg lifecycle. Its recipe-mapping tag contains the spawn egg and Snow Shovel Fossil only.

The donor also contains five egg-texture files that have no matching egg registration or resource/model chain:
- textures/block/antarctopelta_egg.png
- textures/block/antarctopelta_egg _cracked.png (the filename includes a space before _cracked)
- textures/block/antarctopelta_egg_particle.png
- textures/block/antarctopelta_very_cracked.png
- textures/item/antarctopelta_egg.png

The pinned donor has no Antarctopelta egg block/item/entity registration, no egg item registration, no corresponding egg blockstate/model/standalone item model, no egg loot table and no egg transmogrification recipe. The current target main likewise has no Antarctopelta egg item/block or these egg textures; it has only the generated spawn-egg item model. These donor textures are orphaned remnants, not missing live gameplay content. Do not port them as an egg feature and do not modify the read-only donor snapshot.

The Java mob model/renderer/animation chain is not orphaned: it is the actual registered Antarctopelta client model. The spawn egg model is generated from the generic spawn-egg template.

### Cryptoclidus Forge 1.20.1 port source pass (2026-11-22)

Ported the UP2 2.0.0 Cryptoclidus entity and species-local behavior, 128x128 model, animation definitions, renderer and emissive glow layer. Added entity type and attribute registration, spawn egg, Cryptic Fossil, embryo, sound events, prey and recipe-mapping tags, Mesozoic mob/fossil/egg memberships, acquisition/revival advancements, transmogrification recipe and Paleopedia page. Copied nine custom OGG files and six PNG resources from the pinned donor. No biome spawn rule was added because the donor has none.

Source compatibility findings:
- Forge target UP2Model's animateSmooth(..., float) final argument is animation speed; donor's call supplied partial ticks. CryptoclidusModel now uses animateSmoothWithPartialTicks for the bite blend to preserve render-time interpolation semantics.
- Donor's UP2MobUtils.travelInWater was adapted as a private species method because the target does not contain that helper. The target amphibious base already provides depth/surface pathfinding helpers, so shared navigation code was not modified.
- Corrected the donor's dangling Paleopedia advancement reference from obtain_cryptoclidus_egg to the real obtain_cryptoclidus_embryo advancement.

The initial source pass is not build-verified yet. The exact current HEAD must pass Java 17 / Forge 1.20.1 DataGen, strict resource validation, UV regression/model audit, AP compatibility build, JAR inspection and checksum generation. Client rendering, land/water/day-night transitions, target filters, attack timing, breeding, embryo revival, sounds and glow must still be tested in game.


### Cryptoclidus creative-tab and language completion (2026-11-22)

A second integration pass found that new registrations were present but three items were not yet listed in the explicit creative tab. Added Cryptoclidus Spawn Egg, Cryptic Fossil and Cryptoclidus Embryo in their corresponding prehistoric sections. Added the donor's advancement title "Creep of the Deep", description "Revive a Cryptoclidus", and idle subtitle "Cryptoclidus bellows". Attribute creation event registration had also been added in the prior source pass.

The earlier build run for the pre-follow-up commit is superseded. A fresh build request is included in the updated test-build flag.

### Cryptic Fossil sprite follow-up (2026-11-22)

A cross-name resource scan found the donor fossil sprite under cryptic_fossil rather than cryptoclidus. Copied the donor asset to textures/item/cryptic_fossil.png; the target ItemModelProvider generates the matching item model. The initial six Cryptoclidus-named PNG assets plus this fossil sprite make seven PNG assets required by the species feature.


### Austroraptor UP2 2.0.0 port and exact-HEAD build #27 (2026-11-22)

Target source HEAD: `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`. Donor: read-only UP2 2.0.0 tree `aaa81c13796a0754745de3c67489fac787cb0e47`, subtree SHA `534107f09cf3b3ade3b0a29057ef3a5b63389e69`.

The port retains the donor's amphibious entity behavior, attack and fishing goals, shearing response, hated-player state, preening/shaking/eating animations, variant inheritance, throwable egg, recipe and all linked content. The complete normalized `AustroraptorModel.createBodyLayer()` and animation definitions match the donor. The renderer uses the actual nested donor atlas path because the flat path requested by the donor renderer does not exist in the pinned donor resource tree. The 128x128 atlas, geometry and UV declarations remain unchanged.

The first downloadable attempt exposed issues in stages:
- Build #22 found a Git blob SHA-1 versus SHA-256 comparison error in the asset restoration script.
- Build #23 exposed a 39-character `idle4.ogg` lock value. The correct pinned donor blob ID is `5ad22aac89d40375e5130590ce291d0ecca07486` (10,535 bytes). The missing `c` was fixed; the script now validates 40 lowercase hexadecimal characters and a regression test checks every one of the 17 assets.
- Build #24 passed donor identity and model/renderer/atlas source-pair checks, then found Forge 1.20.1 API incompatibilities. The final source uses `ForgeMod.STEP_HEIGHT_ADDITION = 0.6` to represent the donor absolute step height of 1.2 on top of vanilla 0.6; `Tags.Items.SHEARS`; `MinecraftServer#getLootData().getLootTable(ResourceLocation)`; and the Austroraptor's random source for feather velocity. The donor's five random samples and velocity factors are retained.
- The integration review found and fixed absent creative-tab entries, missing `mesozoic_mobs` membership and the missing `Austroraptor chirps` idle subtitle. A local idle goal was made faithful to donor cancellation conditions rather than inheriting target-only dancing behavior.

Exact-HEAD build #27 (Actions run `45043892836`) passed on GitHub-hosted `windows-2022` with Java 17. All 27 workflow steps succeeded. This includes donor subtree identity, restoration of 17 exact donor assets, strict model/renderer/atlas/UV source-pair checks, DataGen, generated-resource assertions, strict target JSON/model/sound checks, exact UV face-rectangle audit, Forge and AP compatibility compilation, JAR inspection, SHA-256 checksums, artifact upload and private Release creation.

Private test Release: [UP3 Forge 1.20.1 test build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45043892836-attempt-1). Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). Main JAR SHA-256: `1c8f7c39571aaf5e99b03bf199a6258da8941dba774842551b1930b1ed1e2091`.

Runtime work is explicitly not complete: dedicated-server startup, Forge client launch/model bake, visual atlas inspection, and all in-world AI/animation/interaction checks remain unchecked. The donor's fish-goal `findWater()` returns null on land; this observed behavior was intentionally preserved rather than silently changed. See `UP3_AUSTRORAPTOR_PORT_AUDIT.md`, `UP3_RUNTIME_AUDIT_TASKS.md` and `UP3_UV_MAPPING_RULES.md`.


## 2026-11-25 — Three-mob continuation, source intake and build recovery

Work continued directly on \`main\` from source HEAD \`f77b9122367242be0fdffc2750d60c980e5fd577\`.

Published implementation commits:
- \`bfc603bdfc1b2ae13b1c287c80e25c792f448729\` — added Ammonite, Cameroceras and Giant Campanile entity source; added the schooling-follow goal/helper/network support used by these ports; also removed Hynerpeton's empty \`push\`/\`knockback\` overrides.
- \`6f108210403c77efaaa0c8f9c6a4a108efe4eab9\` — added all five Ammonite variant models, Cameroceras/Giant Campanile models, three animation classes and the corresponding renderers.
- \`b7ae24f66a971e4ab0a6a4f64ce475eed6a8cc7e\` — added spawn eggs/egg blocks/sound/model-layer and client/attribute/data-generation registrations and item-tag content for the three species.
- \`316a83c7971aef60540c72ec8d7620ada57d5941\` — added the donor asset restore integration and texture-manifest rows.

The current implementation is staged but **not compile-verified**. Build #170 (run \`45694237371\`) stopped because Cameroceras and Giant Campanile were missing from the strict model/texture manifest. Build #172 (run \`45695567229\`) passed that gate but stopped in the Windows asset-restore step: CRLF checkout conversion changed the Ammonite and Giant Campanile Patchouli JSON byte streams, causing Git blob locks to reject otherwise equivalent text. Java compilation, DataGen, packaged-JAR inspection and runtime verification were not reached. The workflow's asset \`git add\` continuation also lacked a trailing backslash after the Woolly Mammoth step-2 sound path; both issues are fixed in the next recovery commit.

The pinned UP2 2.0.0 \`old-main\` donor bundle was checked for Coelophysis and Bananogmius and does not contain their entity implementations. The historical \`old-future-stuff\` archive at source commit \`dee4e3a02a5ef460f213090be8ae4e10f58b3f1e\` does contain complete entity/model/renderer/animation files, texture atlases, spawn-egg registrations, entity/model-layer/renderer registrations and recipe-mapping tags for both. Coelophysis is next immediately after Eryon; Bananogmius follows Coelophysis. Both must be labelled historical-archive ports rather than pinned-donor parity. Bananogmius reuses Stethacanthus sounds; Coelophysis reuses Dromaeosaurus sounds. Neither archive scan surfaced species-specific audio files or Paleopedia entry JSON for these two mobs.

The prior speculative 20-species queue was removed from \`UP3_NEXT_PRIORITY.md\`. The new intake gate admits a future species only when entity, model, renderer, animation and required textures are all present; no empty substitute mobs or invented mechanics are allowed.


### 2026-11-25 — Restore-lock verification after Build #173

Build #173 (run \`45697641267\`, source HEAD \`eae753f55c5deb39dc7ac251af82ce4ac1b24335\`) passed the JSON CRLF normalization path and the existing Arthropleura/Pachyrhinosaurus restore helpers, then stopped on one incorrect Ammonite Hoplites texture lock. A direct comparison of all 40 asset path/SHA/size records against the pinned \`old-main\` Git tree found exactly one mismatch: \`textures/entity/mob/ammonite/hoplites.png\`. The expected SHA was corrected to the exact donor blob \`297fe1a4ecc802e157f2f0d875931c1221d7f23d\` (3,253 bytes). A regression assertion now pins that entry. The separate UP3 UV audit #73 passed on source HEAD \`eae753f\`; the full build still has not reached source-pair, DataGen or Java compilation.
