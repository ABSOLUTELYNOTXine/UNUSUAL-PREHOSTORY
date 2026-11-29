# UP3 Woolly Mammoth port audit

Last updated: 2026-11-29
Target: Minecraft 1.20.1 / Forge 47.x / Java 17
Source: read-only pinned UP2 2.0.0 donor `Unusual-Prehistory-2-old-main/`
Pinned donor subtree SHA: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
Donor branch snapshot: `original-mods@aaa81c13796a0754745de3c67489fac787cb0e47`

## Port contents

- Entity: `WoollyMammoth.java`, with donor herbivore feeding, baby panic, wandering, follow-parent, breeding and variant inheritance behavior.
- Attributes: 150 health, 9 attack damage, movement speed 0.17, knockback resistance 1.0, Forge 1.20.1 step-height addition 1.5.
- Baby scale: 0.25; adult scale: 1.0. Donor walk-speed animation and idle animation state retained.
- Model, all donor animation definitions and species renderer preserved. Model atlas is 512×512.
- Body texture, Spawn Egg colors, Woolly Mammoth Embryo, Molar Fossil, fossil-to-embryo recipe, sounds, Paleopedia icon/render/unknown render copied from the pinned donor.

## Acquisition and resources

- IDs: `unusual_prehistory:woolly_mammoth`, `woolly_mammoth_spawn_egg`, `woolly_mammoth_embryo`, `molar_fossil`.
- Transmogrifier: Molar Fossil → Woolly Mammoth Embryo; donor processing time 2400.
- Added to the Cenozoic fossil/embryo tags, recipe mappings, creative tab, item models, English language data and Paleopedia entry.
- Donor does not provide a natural-spawn biome modifier for this species. No natural spawn rule is invented; acquisition is through the donor's Spawn Egg and Transmogrifier content.
- Old unfinished `Mammoth` WIP remains untouched and is not reused as the donor implementation.

## Compatibility notes

- Converted source packages from `com.barl_inc` to the UP3 `com.barlinc` tree.
- Replaced donor 1.21.1 `Attributes.STEP_HEIGHT` with Forge 1.20.1 `ForgeMod.STEP_HEIGHT_ADDITION`.
- Removed the donor's redundant `finalizeSpawn` variant selection because UP3 `PrehistoricMob.finalizeSpawn` already invokes the variant selector.
- Corrected the renderer from the donor's stale flat texture path to the actual nested pinned donor texture path and recorded it in `tools/model_texture_pair_manifest.json`.
- Kept `original-mods` read-only.

## Verification state

- Source integration: done.
- Donor textures/audio copied byte-for-byte: done.
- Exact-HEAD GitHub Actions CI: pending for the combined three-mob source update.
- Dedicated-server startup, renderer/model bake, spawn egg, sounds, breeding and in-world acceptance: pending.

