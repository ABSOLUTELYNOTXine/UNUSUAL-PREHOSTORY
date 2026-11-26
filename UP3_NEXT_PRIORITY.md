# UP3 current work order

Last reconciled: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

This file intentionally does **not** maintain a long speculative future-mob list. Only species with a verified source bundle belong in the active sequence.

## 1. Verify the final Ammonite bucket compatibility follow-up

Ammonite, Cameroceras and Giant Campanile have been added to the target source and registries in the following published commits:

- `bfc603bdfc1b2ae13b1c287c80e25c792f448729` — entity classes and Forge multipart compatibility; also removed Hynerpeton's empty push/knockback overrides.
- `6f108210403c77efaaa0c8f9c6a4a108efe4eab9` — models, animation definitions and renderers.
- `b7ae24f66a971e4ab0a6a4f64ce475eed6a8cc7e` — entity/content registries and texture manifest entries.
- `316a83c7971aef60540c72ec8d7620ada57d5941` — donor asset restoration workflow and manifest updates.

The first three source commits are followed by a compile-repair series on `fix/mollusk-forge-compile`:

- `5f10855864eeb6c0591422d0ad55ddaa3fdf2748` — Ammonite now imports `SmoothAnimationState` from the actual target package `com.barlinc.unusual_prehistory.utils`.
- `ad5113fb3660997125b6615f3f153208c178d574` — Giant Campanile now imports `UP2ItemTags` from `registry.tags` and uses Forge 1.20.1's `BlockPathTypes.WATER`.
- `565f686d8213bf5289e2bc10d2e5ece44fe9d55b` — the Giant Campanile multipart hit packet now carries both the parent entity ID and attacker ID; the server checks that the sending player matches the attacker before playing the hit sound.

The mollusk integration now also includes the missing clutch visuals and gameplay closure:
- Three blockstate/model pairs for Ammonite, Cameroceras and Giant Campanile.
- Three loot-table drop-self entries.
- Three Spawn Eggs, three clutches and the Spiral/Rocket/Pillar Fossils in the Creative Tab.
- Donor-derived `RandomUnderwaterSitGoal` restored for Giant Campanile after Build #177 exposed that missing target class.
- Giant Campanile multipart hit packet carries the parent and attacker IDs and checks the sending player on the server.

Build #189 (run 45864446506, exact HEAD 1d1b4b2a785efc97a999dd64a35e3cd4976d938c) passed the complete pinned-donor, asset, strict model/renderer/atlas/UV, DataGen/resource, Java/Forge compile, JAR/checksum, Actions artifact and private Release pipeline on GitHub-hosted windows-2022 / Java 17. The four compile errors first seen in Build #188 are resolved. Post-build donor review found that the target Ammonite bucket loader restored UUID Owner tags but omitted the donor's legacy string Owner lookup/conversion. The new target patch uses the Forge 1.20.1 OldUsersConverter path and preserves UUID handling; this narrow source change now needs an exact-HEAD CI pass.

The Forge 1.20.1 compile repairs previously held by fix/build184-forge-api were merged into main before Build #185 and are compile-verified by that run. The new follow-up correction set changes Ammonite leader selection/capacity/counting and bucket-owner persistence, removes duplicate variant reselection in Ammonite and Giant Campanile, restores Cameroceras' donor initial cooldowns, and restores Giant Campanile's multipart interaction and shared part helpers. Build #189 validates the preceding focused changes. The current OldUsersConverter compatibility patch still needs its own exact-HEAD build.

The earlier asset failures are historical and repaired: Build #170 stopped at the model/texture manifest gate; Build #172 exposed Windows CRLF conversion in two locked Patchouli JSON files; Build #173 exposed one incorrect Hoplites PNG SHA lock. The JSON line-ending normalization, shell continuation and donor hash lock were corrected.

Required completion gates: source/dependency audit against pinned `old-main`; exact asset restoration; model/renderer/atlas/UV gate; DataGen and strict resource checks; Java/Forge compile; packaged JAR inspection. Client model bake, dedicated-server startup, multipart synchronization and in-world behavior remain separate acceptance gates.

## Antarctopelta — retired

Antarctopelta was removed from active `main`, including the remaining 24 source/resource paths, by commit `4daab1584408918a3d08c54813b216da8a9809e0`. Its audit records are historical only. Do not restore its mob, registrations, textures, egg extension or related resources unless the developer explicitly requests it.

