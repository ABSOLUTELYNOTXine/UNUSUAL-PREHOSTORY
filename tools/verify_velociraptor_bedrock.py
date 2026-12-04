#!/usr/bin/env python3
"""Validate the GeckoLib geometry/animation port for Velociraptor."""

from __future__ import annotations

import json
import re
import struct
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "src/main/resources/assets/unusual_prehistory"
JAVA = ROOT / "src/main/java/com/barlinc/unusual_prehistory"

ANIMATIONS = {
    "animation.velociraptor.lookout_blend1",
    "animation.velociraptor.lookout_blend2",
    "animation.velociraptor.chatter_blend",
    "animation.velociraptor.scratch_blend1",
    "animation.velociraptor.scratch_blend2",
    "animation.velociraptor.preen1",
    "animation.velociraptor.preen2",
    "animation.velociraptor.idle",
    "animation.velociraptor.sit_start",
    "animation.velociraptor.sit",
    "animation.velociraptor.sit_end",
    "animation.velociraptor.sleep",
    "animation.velociraptor.walk",
    "animation.velociraptor.run",
    "animation.velociraptor.swim",
    "animation.velociraptor.jump",
    "animation.velociraptor.poke_blend1",
    "animation.velociraptor.poke_blend2",
    "animation.velociraptor.poke_blend3",
    "animation.velociraptor.bite_blend",
    "animation.velociraptor.kick",
}

SKINS = (
    "textures/entity/mob/velociraptor/velociraptor.png",
    "textures/entity/mob/velociraptor/velociraptor_spotted.png",
    "textures/entity/mob/velociraptor/velociraptor_striped.png",
)

TAIL_SWIPE_SOUNDS = ("entity/tail_swipe_0", "entity/tail_swipe_1", "entity/tail_swipe_2")

SOUNDS = (
    "entity/velociraptor/velociraptor_attack_0",
    "entity/velociraptor/velociraptor_attack_1",
    "entity/velociraptor/velociraptor_death_0",
    "entity/velociraptor/velociraptor_hurt_0",
    "entity/velociraptor/velociraptor_hurt_1",
    "entity/velociraptor/velociraptor_idle_0",
    "entity/velociraptor/velociraptor_idle_1",
    "entity/velociraptor/velociraptor_idle_2",
    "entity/velociraptor/velociraptor_search",
)


def read(path: Path) -> str:
    if not path.is_file():
        raise AssertionError(f"Missing required file: {path.relative_to(ROOT)}")
    return path.read_text(encoding="utf-8")


def require(condition: bool, message: str) -> None:
    if not condition:
        raise AssertionError(message)


def png_size(path: Path) -> tuple[int, int]:
    data = path.read_bytes()
    require(data.startswith(b"\x89PNG\r\n\x1a\n"), f"Invalid PNG header: {path}")
    require(len(data) >= 24, f"Truncated PNG: {path}")
    width, height = struct.unpack(">II", data[16:24])
    return width, height


def bedrock_vec(value, label: str) -> list:
    if isinstance(value, dict):
        value = value.get("post", value.get("pre"))
    require(isinstance(value, list) and len(value) == 3, f"{label}: expected a 3-component vector")
    return value


