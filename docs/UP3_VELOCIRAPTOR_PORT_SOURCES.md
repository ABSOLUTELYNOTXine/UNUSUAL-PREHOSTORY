# Velociraptor UP3 port: sources and status

Target: Forge 1.20.1 / Java 17. This port uses native Minecraft ModelPart / AnimationDefinition and the UP3 PrehistoricMob acquisition architecture. It has no GeckoLib dependency.

## Pinned sources

- UP1 source: Peeko32213/Unusual-Prehistory, branch main-final, inspected commit c49f49a5075fa66bb58668344c2c46e25ec68238.
- Main entity: https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/prehistoric/VelociraptorEntity.java
- Attack goal: https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorAttackGoal.java
- Flee goal: https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorFleeGoal.java
- Button / feather goal: https://github.com/Peeko32213/Unusual-Prehistory/blob/c49f49a5075fa66bb58668344c2c46e25ec68238/src/main/java/com/peeko32213/unusualprehistory/common/entity/custom/ai/goal/velociraptor/VelociraptorPushButtonsGoal.java
- UP1 model/animation references: VelociraptorModel.java, velociraptor.geo.json and velociraptor.animation.json in the same pinned commit.
- UP3 base architecture: PrehistoricMob, ButtonPressingMob, PressButtonGoal, ThrowableEgg and ThrowableEggItem on UP3 main.
- Fossil icon: pinned UP3 old-future-stuff commit dee4e3a02a5ef460f213090be8ae4e10f58b3f1e, file Unusual-Prehistory-2-old-future-stuff/src/main/resources/assets/unusual_prehistory/textures/item/petrified_egg.png. It is the standalone 16x16 item atlas, not a block-stage texture.

## Verified UP1 behavior facts

- Dimensions 0.9 x 1.4; max health 16; normal speed 0.22; run speed 0.4; attack damage 5; follow range 32; step-up 1.25.
- Three skins: normal, spotted, striped.
- Bite selected 75%, kick 25%. The UP1 attack goal checks squared distance 10; bite hit at attack tick 9, kick at tick 15, kick multiplier 1.25.
- Pounce is used outside that close range and cooldown is randomly 50-74 ticks.
- Retreat activates at or below 25% health after being hurt, using LandRandomPos with horizontal range 24 / vertical 8.
- Button AI uses search range 5 / vertical 2, waits 60 ticks at the target, respects mobGriefing, and has a 5000-tick cooldown. It has a 5% feather drop chance. The feather is not a death drop.
- 21 animation names are present in the source file: lookout_blend1, lookout_blend2, chatter_blend, scratch_blend1, scratch_blend2, preen1, preen2, idle, sit_start, sit, sit_end, sleep, walk, run, swim, jump, poke_blend1, poke_blend2, poke_blend3, bite_blend, kick. UP3 has native equivalents without GeckoLib; these are hand-authored for the new ModelPart skeleton, not copied animation JSON.
- Original sound event file inventory: attack_0/1, death_0, hurt_0/1, idle_0/1/2, search. OGGs are not bundled in this commit.

## UP3 acquisition

- Fossil item: unusual_prehistory:velociraptor_fossil, standalone item only. Its item model uses the requested petrified_egg.png item atlas file. No block or block entity is added.
- Transmogrifier: fossil -> velociraptor_egg (1200 ticks).
- Egg item: unusual_prehistory:velociraptor_egg, uses the common ThrowableEggItem / ThrowableEgg projectile pipeline. It is throwable only; no placed egg block and no LivingEntity incubation egg.
- Feather item: unusual_prehistory:velociraptor_feather, chance drop triggered by the button-pushing goal.

## License and outstanding resources

The inspected UP1 LICENSE explicitly marks /src/main/resources/assets/unusualprehistory/textures/, geo/, animations/ and sounds/music/ as All Rights Reserved; the remaining files are MIT. No UP1-restricted PNG, geo, animation JSON or OGG is copied. The UP3 Java model/animations are native implementations. The three source skin files and original sounds remain source references, not copied assets. The renderer reserves separate normal/spotted/striped resource paths; authorized skin PNGs and original/authorized OGGs still need to be supplied before asset/audio parity is complete.

## Validation still required

- First exact-HEAD GitHub Actions run on GitHub-hosted windows-2022 / Java 17.
- DataGen/model bake and Forge compile.
- In-game check for all three variants, movement and gestures, button cooldown/feather chance, bite/kick/pounce/flee, and Transmogrifier -> throwable egg.
- This commit is a source integration checkpoint, not an in-game accepted or release build.
