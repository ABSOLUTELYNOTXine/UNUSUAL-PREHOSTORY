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
| Sounds | `sounds.json` entries `velociraptor_attack`, `velociraptor_kick`, `velociraptor_death`, `velociraptor_hurt`, `velociraptor_idle` and `velociraptor_search`; the kick event maps to the original shared `tail_swipe_0..2.ogg` |

**Petrified Egg Fossil visual source**

- Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY
- Branch: `original-mods`
- Pinned archive commit: `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`
- Asset: `Unusual-Prehistory-2-old-future-stuff/src/main/resources/assets/unusual_prehistory/textures/item/petrified_egg.png`
- It is copied as a 2D item texture only. No block model, blockstate, block entity or placeable fossil is part of this port.

**UP3 implementation reference**

The existing UP3 Forge 1.20.1 `PrehistoricMob`, `UP2Model`, `SmoothAnimationState`, `SmoothGroundNavigation` and current Psilopterus implementation are used as target-side API examples. Psilopterus is not substituted for Velociraptor and none of its model, animation or texture assets are reused.

## GeckoLib animation runtime

The native ModelPart Bedrock reader was abandoned after in-world testing showed unstable and incorrectly oriented animation playback. Velociraptor now uses **GeckoLib 4.8.6 for Forge 1.20.1**. This is a runtime dependency and is declared mandatory in `mods.toml`.

- The original `geo/velociraptor.geo.json` and `animations/velociraptor.animation.json` remain unchanged donor assets; GeckoLib loads them directly.
- Three controllers separate locomotion, idle-action selection and triggered actions. The triggered controller handles bite, kick and all three poke variants; sitting start/end are sequenced by the movement controller so they do not compete with the sit loop.
- GeckoLib sound keyframes dispatch the original bite and tail-swipe sound events.
- Baby rendering scales the **entire model** to 0.5. No isolated 1.75 head scale remains.
- The custom Bedrock ModelPart loader/player was removed from the Velociraptor path rather than left as a competing animation system.

Pinned source inventory: **41 bones, 26 cuboids and 21 animation definitions**. All 21 clips are retained, including idle variants, walk/run/swim/jump, sitting transitions, poke variants, bite and kick.

## Entity behavior/content map

- Dimensions: 0.9 × 1.4.
- Base attributes: 16 health, 5 attack damage, 0.22 movement speed, 32 follow range.
- Running speed: 0.4; step-height addition is raised while running and reset when not running.
- Movement: smooth ground navigation, door opening, water avoidance, baby panic, parent following, falling/flap behavior and no fall damage.
- Combat: hurt-by target selection, chase, pounce cooldown, bite and kick animation states. The source uses a pivoted polygon hit check; the UP3 adaptation must be checked against the client/server implementation rather than assumed equivalent from the animation state alone.
- Flee: below 25% health after being hurt, the adult seeks distance and runs.
- Idle actions: two lookouts, chatter, two scratches and two preening clips; the source cooldowns and stop conditions are kept in the species goal.
- Variants: normal, spotted and striped atlases. The pinned UP1 RNG boundaries are 0..30 spotted, 31..60 striped, 61..99 normal (nextInt(0, 100), therefore 31% / 30% / 39%); UP3 preserves those exact boundaries.
- Sounds: idle, hurt, death, attack, kick and search events; bite and kick sound_effects keyframes are dispatched from the imported animation JSON, with the original Velociraptor and shared tail-swipe OGG recordings.

## Acquisition and requested items

| Item | UP3 behavior |
|---|---|
| Petrified Egg Fossil | Plain 2D fossil/relic item using the pinned `petrified_egg.png`; no block. |
| Velociraptor Egg | Normal UP3 throwable egg item, backed by the existing `ThrowableEgg` projectile. It spawns a baby on impact; it cannot be placed or incubated as a block. |
| Velociraptor Spawn Egg | Standard Forge spawn egg. |
| Velociraptor Feather | Item drop from the button interaction behavior. |

