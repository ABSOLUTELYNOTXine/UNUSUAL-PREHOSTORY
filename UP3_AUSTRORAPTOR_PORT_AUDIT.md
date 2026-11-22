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
- Mesozoic mob, fossil and egg tags, plus the Austroraptor recipe-mapping tag and donor transmogrification recipe (Gracile Fossil -> one Austroraptor Egg, 1 XP, 1200 ticks).
- Creative-tab entries for the Austroraptor spawn egg, Gracile Fossil and throwable Austroraptor Egg.
- Donor body atlas, Paleopedia icon, egg/fossil item icons and all 13 Austroraptor OGG resources.
- The binary resources are byte-pinned in `tools/restore_austroraptor_assets.py`. The Windows-hosted build restores the exact files from the pinned donor checkout, checks every file size and SHA-256, commits the resulting binaries into `main` with `[skip ci]` before verification, and uses that post-asset commit SHA for the test Release. No PNG is repainted and no OGG is transcoded.

The donor does not define a dedicated `revive_austroraptor` advancement; none was invented. The Paleopedia-specific donor asset is the icon; no separate Austroraptor entry JSON was found.

## Forge 1.20.1 adaptations

- NeoForge package imports were changed to their Forge equivalents.
- Donor `Attributes.STEP_HEIGHT = 1.2` is represented using Forge's `ForgeMod.STEP_HEIGHT_ADDITION = 0.6`, added to the vanilla 0.6 step height.
- Donor shears tag check uses Forge 1.20.1 `Tags.Items.SHEARS`.
- The shearing loot table is looked up by `ResourceLocation`, which is the 1.20.1 `LootDataResolver#getLootTable` API; later dynamic-registry `ResourceKey` usage is not available here.
- Feather scatter uses the Austroraptor's random source because 1.20.1 `ItemEntity` does not expose the donor-version `getRandom()` method. The same five random float samples and velocity factors are retained.
- `PathType.WATER` became target `BlockPathTypes.WATER`.
- Synched-data registration uses the target 1.20.1 no-argument `defineSynchedData()` API.
- The donor base's `EAT_TICKS` and `eatAnimationState` were species-localized because the target 1.4.3 `PrehistoricMob` does not expose those donor 2.0.0 base fields. The timer is synchronized and ticked on the entity.
- The donor idle-goal constructor is not available in the target shared helper. An Austroraptor-local goal preserves the donor's chance, cooldown, predicate, movement stop, combat and Eepy cancellation rules. The target-only shared helper has extra water/dancing rules, so they are deliberately not inherited by Austroraptor.
- The target 1.20.1 loot manager uses `ServerLevel.getLootData().getLootTable(...)`; this replaces the donor 1.21.1 reloadable-registry lookup.

## Explicit donor absences / limitations

- The pinned donor `ModEvents` registers Austroraptor attributes only; it has no Austroraptor spawn-placement registration. The donor biome-modifier bootstrap is empty. No natural-spawn rule was invented.
- The donor fish goal's `findWater()` scans candidate positions but never tests or returns a water position; it always returns `null`. Consequently, the donor goal only starts fishing when Austroraptor is already in water. The port preserves this exact donor behavior rather than implementing a new land-to-water search.
- No dedicated Austroraptor revival advancement was found in the pinned donor advancement provider. None was invented.
- No dedicated step sound or extra loot/drop behavior beyond the shearing loot table was found. The donor does define the idle subtitle `Austroraptor chirps`; the Forge language provider now supplies it explicitly.

## Verification state

Source integration is not equivalent to compile or runtime acceptance.

- Standalone UV audit #12 (run `45042302926`) passed on source commit `b5e8fed7ab7c1a6d0e77b3ba023443ada8329fa6`.
- Build #24 (run `45042302941`) passed asset restoration, donor-tree identity and the strict model/renderer/atlas/UV source-pair gate; DataGen was still running when this audit was updated. The workflow also restored and persisted the exact 17 donor resources in commit `ee50fa5d326583cbcb434becd367955326bacefd`.
- Follow-up source review found and corrected additional parity omissions: creative-tab entries for the spawn egg, Gracile Fossil and throwable egg; Austroraptor membership in `mesozoic_mobs`; and the missing donor idle subtitle. The generated-resource verifier now asserts the Austroraptor recipe/unlock, tags, six sounds and all donor English keys.
- The 39-character `idle4.ogg` lock typo is corrected. The restore utility rejects malformed Git blob IDs, and its unit tests validate all 17 asset entries as 40 lowercase hexadecimal characters.
- Build #24 (run `45042302941`) reached `compileJava` and exposed four API mismatch groups in the initial Austroraptor port: step-height attribute, shears tag, loot-table identifier type, and `ItemEntity#getRandom()`. These are corrected using Forge 1.20.1 APIs in this source update; exact-HEAD compilation must confirm the corrections.

The current exact-HEAD Windows-hosted build must still pass asset restoration, strict model/renderer/atlas/UV and packaged-JAR texture gates, DataGen, generated-resource validation, Java compilation, AP compatibility compilation, JAR integrity and Release publication. Dedicated-server startup, client model bake, visual inspection and the in-world behavior matrix remain separate pending runtime gates. All GitHub Actions jobs must use GitHub-hosted `windows-2022` only.
