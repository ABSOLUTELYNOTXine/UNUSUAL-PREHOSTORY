# UP3 current work order

Last reconciled: 2026-12-03
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY
Branch: main
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Latest reconciliation — 2026-12-03

The Therizinosaurus, Leedsichthys and Concavenator source implementations are present in `main`. Their source/model/animation/resource fixes passed exact-source Build #360 (run `46478942945`, tested source `588ea0a8f257ee28e19593eccc4b25b9d89fdf21`). The JARs were independently checked for the required item/block model and blockstate files. Do not repeat the Nov 30 "missing from main" audit as if it were current. The user's in-game acceptance of this trio remains a separate gate. Cotylorhynchus and Henodus were source-integrated on 2026-12-03 and their core ports passed Build #377; the later Plushie/Kit experiment was rejected and completely removed. Runtime acceptance remains pending.

## Recount — UP2 2.0.0 new-species set (2026-12-03)

The original migration denominator is **34 species** (36 new active entity IDs, excluding `arthropleura_part` and `austroraptor_egg` support entities).

- **24/34 directly integrated (70.6%)**: Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cotylorhynchus, Cryptoclidus, Giant Campanile, Henodus, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine, Woolly Mammoth.
- **6 not yet ported**: Gastric Brooding Frog, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon, Tusoteuthis.
- **3 removed/paused**: Antarctopelta, Dire Wolf and Austroraptor.
- **Prognathodon** is explicitly excluded; **Mosasaurus** is its already-integrated AP replacement. This does not increase the direct 24/34 count, but it means 25/34 intended content slots are represented.
- **27 total UP3 port integrations** when adding the three outside-denominator species: Anurognathus, Coelophysis and Mosasaurus.

Build #360 (run `46478942945`, tested source `588ea0a8f257ee28e19593eccc4b25b9d89fdf21`) passed CI for the Therizinosaurus, Leedsichthys and Concavenator ports. Their in-game acceptance remains a separate gate.


### Woolly Mammoth animation audit

Against the pinned UP2 2.0.0 donor, the active `WoollyMammothAnimations` class contains exactly three definitions, and the active `WoollyMammothModel` references all three:
- `WALK` — applied through `animateWalk`.
- `IDLE` — driven by `idleAnimationState` and applied through `animateIdleSmooth`; the state runs while the mammoth is not Eepy.
- `BABY_TRANSFORM` — applied as the static baby-only model transform when `young` is true.

No active Woolly Mammoth animation definition is unused. The separate old `future/Mammoth` WIP has `WALK` and `IDLE` definitions, but its entity registration, renderer registration and model-layer registration are commented out; do not mix it up with the active Cenozoic Woolly Mammoth. This audit makes no gameplay or damage changes.

### Woolly Mammoth combat behavior found in donor

The adult Woolly Mammoth has no melee/attack goal in the pinned donor. `HurtByTargetGoal` only assigns the attacker as target; without a melee goal it does not cause pursuit or an attack. Its `ATTACK_DAMAGE = 9` is therefore not used by an autonomous adult attack. The inherited `PrehistoricBabyPanicGoal` is explicitly baby-only, so babies flee when hurt while adults neither attack nor panic-run. The donor animation class contains no attack/hurt/death/eating action clip: it defines only `WALK`, `IDLE` and static `BABY_TRANSFORM`. The donor's `KNOCKBACK_RESISTANCE = 1.0` suppresses normal hit knockback, which can make hits look unresponsive, but incoming damage is still applied through `super.actuallyHurt`; this is not damage reduction. The absence of adult defense is present in the donor itself, not caused by the 1.20.1 port. No combat or animation code has been changed pending an explicit behavior decision.

### Next port selection

No replacement port is assigned by this document. Select the next species only after checking its full implementation and resources in the pinned `old-future-stuff` donor. The next-port source restrictions and exclusions below remain in force.

## Current project state

The existing UP3 content is considered working based on the developer's in-game confirmation. The only acknowledged exception is Hesperornis's brief whole-body snap during sideways walking. The developer previously asked not to spend more time on that cosmetic issue; do not reopen it unless explicitly requested.

