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
        "austroraptor_egg": 1.0,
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

    austroraptor_recipe_id = "unusual_prehistory:transmogrification/austroraptor_egg"
    austroraptor_recipe = load_json(
        root, "data/unusual_prehistory/recipes/transmogrification/austroraptor_egg.json"
    )
    if austroraptor_recipe.get("type") != "unusual_prehistory:transmogrification":
        raise SystemExit("Austroraptor recipe type mismatch")
    if austroraptor_recipe.get("input") != {"item": "unusual_prehistory:gracile_fossil"}:
        raise SystemExit("Austroraptor recipe input mismatch")
    if austroraptor_recipe.get("output") != {"item": "unusual_prehistory:austroraptor_egg"}:
        raise SystemExit("Austroraptor recipe output mismatch")
    if int(austroraptor_recipe.get("processing_time", -1)) != 1200:
        raise SystemExit("Austroraptor recipe processing_time must be 1200")
    if abs(float(austroraptor_recipe.get("experience", 0.0)) - 1.0) > 1.0e-6:
        raise SystemExit("Austroraptor recipe experience must be 1.0")

    austroraptor_unlock = load_json(
        root, "data/unusual_prehistory/advancements/recipes/transmogrification/austroraptor_egg.json"
    )
    austroraptor_criteria = austroraptor_unlock.get("criteria", {})
    if set(austroraptor_criteria) != {"has_gracile_fossil", "has_the_recipe"}:
        raise SystemExit(f"Austroraptor recipe-unlock criteria mismatch: {sorted(austroraptor_criteria)}")
    gracile_conditions = austroraptor_criteria["has_gracile_fossil"].get("conditions", {}).get("items", [])
    if not gracile_conditions or gracile_conditions[0].get("items") != ["unusual_prehistory:gracile_fossil"]:
        raise SystemExit("Austroraptor recipe-unlock fossil condition mismatch")
    austroraptor_recipe_condition = austroraptor_criteria["has_the_recipe"].get("conditions", {}).get("recipe")
    if austroraptor_recipe_condition != austroraptor_recipe_id:
        raise SystemExit(f"Austroraptor recipe-unlock recipe mismatch: {austroraptor_recipe_condition!r}")
    if austroraptor_unlock.get("requirements") != [["has_the_recipe", "has_gracile_fossil"]]:
        raise SystemExit("Austroraptor recipe-unlock requirements mismatch")
    if austroraptor_unlock.get("rewards", {}).get("recipes") != [austroraptor_recipe_id]:
        raise SystemExit("Austroraptor recipe-unlock reward mismatch")

    austroraptor_mob_tag = load_json(
        root, "data/unusual_prehistory/tags/entity_types/mesozoic_mobs.json"
    )
    if "unusual_prehistory:austroraptor" not in austroraptor_mob_tag.get("values", []):
        raise SystemExit("Austroraptor is missing from mesozoic_mobs")

    austroraptor_eggs = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_eggs.json")
    if "unusual_prehistory:austroraptor_egg" not in austroraptor_eggs.get("values", []):
        raise SystemExit("Austroraptor Egg is missing from mesozoic_eggs")

    mesozoic_fossils = load_json(root, "data/unusual_prehistory/tags/items/mesozoic_fossils.json")
    if "unusual_prehistory:gracile_fossil" not in mesozoic_fossils.get("values", []):
        raise SystemExit("Gracile Fossil is missing from mesozoic_fossils")

    austroraptor_mappings = load_json(
        root, "data/unusual_prehistory/tags/items/recipe_mappings/austroraptor.json"
    )
    expected_austroraptor_mappings = {
        "unusual_prehistory:austroraptor_spawn_egg",
        "unusual_prehistory:gracile_fossil",
        "unusual_prehistory:austroraptor_egg",
    }
    if not expected_austroraptor_mappings.issubset(set(austroraptor_mappings.get("values", []))):
        raise SystemExit("Austroraptor recipe-mapping tag is incomplete")

    austroraptor_sounds = load_json(root, "assets/unusual_prehistory/sounds.json")
    for sound_id in (
        "austroraptor_hurt",
        "austroraptor_death",
        "austroraptor_idle",
        "austroraptor_hiss",
        "austroraptor_attack",
        "austroraptor_scream",
    ):
        if not isinstance(austroraptor_sounds.get(sound_id), dict):
            raise SystemExit(f"sounds.json is missing {sound_id}")

    language = load_json(root, "assets/unusual_prehistory/lang/en_us.json")
    expected_austroraptor_translations = {
        "entity.unusual_prehistory.austroraptor": "Austroraptor",
        "entity.unusual_prehistory.austroraptor_egg": "Austroraptor Egg",
        "item.unusual_prehistory.austroraptor_egg": "Austroraptor Egg",
        "item.unusual_prehistory.austroraptor_spawn_egg": "Austroraptor Spawn Egg",
        "item.unusual_prehistory.gracile_fossil": "Gracile Fossil",
        "subtitles.austroraptor_attack": "Austroraptor attacks",
        "subtitles.austroraptor_death": "Austroraptor dies",
        "subtitles.austroraptor_hiss": "Austroraptor hisses",
        "subtitles.austroraptor_hurt": "Austroraptor hurts",
        "subtitles.austroraptor_idle": "Austroraptor chirps",
        "subtitles.austroraptor_scream": "Austroraptor screams",
    }
    for key, expected_value in expected_austroraptor_translations.items():
        if language.get(key) != expected_value:
            raise SystemExit(
                f"Austroraptor language key mismatch for {key}: "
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

    print(f"Verified {len(animal_recipe_experience)} donor-matched animal recipe XP values, including Austroraptor and Nihohae.")
    print("Verified Austroraptor and Lorrainosaurus recipes, unlocks, tags, translations and sound events.")
    print(f"Verified {len(json_files)} generated JSON files.")
    print("Verified Onchopristis advancement parent.")
    print("Verified Stethacanthus, Praepusa and Coelacanthus avoidance tags.")
    print("Verified gastric_brooding_frog_step sound set and pitch.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())