The acquisition chain is **Petrified Egg Fossil → Transmogrifier → Velociraptor Egg**. The pinned old-future-stuff `petrified_egg` was originally a generic relic with a 100–316 MYA age range; this UP3 use is the requested fossil input item, not a species-specific Velociraptor fossil block.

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


## Static donor-parity review — 2026-12-04

The pinned UP1 resource files were compared with the corresponding UP3 files using Git blob SHA values. The geometry JSON, animation JSON, all three 128×128 body skins, feather icon and throwable-egg icon are byte-identical to the pinned UP1 files. All nine Velociraptor OGG recordings and the three shared tail-swipe OGG files are present in UP3 and have the same blob SHA values as UP1.

The geometry contains 41 bones and 26 cuboids. The source hierarchy has one root and every parent precedes its child. The animation document contains all 21 expected clips. The GeckoLib controllers bind the locomotion, water, airborne, idle-action, sit transition, poke, bite and kick clips. The idle-action selection weights and the 60-tick play / 150-tick cooldown values match the donor. The full baby model is rendered at a 0.5 scale, with no oversized isolated head; variant-to-skin mapping matches the donor.

Movement attributes are unchanged: 0.22 base speed and 0.4 while isRunning; health 16, attack damage 5 and follow range 32. UP3 customServerAiStep() retains the donor sprint threshold of MoveControl speed modifier >= 1.25. The low-health flee and pounce values were compared against the pinned UP1 goals.

The UP3 bite and kick animation states deliberately run for 15 and 40 ticks respectively, rather than the old UP1 AI state cutoffs of 10 and 16 ticks. The hit/damage frames remain at ticks 9 and 15, respectively. The longer state windows allow the original 0.75-second bite and 2-second kick clips, including their sound keyframes, to finish.

A non-donor TemptGoal was removed from the UP3 Velociraptor goals. The existing food-tag override remains for UP3 shared PrehistoricMob feeding/pacification interaction path; it is not an additional temptation goal.

### CI validator correction

Workflow #461 reached and passed DataGen, target JSON/resource checks and the exact UV/atlas audit. Its GeckoLib asset audit then failed before Gradle compilation because the validator identifier allowlist rejected math.sin, even though math.sin is in the supported-function set and is implemented by the native expression parser. The validator now allows the declared supported math.* functions while continuing to reject unknown functions/identifiers. Workflow #461 did not produce a JAR; the next Windows CI run must pass this corrected gate before compile can be considered verified.

These checks establish static source/resource parity only. Client startup, model baking and in-world playback of all 21 clips, combat hitbox behavior, item acquisition and spawn behavior remain runtime verification gates.

### Sound routing verification — 2026-12-04

The nine Velociraptor OGG recordings and the three shared tail-swipe OGG recordings were compared against the pinned UP1 commit by Git blob SHA; all twelve are byte-identical. Their resource paths are checked against the generated sounds.json entries as well as the Java sound-definition provider.

- Ambient idle, hurt and death use the corresponding Velociraptor sound events and original recordings.
- Footsteps intentionally remain the donor's vanilla chicken step at volume 0.15; no invented Velociraptor footstep recordings exist in this donor.
- The button-search behavior uses the original search recording at volume 0.15.
- The bite keyframe at 0.4375 s dispatches the original attack event at volume 0.4.
- The kick keyframe at 0.8542 s dispatches the original shared tail-swipe recordings at volume 0.3. The previous UP3 handler used 0.4 for both keyframes; this was corrected to donor parity.
- The generated kick subtitle now has an English translation, “Velociraptor tail swipe”.

The static validator now checks all six generated event definitions, their exact recording paths, subtitle keys/translations, donor keyframe volumes, footsteps and search call. This is source/resource verification; actual in-world audibility and multiplayer playback remain runtime checks.
