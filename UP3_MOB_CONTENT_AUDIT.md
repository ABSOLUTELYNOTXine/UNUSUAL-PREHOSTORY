# UP3 mob and content completeness audit

Last reconciled: 2026-11-26  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Audited source HEAD: b455d5049f6030a7f9809c2eaa5d6117a0c44bf2

This is a static source/resource audit. It does not claim client rendering, dedicated-server startup or in-world behavior acceptance.

## Executive result

The target has **49 registered mob entity types**. All 49 resolve to entity source classes, attribute registrations and entity renderer registrations. Kimmeridge adult and nymph are counted as separate entity types because both have distinct registrations.

| Area | Current static inventory |
|---|---:|
| Active registered mob entity types | 50 |
| Entity attribute registrations | 50 |
| Active mob renderer registrations | 50 |
| Registered model-layer definitions | 72 |
| Unique model classes referenced by those layers | 72 |
| Mob model Java files including helper/dormant sources | 83 |
| Animation Java source files | 65 |
| Mob renderer Java files including support renderers | 81 |
| Mob texture PNGs | 321 |
| Custom sound files (OGG/WAV) | 333 |
| Registered sound events | 209 |
| Sound definitions in source provider | 209 |
| Registered egg/roe/sac blocks | 27 |
| Registered non-block egg/embryo items | 13 |
| Spawn Eggs for active mobs | 50 |
| Fossil item registrations | 59 |
| Transmogrification recipe calls | 60 |
| Mob Paleopedia entry JSON files | 35 |

All 72 registered model-layer references resolve to existing model classes. Of those classes, 70 directly import/use animation definitions; the other two inherit their animated setup:
- `DiplocaulusTigerModel` extends `DiplocaulusModel`.
- `UnicornSkeletonModel` extends `UnicornModel`.

All 50 active entities have source, attributes and renderer registrations. The source tree also contains helper, alternate and dormant classes; file counts are therefore intentionally not treated as active entity counts.

## Active mob inventory

These are active entity registrations, not every Java file under the `future` directory.

### Update 1
Carnotaurus, Diplocaulus, Dromaeosaurus, Dunkleosteus, Jawless Fish, Kentrosaurus, Kimmeridgebrachypteraeschnidium adult, Kimmeridgebrachypteraeschnidium Nymph (separate legacy entity ID), Majungasaurus, Megalania, Stethacanthus, Talpanas, Telecrex and Unicorn.

### Update 2
Onchopristis.

### Update 3
Living Ooze, Metriorhynchus and Tartuosteus.

### Update 4
Brachiosaurus, Coelacanthus, Hibbertopterus, Kaprosuchus, Leptictidium, Lobe-Finned Fish, Lystrosaurus, Pachycephalosaurus, Pachyrhinosaurus, Praepusa, Pterodactylus and Ulughbegsaurus.

### Update 5
Aegirocassis, Desmatosuchus, Delitzschala, Psilopterus and Zhangsolva.

### Additional active integrations
Ammonite, Cameroceras, Giant Campanile, Aquilolamna, Anurognathus, Nihohae, Hesperornis, Hynerpeton, Arthropleura, Lorrainosaurus, Cryptoclidus, Ampyx, Setapedites, Saltopus and Coelophysis.

Shared base classes supply significant behavior for aquatic, amphibious, prehistoric and tamable mobs. An absent local override is not automatically a missing feature when the required behavior is inherited. Runtime behavior still needs in-world acceptance.

## Focused mollusk and Ammonite-school source comparison — 2026-11-26

This source comparison uses main HEAD 8246d1ac9d7b4f9ba980a5f54b2c40d5c049e7c6 and the read-only pinned UP2 2.0.0 donor subtree 534107f09cf3b3ade3b0a29057ef3a5b63389e69. It is a focused code diff; the broad numeric inventory above retains its own audited-source marker and is not silently re-counted here.

### Ammonite schooling corrections

