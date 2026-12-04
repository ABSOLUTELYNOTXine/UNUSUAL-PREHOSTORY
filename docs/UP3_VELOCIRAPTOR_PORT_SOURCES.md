# Velociraptor UP3 port: sources and implementation

Target: Minecraft Forge 1.20.1 / Java 17. Target entity ID: `unusual_prehistory:velociraptor`. Original UP1 ID: `unusualprehistory:veloci`.

## Pinned source

The port is based on UP1 **Velociraptor 2.0**, from `Peeko32213/Unusual-Prehistory`, branch `main-final`, pinned commit `c49f49a5075fa66bb58668344c2c46e25ec68238`.

- [Original entity](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/prehistoric/VelociraptorEntity.java)
- [Original attack goal](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorAttackGoal.java)
- [Original flee goal](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorFleeGoal.java)
- [Original button / feather goal](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorPushButtonsGoal.java)
- [Original Geo geometry](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/resources/assets/unusualprehistory/geo/velociraptor.geo.json)
- [Original 21-clip animation source](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/resources/assets/unusualprehistory/animations/velociraptor.animation.json)
- [Original sound definitions](https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/resources/assets/unusualprehistory/sounds.json)

The original project developer explicitly authorized reuse of the UP1 code and assets for this port on 2026-12-04. The assets below were copied from that pinned source; they are not placeholders or recreated substitutes.

## Model and animation conversion

- The original 128x128 Geo model has 41 bones and 26 cuboids. Its hierarchy, pivots, cuboid coordinates, UV offsets and mirror flags are converted into UP3's native `ModelPart` / `LayerDefinition` model in `VelociraptorModel.java`. The six-face vanilla UV calculation reports 116 non-degenerate face rectangles, all inside the 128x128 atlas; this checks bounds, not the final visual appearance.
- All 21 source animation clips are represented as Minecraft `AnimationDefinition` instances in `VelociraptorAnimations.java`, with 386 bone channels. The generated native definitions contain 3,387 keyframes; dynamic `math.sin(query.anim_time...)` expressions are sampled at 0.1-second intervals.
- This is a native Minecraft animation implementation. There is no GeckoLib dependency, GeoModel, GeckoLib controller or GeckoLib runtime path.
- The source declares all 21 clips, including `sit_start` and `sit_end`. Clips are preserved even where the original entity controller did not select them.
- Per-keyframe `linear` / `catmullrom` interpolation is retained. The source uses Molang trigonometry in degrees; dynamic `math.sin(query.anim_time...)` expressions are evaluated at 0.1-second intervals and baked into native keyframes. This is a deterministic approximation rather than a continuous Molang runtime; visual verification is still required. [Microsoft Molang math.sin reference](https://learn.microsoft.com/en-us/minecraft/creator/reference/content/molangreference/examples/molangconcepts/math_sin?view=minecraft-bedrock-stable).

The coordinate and expression conversion is a source-based translation, not proof of final visual parity. Model bake, animation timing and movement transitions still need client-side verification.

## Behavior carried into UP3

- Dimensions 0.9 x 1.4; max health 16; normal speed 0.22; running speed 0.4; attack damage 5; follow range 32; step height 1.25.
- Three visual variants: normal, spotted and striped. Offspring inherit the parent's variant.
- Attack selection is 75% bite / 25% kick. Bite applies at attack tick 9; kick applies at tick 15 with 1.25x attack damage and knockback. Both use a forward pivoted AABB matching the donor bite / kick extents instead of vanilla direct melee reach. Pounce cooldown is 50-74 ticks and counts down during the attack goal's approach state. The entity also retains the donor's 0.75 falling-velocity multiplier and breaks pursuit when its health falls below 25%.
- Flee behavior starts at or below 25% health after being hurt and chooses a LandRandomPos destination in a 24-block horizontal / 8-block vertical range.
- Button search radius is 5 blocks / vertical range 2. The goal waits at the button, respects mobGriefing, plays the search sound while searching, and triggers a 5% feather drop after button interaction. The feather is not a death drop.
- The UP1 button tag contains only `unusualprehistory:amber_button`. UP3 has no matching amber button, so the port uses a dedicated `velociraptor_buttons` tag containing existing vanilla and UP3 wooden/stone buttons. No new button block was invented.
- Original ambient, hurt, death, attack and search sounds are registered. The three shared `tail_swipe` recordings are registered for the kick animation.

## Copied resource mapping

| UP1 source asset | UP3 resource |
|---|---|
| `textures/entity/velociraptor/velociraptor.png` | `textures/entity/mob/velociraptor/velociraptor.png` |
| `textures/entity/velociraptor/velociraptor_spotted.png` | `textures/entity/mob/velociraptor/velociraptor_spotted.png` |
| `textures/entity/velociraptor/velociraptor_striped.png` | `textures/entity/mob/velociraptor/velociraptor_striped.png` |
| `textures/item/eggs/veloci_egg.png` | `textures/item/velociraptor_egg.png` |
| `textures/item/velociraptor_feather.png` | `textures/item/velociraptor_feather.png` |
| `sounds/entity/velociraptor/velociraptor_attack_0/1.ogg` | `sounds/entity/mob/velociraptor/attack_0/1.ogg` |
| `sounds/entity/velociraptor/velociraptor_death_0.ogg` | `sounds/entity/mob/velociraptor/death_0.ogg` |
| `sounds/entity/velociraptor/velociraptor_hurt_0/1.ogg` | `sounds/entity/mob/velociraptor/hurt_0/1.ogg` |
| `sounds/entity/velociraptor/velociraptor_idle_0/1/2.ogg` | `sounds/entity/mob/velociraptor/idle_0/1/2.ogg` |
| `sounds/entity/velociraptor/velociraptor_search.ogg` | `sounds/entity/mob/velociraptor/search.ogg` |
| `sounds/entity/tail_swipe_0/1/2.ogg` | `sounds/entity/tail_swipe_0/1/2.ogg` |

The standalone fossil item continues to use `petrified_egg.png` from the pinned UP3 `old-future-stuff` snapshot `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. It is an item icon only. No fossil block was added.

## Egg, fossil and feather

- `unusual_prehistory:velociraptor_fossil` is a standalone item using `petrified_egg.png`; it is not a block.
- The Transmogrifier converts that fossil into `unusual_prehistory:velociraptor_egg` in 1,200 ticks.
- The egg is a throwable item through UP3's common `ThrowableEgg` projectile. It has no placed egg block.
- `unusual_prehistory:velociraptor_feather` uses the original UP1 feather texture. It is dropped with a 5% chance after the button interaction goal completes.

## Spawn data

The source spawn configuration is retained in UP3: desert and Badlands biome tags, weight 6, group size 3-4. UP3's target entity ID is used in the Forge biome modifier.

## Verification state

Source, native model/animation conversion, sound registration, item resources and biome/button data are integrated on `feature/velociraptor-up1-port`. Exact-HEAD Windows CI, DataGen output verification, client model bake, dedicated-server startup and in-game behavior have not yet been verified for this new HEAD. Do not describe the Velociraptor as runtime-accepted until those checks are completed.


## Feather behavior verification

The feather is registered in the pinned UP1 source as a plain `velociraptor_feather` item. Its verified mob-side acquisition is the 5% drop after the Velociraptor reaches and interacts with a tagged button; it is not a death drop.

A separate legacy recipe in the same source snapshot refers to `unusualprehistory:raptor_feathers`, while the item registration is `unusualprehistory:velociraptor_feather`. No matching `raptor_feathers` item registration or tag was found in the pinned source tree. Treat that old reference as unresolved and do not add a speculative recipe or claim another working use for the feather.
