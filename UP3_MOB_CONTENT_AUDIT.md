# UP3 mob and content completeness audit

Last reconciled: 2026-11-26  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Audited source HEAD: 2d7808d5a9a1264187e386c3f3aa9bbc208a540e

This is a static source/resource audit. It does not claim client rendering, dedicated-server startup or in-world behavior acceptance.

## Executive result

The target has **49 registered mob entity types**. All 49 resolve to entity source classes, attribute registrations and entity renderer registrations. Kimmeridge adult and nymph are counted as separate entity types because both have distinct registrations.

| Area | Current static inventory |
|---|---:|
| Active registered mob entity types | 49 |
| Entity attribute registrations | 49 |
| Active mob renderer registrations | 49 |
| Registered model-layer definitions | 71 |
| Unique model classes referenced by those layers | 71 |
| Mob model Java files including helper/dormant sources | 82 |
| Animation Java source files | 64 |
| Mob renderer Java files including support renderers | 80 |
| Mob texture PNGs | 320 |
| Custom sound files (OGG/WAV) | 333 |
| Registered sound events | 209 |
| Sound definitions in source provider | 209 |
| Registered egg/roe/sac blocks | 27 |
| Registered non-block egg/embryo items | 12 |
| Spawn Eggs for active mobs | 49 |
| Fossil item registrations | 58 |
| Transmogrification recipe calls | 59 |
| Mob Paleopedia entry JSON files | 35 |

All 71 registered model-layer references resolve to existing model classes. Of those classes, 69 directly import/use animation definitions; the other two inherit their animated setup:
- `DiplocaulusTigerModel` extends `DiplocaulusModel`.
- `UnicornSkeletonModel` extends `UnicornModel`.

All 49 active entities have source, attributes and renderer registrations. The source tree also contains helper, alternate and dormant classes; file counts are therefore intentionally not treated as active entity counts.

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
Ammonite, Cameroceras, Giant Campanile, Aquilolamna, Anurognathus, Nihohae, Hesperornis, Hynerpeton, Arthropleura, Lorrainosaurus, Cryptoclidus, Ampyx, Setapedites and Saltopus.

Shared base classes supply significant behavior for aquatic, amphibious, prehistoric and tamable mobs. An absent local override is not automatically a missing feature when the required behavior is inherited. Runtime behavior still needs in-world acceptance.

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

There are 58 active fossil item registrations after removal of the Antarctopelta-only Snow Shovel Fossil. All 58 are exposed in the Creative Tab. The recipe provider contains 59 Transmogrification recipe calls, including:
- Spiral Fossil → Ammonite eggs.
- Rocket Fossil → Cameroceras eggs.
- Pillar Fossil → Giant Campanile eggs.

Fossils, Spawn Eggs, embryos and placeable clutches are different content types. Do not conflate them or invent acquisition systems that are absent from the donor.

## Creative Tab coverage

A direct comparison of active registrations against `UnusualPrehistory2Tab` found no missing entries:
- 49/49 active Spawn Eggs.
- 12/12 egg/embryo items.
- 58/58 fossils.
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

## Eryon blocker audit

Eryon is **not one of the 49 active mob types**. Its current target WIP consists of an entity class, model, renderer, animation class and body texture, but its entity/attribute/renderer/model-layer registrations are commented out.

The target Eryon class has no active `registerGoals()` method. Its proposed goal list is commented out; its common ancestors (`SemiAquaticMob`, `PrehistoricAmphibiousMob` and `PrehistoricMob`) do not supply Eryon-specific goals.

Confirmed target-source cross-references:
- `isFood` uses `HIBBERTOPTERUS_FOOD`.
- Ambient/hurt/death/step sound overrides use Hibbertopterus sound events.
- `canSpawn` uses `HIBBERTOPTERUS_SPAWNABLE_ON`.
- `getBreedOffspring` creates a Lystrosaurus.

`EryonAnimations` declares 11 definitions, but `EryonModel` currently invokes only `WALK` and `IDLE`. Blink, idle-quirk, idle-eat, idle-overlay, float, escape, dig and both attack blends are not wired into the entity/model animation-state setup.

Neither the pinned UP2 2.0.0 `old-main` snapshot nor the historical `old-future-stuff` archive contains an authoritative Eryon entity/model/renderer/animation source bundle. The historical archive contains only the Eryon body texture. There is no source-backed Eryon egg, fossil, diet tag, species-specific sound set or Paleopedia entry in those identified snapshots.

Do not activate or "finish" Eryon by inventing AI, diet, sounds, breeding partner, spawning substrate or acquisition items. Keep it dormant until an authoritative source/specification is provided or the developer explicitly retires it. **Coelophysis remains after the Eryon decision.**

## Historical next species bundles

Coelophysis and Bananogmius are historical-source exceptions from read-only archive commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e` in `original-mods/Unusual-Prehistory-2-old-future-stuff/`. Both have complete primary entity/model/renderer/animation/body-texture bundles and must be labelled historical-source ports, not pinned `old-main` parity.

Bananogmius also has a Paleopedia icon, but no species-specific sound files or Paleopedia entry JSON in the archive. Its source uses existing Stethacanthus sound events. Do not fabricate missing species-specific assets.

## Verification boundary and next action

Build #184 ran on GitHub-hosted windows-2022 / Java 17 at exact source HEAD 2d7808d5a9a1264187e386c3f3aa9bbc208a540e (run 45710110180). The strict model/renderer/atlas/UV source-pair gate passed. The run then failed compileJava as part of runData with 22 diagnostics; DataGen did not complete, and strict generated-resource validation, final UV audit, JAR verification and Release publication did not run.

The 22 diagnostics map to these source compatibility groups: Giant Campanile needed the registered Tranquility MobEffect instance, a baby/adult scale helper because the newer getAgeScale API is absent from the Forge 1.20.1 target, and the five-argument Forge finalizeSpawn override; Ammonite needed the same finalizeSpawn signature; AmmoniteRenderer needed the five-argument Forge setupRotations signature; UP2EntityTagProvider retained one removed Antarctopelta entity-tag reference; UP2ItemTagProvider needed an explicit UP2Items import; Tranquility used the newer boolean-returning applyEffectTick and shouldApplyEffectTickThisTick callbacks instead of Forge 1.20.1's void applyEffectTick and isDurationEffectTick.

Branch fix/build184-forge-api contains focused fixes for all those diagnostics. The exact fixes are not compile-verified until a fresh exact-HEAD GitHub-hosted Windows workflow passes.

Even if CI passes, these remain separate:
- Dedicated-server startup.
- Client launch and model-layer bake.
- Visual inspection of texture/variant/glow/rider layers.
- Runtime AI, swimming, combat, breeding, bucket/egg handling, multipart synchronization and save/reload.
- User in-world acceptance per species.

Use GitHub-hosted `windows-2022` runners only. Keep `original-mods` read-only. Do not maintain a speculative future-mob backlog.