- The target's variant-aware Ammonite.addFollowers filtered variant IDs only after limit(maxSchoolSize - schoolSize). It therefore spent group slots on itself and mismatched variants before they were removed. It now filters to the same variant first and delegates capacity accounting to the shared base.
- FollowPrehistoricVariantLeaderGoal previously searched all same-class ammonites and could choose a leader of another variant. The goal now restricts candidates and existing leaders to the current mob's variant before selecting the leader.
- Shared schooling logic now removes the leader itself before applying the capacity limit, refuses to create a school with a baby leader or a full group, and clamps the school count at a minimum of one when followers leave. An existing leader with its own followers is not adopted as a follower of a second leader, preventing nested groups whose followers still point at the old leader.
- The old cleanup checked for any same-class entity within an 8-block AABB. The actual inRangeOfLeader() contract is 11 blocks and requires a direct leader reference; cleanup now recounts living entities actually following this leader within that same distance. It repairs stale counts even when some followers remain, rather than resetting only when the entire school becomes empty.
- The target Ammonite bucket methods delegated to the Forge aquatic base but omitted the donor's Owner UUID. They now round-trip the owner UUID and restore tame ownership on bucket release; the Forge base continues to preserve its variant, age, FromEgg and PacifiedTicks fields.

### Other mollusk source deltas

- Cameroceras' target defineSynchedData initialized CRAWL_COOLDOWN and ROCKET_COOLDOWN to zero. The pinned donor initializes them to 800 + nextInt(800) and 1200 + nextInt(1200); the target now matches those ranges. The remaining entity source was otherwise effectively equivalent after Forge API normalization, including the crawl transition, rocket cooldown handling and movement logic.
- The Forge PrehistoricMob.finalizeSpawn already loads an explicit variant and chooses a random variant when none is supplied (except bucket spawns). Ammonite and Giant Campanile both repeated pickVariantForSpawn after super.finalizeSpawn, potentially replacing an explicit variant and consuming RNG twice. Those redundant subclass overrides were removed; the shared Forge base is now the only selector.
- Giant Campanile's multipart packet already validates the player ID and parent entity before playing the shell-hit sound; the donor's GiantCampanile-specific hit method is intentionally sound-only, not damage forwarding. The target shell parts did, however, omit inherited PrehistoricMobPart behaviour: parent interaction, parent-aware collision/push/root vehicle, fire immunity, culling bounds, parent pick result and identity, plus the building-block flag. These behaviours were restored, with a dedicated Forge interaction packet validating the sender and a 16-block parent range. The hit remains sound-only as in the donor.
- Donor Giant Campanile implements PlushableMob, while the current Forge target has no corresponding plushie block/interface infrastructure or Giant Campanile plushie registration. This is a separate donor-content gap, not part of the runtime/packet corrections above; it remains unported rather than inventing a one-off item.

### Source references

- Ammonite target 9809a8097bbaee737f4cb8767ce77e93478ad59d; pinned donor dd1e2e140341b5adbfe92747230c7ead3698e7b0.
- Schooling base target de2a363996b2a815089b32232f10f27d5f6eb67b; pinned donor 265fdcc4fa2c12c6e46a9f3ddf7768ad2de071b8.
- Variant leader goal target 0f27bebee3f8b14e26363c5e3f9d0fea38aaeab7; pinned donor 3e326476636be0653e35aafe7e1b51914017e8cb.
- Cameroceras target 1c9dbf88674643fee45731988cb08310c5ffaf7b; pinned donor 7c9e2a1913270fa964a2706f33997b33fa0d2cb2.
- Giant Campanile target 525ce9676031cd04a2264db82950cb5d3e9669ab; pinned donor 2f7bfc14659b1c6d6edf4417388554c786418bfa.

The current patch's exact-HEAD Windows build, package checks, multiplayer interaction and in-world flock behaviour remain separate verification gates.

## Models, animations and texture arrangements

Every registered model layer resolves to an existing model class. The 64 animation Java files supply explicit animations for entity/model families; animated aquatic/amphibious states can also be inherited from shared bases.

Special rendering families require more than one static mob PNG or one model assumption:

