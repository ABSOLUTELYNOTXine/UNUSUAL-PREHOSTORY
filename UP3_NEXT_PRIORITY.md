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

## 2. Coelophysis — integrated, full CI verification pending

Coelophysis is now integrated from the read-only historical archive at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. The archive remains untouched. The Forge port includes:

- Entity class, exact 128×128 model geometry, renderer, full animation definitions, body texture and 16×16 Paleopedia icon.
- Entity registration at `0.7 × 1.2`, model-layer and client renderer registrations, attributes, Spawn Egg, Creative Tab entry, item model and recipe-mapping tag.
- Donor attributes preserved: 10 health, 8 attack damage, 0.3 movement speed and 1.2 total step height. The Forge 1.20.1 step-height adapter uses the additive attribute.
- Diet remains `DIET_CARNIVORE`; target selector retains the donor's `DROMAEOSAURUS_TARGETS` tag. Sounds reuse the Dromaeosaurus idle/hurt/death events.

The new CI gate checks the complete entity source after only documented Forge/package/API adaptations, plus full model, renderer, animation source and both PNG files against the exact archived commit. Build #194 is the first full build for the corrected final source; do not mark the port build-verified until it passes.

Important source limitation, deliberately preserved: the donor has no melee/attack goal. Its target selector can select chickens, but there is no actual melee chase/attack implementation. The two attack animation states and tail-whip definitions are declared but never called by the model. Do not invent an attack goal or activate those animations without a separate design decision.

The archive contains no Coelophysis fossil, ordinary egg, hatchable egg entity/block, species-specific sound files, natural-spawn registration or Paleopedia entry JSON. The 16×16 icon is present; the only egg item is the Spawn Egg. No extra content has been fabricated.

## 3. Bananogmius — next after Coelophysis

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
