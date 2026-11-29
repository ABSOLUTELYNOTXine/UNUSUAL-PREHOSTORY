# UP3 current work order

Last reconciled: 2026-11-30
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY
Branch: main
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Active interrupted port task — 2026-11-30

The developer's current requested sequence is:

1. **Therizinosaurus** — the target tree has an older partial implementation, but its entity registration, spawn egg, Scythe Fossil, egg block and entire `registerGoals()` block are commented out. Reconcile it against the pinned donor; do not simply enable the legacy goal block.
2. **Leedsichthys** — absent from the target tree. Port the full donor implementation, including multipart behavior, baby/adult models, renderer, animations, roe, fossil, slice content and data.
3. **Concavenator** — absent from the target tree. Port the full donor implementation, including pack behavior, sand swimming, dedicated attack goal, armor/glow layers, egg, fossil, tags and data.
4. **Woolly Mammoth follow-up** — after the three ports, separately investigate the user's report that hits seem to be absorbed. Current `WoollyMammoth.java` has knockback resistance 1.0; do not confuse lack of knockback with damage reduction and do not modify this accepted mob without donor-backed evidence.

The prior session's claimed source changes were not found in GitHub `main`. This is a task to resume, not a status declaration that those ports already exist. See `UP3_PORT_INTERRUPTION_HANDOFF_2026-11-30.md` for exact source paths, donor blob SHAs, missing target registrations and the ZIP audit.

## Current project state

The existing UP3 content is considered working based on the developer's in-game confirmation. The only acknowledged exception is Hesperornis's brief whole-body snap during sideways walking. The developer previously asked not to spend more time on that cosmetic issue; do not reopen it unless explicitly requested.

The three latest integrations are accepted:
- Ichthyosaurus — in-game accepted.
- Mosasaurus — in-game accepted.
- Woolly Mammoth — in-game accepted.

Build #311 (run 46297298975, source HEAD 9f04b294532c0dac0cfa188c2eea5c565f48ea6a) passed the full GitHub-hosted windows-2022 / Java 17 pipeline. It remains the current source/build baseline. The developer subsequently confirmed all three mobs work in-game. Do not make further changes to them unless a regression is reported.

## Next development direction

Continue expanding UP3 with new creature ports, using **only** the read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` archive pinned at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

This is the sole authorized source for all future creature ports:
- Do not use UP2 2.0.0 `old-main` for new mobs. It remains only as historical provenance and a read-only comparison source for creatures already integrated from it.
- Do not use Average Prehistory or other external sources for new creature ports.
- Do not mix source from different branches/revisions to fill gaps.
- Before choosing a candidate, inspect its complete entity, AI/behavior, model, renderer, animation definitions, texture atlas, sounds, registrations and original acquisition content in the pinned archive.
- Only schedule a species when its old-future-stuff implementation is sufficiently complete to port faithfully. Do not invent missing mechanics, models, animations, textures, sounds, fossils, eggs, recipes or spawn rules.

Resume the developer's explicitly requested Therizinosaurus, Leedsichthys and Concavenator port sequence first; its verified donor and target-tree audit is in `UP3_PORT_INTERRUPTION_HANDOFF_2026-11-30.md`. Do not claim or assume any of these ports are complete until the code, registrations, resources and exact-HEAD build are present and verified. After this scoped task, return to general donor inventory. Candidate selection is not permission to revive excluded or paused species.

## Explicit scope decisions

- **Bananogmius:** excluded. Residual files or partial implementations do not override this decision.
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

- Build #311 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46297298975
- Build #311 Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46297298975-attempt-1