- Diplocaulus has multiple visual variants; its tiger model inherits the base Diplocaulus animation setup.
- Dunkleosteus uses size-specific models.
- Jawless Fish and Lobe-Finned Fish use multiple variant models with common aquatic animation behavior.
- Kimmeridgebrachypteraeschnidium has separate adult/nymph render paths and additional wing/pattern layers with many pattern textures.
- UnicornSkeletonModel inherits the animated Unicorn model.
- Brachiosaurus has adult/baby model handling and a multi-part tall egg visual.
- Lystrosaurus has multiple egg/hatch-stage models.
- Coelacanthus and Tartuosteus have variant visuals.
- Pachycephalosaurus, Pterodactylus and other families select variant/sleep/appearance textures.
- Ulughbegsaurus has a large colour/rainbow texture family and rider layer.
- Aegirocassis has adult/baby and glow rendering.
- Psilopterus has multiple appearance modes and held-item/rider-related rendering.
- Anurognathus has variant and emissive-eye rendering.
- Arthropleura has five variants plus multipart head/body/tail and rider rendering.
- Cryptoclidus has a dedicated glow atlas/layer.
- Majungasaurus has special visual/emissive state layers.
- Megalania selects climate/temperature and sleeping-related textures.
- Living Ooze intentionally uses an empty placeholder texture with separate outer/contained-item layers; this is not an absent mob texture.
- The renderer tree includes rider, held-item, multipart and special effect support classes in addition to each active entity's main renderer.

There are 320 PNGs in the mob texture tree. The workflow's strict source-pair gate validates model/renderer ownership, atlas dimensions, UV bounds and donor texture parity; **it is not a launched-client visual test**. Build #184's strict model/renderer/atlas/UV source-pair gate passed on its exact checked-out source before DataGen began.

## Sound and audio audit

The source sound registry contains 209 registered sound-event IDs, and `UP2SoundDefinitionsProvider` defines all 209. There are 333 custom OGG/WAV files in the resource tree.

The committed generated `sounds.json` was stale at the time of this audit: it had 177 entries after Antarctopelta cleanup, while the source provider defines 209. A full Build #184 DataGen was still in progress at audit time. A scan of current generated definitions found 211 custom sound-file references and **zero missing referenced custom audio files** after Antarctopelta cleanup.

Some mobs intentionally reuse another species' sound set where the source does so. Do not fabricate recordings or species-specific sound events just to make names line up. Bananogmius, for example, uses existing Stethacanthus flop/hurt/death events in its historical source bundle.

## Eggs, roe, sacs, embryos and fossil content

### Placeable clutch blocks

There are 27 active egg/roe/sac blocks:

1. Carnotaurus egg
2. Diplocaulus eggs
3. Dunkleosteus sac
4. Jawless Fish roe
5. Kentrosaurus egg
6. Kimmeridgebrachypteraeschnidium eggs
7. Majungasaurus egg
8. Megalania egg
9. Stethacanthus sac
10. Onchopristis sac
11. Tartuosteus roe
12. Brachiosaurus egg
13. Coelacanthus roe
14. Hibbertopterus eggs
15. Hynerpeton eggs
16. Kaprosuchus egg
17. Lobe-Finned Fish roe
18. Lystrosaurus egg
19. Pachycephalosaurus egg
20. Pachyrhinosaurus egg
21. Ulughbegsaurus egg
22. Ammonite eggs
23. Cameroceras eggs
24. Giant Campanile eggs
25. Aegirocassis eggs
26. Arthropleura eggs
27. Desmatosuchus egg

Static checks found a blockstate JSON for all 27. Twenty-five use a direct block model; Brachiosaurus and Lystrosaurus use multi-file tall/multiple-egg and hatch-stage model sets, and all referenced submodels exist.

All 27 have loot-table handling:
- 26 use direct drop-self behavior.
- Brachiosaurus uses a dedicated lower-half condition for its `TallEggBlock`, rather than treating both halves as independent drops.

All 27 are included in the appropriate era egg item tags. Lystrosaurus is represented in two era categories as defined by the existing target data.

All 27 block items are exposed in the creative tab. The three new mollusk clutch blocks now have explicit blockstate/model assets, loot handling and Creative Tab entries.

### Non-block egg/embryo items and Spawn Eggs

There are 12 active non-block egg/embryo item registrations; all 12 are exposed in the Creative Tab. There are 49 Spawn Eggs for active mobs; all 49 are exposed.

### Fossils and acquisition recipes

There are now 59 active fossil item registrations after restoring Fossilized Footprint. All 59 are exposed in the Creative Tab. The recipe provider contains 60 Transmogrification recipe calls, including the existing Spiral/Rocket/Pillar Fossil recipes and the new Fossilized Footprint → Hesperornis Egg chain.

Fossils, Spawn Eggs, embryos and placeable clutches are different content types. Do not conflate them or invent acquisition systems that are absent from the donor.

## Creative Tab coverage

