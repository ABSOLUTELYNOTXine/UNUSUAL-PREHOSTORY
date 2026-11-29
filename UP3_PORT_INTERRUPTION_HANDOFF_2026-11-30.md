# UP3 interrupted port handoff — 2026-11-30

**Read this before resuming the interrupted creature-port session.** This document records verified repository state and donor findings. It does not claim that the new ports are integrated.

## Project and source baseline

- Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`
- Active branch: `main`
- Target: Minecraft 1.20.1 / Forge 47.x / Java 17
- Main HEAD immediately before this documentation-only handoff: `c936b0410b6a5f9ffb1f9035ba9267bb13d26371`
- Fixed tested source/build baseline: Build #311, run [46297298975](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46297298975), tested source `9f04b294532c0dac0cfa188c2eea5c565f48ea6a`
- Required runner: GitHub-hosted `windows-2022` only. Do not use Ubuntu/Linux, WSL, self-hosted runners or a local runner.
- Read `AI_START_HERE.md` and `UP3_REFERENCE_LOCK.json` first. The only authorized donor for new creature ports is the read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` snapshot at `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e` (Minecraft 1.21.1 / NeoForge 21.1.234 / Java 21). Adapt to Forge 1.20.1; do not copy NeoForge APIs or modify the donor.

## Critical repository reality check

The previous conversation contained repeated claims that Therizinosaurus, Leedsichthys and Concavenator had been ported or integrated. Those claims are **not reflected in the GitHub `main` tree** inspected at `c936b0410b6a5f9ffb1f9035ba9267bb13d26371`.

- **Therizinosaurus:** entity/model/renderer/animations and some resources exist as an older/partial implementation, but its active registration is disabled. In `src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java`, the `THERIZINOSAURUS` entity registration is commented out. Its spawn egg and Scythe Fossil entries in `UP2Items.java` are commented out. Its egg block registration in `UP2Blocks.java` is commented out. In `entity/mob/future/Therizinosaurus.java`, the entire `registerGoals()` body is commented out. Do not equate the presence of its Java/model files with an active, playable port.
- **Leedsichthys:** no Leedsichthys entity class, model, renderer or animation class exists in the target `main` tree.
- **Concavenator:** no Concavenator entity class, model, renderer, animation class or armor/glow layer exists in the target `main` tree.
- No new code from the interrupted session was found in the current target tree. Treat those chat statements as unverified historical claims, not as a working tree or an existing commit. This handoff preserves the verified work so the next contributor does not have to repeat the audit.

## Donor inventory — verified against the pinned source

The pinned `original-mods` branch currently points at the exact locked commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. Its tree contains complete implementation entry points for all three requested species.

### Therizinosaurus

Donor entity:
`Unusual-Prehistory-2-old-future-stuff/src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Therizinosaurus.java`

- Blob SHA: `9d77c2572a727d3c0cfecf2c91292e2cc29f1007`
- The pinned donor has an active `registerGoals()`: Float, baby panic, its dedicated attack goal, herbivore temptation, wander, look, Eepy and idle-animation goals; target selection includes HurtByTarget.
- It also contains vibration/anger behavior and species-specific attack logic. Compare the complete donor class and every nested/helper type before adapting; do not simply uncomment the old 1.20.1 class's outdated goal block.
- Donor renderer/model/animation entry points are under `client/{renderer,models,animations}/entity/mob/mesozoic/Therizinosaurus*`; adult and baby model/animation classes and both body textures exist.
- Donor acquisition: `therizinosaurus_spawn_egg`, `therizinosaurus_egg`, `scythe_fossil`, the associated Transmogrifier recipe/advancements, tags, Paleopedia content, sounds and other resources. Preserve the actual donor data.

### Leedsichthys

Donor entity:
`Unusual-Prehistory-2-old-future-stuff/src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Leedsichthys.java`

- Blob SHA: `348d2ad45651d9fdc4a5695fc511caf6e38468cd`
- Extends `PrehistoricAquaticMob`; active goals include baby panic, piscivore temptation, donor swim goal, follow-parent and idle animations.
- It is multipart. Preserve donor part creation, synchronization, hit/collision forwarding and scale/age behavior; do not port only the main entity class.
- Separate adult and baby model paths exist: `LeedsichthysModel.java` and `LeedsichthysBabyModel.java`, plus the species renderer, animation definitions and adult/baby textures.
- Donor acquisition/content includes `leedsichthys_spawn_egg`, underwater `leedsichthys_roe`, `gargantuan_fossil`, edible `leedsichthys_slice`, slice block/slab/stairs and associated sounds, recipes, tags, loot/advancement/Paleopedia data. Preserve all of it if the full donor implementation requires it.

### Concavenator

Donor entity:
`Unusual-Prehistory-2-old-future-stuff/src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Concavenator.java`

