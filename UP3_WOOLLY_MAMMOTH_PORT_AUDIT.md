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



## Animation coverage audit — 2026-12-01

Compared the active Forge 1.20.1 Woolly Mammoth entity/model/animation files with the pinned UP2 2.0.0 donor under `original-mods/Unusual-Prehistory-2-old-main/` (read-only donor subtree SHA `534107f09cf3b3ade3b0a29057ef3a5b63389e69`).

### Active animation definitions and call sites

The active `WoollyMammothAnimations.java` contains exactly three `AnimationDefinition` constants:

| Definition | Active call site | Actual role |
|---|---|---|
| `WALK` | `WoollyMammothModel.setupAnim → animateWalk` | Looping walk cycle (2 seconds) |
| `IDLE` | `WoollyMammothModel.setupAnim → animateIdleSmooth` | Looping idle movement (8 seconds), driven by `idleAnimationState` |
| `BABY_TRANSFORM` | `WoollyMammothModel.setupAnim → applyStatic` when `young` | Static baby proportions/part scaling, not a triggered action sequence |

The entity starts the idle animation state while it is not Eepy. The model resets its parts each setup pass, applies the walk and idle animations through their corresponding helpers, and applies the baby transform only for young entities. **All three definitions are referenced by the active model; there is no unused animation definition in the active Woolly Mammoth animation class.**

### Donor comparison

- The three animation definitions and their keyframes/durations are retained. The only animation-file source adaptations are the NeoForge-to-Forge `Dist` / `OnlyIn` imports.
- The active model retains the donor's `WALK`, `IDLE` and `BABY_TRANSFORM` call sites. Its `animateIdleSmooth` call additionally passes `1.5F` as the Forge-side helper's speed parameter; this is the already documented target adapter/deadzone correction, not a missing or unused animation.
- There are no separate active Woolly Mammoth clips for attack, hurt, death, eating or an Eepy/sleep sequence in this animation class. Hurt/death/idle/step sounds are separate from model animation definitions.

### Separate inactive Mammoth WIP

The target also contains `future/MammothAnimations.java` with its own `IDLE` and `WALK` definitions and a matching `future/MammothModel`. That is a separate, unfinished `Mammoth` WIP, not the active `cenozoic/WoollyMammoth`: its entity registration in `UP2Entities`, renderer registration in `ClientModEvents`, and model-layer bake registration are commented out. It does not add unused clips to Woolly Mammoth.

This was a source-level animation usage audit only. No animation, entity, damage, or knockback code was changed.


## Combat behavior audit — 2026-12-01

### What the donor actually implements

The active donor `WoollyMammoth.registerGoals()` registers:

- `FloatGoal`;
- `PrehistoricBabyPanicGoal` at priority 1;
- herbivore `TemptGoal`;
- `PrehistoricWanderGoal`;
- `FollowParentGoal`;
- player look and random-look goals;
- `HurtByTargetGoal` in the target selector.

It does **not** register `MeleeAttackGoal` or a species-specific attack goal. The shared `PrehistoricMob` base does not provide a generic melee attack goal or an automatic hit call. `HurtByTargetGoal` only records/selects the attacker as the target; it does not move toward or hit that target. The class still declares `ATTACK_DAMAGE = 9.0D`, but no autonomous adult attack path calls damage with this attribute. `PrehistoricBabyPanicGoal` delegates to a condition that returns true only when `mob.isBaby()`; therefore hurt babies run away, while adults neither run away nor retaliate.

### Why the hit can look ineffective

The donor sets `KNOCKBACK_RESISTANCE = 1.0D`, which suppresses normal knockback. This explains the lack of visible pushback but is not incoming-damage resistance. The shared `PrehistoricMob.actuallyHurt` path eventually invokes `super.actuallyHurt(source, amount)`; the Mammoth does not override it to cancel or reduce damage. Its missing hurt/attack action clips also mean there is no species-specific physical reaction animation.

### Port conclusion and boundary

The adult's absent defense and absent action animations are already absent in the pinned donor. They were not dropped by the Forge port. Adding adult retaliation, a melee attack, damage reaction, or new animation would be a deliberate gameplay extension that diverges from donor behavior, not a parity repair. No such extension has been made in this audit.
