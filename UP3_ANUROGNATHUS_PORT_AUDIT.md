# Anurognathus — historical port audit

Last reconciled: 2026-11-24  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Historical source: original-mods/Unusual-Prehistory-2-old-future-stuff/ (read-only)  
Historical tree: 706c824aafe8197b688bbbed901aecccc302b908

## Source boundary

This is a separate historical source tree in the repository's read-only original-mods branch. It is not the pinned UP2 2.0.0 old-main donor subtree, whose lock remains 534107f09cf3b3ade3b0a29057ef3a5b63389e69. The historical old-future source was inspected directly for the entity, inherited flying base, goals, model, animation source, renderer, emissive layer and resources. No files in original-mods were modified.

The historical Anurognathus source files are:
- entity/mob/mesozoic/Anurognathus.java
- entity/mob/base/PrehistoricFlyingMob.java and the corresponding AI goal/control/navigation classes
- client/models/entity/mob/mesozoic/AnurognathusModel.java
- client/animations/entity/mob/mesozoic/AnurognathusAnimations.java
- client/renderer/entity/mob/mesozoic/AnurognathusRenderer.java
- client/renderer/entity/mob/mesozoic/layers/AnurognathusGlowLayer.java

## Archived behavior

The archived entity has 10 health, 0.225 ground movement speed, 0.65 flying speed, a 0.9 × 0.575 hitbox, five visual variants, and an attack-damage attribute of 4. Its registered goals do not include a melee attack or target acquisition, so that attribute is not an active attack mechanic.

The flight system uses separate land and air navigation/movement modes. Ground wandering uses an 18-block radius, 7-block vertical range and 120-tick interval. Flying wander attempts random takeoff at roughly 1/200 per grounded check, chooses a forward/sideways destination, adjusts altitude relative to ground, clips the target against collision and periodically seeks a landing location after extended flight. It also takes off from water or bubble columns. Panic flight applies a 0.5 upward impulse when grounded and looks for an air position away from the source of damage.

Other functional archived behavior includes daytime ground resting, temptation by insectivore diet items, feeding through the inherited PrehistoricMob behavior and poison-effect immunity. Five texture variants are selected on spawn and inherited by the child factory. The eyes use a separate emissive texture with partial alpha and are hidden while invisible or resting.

## Archived incomplete or nonfunctional behavior

- Hive data, timers and validation helpers exist, but there is no registered goal that finds a hive, pathfinds to it or enters it.
- No taming goal or taming interaction exists.
- No melee attack goal or target goal exists.
- A child factory exists, but the shared base implementation disables normal mating; this is not a working breeding feature.
- HOVER, BITE_BLEND and IDLE_YAWN_BLEND definitions exist in the animation source, but the historical model does not connect all of them in its animation setup.

UP3 does not present these unfinished pieces as functional features. It does not add autonomous hunting, hive seeking, taming or breeding.

## Forge 1.20.1 adaptation

UP3 reuses its existing PrehistoricFlyingMob base and shared AI framework instead of importing the NeoForge 1.21 base classes. Species-local goals supply air wandering, ground wandering, landing and panic flight. The inherited UP3 variant registry is registered through UP2Entities.registerLivingEntity; variant IDs use existing synchronization, NBT persistence and inheritance rather than a parallel enum or storage system.

The port includes the five archived body textures, separate eye-glow texture, full model and animation definitions, renderer, glow layer and the archived audio set. The old animation source's distribution imports were adapted from NeoForge to Forge. The body/model atlas is 64 × 64.

Content integration includes:
- Anurognathus living entity, attributes, Spawn Egg and throwable egg entity.
- Short Wing Fossil and insectivore diet tagging.
- Transmogrifier recipe: Short Wing Fossil → Anurognathus Egg, 1.0 XP / 1,200 processing ticks.
- Recipe-mapping item tag containing the Spawn Egg, fossil and egg.
- Generated item models and the three archived advancement JSONs: obtain egg, recipe unlock and revive.
- Eleven archived OGG files: death1; hiss1–3; hurt1–2; idle1–5.
- Archived Paleopedia icon only. No dedicated article/page definition was found in this historical source, so no page was invented.
- No natural-spawn rule was found in the historical source and none was added.

## Explicit UP3 additions

### Rare nighttime-only YAWN

The archived IDLE_YAWN_BLEND animation is connected to the model. YAWN can only trigger at night: each eligible stationary tick makes an independent 1-in-30,000 roll. Even if the mob remains eligible throughout an entire night, this is only about a 28% chance of at least one YAWN, rather than a multi-minute countdown. Eligibility requires the mob to be grounded, not flying, not resting/running/sitting/riding/leashed, outside water/lava, without a target, with completed navigation and near-zero movement. Daytime YAWN is removed because Anurognathus rests during the day. The existing 40-tick animation is reused; no new sound was invented because the archive has no dedicated yawn sound. Successful damage cancels an active YAWN.
### Defensive response

The archived BITE_BLEND animation is connected to the model. The UP3 defensive sequence is an explicit target-only extension, not a behavior present in the historical source: after a successful hit from a living non-allied attacker of another entity type, the mob records that attacker but does not bite immediately. A dedicated higher-priority goal uses the existing flying navigation/control to climb about 15 blocks while moving roughly 3 blocks off the attack line, then redirects into a dive toward the recorded attacker. Once within 2.5 blocks it plays HISS and the 12-tick BITE animation, applies the existing 1 HP defensive damage and requests a flee. The existing `AnurognathusPanicGoal` consumes that request and escapes away from the attacker. A 60-tick bite cooldown prevents repeated retaliation. The attacker reference exists only for this finite response; the mob never sets a persistent combat target or starts autonomous hunting. Allies and same-species attackers do not trigger the dive/bite sequence.

## Verification status

Build #145 (run `45466586505`, exact source HEAD `f6df2be0063b9e021078c23270bdcf2bf6e29be8`) passed on GitHub-hosted Windows 2022 / Java 17. It verifies the retaliation-dive goal, post-bite flee handoff and nighttime-only idle-YAWN through strict model/renderer/atlas/UV checks, DataGen, strict resources, Forge compilation, distributable JAR integrity/checksums and private Release publication. The dedicated UV audit #59 (run `45466586510`) also passed on the same HEAD.

**Runtime acceptance update — 2026-11-24:** The user confirmed the final in-world Anurognathus behavior works correctly after the nighttime-only YAWN change. In-world retaliation/flee behavior and YAWN timing/animation are accepted on the user-tested client. A separate dedicated-server startup/smoke result has not been recorded; do not infer it from client gameplay.
