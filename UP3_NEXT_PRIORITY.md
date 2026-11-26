# UP3 current work order

Last reconciled: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## 1. Hesperornis — source/build gates complete, runtime content QA pending

Build #191 (run `45873548693`, exact source HEAD `b455d5049f6030a7f9809c2eaa5d6117a0c44bf2`) passed all donor identity, asset, model/renderer/atlas/UV, DataGen/generated-resource, strict JSON/model/sound, exact ModelPart UV, Forge 1.20.1 compilation, JAR/checksum, Actions artifact and private Release gates on GitHub-hosted windows-2022 / Java 17.

- Fossilized Footprint is registered as a relic item with the historical 66–237 MYA age range and original texture.
- It is included in the Mesozoic fossil tag and Mesozoic rare archaeology loot.
- Transmogrifier: one Fossilized Footprint → one Hesperornis Egg, 1 XP / 1,200 ticks.
- Hesperornis Egg is a registered plain item using the historical egg PNG; item model, English localization, Creative Tab, Mesozoic egg tag and Hesperornis recipe mapping are included.
- The source archive contains no Hesperornis egg entity, placeable block or hatch lifecycle. Do not add or claim hatching.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45873548693  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45873548693-attempt-1

Remaining Hesperornis gate: in-world archaeology drop, relic tooltip, Transmogrifier conversion and item rendering.

## Eryon — retired by user

On 2026-11-26 the user explicitly retired Eryon from the active sequence. Its unfinished entity/model/renderer/animation/texture files remain dormant; do not activate or delete them implicitly. Eryon is not a blocker and no new behavior/content should be invented for it.

## 2. Coelophysis — next species after Hesperornis QA

A complete historical implementation bundle exists in the read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` archive at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`:

- Entity: `Coelophysis.java` — blob `56e4f8b339dd24b4b810f887affc5f06aa166713`
- Model: `CoelophysisModel.java` — blob `27a2993b097cea530d8176a3e426a816dfd5e862`
- Renderer: `CoelophysisRenderer.java` — blob `40ce8a21fd007969c0020f82ea9a84c4eb37e618`
- Animations: `CoelophysisAnimations.java` — blob `032fe24198b3b9cc252ca24f6cfff0ae82c8c7a7`
- Body texture: `textures/entity/mob/coelophysis.png` — blob `8062d99ce2345347f0e57e0d6b80ac53d7dbcd4f`
- Paleopedia icon: `textures/gui/paleopedia/icons/coelophysis.png` — blob `d41d87bfce02d2f26deda2861911f813bf89e9a2`

The archive also wires the entity type, Spawn Egg, model layer, renderer and recipe-mapping tag. This is a historical-source exception, **not** the pinned UP2 2.0.0 `old-main` donor. Preserve that provenance in the eventual port audit. The source uses a Dromaeosaurus sound set; no species-specific Coelophysis sound files were present in the archive scan.


## 3. Bananogmius — after Coelophysis

The same historical archive contains the complete primary implementation bundle:

- Entity: `Bananogmius.java` — blob `6f76f0ac1fb62b1b9f93b0aa7781aec1b7aa053e`
- Model: `BananogmiusModel.java` — blob `e685dfa370bd273bca7c680e9d7b621682ddc09b`
- Renderer: `BananogmiusRenderer.java` — blob `d5c038bce6037b007326e737606ad28ed9051921`
- Animations: `BananogmiusAnimations.java` — blob `56298ee06f8a1d510e11edd5e85739e077a4e84f`
- Body texture: `textures/entity/mob/bananogmius.png` — blob `b1dc23ad04ac9c96089ec7589a9525822a49cb20`
- Paleopedia icon: `textures/gui/paleopedia/icons/bananogmius.png` — blob `6dfd932855d61fd98bc47d79799d72163ddd21a7`

The archive also wires the entity type, Spawn Egg, model layer, renderer and recipe-mapping tag. Bananogmius uses the existing Stethacanthus flop/hurt/death sound events; no Bananogmius-specific audio files or Paleopedia entry JSON were found in the historical archive scan. This is also a historical-source exception, not pinned `old-main`.


## 4. Completeness gate for every later candidate

Do not add a species to the active sequence merely because its name or spawn egg appears in a registry. First confirm, from an identified read-only source snapshot:

1. A real entity implementation with behavior and inherited dependencies.
2. A model with a complete layer definition.
3. A renderer whose model layer and texture path resolve.
4. An animation class actually referenced by the model/entity, with the required animation states.
5. Every required texture and other binary resource.
6. Entity, attribute, renderer, model-layer and item registrations.
7. Food/diet, entity/item tags, recipes, sounds, subtitles, language and Paleopedia content where the source provides them.

If a required primary component (entity, model, renderer, animation or texture) is absent, do not port that mob and do not create a blank substitute. Record the exact source gap and move on only when the user changes the order.

## Existing independent QA

Arthropleura, Cryptoclidus, Pachyrhinosaurus and previously integrated donor mobs retain their separate runtime checklists in `UP3_RUNTIME_AUDIT_TASKS.md`. A source commit or successful compile does not count as in-world acceptance.

Average Prehistory remains deferred. Keep `original-mods` read-only and use GitHub-hosted `windows-2022` runners only.
