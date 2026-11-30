#!/usr/bin/env python3
"""Verify UP2 Forge data-generator outputs needed by runtime packaging."""

from __future__ import annotations

import json
import sys
from pathlib import Path


def load_json(root: Path, relative: str):
    path = root / relative
    if not path.is_file():
        raise SystemExit(f"Missing generated resource: {path}")
    try:
        with path.open("r", encoding="utf-8-sig") as stream:
            return json.load(stream)
    except Exception as exc:
        raise SystemExit(f"Invalid JSON in {path}: {exc}") from exc


def main() -> int:
    root = Path(sys.argv[1] if len(sys.argv) > 1 else "src/generated/resources")
    if not root.is_dir():
        raise SystemExit(f"Generated resources directory does not exist: {root}")

    json_files = sorted(root.rglob("*.json"))
    invalid = []
    for path in json_files:
        try:
            with path.open("r", encoding="utf-8-sig") as stream:
                json.load(stream)
        except Exception as exc:
            invalid.append(f"{path}: {exc}")
    if invalid:
        raise SystemExit("Generated resources contain invalid JSON:\n" + "\n".join(invalid))

    # Require the models for every acquired item in the three newly ported species.
    required_item_models = {
        "concave_fossil": ("minecraft:item/generated", "unusual_prehistory:item/concave_fossil"),
        "gargantuan_fossil": ("minecraft:item/generated", "unusual_prehistory:item/gargantuan_fossil"),
        "scythe_fossil": ("minecraft:item/generated", "unusual_prehistory:item/scythe_fossil"),
        "concavenator_egg": ("minecraft:item/generated", "unusual_prehistory:item/concavenator_egg"),
        "concavenator_spawn_egg": ("minecraft:item/template_spawn_egg", None),
        "leedsichthys_roe": ("minecraft:item/generated", "unusual_prehistory:item/leedsichthys_roe"),
        "leedsichthys_spawn_egg": ("minecraft:item/template_spawn_egg", None),
        "leedsichthys_slice": ("minecraft:item/generated", "unusual_prehistory:item/leedsichthys_slice"),
        "leedsichthys_slice_block": ("unusual_prehistory:block/leedsichthys_slice_block", None),
        "leedsichthys_slice_slab": ("unusual_prehistory:block/leedsichthys_slice_slab", None),
        "leedsichthys_slice_stairs": ("unusual_prehistory:block/leedsichthys_slice_stairs", None),
        "therizinosaurus_egg": ("minecraft:item/generated", "unusual_prehistory:item/therizinosaurus_egg"),
        "therizinosaurus_spawn_egg": ("minecraft:item/template_spawn_egg", None),
    }
    for item_name, (expected_parent, expected_layer0) in required_item_models.items():
        model = load_json(root, f"assets/unusual_prehistory/models/item/{item_name}.json")
        if model.get("parent") != expected_parent:
            raise SystemExit(
                f"{item_name} item model parent mismatch: "
                f"expected {expected_parent!r}, got {model.get('parent')!r}"
            )
        if expected_layer0 is not None and model.get("textures", {}).get("layer0") != expected_layer0:
            raise SystemExit(
                f"{item_name} item model texture mismatch: "
                f"expected {expected_layer0!r}, got {model.get('textures', {}).get('layer0')!r}"
            )

    required_leedsichthys_slice_models = (
        "assets/unusual_prehistory/blockstates/leedsichthys_slice_block.json",
        "assets/unusual_prehistory/blockstates/leedsichthys_slice_slab.json",
        "assets/unusual_prehistory/blockstates/leedsichthys_slice_stairs.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_block.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_slab.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_slab_top.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs_inner.json",
        "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs_outer.json",
    )
    for resource in required_leedsichthys_slice_models:
        load_json(root, resource)

    project_root = root.resolve().parents[2]
    source_assets = project_root / "src/main/resources/assets/unusual_prehistory/textures"
    for texture in (
        "item/concave_fossil.png",
        "item/gargantuan_fossil.png",
        "item/scythe_fossil.png",
        "item/concavenator_egg.png",
        "item/leedsichthys_roe.png",
        "item/leedsichthys_slice.png",
        "item/therizinosaurus_egg.png",
        "block/leedsichthys_slice_block.png",
    ):
        if not (source_assets / texture).is_file():
            raise SystemExit(f"Missing source texture for newly ported item: {source_assets / texture}")

    advancement = load_json(root, "data/unusual_prehistory/advancements/revive_onchopristis.json")
    expected_parent = "unusual_prehistory:revive_majungasaurus"
    if advancement.get("parent") != expected_parent:
        raise SystemExit(f"revive_onchopristis parent mismatch: {advancement.get('parent')!r}")

    expected_avoids = {
        "unusual_prehistory:dunkleosteus",
        "minecraft:drowned",
        "minecraft:guardian",
    }
    for name in ("stethacanthus", "praepusa", "coelacanthus"):
        tag = load_json(root, f"data/unusual_prehistory/tags/entity_types/{name}_avoids.json")
        values = set(tag.get("values", []))
        if values != expected_avoids:
            raise SystemExit(f"{name}_avoids mismatch: expected {sorted(expected_avoids)}, got {sorted(values)}")

    sounds = load_json(root, "assets/unusual_prehistory/sounds.json")
    event = sounds.get("gastric_brooding_frog_step")
    if not isinstance(event, dict):
        raise SystemExit("sounds.json is missing gastric_brooding_frog_step")
    entries = event.get("sounds", [])
    expected_sounds = [f"mob/frog/step{i}" for i in range(1, 5)]
    actual_sounds = [entry.get("name") if isinstance(entry, dict) else entry for entry in entries]
    if actual_sounds != expected_sounds:
        raise SystemExit(f"gastric_brooding_frog_step sounds mismatch: {actual_sounds!r}")
    for entry in entries:
        if not isinstance(entry, dict) or abs(float(entry.get("pitch", 0)) - 0.93) > 1e-6:
            raise SystemExit(f"gastric_brooding_frog_step pitch mismatch: {entry!r}")

    animal_recipe_experience = {
        "aegirocassis_eggs": 2.0,
        "anurognathus_egg": 1.0,
        "brachiosaurus_egg": 2.0,
        "carnotaurus_egg": 1.5,
        "coelacanthus_roe": 1.0,
        "desmatosuchus_egg": 1.0,
        "diplocaulus_eggs": 1.0,
        "dromaeosaurus_egg": 1.0,
        "dunkleosteus_sac": 1.5,
        "hibbertopterus_eggs": 1.5,
        "hynerpeton_eggs": 1.0,
        "jawless_fish_roe": 0.5,
        "kaprosuchus_egg": 1.5,
        "kimmeridgebrachypteraeschnidium_eggs": 1.0,
        "kentrosaurus_egg": 1.5,
        "leptictidium_embryo": 1.0,
        "lobe_finned_fish_roe": 0.5,
        "lorrainosaurus_embryo": 1.5,
        "nihohae_embryo": 1.0,
        "lystrosaurus_egg": 1.0,
        "majungasaurus_egg": 1.5,
        "megalania_egg": 1.5,
        "metriorhynchus_embryo": 1.5,
        "onchopristis_sac": 1.5,
        "pachycephalosaurus_egg": 1.0,
        "praepusa_embryo": 1.0,
        "psilopterus_egg": 1.0,
        "pterodactylus_egg": 0.5,
        "stethacanthus_sac": 1.0,
        "talpanas_egg": 1.0,
        "tartuosteus_roe": 1.0,
        "telecrex_egg": 1.0,
        "ulughbegsaurus_egg": 1.5,
    }
    if len(animal_recipe_experience) != 33:
        raise SystemExit(f"Expected 33 donor-backed animal recipe XP entries, got {len(animal_recipe_experience)}")

    for recipe_name, expected_experience in animal_recipe_experience.items():
        recipe = load_json(root, f"data/unusual_prehistory/recipes/transmogrification/{recipe_name}.json")
        actual_experience = float(recipe.get("experience", 0.0))
        if abs(actual_experience - expected_experience) > 1.0e-6:
            raise SystemExit(
                f"{recipe_name} experience mismatch: expected {expected_experience}, got {actual_experience}"
            )

    anurognathus_recipe_id = "unusual_prehistory:transmogrification/anurognathus_egg"
    anurognathus_recipe = load_json(
        root, "data/unusual_prehistory/recipes/transmogrification/anurognathus_egg.json"
    )
    if anurognathus_recipe.get("type") != "unusual_prehistory:transmogrification":
        raise SystemExit("Anurognathus recipe type mismatch")
    if anurognathus_recipe.get("input") != {"item": "unusual_prehistory:short_wing_fossil"}:
        raise SystemExit("Anurognathus recipe input mismatch")
    if anurognathus_recipe.get("output") != {"item": "unusual_prehistory:anurognathus_egg"}:
        raise SystemExit("Anurognathus recipe output mismatch")
    if int(anurognathus_recipe.get("processing_time", -1)) != 1200:
        raise SystemExit("Anurognathus recipe processing_time must be 1200")
    if abs(float(anurognathus_recipe.get("experience", 0.0)) - 1.0) > 1.0e-6:
        raise SystemExit("Anurognathus recipe experience must be 1.0")

    anurognathus_unlock = load_json(
        root, "data/unusual_prehistory/advancements/recipes/transmogrification/anurognathus_egg.json"
    )
    anurognathus_criteria = anurognathus_unlock.get("criteria", {})
    expected_anurognathus_criteria = {"has_short_wing_fossil", "has_the_recipe"}
    if set(anurognathus_criteria) != expected_anurognathus_criteria:
        raise SystemExit(
            f"Anurognathus recipe-unlock criteria mismatch: {sorted(anurognathus_criteria)}"
        )
    short_wing_conditions = anurognathus_criteria["has_short_wing_fossil"].get("conditions", {}).get("items", [])
    if not short_wing_conditions or short_wing_conditions[0].get("items") != [
        "unusual_prehistory:short_wing_fossil"
    ]:
        raise SystemExit("Anurognathus recipe-unlock fossil condition mismatch")
    anurognathus_recipe_condition = anurognathus_criteria["has_the_recipe"].get("conditions", {}).get("recipe")
    if anurognathus_recipe_condition != anurognathus_recipe_id:
        raise SystemExit(
            f"Anurognathus recipe-unlock recipe mismatch: {anurognathus_recipe_condition!r}"
        )
    if anurognathus_unlock.get("requirements") != [
        ["has_the_recipe", "has_short_wing_fossil"]
    ]:
        raise SystemExit("Anurognathus recipe-unlock requirements mismatch")
    if anurognathus_unlock.get("rewards", {}).get("recipes") != [anurognathus_recipe_id]:
        raise SystemExit("Anurognathus recipe-unlock reward mismatch")

    mesozoic_mobs = load_json(
        root, "data/unusual_prehistory/tags/entity_types/mesozoic_mobs.json"
    )
    if "unusual_prehistory:anurognathus" not in mesozoic_mobs.get("values", []):
        raise SystemExit("Anurognathus is missing from mesozoic_mobs")

    mesozoic_eggs = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_eggs.json")
    if "unusual_prehistory:anurognathus_egg" not in mesozoic_eggs.get("values", []):
        raise SystemExit("Anurognathus Egg is missing from mesozoic_eggs")

    mesozoic_fossils = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_fossils.json")
    if "unusual_prehistory:short_wing_fossil" not in mesozoic_fossils.get("values", []):
        raise SystemExit("Short Wing Fossil is missing from mesozoic_fossils")

    anurognathus_mappings = load_json(
        root, "data/unusual_prehistory/tags/items/recipe_mappings/anurognathus.json"
    )
    expected_anurognathus_mappings = {
        "unusual_prehistory:anurognathus_spawn_egg",
        "unusual_prehistory:short_wing_fossil",
        "unusual_prehistory:anurognathus_egg",
    }
    if not expected_anurognathus_mappings.issubset(set(anurognathus_mappings.get("values", []))):
        raise SystemExit("Anurognathus recipe-mapping tag is incomplete")

    anurognathus_sounds = load_json(root, "assets/unusual_prehistory/sounds.json")
    for sound_id in (
        "anurognathus_hurt",
        "anurognathus_death",
        "anurognathus_idle",
        "anurognathus_hiss",
    ):
        if not isinstance(anurognathus_sounds.get(sound_id), dict):
            raise SystemExit(f"sounds.json is missing {sound_id}")

    language = load_json(root, "assets/unusual_prehistory/lang/en_us.json")
    expected_anurognathus_translations = {
        "entity.unusual_prehistory.anurognathus": "Anurognathus",
        "entity.unusual_prehistory.anurognathus_egg": "Anurognathus Egg",
        "item.unusual_prehistory.anurognathus_egg": "Anurognathus Egg",
        "item.unusual_prehistory.anurognathus_spawn_egg": "Anurognathus Spawn Egg",
        "item.unusual_prehistory.short_wing_fossil": "Short Wing Fossil",
        "subtitles.anurognathus_death": "Anurognathus dies",
        "subtitles.anurognathus_hiss": "Anurognathus hisses",
        "subtitles.anurognathus_hurt": "Anurognathus hurts",
        "subtitles.anurognathus_idle": "Anurognathus chatters",
    }
    for key, expected_value in expected_anurognathus_translations.items():
        if language.get(key) != expected_value:
            raise SystemExit(
                f"Anurognathus language key mismatch for {key}: "
                f"expected {expected_value!r}, got {language.get(key)!r}"
            )

    nihohae_recipe_id = "unusual_prehistory:transmogrification/nihohae_embryo"
    nihohae_recipe = load_json(
        root, "data/unusual_prehistory/recipes/transmogrification/nihohae_embryo.json"
    )
    if nihohae_recipe.get("type") != "unusual_prehistory:transmogrification":
        raise SystemExit("Nihohae recipe type mismatch")
    if nihohae_recipe.get("input") != {"item": "unusual_prehistory:dolphin_fossil"}:
        raise SystemExit("Nihohae recipe input mismatch")
    if nihohae_recipe.get("output") != {"item": "unusual_prehistory:nihohae_embryo"}:
        raise SystemExit("Nihohae recipe output mismatch")
    if int(nihohae_recipe.get("processing_time", -1)) != 1200:
        raise SystemExit("Nihohae recipe processing_time must be 1200")
    if abs(float(nihohae_recipe.get("experience", 0.0)) - 1.0) > 1.0e-6:
        raise SystemExit("Nihohae recipe experience must be 1.0")

    nihohae_unlock = load_json(
        root, "data/unusual_prehistory/advancements/recipes/transmogrification/nihohae_embryo.json"
    )
    nihohae_unlock_criteria = nihohae_unlock.get("criteria", {})
    if set(nihohae_unlock_criteria) != {"has_dolphin_fossil", "has_the_recipe"}:
        raise SystemExit(f"Nihohae recipe-unlock criteria mismatch: {sorted(nihohae_unlock_criteria)}")
    dolphin_conditions = nihohae_unlock_criteria["has_dolphin_fossil"].get("conditions", {}).get("items", [])
    if not dolphin_conditions or dolphin_conditions[0].get("items") != ["unusual_prehistory:dolphin_fossil"]:
        raise SystemExit("Nihohae recipe-unlock fossil condition mismatch")
    nihohae_recipe_condition = nihohae_unlock_criteria["has_the_recipe"].get("conditions", {}).get("recipe")
    if nihohae_recipe_condition != nihohae_recipe_id:
        raise SystemExit(f"Nihohae recipe-unlock recipe mismatch: {nihohae_recipe_condition!r}")
    if nihohae_unlock.get("requirements") != [["has_the_recipe", "has_dolphin_fossil"]]:
        raise SystemExit("Nihohae recipe-unlock requirements mismatch")
    if nihohae_unlock.get("rewards", {}).get("recipes") != [nihohae_recipe_id]:
        raise SystemExit("Nihohae recipe-unlock reward mismatch")

    stale_nihohae_recipe = root / "data/unusual_prehistory/recipe/transmogrification/nihohae_embryo.json"
    stale_nihohae_unlock = root / "data/unusual_prehistory/advancement/recipes/transmogrification/nihohae_embryo.json"
    if stale_nihohae_recipe.exists() or stale_nihohae_unlock.exists():
        raise SystemExit("Nihohae recipe resources remain in obsolete singular 1.21-style paths")

    lorrainosaurus_recipe_id = "unusual_prehistory:transmogrification/lorrainosaurus_embryo"
    lorrainosaurus_recipe = load_json(
        root, "data/unusual_prehistory/recipes/transmogrification/lorrainosaurus_embryo.json"
    )
    if lorrainosaurus_recipe.get("type") != "unusual_prehistory:transmogrification":
        raise SystemExit("Lorrainosaurus recipe type mismatch")
    if lorrainosaurus_recipe.get("input") != {"item": "unusual_prehistory:clamp_jaw_fossil"}:
        raise SystemExit("Lorrainosaurus recipe input mismatch")
    if lorrainosaurus_recipe.get("output") != {"item": "unusual_prehistory:lorrainosaurus_embryo"}:
        raise SystemExit("Lorrainosaurus recipe output mismatch")
    if int(lorrainosaurus_recipe.get("processing_time", -1)) != 2400:
        raise SystemExit("Lorrainosaurus recipe processing_time must be 2400")
    if abs(float(lorrainosaurus_recipe.get("experience", 0.0)) - 1.5) > 1.0e-6:
        raise SystemExit("Lorrainosaurus recipe experience must be 1.5")

    lorrainosaurus_unlock = load_json(
        root, "data/unusual_prehistory/advancements/recipes/transmogrification/lorrainosaurus_embryo.json"
    )
    unlock_criteria = lorrainosaurus_unlock.get("criteria", {})
    if set(unlock_criteria) != {"has_clamp_jaw_fossil", "has_the_recipe"}:
        raise SystemExit(f"Lorrainosaurus recipe-unlock criteria mismatch: {sorted(unlock_criteria)}")
    fossil_conditions = unlock_criteria["has_clamp_jaw_fossil"].get("conditions", {}).get("items", [])
    if not fossil_conditions or fossil_conditions[0].get("items") != ["unusual_prehistory:clamp_jaw_fossil"]:
        raise SystemExit("Lorrainosaurus recipe-unlock fossil condition mismatch")
    recipe_condition = unlock_criteria["has_the_recipe"].get("conditions", {}).get("recipe")
    if recipe_condition != lorrainosaurus_recipe_id:
        raise SystemExit(f"Lorrainosaurus recipe-unlock recipe mismatch: {recipe_condition!r}")
    expected_requirements = [["has_the_recipe", "has_clamp_jaw_fossil"]]
    if lorrainosaurus_unlock.get("requirements") != expected_requirements:
        raise SystemExit("Lorrainosaurus recipe-unlock requirements mismatch")
    if lorrainosaurus_unlock.get("rewards", {}).get("recipes") != [lorrainosaurus_recipe_id]:
        raise SystemExit("Lorrainosaurus recipe-unlock reward mismatch")

    obtain_lorrainosaurus = load_json(
        root, "data/unusual_prehistory/advancements/obtain_lorrainosaurus_embryo.json"
    )
    if "obtain_lorrainosaurus_embryo" not in obtain_lorrainosaurus.get("criteria", {}):
        raise SystemExit("Missing obtain_lorrainosaurus_embryo criterion")

    revive_lorrainosaurus = load_json(
        root, "data/unusual_prehistory/advancements/revive_lorrainosaurus.json"
    )
    if revive_lorrainosaurus.get("parent") != "unusual_prehistory:revive_kimmeridgebrachypteraeschnidium":
        raise SystemExit("Lorrainosaurus advancement parent mismatch")
    if "revive_lorrainosaurus" not in revive_lorrainosaurus.get("criteria", {}):
        raise SystemExit("Missing revive_lorrainosaurus criterion")

    mesozoic_eggs = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_eggs.json")
    if "unusual_prehistory:lorrainosaurus_embryo" not in mesozoic_eggs.get("values", []):
        raise SystemExit("Lorrainosaurus embryo is missing from mesozoic_eggs")

    fossils = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_fossils.json")
    if "unusual_prehistory:clamp_jaw_fossil" not in fossils.get("values", []):
        raise SystemExit("Clamp Jaw Fossil is missing from mesozoic_fossils")

    lorrainosaurus_targets = load_json(
        root, "data/unusual_prehistory/tags/entity_types/lorrainosaurus_targets.json"
    )
    if not lorrainosaurus_targets.get("values"):
        raise SystemExit("Lorrainosaurus target tag must not be empty")

    lorrainosaurus_cant_grab = load_json(
        root, "data/unusual_prehistory/tags/entity_types/lorrainosaurus_cant_grab.json"
    )
    if "unusual_prehistory:lorrainosaurus" not in lorrainosaurus_cant_grab.get("values", []):
        raise SystemExit("Lorrainosaurus must be in its own cant-grab tag")

    recipe_mappings = load_json(
        root, "data/unusual_prehistory/tags/items/recipe_mappings/lorrainosaurus.json"
    )
    expected_mappings = {
        "unusual_prehistory:lorrainosaurus_spawn_egg",
        "unusual_prehistory:clamp_jaw_fossil",
        "unusual_prehistory:lorrainosaurus_embryo",
    }
    if not expected_mappings.issubset(set(recipe_mappings.get("values", []))):
        raise SystemExit("Lorrainosaurus recipe-mapping tag is incomplete")

    lorrainosaurus_sounds = load_json(root, "assets/unusual_prehistory/sounds.json")
    for sound_id in (
        "lorrainosaurus_hurt",
        "lorrainosaurus_death",
        "lorrainosaurus_idle",
        "lorrainosaurus_attack",
    ):
        if not isinstance(lorrainosaurus_sounds.get(sound_id), dict):
            raise SystemExit(f"sounds.json is missing {sound_id}")

    nihohae_mappings = load_json(
        root, "data/unusual_prehistory/tags/items/recipe_mappings/nihohae.json"
    )
    expected_nihohae_mappings = {
        "unusual_prehistory:nihohae_spawn_egg",
        "unusual_prehistory:dolphin_fossil",
        "unusual_prehistory:nihohae_embryo",
    }
    if not expected_nihohae_mappings.issubset(set(nihohae_mappings.get("values", []))):
        raise SystemExit("Nihohae recipe-mapping tag is incomplete")

    pachyrhinosaurus_recipe = load_json(
        root, "data/unusual_prehistory/recipes/transmogrification/pachyrhinosaurus_egg.json"
    )
    if pachyrhinosaurus_recipe.get("type") != "unusual_prehistory:transmogrification":
        raise SystemExit("Pachyrhinosaurus recipe type mismatch")
    if pachyrhinosaurus_recipe.get("input") != {"item": "unusual_prehistory:nose_bump_fossil"}:
        raise SystemExit("Pachyrhinosaurus recipe input mismatch")
    if pachyrhinosaurus_recipe.get("output") != {"item": "unusual_prehistory:pachyrhinosaurus_egg"}:
        raise SystemExit("Pachyrhinosaurus recipe output mismatch")
    if int(pachyrhinosaurus_recipe.get("processing_time", -1)) != 2400:
        raise SystemExit("Pachyrhinosaurus recipe processing_time must be 2400")
    if abs(float(pachyrhinosaurus_recipe.get("experience", 0.0)) - 1.0) > 1.0e-6:
        raise SystemExit("Pachyrhinosaurus recipe experience must be 1.0")

    mesozoic_eggs = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_eggs.json")
    if "unusual_prehistory:pachyrhinosaurus_egg" not in mesozoic_eggs.get("values", []):
        raise SystemExit("Pachyrhinosaurus egg is missing from mesozoic_eggs")
    mesozoic_fossils = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_fossils.json")
    if "unusual_prehistory:nose_bump_fossil" not in mesozoic_fossils.get("values", []):
        raise SystemExit("Nose Bump Fossil is missing from mesozoic_fossils")
    pachyrhinosaurus_mappings = load_json(
        root, "data/unusual_prehistory/tags/items/recipe_mappings/pachyrhinosaurus.json"
    )
    expected_pachyrhinosaurus_mappings = {
        "unusual_prehistory:pachyrhinosaurus_spawn_egg",
        "unusual_prehistory:nose_bump_fossil",
        "unusual_prehistory:pachyrhinosaurus_egg",
    }
    if not expected_pachyrhinosaurus_mappings.issubset(
        set(pachyrhinosaurus_mappings.get("values", []))
    ):
        raise SystemExit("Pachyrhinosaurus recipe-mapping tag is incomplete")

    pachyrhinosaurus_loot = load_json(
        root, "data/unusual_prehistory/loot_tables/blocks/pachyrhinosaurus_egg.json"
    )
    loot_entries = pachyrhinosaurus_loot.get("pools", [{}])[0].get("entries", [])
    if not any(entry.get("name") == "unusual_prehistory:pachyrhinosaurus_egg" for entry in loot_entries):
        raise SystemExit("Pachyrhinosaurus egg block loot table does not drop its own item")

    pachyrhinosaurus_advancement = load_json(
        root, "data/unusual_prehistory/advancements/revive_pachyrhinosaurus.json"
    )
    if pachyrhinosaurus_advancement.get("parent") != "unusual_prehistory:revive_ulughbegsaurus":
        raise SystemExit("Pachyrhinosaurus revival advancement parent mismatch")
    if "revive_pachyrhinosaurus" not in pachyrhinosaurus_advancement.get("criteria", {}):
        raise SystemExit("Pachyrhinosaurus revival advancement criterion is missing")

    language = load_json(root, "assets/unusual_prehistory/lang/en_us.json")
    if language.get("item.unusual_prehistory.nose_bump_fossil") != "Nose Bump Fossil":
        raise SystemExit("Nose Bump Fossil translation mismatch")
    if language.get("advancement.unusual_prehistory.revive_pachyrhinosaurus") != "Nose First!":
        raise SystemExit("Pachyrhinosaurus revival advancement translation mismatch")

    print(f"Verified {len(animal_recipe_experience)} donor-matched animal recipe XP values, including Anurognathus and Nihohae.")
    print("Verified Anurognathus and Lorrainosaurus recipes, unlocks, tags, translations and sound events.")
    print(f"Verified {len(json_files)} generated JSON files.")
    print("Verified Onchopristis advancement parent.")
    print("Verified Stethacanthus, Praepusa and Coelacanthus avoidance tags.")
    print("Verified gastric_brooding_frog_step sound set and pitch.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())