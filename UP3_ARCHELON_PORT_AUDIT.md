# Archelon UP3 port audit (historical; integration removed)

Date: 2026-12-04

**STATUS — REMOVED 2026-12-04:** This integration was removed at the developer's request because the donor texture was too outdated and the required behavior work was not worth continuing. All active Archelon registrations, Java classes, generated spawn-egg model and donor model/animation/texture assets have been deleted. The remainder of this file records historical port findings only; it does not authorize restoring the mob.

## Donor source

- Repository: https://github.com/Peeko32213/Unusual-Prehistory
- Branch: `1.20`
- Pinned commit: `f15ee43c3ea33e19bf1db2d374e41d0b69f652cd`
- Donor target: Minecraft 1.20.1, Forge, Java 17, GeckoLib 4.4.4
- UP3 target: Minecraft 1.20.1, Forge, Java 17, GeckoLib 4.8.6

Historical context: this had been a developer-authorized, species-specific source exception. That authorization was later withdrawn when the port was removed.

## Original resources

- `geo/archelon.geo.json`: donor geometry, unchanged
- `animations/archelon.animation.json`: donor animation definitions, unchanged
- `textures/entity/archelon.png`: donor base texture, unchanged
- `textures/entity/archelon_saddle_empty.png` and `archelon_saddle_heart.png`: donor art, copied as resources only

The geometry and animation JSON parse successfully. The file contains 12 donor animation clips. The inactive `animation.archelon.heartspin` clip references `HeartOfSea`, which is absent from the donor geometry; the donor's heart-spin controller is commented out, so UP3 leaves that clip inactive and preserves the original JSON unchanged. The active idle, walk, swim, swim-idle, shake, and spin clips reference bones present in the geometry.

The donor also contains unused demo-speed, bite-blend, and ramming clips. They remain in the unchanged source JSON but are not enabled as invented behavior.

## UP3 integration

- Entity ID: `unusual_prehistory:archelon`
- Spawn egg: `unusual_prehistory:archelon_spawn_egg`
- Category/dimensions: `WATER_CREATURE`, 4.0 x 1.2 (donor values)
- Spawn egg colors: `0x618b89`, `0x171923` (donor values)
- Entity base: UP3 `PrehistoricAmphibiousMob`
- Renderer/model: GeckoLib GeoEntityRenderer with donor geo/animation resources
- Attributes: 60 health, 0.25 movement speed, 1 attack damage, 10 armor, 1 knockback resistance (donor values)
- Food/taming: edible meat; untamed Archelon can be tamed with meat, owner can feed it to heal
- Commands: command 1 follows owner; command 2 sits
- Water travel, land-to-water search, underwater breathing, no fluid push, and roaming water travel are retained/adapted to UP3.

## Donor code intentionally not imported

The donor entity inherits a large legacy shared base that does not exist in UP3. Its species behavior is mapped onto UP3's existing amphibious/taming infrastructure instead of copying unrelated systems.

The donor's `customServerAiStep` grants Conduit Power to all nearby players and sends the Elder Guardian screen effect every 100 ticks. This unrelated global player effect is not part of the turtle's core behavior and is excluded.

The donor saddle interaction and saddle renderer hookup are commented out. The saddle images are retained as source art only; no nonfunctional saddle item or behavior is introduced. The donor flask/cultivating items are not wired into its active entity registration and are excluded.

## Validation

The GitHub Actions build on the exact port commit is the compilation gate. Client resource bake and in-game water movement, animation, and taming still require runtime verification.