A direct comparison of active registrations against `UnusualPrehistory2Tab` found no missing entries:
- 49/49 active Spawn Eggs.
- 13/13 egg/embryo items.
- 59/59 fossils.
- 27/27 egg/roe/sac block items.

The four commented future Spawn Egg prototypes and unregistered `DIMORPHODON_EGG` are not active mob content and were not inserted into the tab.

## Paleopedia

There are 35 mob entry JSON files in the target. These were compared against the read-only pinned UP2 2.0.0 donor snapshot. Do not create empty or invented pages where the donor has none; the Kimmeridge nymph shares the adult species page. Paleopedia coverage is separate from whether a mob is source-integrated.

## Antarctopelta removal audit

Antarctopelta is no longer an active mob. The current main tree has no file path containing `antarctopelta` or `snow_shovel`. Final dangling references removed during this audit included:
- Creative Tab references to its Spawn Egg and egg block.
- Egg-block loot and client cutout-render registration.
- Snow Shovel Fossil registration, item model, PNG, Mesozoic fossil-tag membership, translation and Creative Tab entry.
- Stale generated sound definitions and subtitles/language entries.

The historical Antarctopelta audit documents remain as historical records only. Do not restore the mob or its egg/fossil experiment implicitly.

## Eryon — retired by user

Eryon is not one of the 49 active mob types. Its target WIP consists of an unregistered entity/model/renderer/animation/texture set with no working goals and multiple cross-species placeholder references. Neither pinned UP2 2.0.0 `old-main` nor historical `old-future-stuff` contains an authoritative source bundle.

The user explicitly retired Eryon on 2026-11-26. Keep the WIP dormant; do not activate, fabricate missing behavior or delete the files without a separate request. Eryon no longer blocks the work order.

## Hesperornis acquisition content extension — 2026-11-26

Historical source: read-only `old-future-stuff` archive commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

- The archive contains `textures/item/hesperornis_egg.png` (360 bytes), but no matching projectile/block/hatch lifecycle. UP3 now supplies a target-side Talpanas-style throwable extension: `hesperornis_egg` creates the registered `ThrowableEgg`, uses `ThrownItemRenderer`, and spawns a baby Hesperornis on impact. It is not a placeable incubation egg.
- The archive's generic relic is kept at the registry ID `fossilized_footprint`, but now displays as "Footprint Fossil" with common rarity. Its original PNG blob is `0da8384f5b67c5db5beeb35f9cc7b1549241588d` (461 bytes), and its donor age range is 66–237 MYA. The Forge 1.20.1 `RelicItem` stores the generated age per stack in NBT and displays it as a gray tooltip line.
- Fossilized Footprint is included in the Mesozoic fossil item tag and Mesozoic rare archaeology loot pool.
- The Transmogrifier converts one Fossilized Footprint into one Hesperornis Egg for 1 XP over 1,200 processing ticks.
- Both items have item models and English localization, appear in the Creative Tab, and are included in the relevant Mesozoic fossil/egg and Hesperornis recipe-mapping tags.
- A Transmogrifier recipe-unlock advancement is generated for the footprint-to-egg recipe.

This is an explicit UP3 acquisition-content extension based on historical art/item data, not donor parity for an egg lifecycle. Do not add a hatch block or egg entity without an authoritative behavior specification.

## Coelophysis historical-source integration — 2026-11-26

Historical source: read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

- The complete entity, model, renderer and animation class are integrated. The entity source matches the archived source after the documented Forge 1.20.1 adapters: package moves for shared tags/animation state, Forge step-height addition, and the donor eye-height value.
- The model and renderer are source-identical after the Dist API package adaptation. The full animation definitions are also source-identical after that import adaptation.
- Body texture is the archived 128×128 PNG; Paleopedia icon is the archived 16×16 PNG.
- Registered active entity, attributes, renderer, model layer, Spawn Egg (donor colors `0xb48547` / `0x502a20`), Creative Tab display, item model and the recipe-mapping tag. No fossil or ordinary egg item is in the historical source.
- Attributes: 10 health, 8 attack damage, 0.3 movement speed and 1.2 total step height. The Forge 1.20.1 value is represented as an additive step-height modifier.
- Diet uses `DIET_CARNIVORE`. The historical donor target selector used `DROMAEOSAURUS_TARGETS`, which contains chickens in the target data; UP3 no longer uses that shared tag for Coelophysis. The historical donor had no melee AttackGoal, and its two tail-whip states were not wired to the model. The 2026-11-28 UP3-specific combat extension instead selects rabbits as passive prey and uses a separate `HurtByTargetGoal` to retaliate only against an eligible player attacker. Both existing mirrored tail-whip clips now drive synchronized attack states; exact timing, damage, cooldowns and boundaries are documented in `UP3_COELOPHYSIS_COMBAT_AUDIT.md`.
- The user later supplied a revised 128x128 body atlas and a matching closed-eyes atlas. UP3 stores them at `textures/entity/mob/coelophysis/coelophysis.png` and `coelophysis_eepy.png`; the renderer selects the sleep atlas while `isEepy()` is true. These are target-side assets, not historical-donor byte parity.
- Ambient, hurt and death sounds reuse Dromaeosaurus events. No Coelophysis-specific audio, natural-spawn registration or Paleopedia entry JSON was found in the archive.