## Full mob/content audit

See `UP3_MOB_CONTENT_AUDIT.md` for the full static 49-mob inventory, source/AI, registration, models, animation, texture variants, audio, eggs/roe/sacs, fossils, recipes/tags, Creative Tab and Paleopedia checks.

## 2. Eryon — current species task

Eryon is the next species decision, but it is **not ready to activate**. Full findings are in `UP3_MOB_CONTENT_AUDIT.md`.

Confirmed target WIP:
- Entity, model, renderer, animation class and `eryon.png` exist.
- The entity, attributes, renderer and model-layer registrations remain commented out.
- `registerGoals()` is entirely commented out. Its shared base classes do not add Eryon-specific goals.
- Its diet points at `HIBBERTOPTERUS_FOOD`; ambient/hurt/death/step use Hibbertopterus sounds; spawn checks the Hibbertopterus spawnable-on tag; offspring creates a Lystrosaurus.
- The animation file declares 11 definitions but the model invokes only WALK and IDLE; blink, idle variants, float, escape, dig and attacks are not wired.

Source search found no authoritative Eryon entity/model/renderer/animation bundle in pinned UP2 2.0.0 `old-main` or historical `old-future-stuff`; the latter contains only `eryon.png`. There is no source-backed Eryon Spawn Egg, fossil, clutch, diet tag, species sound set or Paleopedia entry in those snapshots.

Do not invent Eryon's AI, diet, breeding, spawn substrate, sounds or acquisition. Keep it dormant until an authoritative source/specification is supplied or the developer explicitly retires it. **Coelophysis follows Eryon only after that decision.**

## 3. Coelophysis — immediately after Eryon

A complete historical implementation bundle exists in the read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` archive at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`:

- Entity: `Coelophysis.java` — blob `56e4f8b339dd24b4b810f887affc5f06aa166713`
- Model: `CoelophysisModel.java` — blob `27a2993b097cea530d8176a3e426a816dfd5e862`
- Renderer: `CoelophysisRenderer.java` — blob `40ce8a21fd007969c0020f82ea9a84c4eb37e618`
- Animations: `CoelophysisAnimations.java` — blob `032fe24198b3b9cc252ca24f6cfff0ae82c8c7a7`
- Body texture: `textures/entity/mob/coelophysis.png` — blob `8062d99ce2345347f0e57e0d6b80ac53d7dbcd4f`
- Paleopedia icon: `textures/gui/paleopedia/icons/coelophysis.png` — blob `d41d87bfce02d2f26deda2861911f813bf89e9a2`

The archive also wires the entity type, Spawn Egg, model layer, renderer and recipe-mapping tag. This is a historical-source exception, **not** the pinned UP2 2.0.0 `old-main` donor. Preserve that provenance in the eventual port audit. The source uses a Dromaeosaurus sound set; no species-specific Coelophysis sound files were present in the archive scan.

## 4. Bananogmius — eligible after Coelophysis

The same historical archive contains the complete primary implementation bundle:

- Entity: `Bananogmius.java` — blob `6f76f0ac1fb62b1b9f93b0aa7781aec1b7aa053e`
- Model: `BananogmiusModel.java` — blob `e685dfa370bd273bca7c680e9d7b621682ddc09b`
- Renderer: `BananogmiusRenderer.java` — blob `d5c038bce6037b007326e737606ad28ed9051921`
- Animations: `BananogmiusAnimations.java` — blob `56298ee06f8a1d510e11edd5e85739e077a4e84f`
- Body texture: `textures/entity/mob/bananogmius.png` — blob `b1dc23ad04ac9c96089ec7589a9525822a49cb20`
- Paleopedia icon: `textures/gui/paleopedia/icons/bananogmius.png` — blob `6dfd932855d61fd98bc47d79799d72163ddd21a7`

The archive also wires the entity type, Spawn Egg, model layer, renderer and recipe-mapping tag. Bananogmius uses the existing Stethacanthus flop/hurt/death sound events; no Bananogmius-specific audio files or Paleopedia entry JSON were found in the historical archive scan. This is also a historical-source exception, not pinned `old-main`.

## 5. Completeness gate for every later candidate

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
