# Coelophysis revival acquisition — cancelled

Last updated: 2026-11-28  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Working branch: main

## Decision

The developer rejected the custom Coelophysis revival content because the supplied Long Fossil artwork was unsatisfactory and requested that the ordinary Coelophysis Egg be removed as well.

The following UP3-only acquisition chain has been removed from active source/resources:

- `unusual_prehistory:long_fossil` item registration, Mesozoic fossil tag entry, Creative Tab entry and item-model generation.
- `unusual_prehistory:coelophysis_egg` item registration and projectile entity registration.
- Long Fossil → Coelophysis Egg Transmogrifier recipe.
- Coelophysis Egg item-tag entry, recipe-mapping entries and Creative Tab entry.
- Coelophysis Egg projectile renderer registration.
- Developer-supplied `long_fossil.png` and `coelophysis_egg.png` item textures.
- The former positive acquisition test was replaced with a regression test asserting that this chain stays absent.

## What remains

- `unusual_prehistory:coelophysis` entity registration, entity class, attributes, model, renderer, original animations and combat implementation remain.
- `unusual_prehistory:coelophysis_spawn_egg` remains registered and exposed in the Creative Tab.
- The Coelophysis recipe-mapping tag contains only its Spawn Egg.
- No ordinary Coelophysis Egg, fossil or fossil-to-egg recipe is present.

## Work status and verification

Coelophysis remains integrated but is temporarily paused. Its chase → stop → tail-whip presentation was accepted by the developer in Build #253 before this acquisition experiment. Do not resume Coelophysis development until explicitly requested.

The removal and regression-test changes are source edits made after Build #253. They have not yet passed a new exact-HEAD CI build or in-game validation. Build #253 must not be treated as verification of this cleanup.