Build #209 (run `46081186883`, source commit `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The Coelophysis combat regression suite passed 5/5 tests; Forge DataGen, strict resource/model/sound validation, ModelPart UV audit, Gradle build, distributable JAR integrity/checksum validation, Actions artifact upload and private test Release publication all succeeded. In-world client/server AI and animation acceptance remain separate. Dedicated-server/client startup, model bake, animation playback and in-world acceptance remain separate.

## Historical next species bundles

Bananogmius is excluded from the active scope by explicit user correction on 2026-11-26. The user states there is no usable complete code/animation/behavior implementation available to port. Although residual partial files with that name exist in the historical archive and current target branch, they are not an approved complete implementation and must not be turned into a species task. The only allowed source touch while those files remain is the narrow BlockPathTypes API compatibility fix required for the existing project to compile; do not extend Bananogmius behavior, models, animations or resources.

## Verification boundary and next action

Build #192 ran on GitHub-hosted windows-2022 / Java 17 at exact source HEAD 50aca787b255afcf3452acc8f263b0e0cca748f1 (run 45874876669). The pinned donor identity, asset restoration, strict model/renderer/atlas/UV gate, DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compile, JAR checksums, Actions artifact and private Release publication all passed. The Hesperornis acquisition extension described above is included in this exact-HEAD build.

Build #192 (run 45874876669) verified the Hesperornis acquisition extension and preceding mollusk/compatibility corrections. Build #202 passed on exact source `94d917c4ee511b715dafbaff6c9b57cad10dc2e0`; Build #204 passed on `3bf021cc89a57b33068f0bc660373117a3d6ea94`; Build #209 passed on Coelophysis combat source `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5` with all five focused tests, full Forge build, JAR integrity checks and private Release publication. Client, dedicated-server and in-world behavior remain separate.

No compile or runtime result is inferred from source review alone. In particular, Ammonite school formation, bucket owner round-trip, Giant Campanile part interaction/synchronization and shell culling require client/server or in-world confirmation after the new build.

Even if CI passes, these remain separate:
- Dedicated-server startup.
- Client launch and model-layer bake.
- Visual inspection of texture/variant/glow/rider layers.
- Runtime AI, swimming, combat, breeding, bucket/egg handling, multipart synchronization and save/reload.
- User in-world acceptance per species.

Use GitHub-hosted `windows-2022` runners only. Keep `original-mods` read-only. Do not maintain a speculative future-mob backlog.

## Tranquility effect resource closure — 2026-11-26

The Forge 1.20.1 Tranquility class already preserves the pinned donor's gameplay after the callback-signature adaptation: every positive duration tick, target/last-attacker clearing every 10 ticks, and healing 1 HP every 50 entity ticks while below maximum health. Two donor resources were missing from the target:
- The target UP2LanguageProvider registered Fury only, so the generated en_us.json lacked both effect.unusual_prehistory.tranquility and its .description key. The donor strings are now registered through the existing effect translation helper; DataGen must regenerate the generated language file.
- The target resource tree lacked assets/unusual_prehistory/textures/mob_effect/tranquility.png. The exact pinned donor PNG blob (SHA cdcfd5500975bb8c81f0f686cae86f615f4bba85, 497 bytes) is restored unchanged.

The follow-up Windows build must confirm the generated translation keys and package the icon. This is resource parity, not a change to Tranquility mechanics.
