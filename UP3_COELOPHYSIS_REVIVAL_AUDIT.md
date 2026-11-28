# Coelophysis revival acquisition

Last updated: 2026-11-28  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Working branch: main

## Developer-supplied art

The developer supplied two 16×16, 8-bit RGBA PNG item icons. Both are committed byte-for-byte without resizing, palette conversion or recompression:

- `textures/item/long_fossil.png` — 512 bytes; SHA-256 `4b25a52da833d99bc9ac259546930542c1f42686a8994895d4f32751ba1de33a`.
- `textures/item/coelophysis_egg.png` — 386 bytes; SHA-256 `c5d5581cadc425ecb986ad87061dad03ae4c4a4dbf3de3f3db6cbdb80c6c0d7d`.

## Acquisition chain

The implemented UP3-only chain is:

1. `unusual_prehistory:long_fossil` is registered as a fossil item and included in the Mesozoic fossil tag and creative tab.
2. The Transmogrifier recipe consumes one Long Fossil and produces `unusual_prehistory:coelophysis_egg`, using the same 1.0 XP / 1,200 tick recipe parameters as comparable throwable fossil-to-egg revivals.
3. The Coelophysis Egg is a `ThrowableEggItem` registered against its own `ThrowableEgg` projectile entity. It uses the supplied `coelophysis_egg.png` item model.
4. On projectile impact, the existing shared `ThrowableEgg` path creates a baby `UP2Entities.COELOPHYSIS`. The Coelophysis projectile renderer is registered with `ThrownItemRenderer`.
5. Coelophysis' existing Spawn Egg remains unchanged. Its per-species `recipe_mappings/coelophysis` tag now contains the Spawn Egg, Long Fossil and Coelophysis Egg.

The egg follows the existing throwable-item lifecycle (matching Hesperornis/Anurognathus), not the placeable/incubating `EggBlock` lifecycle. Only one 16×16 item icon was supplied; a placeable block egg would also need dedicated block-stage/cracked-stage textures and corresponding models. No such art or behavior is invented here.

## Scope

- No Coelophysis model, animation, AI, attributes, sounds, natural-spawn rules or combat behavior were changed.
- No Hesperornis behavior was changed.
- The user accepted Coelophysis' chase/stop/tail-whip presentation in Build #253 before this acquisition extension.
- The acquisition changes and new focused source tests require a new exact-HEAD GitHub Actions build and in-game validation. Build #253 predates these changes and must not be used to validate them.
