from __future__ import annotations

import hashlib
import json
import struct
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ASSETS = ROOT / "src/main/resources/assets/unusual_prehistory"


def git_blob_sha(data: bytes) -> str:
    header = f"blob {len(data)}".encode("ascii") + bytes((0,))
    return hashlib.sha1(header + data).hexdigest()


class AntarctopeltaRevivalContentTests(unittest.TestCase):
    def read(self, relative: str) -> str:
        return (ROOT / relative).read_text(encoding="utf-8")

    def test_snow_shovel_fossil_is_connected_to_a_placeable_egg(self):
        items = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java")
        blocks = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Blocks.java")
        recipes = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2RecipeProvider.java")
        tags = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java")
        block_entities = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2BlockEntities.java")

        self.assertIn('SNOW_SHOVEL_FOSSIL = registerFossilItem("snow_shovel")', items)
        self.assertIn('ANTARCTOPELTA_EGG = registerEggBlock("antarctopelta_egg"', blocks)
        self.assertIn("UP2Entities.ANTARCTOPELTA::get", blocks)
        self.assertIn("UP2BlockProperties.EGG", blocks)
        self.assertIn("new com.barlinc.unusual_prehistory.blocks.egg.EggBlock(", blocks)
        self.assertIn("8, 14, false", blocks)
        self.assertIn("UP2Blocks.EGG_BLOCKS.stream().map(Supplier::get).toArray(Block[]::new)", block_entities)
        self.assertIn("SNOW_SHOVEL_FOSSIL.get(), ANTARCTOPELTA_EGG.get().asItem(), 1.0F, 2400", recipes)
        self.assertIn("UP2Blocks.ANTARCTOPELTA_EGG.get().asItem()", tags)
        self.assertIn("ANTARCTOPELTA_RECIPE_MAPPINGS", tags)

    def test_inventory_item_uses_the_donor_icon_and_is_exposed(self):
        provider = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemModelProvider.java")
        tab = self.read("src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java")
        self.assertIn("this.item(UP2Blocks.ANTARCTOPELTA_EGG)", provider)
        self.assertIn("output.accept(UP2Blocks.ANTARCTOPELTA_EGG.get())", tab)
        self.assertTrue((ASSETS / "textures/item/antarctopelta_egg.png").is_file())

    def test_block_has_three_hatch_models_cutout_and_loot(self):
        client = self.read("src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java")
        loot = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2BlockLootTableProvider.java")
        advancements = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2AdvancementProvider.java")
        language = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2LanguageProvider.java")
        state = json.loads((ASSETS / "blockstates/antarctopelta_egg.json").read_text(encoding="utf-8"))
        self.assertIn("ANTARCTOPELTA_EGG.get()", client)
        self.assertIn("RenderType.cutout()", client)
        self.assertIn("ANTARCTOPELTA_EGG.get()", loot)
        self.assertIn('reviveMobAdvancement("revive_antarctopelta"', advancements)
        self.assertIn('translateAdvancement("revive_antarctopelta", "Snow Plow", "Revive an Antarctopelta")', language)
        self.assertEqual(set(state["variants"]), {"hatch=0", "hatch=1", "hatch=2"})
        for stage in ("", "_cracked", "_very_cracked"):
            model = json.loads((ASSETS / f"models/block/antarctopelta_egg{stage}.json").read_text(encoding="utf-8"))
            self.assertEqual(model["texture_size"], [32, 32])
            self.assertEqual(model["elements"][0]["from"], [4, 0, 4])
            self.assertEqual(model["elements"][0]["to"], [12, 14, 12])
            for face in ("north", "east", "south", "west"):
                self.assertEqual(model["elements"][0]["faces"][face]["uv"], {
                    "north": [4, 4, 8, 11.0],
                    "east": [0, 4, 4, 11.0],
                    "south": [12, 4, 16, 11.0],
                    "west": [8, 4, 12, 11.0],
                }[face])
            self.assertEqual(model["elements"][0]["faces"]["up"]["uv"], [8, 4, 4, 0])
            self.assertEqual(model["elements"][0]["faces"]["down"]["uv"], [12, 0, 8, 4])
            self.assertEqual(model["textures"]["egg"], f"unusual_prehistory:block/antarctopelta_egg{stage}")
            self.assertEqual(model["textures"]["particle"], "unusual_prehistory:block/antarctopelta_egg_particle")
            self.assertTrue((ASSETS / f"textures/block/antarctopelta_egg{stage}.png").is_file())

    def test_all_five_textures_are_byte_identical_to_the_pinned_donor(self):
        expected = {
            "textures/block/antarctopelta_egg.png": (474, "d446673cec1e229e5cbac23c696acc637d5fc1a3", (32, 32)),
            "textures/block/antarctopelta_egg_cracked.png": (590, "ef0efe24f5745f475435d734cdfb4851a7c10582", (32, 32)),
            "textures/block/antarctopelta_egg_very_cracked.png": (658, "81a47ec6056d53241ce3255b7132c26bf9f90ae3", (32, 32)),
            "textures/block/antarctopelta_egg_particle.png": (339, "4f1748df487981fc932e8d3f2b552100a57c34b1", (16, 16)),
            "textures/item/antarctopelta_egg.png": (529, "ee0ac6f885c0ae051bf56f63543aed4c9567286b", (16, 16)),
        }
        for relative, (expected_size, expected_blob, dimensions) in expected.items():
            with self.subTest(path=relative):
                data = (ASSETS / relative).read_bytes()
                self.assertEqual(len(data), expected_size)
                self.assertEqual(git_blob_sha(data), expected_blob)
                self.assertEqual(data[:8], b"\x89PNG\r\n\x1a\n")
                self.assertEqual(struct.unpack(">II", data[16:24]), dimensions)



    def test_antarctopelta_sounds_match_the_donor_content(self):
        sound_events = json.loads(
            (ROOT / "src/generated/resources/assets/unusual_prehistory/sounds.json").read_text(encoding="utf-8")
        )
        expected = {
            "antarctopelta_death": {
                "sounds": ["unusual_prehistory:entity/mob/antarctopelta/death1"],
                "subtitle": "subtitles.antarctopelta_death",
            },
            "antarctopelta_hurt": {
                "sounds": ["unusual_prehistory:entity/mob/antarctopelta/hurt1"],
                "subtitle": "subtitles.antarctopelta_hurt",
            },
            "antarctopelta_idle": {
                "sounds": [
                    "unusual_prehistory:entity/mob/antarctopelta/idle1",
                    "unusual_prehistory:entity/mob/antarctopelta/idle2",
                    "unusual_prehistory:entity/mob/antarctopelta/idle3",
                ],
                "subtitle": "subtitles.antarctopelta_idle",
            },
            "antarctopelta_step": {
                "sounds": [
                    {"name": f"mob/pig/step{index}", "pitch": 0.86}
                    for index in range(1, 6)
                ],
                "subtitle": "subtitles.antarctopelta_step",
            },
        }
        for event, definition in expected.items():
            with self.subTest(event=event):
                self.assertEqual(sound_events[event], definition)

        expected_files = {
            "death1.ogg": "04d25cf8931f538f788dc7a3d9a23964c1258305",
            "hurt1.ogg": "da857609af216daa1a2be7f5cb96ec6caff7ea94",
            "idle1.ogg": "ed8dcd9cba135ba3945ce3f24caf425cb40bc29c",
            "idle2.ogg": "a864ef7364e71091bd4f2f0ce76b86ae309a9c94",
            "idle3.ogg": "7474732f77af4ea0bc26a4d6d42a41c97b7222cf",
        }
        sound_directory = ASSETS / "sounds/entity/mob/antarctopelta"
        for filename, expected_blob in expected_files.items():
            with self.subTest(filename=filename):
                self.assertEqual(git_blob_sha((sound_directory / filename).read_bytes()), expected_blob)

        registry = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2SoundEvents.java")
        entity = self.read("src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Antarctopelta.java")
        for event in ("HURT", "DEATH", "IDLE", "STEP"):
            self.assertIn(f"ANTARCTOPELTA_{event} = registerSoundEvent", registry)
        self.assertIn("getAmbientSound()", entity)
        self.assertIn("getHurtSound(", entity)
        self.assertIn("getDeathSound()", entity)
        self.assertIn("playStepSound(", entity)

if __name__ == "__main__":
    unittest.main()
