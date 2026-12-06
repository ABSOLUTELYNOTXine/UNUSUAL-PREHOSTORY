# Current feature-branch acceptance — 2026-12-06

Working branch: `port/tyrannosaurus-ap`  
Accepted build: [#166](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47679299307)  
Source commit: `fea25f47c93043781fbb68aceee8d77712b2627e`  
Target: Minecraft 1.20.1 / Forge / Java 17

The developer tested the exact Build #166 JAR in-game and confirmed that the current change set works. This supersedes the older pending client/runtime acceptance notes for Tyrannosaurus and Triceratops further below, on this feature branch only.

- **Dromaeosaurus:** accepted with the sole original yellow donor texture; red/green recolors and variant files removed.
- **Tyrannosaurus:** accepted in-game, including player control/turning, combat and death behavior.
- **Triceratops:** accepted in-game, including charge/warning sequence, hit sounds and removal of saddle/riding support.
- **Footprint Fossil:** accepted with the user-supplied 16x16 icon; item/model, creative-tab placement, fossil tag and Hesperornis Transmogrifier recipe work.
- **Cotylorhynchus and Henodus:** additionally confirmed ready and working in-game by the developer on 2026-12-06; preserve their donor-backed content boundaries in the species audit.
- CI passed all DataGen, validation, Forge build, packaged resource verification and artifact upload steps.

Do not reopen these checks without a reported regression. Do not treat this feature-branch acceptance as proof that the same changes have been merged into `main`.

---

## Confirmed UP1 repository reference — 2026-12-04

The developer explicitly highlighted and reconfirmed this upstream repository:

- Repository: https://github.com/Peeko32213/Unusual-Prehistory
- Default branch: `main-final`
- Verified pinned branch head: `c49f49a5075fa66bb58668344c2c46e25ec68238`
- Purpose: source archaeology, historical asset discovery and scoped UP1 port references.
- Velociraptor is already the specifically approved UP1 exception from this exact pin.

Keep the repository in the UP3 donor-reference list. Pin exact commits before extracting source or assets. This confirmation is not a bulk-import instruction and does not automatically reopen excluded, paused or deferred species; use the existing per-species scope decisions until the developer chooses the next import.

# UP3 port status

## Scoped Velociraptor integration

- Source: UP1 `main-final` commit `c49f49a5075fa66bb58668344c2c46e25ec68238` (one-species user-authorized exception).
- Target: Forge 1.20.1 / Java 17 / native `ModelPart`; no GeckoLib dependency or runtime.
- Assets: original Bedrock geometry, 21 animation clips, three skin atlases and original sound set; source inventory is in `UP3_VELOCIRAPTOR_PORT_AUDIT.md`.
- Revival: `Petrified Egg` item → Transmogrifier → throwable `Velociraptor Egg`; no fossil block or placeable egg block/entity.
- Feather: retained button-interaction drop behavior; see audit for the UP3 button adaptation.
- Verification: source integration and exact-HEAD Windows CI are tracked separately from client bake, dedicated-server startup and in-world acceptance.
- Animation runtime: the in-mod Bedrock reader is the primary route. GeckoLib is explicitly authorized as a fallback if the native engine fails compile or client playback checks; no GeckoLib dependency is currently added.

Last reconciled: 2026-12-04  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Removed species

- **Archelon — removed 2026-12-04 at the developer's request.** Its entity, spawn egg, attribute and renderer registrations, model, geometry, animations and textures were deleted. The port audit is historical only; do not restore unless explicitly reauthorized.

## Latest exact-source build

Build #393 passed on GitHub-hosted windows-2022 / Java 17 at exact source commit `feddaafe3403f49c70841e8a5adc15108723164c`. It validated the Cotylorhynchus/Henodus donor-acquisition correction: DataGen, strict JSON/model/sound validation, UV audit, Forge compilation, JAR checksums, artifact upload and private Release publication all passed. Runtime/client/server acceptance remains separate.

## Global content boundary

Plushies are prohibited everywhere in UP3. The Cotylorhynchus Plushie/Kit experiment was rejected and completely removed. Never reintroduce plushie items, blocks, kits, hooks, renderers, registrations, recipes, tags, models or assets.

## Current source-integration count

The UP2 2.0.0 migration set contains 34 actual new mob species (36 new active entity IDs minus multipart helper and supporting egg projectile). Live main contains 24/34 direct integrations (70.6%).

Directly integrated:
Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cotylorhynchus, Cryptoclidus, Giant Campanile, Henodus, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine, Woolly Mammoth.

Remaining inventory:
Gastric Brooding Frog, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon, Tusoteuthis.

The separately approved Mosasaurus replaces excluded Prognathodon, bringing the represented content-slot count to 25/34. Three additional source integrations outside the denominator are Anurognathus, Coelophysis and Mosasaurus, for 27 UP3 migration integrations in total (excluding the original 1.4.3 base roster).

## Cotylorhynchus and Henodus

Both are source-integrated and **developer-confirmed ready and working in-game on 2026-12-06**. This supersedes the earlier pending in-game/runtime acceptance note for these species on the active feature branch. Preserve the audited content boundaries: Cotylorhynchus keeps its approved fossil/Grog/hatchable egg content; Henodus remains donor-limited to its Spawn Egg and has no added fossil/egg/bucket extension. Dedicated-server-only smoke is separate from this in-game acceptance. No plushie feature is permitted.

## Lorrainosaurus

Lorrainosaurus is already integrated in main. Its land-pursuit quality changes are committed: bounded path refresh, line-of-sight gating before attack start, tighter attack-start thresholds, and a species-local land movement controller that reduces speed during sharp turns. The developer confirmed the corrected canonical atlas in the Forge client. Focused original-model/renderer/atlas parity workflow #32 passed on the same tested source commit as Build #383 (22dbd3b8c2eb289fdf6d8b0ef4abc11446e5b3b8). This is not proof of in-world pursuit/combat acceptance; those checks are parked, not a new port priority.

## Historical validation references

- Build #360 — source/model/animation/resource validation for Therizinosaurus, Leedsichthys and Concavenator: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46478942945
- Lorrainosaurus atlas parity #32:
- Lorrainosaurus atlas parity #32: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47112902525

## Additional project decisions

- Dire Wolf and Grug are removed; do not restore.
- Antarctopelta and its UP3-only revival/fossil experiment are removed; audit documents are historical.
- Donor absences must remain absent: do not invent fossils, laid eggs, drops, loot, recipes, sounds or natural spawn rules.
- UP3 uses the existing Unusual Prehistory creative tab and preserves item groups.

## AP and archaeology

Authorized AP scope:
- Mosasaurus is already integrated as the replacement for Prognathodon.
- Tyrannosaurus is the active AP port from pinned commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda, following the developer's latest instruction. Triceratops remains separately authorized and follows after Rex.
- The Tyrannosaurus-scoped AP gameplay support (Tyrant Rampage, Tyrant Blade, fossil, egg and their required sound/loot/recipe data) is included; no unrelated AP species or general AP merge is authorized.

All 40 Triceratops/Tyrannosaurus animation definitions are retained. Preview them in the separate Animation Lab before deciding how to connect them. See docs/UP3_ANIMATION_LAB_SPEC.md.

Archaeology remains a later migration task and is limited to loot tables for existing archaeology content. Structures, brushable blocks, reveal blocks and brush interaction are out of scope unless explicitly reopened.

## Build policy

GitHub Actions must run on GitHub-hosted windows-2022 only, using Java 17. A build verifies only steps that actually ran. Dedicated-server smoke, client model bake, visual inspection and in-world behavior are separate acceptance gates. When a fresh build publishes, report the direct JAR asset URL.


## Active port — Tyrannosaurus (AP)

- Source pin: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY@original-mods`, tree snapshot `34c67daacb9e93ccbd1aaceec12a53b13e608fda`, path `Average-Prehistory-main/`.
- Working branch: `port/tyrannosaurus-ap`.
- Imported scope: Rex entity and its two AI goals, model, renderer and rider/held-mob/eyes layers; all three animation-definition classes; normal/eepy/enraged body and eyes textures; nine original OGG files; AP registry IDs under `average_prehistory`; egg block/item, spawn egg, Tyrant Fossil, Crown and Blade; scoped Rampage/Blade effects, recipes, pickup tags and knockout loot.
- `tyrant_blade` and `tyrant_crown` are adjacent immediately after `DIRT_ON_A_STICK` in the existing UP3 creative tab.
- Render recursion guards now restore in `finally`.
- Static JSON parsing passed for every imported Rex blockstate/model/recipe/tag/loot JSON inspected. Java compilation and client/server runtime acceptance remain pending.
