# UP3 Ichthyosaurus port audit

Last updated: 2026-11-29
Target: Minecraft 1.20.1 / Forge 47.x / Java 17
Source: read-only pinned UP2 2.0.0 donor `Unusual-Prehistory-2-old-main/`
Pinned donor subtree SHA: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
Donor branch snapshot: `original-mods@aaa81c13796a0754745de3c67489fac787cb0e47`

## Port contents

- Entity: `Ichthyosaurus.java`, with 16 health, movement speed 1.1, water swim controls, smooth water navigation, deep-water preference at night, bubble trail and donor schooling behavior (max school size 6).
- AI includes panic, aquatic leap, piscivore temptation, swim-with-player, random/deep-water swimming, follow-parent, variant leader following, boat following and the donor idle roll/dash sequence.
- Underwater player riding retains donor `PlayerRideableJumping` behavior: directional swimming, charged dash, cooldown and underwater passenger Water Breathing. Passengers are ejected in the donor's on-land/baby conditions.
- Model and animations retain the UP2 2.0.0 mesh and UV layout. The active body atlas is now the historical old-future-stuff Ichthyosaurus atlas at textures/entity/mob/ichthyosaurus.png; it is byte-checked against the pinned archive and the target model's createBodyLayer() is checked against that archive's model.
- The original UP2 rider layer's player-render offset is lowered from -1.2 to -0.65 for the rendered passenger only. No passenger entity position, riding hitbox or server-side seat position is changed.
- Wild Ichthyosaurus is tamed **only with `Items.BONE`**, using the straightforward vanilla wolf pattern: every survival interaction consumes exactly one bone and independently rolls a 1-in-3 tame chance. There is no taming cooldown or custom attempt counter. A failed roll broadcasts vanilla taming event `6` (smoke); success calls `tame(player)`, stops navigation, clears the target and broadcasts event `7` (hearts). These events reach the inherited `TamableAnimal` particle handler through `PrehistoricMob.handleEntityEvent`. Creative players do not consume bones. Fish buckets, filled buckets and raw fish do not tame it. The piscivore diet tag remains for ordinary diet/feeding behavior only. A tamed adult can be mounted only by its owner through the inherited owner-interaction path.
- Spawn Egg, Ichthyosaurus Embryo, Fish-Reptile Fossil, sound files and Paleopedia icon/render/unknown render remain integrated.

## Acquisition and resources

- IDs: `unusual_prehistory:ichthyosaurus`, `ichthyosaurus_spawn_egg`, `ichthyosaurus_embryo`, `fish_reptile_fossil`.
- Transmogrifier: Fish-Reptile Fossil → Ichthyosaurus Embryo; donor processing time 1200.
- Added to Mesozoic fossil/embryo tags, recipe mappings, creative tab, item models, English language data and Paleopedia entry.
- Donor does not provide a natural-spawn biome modifier for this species. No natural spawn rule is invented; acquisition is through the donor's Spawn Egg and Transmogrifier content.

## Compatibility notes

- Converted package root from `com.barl_inc` to UP3 `com.barlinc`.
- Migrated 1.21.1 `SynchedEntityData.Builder` registration to Forge 1.20.1 `defineSynchedData()`.
- Uses UP3 `SchoolingAquaticMob`, swimming controls, SmoothWaterNavigation, swim/follow goals, `FollowVariantLeaderGoal`, `LeapingMob`, and `UP2MobUtils` compatibility helper.
- Removed the donor `CustomPlayerRidePose` renderer marker because the target UP3 Forge client setup has no equivalent marker interface; the original Ichthyosaurus rider render layer remains registered.
- Removed redundant donor `finalizeSpawn` variant selection because UP3 `PrehistoricMob.finalizeSpawn` already invokes the variant selector.
- Corrected the renderer from the donor's stale flat texture path to the actual nested pinned donor texture path and recorded it in `tools/model_texture_pair_manifest.json`.
- Kept `original-mods` read-only.

## Verification requirements

- GitHub Actions verifies the old-future-stuff atlas byte-for-byte, compares the Ichthyosaurus model mesh/UV geometry to the pinned historical model and runs focused regression tests for one-bone-per-attempt consumption, the vanilla 1-in-3 success roll, inherited wolf-style smoke/hearts events, bone-only taming, owner-only riding and the visual passenger offset.
- The rider correction is render-layer-only. In-game acceptance must confirm that the player's visible model now sits on the Ichthyosaurus while the player's hitbox stays unchanged.
- In-game acceptance must also confirm bone-only taming and one-bone consumption per attempt, that cod/tropical-fish buckets do nothing, successful owner-only mounting after taming, water controls/dash, schooling, passenger breathing, sounds and spawn-egg behavior.

