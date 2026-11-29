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
- Model, animations, renderer and separate rider layer retained; body atlas path is aligned to the actual nested donor texture.
- Body texture, Spawn Egg, Ichthyosaurus Embryo, Fish-Reptile Fossil, sound files and Paleopedia icon/render/unknown render copied from the pinned donor.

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

## Verification state

- Source integration: done.
- Donor textures/audio copied byte-for-byte: done.
- Exact-HEAD GitHub Actions CI: pending for the combined three-mob source update.
- Dedicated-server startup, client model/rider-layer bake, water riding/dash, schooling, passenger breathing, sounds, spawn egg and in-world acceptance: pending.

