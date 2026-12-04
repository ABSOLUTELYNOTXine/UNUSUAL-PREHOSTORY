# Velociraptor Forge 1.20.1 Port Audit

Last reconciled: 2026-12-04  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Source provenance

**Species source — explicitly authorized by the developer**

- Repository: [Peeko32213/Unusual-Prehistory](https://github.com/Peeko32213/Unusual-Prehistory)
- Branch: `main-final`
- Pinned commit: [c49f49a5075fa66bb58668344c2c46e25ec68238](https://github.com/Peeko32213/Unusual-Prehistory/commit/c49f49a5075fa66bb58668344c2c46e25ec68238)
- The exception is restricted to Velociraptor. It does not authorize importing other UP1 creatures, items or systems.

Pinned donor files:

| Part | Source |
|---|---|
| Entity, attributes, states and base AI | `common/entity/custom/prehistoric/VelociraptorEntity.java` |
| Attack and pounce logic | `common/entity/custom/ai/goal/velociraptor/VelociraptorAttackGoal.java` |
| Low-health flee | `common/entity/custom/ai/goal/velociraptor/VelociraptorFleeGoal.java` |
| Button interaction and feather drop | `common/entity/custom/ai/goal/velociraptor/VelociraptorPushButtonsGoal.java` |
| Geometry | `assets/unusualprehistory/geo/velociraptor.geo.json` |
| Animation definitions | `assets/unusualprehistory/animations/velociraptor.animation.json` |
| Renderer/model and variant atlas selection | `client/model/entity/prehistoric/VelociraptorModel.java` |
| Body atlases | `textures/entity/velociraptor/{velociraptor,velociraptor_spotted,velociraptor_striped}.png` |
| Feather and egg icons | `textures/item/velociraptor_feather.png`, `textures/item/eggs/veloci_egg.png` |
| Sounds | `sounds.json` entries `velociraptor_attack`, `velociraptor_death`, `velociraptor_hurt`, `velociraptor_idle`, `velociraptor_search`, plus the original shared `tail_swipe_0..2.ogg` referenced by the kick keyframe |

**Petrified Egg visual source**

- Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY
- Branch: `original-mods`
- Pinned archive commit: `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`
- Asset: `Unusual-Prehistory-2-old-future-stuff/src/main/resources/assets/unusual_prehistory/textures/item/petrified_egg.png`
- It is copied as a 2D item texture only. No block model, blockstate, block entity or placeable fossil is part of this port.

**UP3 implementation reference**

The existing UP3 Forge 1.20.1 `PrehistoricMob`, `UP2Model`, `SmoothAnimationState`, `SmoothGroundNavigation` and current Psilopterus implementation are used as target-side API examples. Psilopterus is not substituted for Velociraptor and none of its model, animation or texture assets are reused.

## Native animation runtime and approved fallback

The original UP1 implementation uses GeckoLib. The primary UP3 implementation is an in-mod Bedrock reader/player using native ModelPart and no external animation dependency. The developer has explicitly authorized GeckoLib as a fallback if this native engine cannot pass compile or client playback validation; the repository is private. Do not add GeckoLib unless switching is required:

- `client/animation/bedrock/BedrockGeoLoader.java` reads the pinned Bedrock geometry JSON and converts the bone hierarchy, pivots, cuboids, rotations, mirrors and UV origins into vanilla `ModelPart`/`LayerDefinition`.
- `client/animation/bedrock/BedrockAnimationLibrary.java` parses all animation definitions and evaluates keyframes on the client. It supports rotation, position and scale channels, linear/Catmull–Rom interpolation, looping/hold behavior, the Molang expressions and sound_effects keyframes used by the pinned Velociraptor clips.
- `VelociraptorModel` maps the imported bone names to native `ModelPart` instances and drives them with UP3 `SmoothAnimationState` values.

Pinned source inventory: **41 bones, 26 cuboids and 21 animation definitions**. The 21 definitions are retained, including idle variants, walk/run/swim/jump, sitting transitions, poke variants, bite and kick. No clip is discarded because it is not a locomotion or attack state.

## Entity behavior/content map

- Dimensions: 0.9 × 1.4.
- Base attributes: 16 health, 5 attack damage, 0.22 movement speed, 32 follow range.
- Running speed: 0.4; step-height addition is raised while running and reset when not running.
- Movement: smooth ground navigation, door opening, water avoidance, baby panic, parent following, falling/flap behavior and no fall damage.
- Combat: hurt-by target selection, chase, pounce cooldown, bite and kick animation states. The source uses a pivoted polygon hit check; the UP3 adaptation must be checked against the client/server implementation rather than assumed equivalent from the animation state alone.
- Flee: below 25% health after being hurt, the adult seeks distance and runs.
- Idle actions: two lookouts, chatter, two scratches and two preening clips; the source cooldowns and stop conditions are kept in the species goal.
- Variants: normal, spotted and striped atlases. Spawn selection uses the original 30% / 30% / 40% split.
- Sounds: idle, hurt, death, attack and search events; bite and kick sound_effects keyframes are dispatched from the imported animation JSON, with the original Velociraptor and shared tail-swipe OGG recordings.

## Acquisition and requested items

| Item | UP3 behavior |
|---|---|
| Petrified Egg | Plain 2D fossil/relic item using the pinned `petrified_egg.png`; no block. |
| Velociraptor Egg | Normal UP3 throwable egg item, backed by the existing `ThrowableEgg` projectile. It spawns a baby on impact; it cannot be placed or incubated as a block. |
| Velociraptor Spawn Egg | Standard Forge spawn egg. |
| Velociraptor Feather | Item drop from the button interaction behavior. |

The acquisition chain is **Petrified Egg → Transmogrifier → Velociraptor Egg**. The pinned old-future-stuff `petrified_egg` was originally a generic relic with a 100–316 MYA age range; this UP3 use is the requested fossil input item, not a species-specific Velociraptor fossil block.

### Feather behavior

The UP1 `VelociraptorPushButtonsGoal` waits at a valid button and has a 5% feather drop chance after the target wait, with a 5,000-tick cooldown. Its source block tag points at an UP1-specific button. UP3 has no corresponding amber-button block, so the interaction is adapted to vanilla `ButtonBlock` instances rather than introducing an unrequested custom button block.

## Current source integration state

- Original geometry JSON, 21-clip animation JSON, all three original body atlas PNGs, original feather/egg icons, Petrified Egg item icon, and all 9 original OGG recordings are now present in the UP3 asset tree.
- Native loader/player, species entity/model/renderer, registration, tags, recipe and biome modifier are committed. Compilation and client runtime are not yet verified.
- The first implementation pass exposed a malformed item-tag insertion; this was corrected before CI. The Forge spawn modifier uses the Forge 1.20.1 `spawners` object with weight and group-size fields.

## Verification gates

Keep these separate:

1. Source integration and resource existence.
2. Exact-HEAD GitHub Actions build on GitHub-hosted `windows-2022` / Java 17.
3. Packaged JAR inspection for geometry, animations, skins, sounds, item models and recipes.
4. Dedicated-server startup and entity registration.
5. Client startup and model-layer/Bedrock parser bake.
6. In-world checks: all 21 animations; head/neck/arm/tail hierarchy; all three skin variants; attack timing/hitboxes; pounce and flee speed; button press and feather drop; egg projectile and baby spawn; Transmogrifier output; Creative Tab grouping.

A successful compile or resource audit is not proof of correct animation playback or in-world combat. Record the exact tested commit and keep remaining runtime gates open until verified.


## Dedicated Bedrock CI validation

The Windows build invokes `tools/verify_velociraptor_bedrock.py` before Gradle compile. It validates the 41-bone / 26-cuboid geometry, parent ordering, 128×128 atlas and UV bounds, all 21 animation names/channels/Molang operations, 3 skins, item icons, all nine Velociraptor OGGs and the three shared tail-swipe OGGs, sound_effects dispatch, item/recipe/tab registration, and the desert/badlands spawn modifier. This is deliberately separate from the ordinary ModelPart source-pair manifest: this model is assembled from a pinned Bedrock `.geo.json` at runtime, not from hand-authored `CubeListBuilder.addBox` calls.


### Animation duration and sound timing correction

The Bedrock attack clips are not cut off by the old short UP1 AI timers in the UP3 port: bite runs for 15 ticks (0.75 s) and kick runs for 40 ticks (2.0 s), matching their declared clip lengths. This is necessary for the pinned bite sound keyframe at 0.4375 s and kick/tail-swipe keyframe at 0.8542 s to be reached and for the recovery motion to play. Damage frames remain bite tick 9 and kick tick 15.