def main() -> int:
    geo_path = RES / "geo/velociraptor.geo.json"
    anim_path = RES / "animations/velociraptor.animation.json"
    geo_doc = json.loads(read(geo_path))
    anim_doc = json.loads(read(anim_path))

    geometries = geo_doc.get("minecraft:geometry")
    require(isinstance(geometries, list) and len(geometries) == 1, "Velociraptor .geo must contain exactly one geometry")
    geo = geometries[0]
    description = geo["description"]
    atlas = (description["texture_width"], description["texture_height"])
    require(atlas == (128, 128), f"Unexpected Velociraptor atlas size: {atlas}")

    bones = geo.get("bones", [])
    bone_names = [bone["name"] for bone in bones]
    require(len(bones) == 41, f"Expected 41 geometry bones, found {len(bones)}")
    require(len(set(bone_names)) == len(bone_names), "Duplicate bone names in Velociraptor geometry")
    seen = set()
    cube_count = 0
    for bone in bones:
        parent = bone.get("parent")
        require(parent is None or parent in seen, f"Bone {bone['name']} references a parent that has not been loaded: {parent}")
        seen.add(bone["name"])
        for cube_index, cube in enumerate(bone.get("cubes", [])):
            cube_count += 1
            uv = cube.get("uv")
            size = cube.get("size")
            origin = cube.get("origin")
            require(isinstance(uv, list) and len(uv) >= 2, f"{bone['name']} cube {cube_index}: missing UV origin")
            require(isinstance(size, list) and len(size) == 3, f"{bone['name']} cube {cube_index}: invalid size")
            require(isinstance(origin, list) and len(origin) == 3, f"{bone['name']} cube {cube_index}: invalid origin")
            u, v = uv[0], uv[1]
            width = 2 * (size[0] + size[2])
            height = 2 * size[1] + size[2]
            require(u >= 0 and v >= 0 and u + width <= atlas[0] and v + height <= atlas[1],
                    f"{bone['name']} cube {cube_index}: UV rectangle {(u, v, width, height)} exceeds atlas {atlas}")
            if "rotation" in cube:
                require(len(cube.get("rotation", [])) == 3 and len(cube.get("pivot", [])) == 3,
                        f"{bone['name']} cube {cube_index}: rotated cube is missing rotation/pivot data")
    require(cube_count == 26, f"Expected 26 geometry cuboids, found {cube_count}")

    animations = anim_doc.get("animations", {})
    require(set(animations) == ANIMATIONS,
            f"Velociraptor animation inventory mismatch: missing={sorted(ANIMATIONS-set(animations))}, extra={sorted(set(animations)-ANIMATIONS)}")
    supported_channels = {"rotation", "position", "scale"}
    supported_interpolation = {"linear", "catmullrom"}
    supported_math = {"sin", "cos", "abs", "clamp", "min", "max", "pi"}
    for animation_name, animation in animations.items():
        for bone_name, channels in animation.get("bones", {}).items():
            require(bone_name in seen, f"{animation_name} references unknown geometry bone {bone_name}")
            require(set(channels).issubset(supported_channels), f"{animation_name}/{bone_name}: unsupported channels {set(channels)-supported_channels}")
            for channel_name, channel_data in channels.items():
                require(
                    isinstance(channel_data, (dict, list)),
                    f"{animation_name}/{bone_name}/{channel_name}: expected a vector or keyframe object",
                )
                values = [("constant", channel_data)] if isinstance(channel_data, list) else channel_data.items()
                for time, value in values:
                    vector = bedrock_vec(value, f"{animation_name}/{bone_name}/{channel_name}@{time}")
                    if isinstance(value, dict):
                        interpolation = value.get("lerp_mode", "linear")
                        require(interpolation in supported_interpolation, f"{animation_name}: unsupported interpolation {interpolation}")
                    for component in vector:
                        if isinstance(component, str):
                            functions = set(re.findall(r"math\.([A-Za-z_][A-Za-z0-9_]*)", component))
                            require(functions.issubset(supported_math), f"{animation_name}: unsupported Molang math functions {functions-supported_math}")
                            identifiers = re.findall(r"\b(?:query|math)\.[A-Za-z_][A-Za-z0-9_]*", component)
                            allowed_identifiers = {"query.anim_time", "math.pi"} | {
                                f"math.{name}" for name in supported_math if name != "pi"
                            }
                            require(set(identifiers).issubset(allowed_identifiers),
                                    f"{animation_name}: unsupported Molang identifiers {identifiers}")

    model = read(JAVA / "client/models/entity/geckolib/VelociraptorGeoModel.java")
    renderer = read(JAVA / "client/renderer/entity/mob/mesozoic/VelociraptorRenderer.java")
    entity = read(JAVA / "entity/mob/mesozoic/Velociraptor.java")
    main_mod = read(JAVA / "UnusualPrehistory2.java")
    build_gradle = read(ROOT / "build.gradle")
    mods_toml = read(ROOT / "src/main/resources/META-INF/mods.toml")

    require("GeoModel<Velociraptor>" in model, "Velociraptor model is not a GeckoLib GeoModel")
    require("geo/velociraptor.geo.json" in model and "animations/velociraptor.animation.json" in model,
            "GeckoLib model/animation resource binding is incomplete")
    require("getTextureResource" in model and "VELOCIRAPTOR" not in model,
            "GeckoLib texture selection is missing")
    require("GeoEntityRenderer<Velociraptor>" in renderer and "super.preRender(" in renderer,
            "Velociraptor renderer is not using GeckoLib")
    require("animatable.isBaby() ? 0.5F : 1.0F" in renderer,
            "The entire baby Velociraptor model must use the 0.5 age scale")
    require("implements ButtonPressingMob, GeoEntity" in entity
            and "registerControllers(AnimatableManager.ControllerRegistrar" in entity
            and "GeckoLibUtil.createInstanceCache(this)" in entity,
            "Velociraptor entity is missing its GeckoLib animation controller/cache")
    for animation_name in ANIMATIONS:
        require(animation_name in entity, f"Velociraptor controllers do not bind animation {animation_name}")
    for required in ("triggerableAnim(\"bite\"", "triggerableAnim(\"kick\"",
                     "setSoundKeyframeHandler", "velociraptor_bite", "velociraptor_kick"):
        require(required in entity, f"GeckoLib action/sound routing is missing {required}")
    require("this.getSitTransition() == 1" in entity and "this.getSitTransition() == 2" in entity,
            "Sitting start/end clips are not sequenced by the movement controller")
    require('triggerableAnim("sit_start"' not in entity and 'triggerableAnim("sit_end"' not in entity,
            "Sitting transitions must not compete with the main movement controller")
    require("GeckoLib.initialize()" in main_mod, "GeckoLib is not initialized by the mod")
    require("software.bernie.geckolib:geckolib-forge-1.20.1:4.8.6" in build_gradle,
            "GeckoLib 4.8.6 Forge dependency is missing")
    require('modId = "geckolib"' in mods_toml, "GeckoLib is not declared as a required runtime dependency")
    for path in (
        JAVA / "client/animation/bedrock/BedrockGeoLoader.java",
        JAVA / "client/animation/bedrock/BedrockAnimationLibrary.java",
        JAVA / "client/models/entity/bedrock/VelociraptorModel.java",
    ):
        require(not path.exists(), f"Obsolete Velociraptor Bedrock runtime file remains: {path.relative_to(ROOT)}")

    for skin in SKINS:
        path = RES / skin
        require(path.is_file(), f"Missing Velociraptor skin: {skin}")
        require(png_size(path) == atlas, f"Skin {skin} size {png_size(path)} does not match geometry atlas {atlas}")
    item_textures = (
        "textures/item/petrified_egg.png",
        "textures/item/velociraptor_egg.png",
        "textures/item/velociraptor_feather.png",
    )
    for item_texture in item_textures:
        path = RES / item_texture
        require(path.is_file(), f"Missing Velociraptor item icon: {item_texture}")
        png_size(path)

    for sound in SOUNDS + TAIL_SWIPE_SOUNDS:
        path = RES / "sounds" / f"{sound}.ogg"
        require(path.is_file() and path.stat().st_size > 128, f"Missing or empty Velociraptor sound: {sound}.ogg")

    items = read(JAVA / "registry/UP2Items.java")
    entities = read(JAVA / "registry/UP2Entities.java")
    client_events = read(JAVA / "events/ClientModEvents.java")
    mod_events = read(JAVA / "events/ModEvents.java")
    creative_tab = read(JAVA / "UnusualPrehistory2Tab.java")
    item_models = read(JAVA / "datagen/UP2ItemModelProvider.java")
    item_tags = read(JAVA / "datagen/UP2ItemTagProvider.java")
    recipes = read(JAVA / "datagen/UP2RecipeProvider.java")
    sounds = read(JAVA / "registry/UP2SoundEvents.java")
    sound_definitions = read(JAVA / "datagen/UP2SoundDefinitionsProvider.java")
    language = read(JAVA / "datagen/UP2LanguageProvider.java")
    generated_sounds = json.loads(read(ROOT / "src/generated/resources/assets/unusual_prehistory/sounds.json"))
    generated_language = json.loads(read(ROOT / "src/generated/resources/assets/unusual_prehistory/lang/en_us.json"))
    spawns = json.loads(read(ROOT / "src/main/resources/data/unusual_prehistory/forge/biome_modifier/velociraptor_spawns.json"))
    spawn_biomes = json.loads(read(ROOT / "src/main/resources/data/unusual_prehistory/tags/worldgen/biome/velociraptor_spawn_biomes.json"))

    for item in ("PETRIFIED_EGG", "VELOCIRAPTOR_EGG", "VELOCIRAPTOR_FEATHER", "VELOCIRAPTOR_SPAWN_EGG"):
        require(item in items, f"Missing item registration {item}")
        require(item in creative_tab, f"Missing Creative Tab placement for {item}")
    for item in ("PETRIFIED_EGG", "VELOCIRAPTOR_EGG", "VELOCIRAPTOR_FEATHER"):
        require(item in item_models, f"Missing item model DataGen for {item}")
    require("VELOCIRAPTOR" in entities and "VELOCIRAPTOR_EGG" in entities, "Missing Velociraptor or throwable egg entity registration")
    require("VELOCIRAPTOR_EGG.get(), ThrownItemRenderer::new" in client_events, "Throwable Velociraptor egg renderer is missing")
    require("PETRIFIED_EGG.get(), UP2Items.VELOCIRAPTOR_EGG.get()" in recipes, "Missing Petrified Egg -> throwable Velociraptor Egg Transmogrifier recipe")
    require("PETRIFIED_EGG.get()" in item_tags and "VELOCIRAPTOR_EGG.get()" in item_tags, "Fossil/egg item tags are incomplete")
    require(all(f"VELOCIRAPTOR_{event}" in sounds for event in ("ATTACK", "KICK", "DEATH", "HURT", "IDLE", "SEARCH")),
            "Velociraptor sound event registrations are incomplete")
    require(all(f"VELOCIRAPTOR_{event}" in sound_definitions for event in ("ATTACK", "KICK", "DEATH", "HURT", "IDLE", "SEARCH")),
            "Velociraptor sound definitions are incomplete")
    raptor_sound_events = ("attack", "kick", "death", "hurt", "idle", "search")
    require(all(f"velociraptor_{name}" in generated_sounds for name in raptor_sound_events),
            "Generated sounds.json is missing one or more Velociraptor sound events")
    expected_sound_paths = {
        "attack": (
            "unusual_prehistory:entity/velociraptor/velociraptor_attack_0",
            "unusual_prehistory:entity/velociraptor/velociraptor_attack_1",
        ),
        "kick": (
            "unusual_prehistory:entity/tail_swipe_0",
            "unusual_prehistory:entity/tail_swipe_1",
            "unusual_prehistory:entity/tail_swipe_2",
        ),
        "death": ("unusual_prehistory:entity/velociraptor/velociraptor_death_0",),
        "hurt": (
            "unusual_prehistory:entity/velociraptor/velociraptor_hurt_0",
            "unusual_prehistory:entity/velociraptor/velociraptor_hurt_1",
        ),
        "idle": (
            "unusual_prehistory:entity/velociraptor/velociraptor_idle_0",
            "unusual_prehistory:entity/velociraptor/velociraptor_idle_1",
            "unusual_prehistory:entity/velociraptor/velociraptor_idle_2",
        ),
        "search": ("unusual_prehistory:entity/velociraptor/velociraptor_search",),
    }
    for event_name, expected_paths in expected_sound_paths.items():
        event = generated_sounds[f"velociraptor_{event_name}"]
        actual_paths = tuple(
            sound["name"] if isinstance(sound, dict) else sound
            for sound in event["sounds"]
        )
        require(actual_paths == expected_paths,
                f"Generated velociraptor_{event_name} sound paths differ from the pinned assets")
        subtitle_key = f"sound.subtitle.velociraptor_{event_name}"
        require(event.get("subtitle") == subtitle_key,
                f"velociraptor_{event_name} subtitle key is incorrect")
        require(subtitle_key in generated_language and f'this.add("{subtitle_key}",' in language,
                f"Missing generated/source English subtitle translation: {subtitle_key}")
    require('float volume = "velociraptor_kick".equals(soundName) ? 0.3F : 0.4F;' in entity,
            "Bite/kick keyframe volumes do not match the pinned donor (0.4 / 0.3)")
    require("SoundEvents.CHICKEN_STEP, 0.15F, 1.0F" in entity,
            "Velociraptor step sound differs from the pinned donor")
    require("this.mob.playSound(UP2SoundEvents.VELOCIRAPTOR_SEARCH.get(), 0.15F, 1.0F)" in entity,
            "Velociraptor search sound call differs from the pinned donor")
    require(all(f"{sound}" in sound_definitions for sound in SOUNDS + TAIL_SWIPE_SOUNDS),
            "One or more pinned original sound recordings are not mapped by the sound definitions")
    require(all(f"entity/tail_swipe_{index}" in sound_definitions for index in range(3)),
            "Velociraptor kick does not reference all original shared tail-swipe recordings")
    require("setSoundKeyframeHandler" in entity and "velociraptor_bite" in entity
            and "velociraptor_kick" in entity and "UP2SoundEvents.VELOCIRAPTOR_KICK.get()" in entity,
            "Original Bedrock sound_effects keyframes are not dispatched by GeckoLib")
    require("SpawnPlacementRegisterEvent.Operation.OR" in mod_events and "UP2Entities.VELOCIRAPTOR.get()" in mod_events,
            "Velociraptor spawn placement is missing")
    require(spawns["spawners"]["weight"] == 6 and spawns["spawners"]["minCount"] == 3 and spawns["spawners"]["maxCount"] == 4,
            "Velociraptor spawn weight/group size differs from donor")
    require("minecraft:desert" in spawn_biomes["values"] and "#minecraft:is_badlands" in spawn_biomes["values"],
            "Velociraptor desert/badlands biome tag is incomplete")
    require("this.animationTicks >= 15" in entity and "this.animationTicks >= 40" in entity,
            "Bite/kick state is ended before the source animation clips and sound keyframes complete")
    require(anim_doc["animations"]["animation.velociraptor.bite_blend"]["sound_effects"]["0.4375"]["effect"] == "velociraptor_bite",
            "Bite sound keyframe does not match the pinned animation")
    require(anim_doc["animations"]["animation.velociraptor.kick"]["sound_effects"]["0.8542"]["effect"] == "velociraptor_kick",
            "Kick sound keyframe does not match the pinned animation")
    require("0.22D" in entity and "0.4D" in entity and "16.0D" in entity and "5.0D" in entity,
            "Velociraptor movement/combat attributes are incomplete")
    print(f"Velociraptor GeckoLib audit passed: {len(bones)} bones, {cube_count} cubes, {len(animations)} animations, {len(SOUNDS)} sounds.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
