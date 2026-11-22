# Austroraptor UP3 port audit

Baseline: pinned UP2 2.0.0 source subtree in `original-mods/Unusual-Prehistory-2-old-main`, commit `aaa81c13796a0754745de3c67489fac787cb0e47`. Target: Minecraft 1.20.1 / Forge 47.x / Java 17. The donor remains read-only.

## Source integration

The target now contains the donor Austroraptor entity, `AustroraptorModel`, `AustroraptorAnimations`, renderer and held-item layer. The donor `createBodyLayer()` method is retained without geometry or UV edits. Its atlas is 128x128. The strict model texture manifest pairs the target renderer with the exact nested donor atlas.

The model hierarchy includes `body`, `neck1`, `neck2`, `head`, paired eyes, jaw, crest segments, two arm chains, two wings, three tail segments and paired leg chains. The UV origin map is documented in `UP3_UV_MAPPING_RULES.md`; use each `addBox` dimension with the six-face matrix, not the `texOffs` origin alone.

The donor renderer asks for `textures/entity/mob/austroraptor.png`, but the pinned donor resource tree has no file at that flat path. The exact atlas exists at `textures/entity/mob/austroraptor/austroraptor.png`. The Forge renderer resolves that existing atlas. The exception is recorded in `tools/model_texture_pair_manifest.json`; model geometry and UVs are unchanged.

## Donor-backed behavior and content

- Amphibious base, surface swimming, baby panic, land leaving, wandering, player look and Eepy behavior.
- Custom bite attack: 6 damage attribute, attack animation/voice, timed strike and cooldown.
- Hated-player targeting after shearing; the target UUID and sheared timer are synchronized and saved.
- Preening and shaking idle states with donor cooldowns/chances and alternate preen animation selection.
- Eating animation state and automatic consumption of piscivore food held in the main hand.
- Fishing goal with donor cooldown/timing, fishing sound/event and vanilla fishing loot table. Edible loot from the piscivore diet is placed in the hand; other items are dropped.
- Shearing with the donor loot table (4–8 feathers), scream and hiss/idle/hurt/death/attack sound sets.
- Variant registry integration and offspring variant inheritance.
- Spawn egg, Gracile Fossil, throwable Austroraptor Egg through the existing generic `ThrowableEgg`/`ThrowableEggItem` mechanism.
- Mesozoic fossil/egg tags, recipe-mapping tag and donor transmogrification recipe (Gracile Fossil -> one Austroraptor Egg, 1 XP, 1200 ticks).
- Donor body atlas, Paleopedia icon, egg/fossil item icons and all 13 Austroraptor OGG resources.
- The binary resources are byte-pinned in `tools/restore_austroraptor_assets.py`. The Windows-hosted build restores the exact files from the pinned donor checkout, checks every file size and SHA-256, commits the resulting binaries into `main` with `[skip ci]` before verification, and uses that post-asset commit SHA for the test Release. No PNG is repainted and no OGG is transcoded.

The donor does not define a dedicated `revive_austroraptor` advancement; none was invented. The Paleopedia-specific donor asset is the icon; no separate Austroraptor entry JSON was found.

## Forge 1.20.1 adaptations

- NeoForge package imports were changed to their Forge equivalents.
- `PathType.WATER` became target `BlockPathTypes.WATER`.
- Synched-data registration uses the target 1.20.1 no-argument `defineSynchedData()` API.
- The donor base's `EAT_TICKS` and `eatAnimationState` were species-localized because the target 1.4.3 `PrehistoricMob` does not expose those donor 2.0.0 base fields. The timer is synchronized and ticked on the entity.
- The donor idle-goal constructor is not available in the target shared helper. An Austroraptor-local goal preserves its chance, cooldown, condition, movement stop and combat/Eepy cancellation semantics rather than changing a shared goal used by other species.
- The target 1.20.1 loot manager uses `ServerLevel.getLootData().getLootTable(...)`; this replaces the donor 1.21.1 reloadable-registry lookup.

## Explicit donor absences / limitations

- The pinned donor `ModEvents` registers Austroraptor attributes only; it has no Austroraptor spawn-placement registration. The donor biome-modifier bootstrap is empty. No natural-spawn rule was invented.
- The donor fish goal's `findWater()` scans candidate positions but never tests or returns a water position; it always returns `null`. Consequently, the donor goal only starts fishing when Austroraptor is already in water. The port preserves this exact donor behavior rather than implementing a new land-to-water search.
- No dedicated Austroraptor revival advancement was found in the pinned donor advancement provider. None was invented.
- No dedicated step sound or extra loot/drop behavior beyond the shearing loot table was found.

## Verification state

Source integration is not equivalent to compile or runtime acceptance.

- Standalone UV audit #11 (run `45039831290`) passed on source commit `f8c649368429cae642f73f69dd949d9814ad96a8`.
- Downloadable build #23 (run `45039831283`) did not reach the strict model/renderer/atlas/UV gate, DataGen, resource validation or Forge compilation. The asset restore tests passed, but the lock entry for `sounds/entity/mob/austroraptor/idle4.ogg` had a 39-character Git blob ID. The pinned donor's exact blob ID is `5ad22aac89d40375e5130590ce291d0ecca07486` (10,535 bytes); the lock omitted the `c` after `...0590`.
- The lock typo is corrected. The restore utility now rejects malformed Git blob IDs before donor file processing, and its unit tests validate all locked IDs as 40 lowercase hexadecimal characters.

The exact-HEAD Windows-hosted Forge build must now pass asset restoration, strict model/renderer/atlas/UV and packaged-JAR texture gates, DataGen, resource validation, Java compilation, AP compatibility compilation, JAR integrity and Release publication. Dedicated-server startup, client model bake, visual inspection and the in-world behavior matrix remain separate pending runtime gates. All GitHub Actions jobs must use GitHub-hosted `windows-2022` only.