The previously runtime-accepted trio is:
- Ichthyosaurus — in-game accepted.
- Mosasaurus — in-game accepted.
- Woolly Mammoth — in-game accepted.

Build #311 (run 46297298975, source HEAD 9f04b294532c0dac0cfa188c2eea5c565f48ea6a) remains the previous baseline for the already accepted Ichthyosaurus, Mosasaurus and Woolly Mammoth integrations. The later trio update passed Build #360 (run 46478942945) on tested source HEAD 588ea0a8f257ee28e19593eccc4b25b9d89fdf21. The developer subsequently confirmed all three mobs work in-game. Do not make further changes to them unless a regression is reported.

## Next development direction

Continue expanding UP3 with new creature ports, using **only** the read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` archive pinned at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

This is the sole authorized source for all future creature ports:
- Do not use UP2 2.0.0 `old-main` for new mobs. It remains only as historical provenance and a read-only comparison source for creatures already integrated from it.
- Do not use Average Prehistory or other external sources for new creature ports.
- Do not mix source from different branches/revisions to fill gaps.
- Before choosing a candidate, inspect its complete entity, AI/behavior, model, renderer, animation definitions, texture atlas, sounds, registrations and original acquisition content in the pinned archive.
- Only schedule a species when its old-future-stuff implementation is sufficiently complete to port faithfully. Do not invent missing mechanics, models, animations, textures, sounds, fossils, eggs, recipes or spawn rules.

The Therizinosaurus, Leedsichthys and Concavenator sequence is now source/resource integrated and passed Build #360. Cotylorhynchus and Henodus are now source-integrated separately, pending exact-HEAD CI, client model bake and in-game tests. Keep all in-game acceptance as a separate gate. For any next UP2 2.0.0 port, choose from the six remaining candidates only after auditing the complete pinned `old-future-stuff` implementation and resources. Candidate selection is not permission to revive excluded or paused species.

## Explicit scope decisions

**Global content exclusion — plushies:** no plushie items, blocks, kits, mob hooks, renderers, recipes, registrations or assets are allowed anywhere in UP3. The Cotylorhynchus Plushie/Kit experiment was rejected and fully removed. Never restore it from historical commits or donor archives.

- **Bananogmius:** excluded. Residual files or partial implementations do not override this decision.
- **Prognathodon:** explicitly excluded from the mod; Mosasaurus already occupies its place in the roster and is integrated. Do not port or re-add Prognathodon.
- **Coelophysis:** remains integrated but paused. Do not resume implicitly.
- **Austroraptor:** remains paused. Do not reactivate implicitly.
- **Eryon:** retired.
- **Dimorphodon:** deferred; do not use a different source unless the developer explicitly changes the source rule.
- **Kimmeridgebrachypteraeschnidium:** far-future reserve only.
- **AP:** Mosasaurus is the already-integrated, closed exception. No new AP species or systems are authorized.
- **Hesperornis:** keep its known minor sideways-walking snap; no repair attempts unless requested.

## Build and port rules

- GitHub Actions must use GitHub-hosted `windows-2022` with Java 17 only. No Ubuntu/Linux, WSL, self-hosted or local runner infrastructure.
- The active branch is `main`; do not use old branch names or the former `Xinees/up2-recap` repository.
- `original-mods` and all pinned source archives are read-only.
- Keep source comparison, exact-HEAD CI, JAR/package checks, dedicated-server/client loading and user in-world acceptance as separate evidence gates.
- Preserve existing UP3 behavior and accepted content. No unrelated refactors or silent feature drops.
- Follow `AI_START_HERE.md` and `UP3_REFERENCE_LOCK.json` as the authoritative source policy and pinned-reference definitions.

## Current build reference

- Build #360 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46478942945
- Build #360 Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46478942945-attempt-1
- Build #311 remains the earlier baseline for the already accepted Ichthyosaurus, Mosasaurus and Woolly Mammoth.