- Blob SHA: `f1b114f2ea1267afd62f5c0e9267747d594d0926`
- The class is 48 KB and has active goals for sitting, avoiding tagged entities, baby panic, pack joining, its dedicated attack goal, owner following, temptation, parent following, sand-swimming wander, regular wander, look, Eepy and idle animations.
- Targeting includes owner defense, player rules, prey tags and pack-size-specific prey filters. It defines custom movement/look/wander/avoid/follow-owner behavior for its sand-swimming and pack mechanics.
- Dedicated attack goal: `entity/ai/goals/update_6/ConcavenatorAttackGoal.java`, blob SHA `0fdf06694a8dbd548a9d31c76b42b82ad9db2c60`.
- Donor renderer/model/animations and `ConcavenatorArmorLayer` + `ConcavenatorGlowLayer` exist. Preserve the actual armor and emissive resource paths and all donor animation controllers.
- Donor acquisition/content includes `concavenator_spawn_egg`, `concavenator_egg`, `concave_fossil`, armor item/block tags, swim-on-sand tags, targeting/avoidance/pack tags, sounds, recipes/advancements and Paleopedia data.

### Useful donor registry facts

All verified in the pinned donor source snapshot:

- `UP2Entities.java`: Concavenator dimensions 1.5 × 2.3; Leedsichthys 6.0 × 4.5; Therizinosaurus 3.3 × 5.25.
- `UP2Items.java`: `CONCAVE_FOSSIL`, `GARGANTUAN_FOSSIL`, `SCYTHE_FOSSIL`; `LEEDSICHTHYS_SLICE`.
- `UP2Blocks.java`: `CONCAVENATOR_EGG`, `LEEDSICHTHYS_ROE`, `THERIZINOSAURUS_EGG`; Leedsichthys slice block/stairs/slab.
- Do not invent natural-spawn rules. Inspect the actual donor spawn configuration and retain the donor's acquisition behavior.

## The uploaded `old-1.20.1` ZIP — comparison only

The user's Library contains `Unusual-Prehistory-2-old-1.20.1.zip` (19,710,947 bytes; SHA-256 `b90f366a309a916ae6c1258b816b6ab8038f39d2529dde9a519fa125b62d7fa2`). It was inspected, but `UP3_REFERENCE_LOCK.json` explicitly forbids using it as the source for new creature ports: it is a Forge 1.20.1 target/template and supplemental comparison only.

Its relevant inventory:
- Therizinosaurus source and assets are present, but its `registerGoals()` is entirely commented out.
- No Leedsichthys source or resources were found.
- Concavenator contributes only `textures/item/concavenator_egg.png`, not an entity implementation.
- The archive also has a separate old `Mammoth` WIP. Do not confuse it with the accepted `WoollyMammoth` entity in UP3.

Use the pinned old-future-stuff donor above for all new code and behavior. Use the ZIP only for explicitly allowed platform/API comparison.

## Separate Mammoth follow-up — not part of the three ports

The active UP3 Woolly Mammoth implementation is:
`src/main/java/com/barlinc/unusual_prehistory/entity/mob/cenozoic/WoollyMammoth.java`

- It has `KNOCKBACK_RESISTANCE = 1.0D` and a `HurtByTargetGoal`. Full knockback resistance is a plausible explanation if “absorbs hits” means it does not visibly get pushed back.
- This does not prove reduced incoming damage. Knockback resistance and damage reduction are different mechanics.
- The accepted `WoollyMammoth` is distinct from the untouched older `entity/mob/future/Mammoth.java` WIP.
- No Mammoth code was changed during this preservation pass. Audit the donor's hurt animation/state, damage handling and knockback separately before making any change. Do not add an attack or hit reaction that is not present in the donor.

The top-level `AI_START_HERE.md` records the user's in-game acceptance of the Woolly Mammoth in Build #311. Treat this as a separate follow-up, not as permission to regress the accepted baseline.

## Resume order

1. Pull latest `main` and read `AI_START_HERE.md`, this handoff and `UP3_REFERENCE_LOCK.json`.
2. Audit the existing Therizinosaurus files against the pinned donor. Reconcile entity registration, spawn egg, egg block, Scythe Fossil/acquisition, model layers, renderer and all active donor goals/behavior. Do not re-use the commented 1.20.1 goal block without a line-by-line comparison.
3. Port Leedsichthys completely, including its multipart entity behavior, baby/adult models, renderer, animations, egg/roe, fossil, slice content, sound and data resources.
4. Port Concavenator completely, including pack/sand-swimming/armor/emissive behavior, dedicated attack goal, renderer/layers, animations, egg, fossil, tags, sounds and data resources.
5. Integrate registrations, language/creative-tab/Paleopedia entries, recipes, advancements, loot and DataGen consistently with the donor. Preserve exact IDs where the donor uses them.
6. Run the exact-HEAD CI through GitHub-hosted `windows-2022` / Java 17. Keep source integration, compilation/resource checks, artifact packaging, dedicated/client load and user in-world acceptance as separate evidence gates.
7. After the three ports, revisit the separate Woolly Mammoth “absorbs hits” report with a focused donor comparison.

**No build was run and no Java/resource implementation was changed in this handoff commit.** It is a documentation checkpoint, not a test build or a claim of completed ports.
