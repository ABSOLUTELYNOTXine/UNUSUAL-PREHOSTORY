# Pachyrhinosaurus — UP2 2.0.0 pinned-donor port

Status: source port integrated; exact-HEAD Build #158 passed all source/resource/Forge/JAR gates; in-game acceptance pending.

## Pinned source

- Donor snapshot: `original-mods/Unusual-Prehistory-2-old-main/`
- Donor subtree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
- Entity, model, animation, renderer and herd AI are sourced from their corresponding classes in that pinned tree.
- The similarly named `old-future-stuff` directory is not used as source material.

The pinned donor contains the Pachyrhinosaurus class and visuals but does not wire it into its entity or Spawn Egg registries. UP3 connects the class and model to the registries so it can be instantiated and tested. Natural-spawn behavior is not added because the pinned source contains no Pachi spawn predicate or placement registration.

## Preserved behavior

- 90 health, 9 attack damage, full knockback resistance, 0.18 movement speed, 1.2 effective step height and 2.9 × 3.8 registered dimensions.
- Baby panic, herbivore temptation, preferred herd size 6, parent following, player look, random look and Eepy goal.
- Attack approach speed 1.85; donor reach equation; 10-tick wind-up; attack box moved 1.5 blocks forward and inflated by 2.25; at most three non-Pachyrhinosaurus targets; donor damage, shield-disable and knockback behavior; 10-tick recovery cooldown.
- Water travel/jump threshold, baby locomotion scaling, idle/swim/sleep/attack animation states and step pitch.
- Breeding and variant inheritance through the donor method.
- Original model geometry/UVs and keyframe animation data.

## Forge 1.20.1 adaptations

- NeoForge client distribution annotations map to Forge annotations.
- The 1.21 step-height attribute maps to Forge `STEP_HEIGHT_ADDITION` at +0.6, combining with vanilla 0.6 for effective 1.2.
- The target base class selects mob variants during its five-argument `finalizeSpawn`; the donor's redundant second variant selection is omitted to prevent an extra reroll.
- The target AttackGoal exposes a one-argument range helper, so the donor's two-argument reach equation is retained as an override.
- Shield disable uses Forge 1.20.1's `disableShield(true)`.
- The pinned renderer points to `textures/entity/mob/pachyrhinosaurus.png`, absent from the donor resources. Its only body atlas is `textures/entity/mob/pachyrhinosaurus/pachyrhinosaurus.png`; UP3 uses this byte-locked atlas and documents the path override in the model/texture manifest.
- The donor step sound reuses Woolly Mammoth samples and headbutt audio reuses the existing Carnotaurus headbutt sample.

## Registry integration

UP3 registers the entity type, attributes, renderer/model layer, Spawn Egg, creative-tab entry, sound events, subtitles and recipe-mapping tag. The Spawn Egg is a usability addition for the previously unregistered class, not a claim that pinned old-main already registered it.

## Asset lock

The restore helper verifies pinned Git blob SHA-1 and byte size for the 256×256 body atlas, nine Pachyrhinosaurus audio files and two Woolly Mammoth footstep files. Existing Carnotaurus headbutt audio is reused without duplication.

## Build verification

Exact-HEAD Build #158 passed on source HEAD `bcb6f2349944ab0f27f52bc4e2285910b4411418` (run `45491828173`) using GitHub-hosted `windows-2022` / Java 17. Pinned donor identity, asset restoration, strict source/model/renderer/atlas/UV parity, DataGen, strict JSON/resource validation, exact ModelPart UV audit, Forge compilation, JAR integrity/checksums and private Release publication all passed.

- Private Release: [UP3 Forge 1.20.1 test build #158](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45491828173-attempt-1).
- Main JAR SHA-256: `b3744a708f4becaa0ff70f3a40e2418116a161ed777fe2557c517469a002ee64`.
- All-in-one JAR SHA-256: `a979e58e2a6df917315b801e5a2324d0ec7120240e40100c731f8ceb72c99723`.
- Checksums: [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45491828173-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt).


## Runtime acceptance still required

Verify server startup, Spawn Egg insertion, atlas rendering, walk/run/swim/idle/sleep/attack animations, attack target acquisition and hitbox, maximum three affected targets, shield disable/knockback, baby panic/follow-parent, herbivore temptation, herd regrouping, water movement, breeding/inherited variant, sound playback and save/reload. A successful compile or JAR build alone does not establish these behaviors.


## UP3-only revival acquisition extension (2026-11-25)

The pinned donor provides the original `nose_bump_fossil.png` and `pachyrhinosaurus_egg.png` item icons, but does not register the Nose Bump Fossil, a Pachyrhinosaurus egg item/block, a Transmogrifier recipe or an incubation lifecycle for this species. UP3 wires those orphan donor icons into a target-only revival route:

- `nose_bump_fossil` is registered as a fossil and classified as a Mesozoic mob fossil.
- The Transmogrifier converts one Nose Bump Fossil into `pachyrhinosaurus_egg` in 2,400 ticks, with 1.0 recipe experience.
- `pachyrhinosaurus_egg` is a placeable block item backed by the shared `EggBlock` lifecycle. It uses three hatch states, standard 24,000-tick incubation (12,000 ticks on an accelerating substrate), owner tracking and the existing PrehistoricMob-from-egg initialization. It does not trample.
- The block has its own loot table, three stage models, cutout rendering, creative-tab entry, recipe-mapping tag and Cretaceous revival advancement.

The three block-stage textures are UP3 presentation assets, not donor-provided block-stage art. On 2026-11-25 they were replaced with the developer-supplied 64×64 RGBA images, committed byte-for-byte without resizing or conversion:
- `textures/block/pachyrhinosaurus_egg.png` — 1,019 bytes; SHA-256 `ce2fd22470b7e90fca97afe49f96566392fe9e817e3efc54e59ff5fad4080328`.
- `textures/block/pachyrhinosaurus_egg_cracked.png` — 1,184 bytes; SHA-256 `b3c3fd2f5326818168350002ef2ad2e196f881a0c0f4526e769ec907c42a0df5`.
- `textures/block/pachyrhinosaurus_egg_very_cracked.png` — 1,354 bytes; SHA-256 `a4452e7e0a72329b2020755e4c0cc72a2adc33f7a61ed4b150662a5194be2eba`.

The two cracked-stage uploads were named with the Pachycephalosaurus prefix; they are mapped to the cracked Pachyrhinosaurus stages in this egg's blockstate. The separate `pachyrhinosaurus_egg_particle.png` and donor `textures/item/pachyrhinosaurus_egg.png` item icon are unchanged. This extension does not alter the Pachyrhinosaurus mob source, add natural spawning or claim 1:1 donor parity for acquisition mechanics. Runtime hatch, rendering, save/reload and Transmogrifier interaction remain to be tested in-game.
