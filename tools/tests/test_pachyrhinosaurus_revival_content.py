from __future__ import annotations

import hashlib
import json
import struct
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ASSETS = ROOT / "src/main/resources/assets/unusual_prehistory"


class PachyrhinosaurusRevivalContentTests(unittest.TestCase):
    def read(self, relative: str) -> str:
        return (ROOT / relative).read_text(encoding="utf-8")

    def test_fossil_and_incubating_egg_are_registered(self):
        items = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java")
        blocks = self.read("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Blocks.java")
        self.assertIn('NOSE_BUMP_FOSSIL = registerFossilItem("nose_bump")', items)
        self.assertIn('PACHYRHINOSAURUS_EGG = registerEggBlock("pachyrhinosaurus_egg"', blocks)
        self.assertIn("UP2Entities.PACHYRHINOSAURUS::get", blocks)
        self.assertIn("UP2BlockProperties.EGG", blocks)
        self.assertIn("10, 10, false", blocks)

    def test_recipe_tags_and_advancement_are_connected(self):
        recipes = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2RecipeProvider.java")
        tags = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java")
        advancements = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2AdvancementProvider.java")
        self.assertIn("NOSE_BUMP_FOSSIL.get(), PACHYRHINOSAURUS_EGG.get().asItem(), 1.0F, 2400", recipes)
        self.assertIn("UP2Blocks.PACHYRHINOSAURUS_EGG.get().asItem()", tags)
        self.assertIn("NOSE_BUMP_FOSSIL.get()", tags)
        self.assertIn('reviveMobAdvancement("revive_pachyrhinosaurus"', advancements)

    def test_block_has_loot_model_stages_and_cutout_rendering(self):
        loot = self.read("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2BlockLootTableProvider.java")
        client = self.read("src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java")
        state = json.loads((ASSETS / "blockstates/pachyrhinosaurus_egg.json").read_text(encoding="utf-8"))
        self.assertIn("PACHYRHINOSAURUS_EGG.get()", loot)
        self.assertIn("RenderType.cutout()", client)
        self.assertEqual(set(state["variants"]), {"hatch=0", "hatch=1", "hatch=2"})
        for stage in ("", "_cracked", "_very_cracked"):
            model = json.loads((ASSETS / f"models/block/pachyrhinosaurus_egg{stage}.json").read_text(encoding="utf-8"))
            self.assertEqual(model["textures"]["egg"], f"unusual_prehistory:block/pachyrhinosaurus_egg{stage}")
            self.assertTrue((ASSETS / f"textures/block/pachyrhinosaurus_egg{stage}.png").is_file())

    def test_pachyrhinosaurus_egg_stage_textures_match_submitted_art(self):
        expected = {
            "pachyrhinosaurus_egg.png": (
                1019,
                "ce2fd22470b7e90fca97afe49f96566392fe9e817e3efc54e59ff5fad4080328",
            ),
            "pachyrhinosaurus_egg_cracked.png": (
                1184,
                "b3c3fd2f5326818168350002ef2ad2e196f881a0c0f4526e769ec907c42a0df5",
            ),
            "pachyrhinosaurus_egg_very_cracked.png": (
                1354,
                "a4452e7e0a72329b2020755e4c0cc72a2adc33f7a61ed4b150662a5194be2eba",
            ),
        }
        for filename, (expected_size, expected_sha256) in expected.items():
            with self.subTest(filename=filename):
                data = (ASSETS / "textures/block" / filename).read_bytes()
                self.assertEqual(len(data), expected_size)
                self.assertEqual(hashlib.sha256(data).hexdigest(), expected_sha256)
                self.assertEqual(data[:8], b"\\x89PNG\\r\\n\\x1a\\n")
                self.assertEqual(struct.unpack(">II", data[16:24]), (64, 64))

    def test_item_icon_assets_are_pinned_by_restore_helper(self):
        restore = self.read("tools/restore_pachyrhinosaurus_assets.py")
        self.assertIn('"textures/item/nose_bump_fossil.png"', restore)
        self.assertIn('"textures/item/pachyrhinosaurus_egg.png"', restore)
        self.assertIn("63843ee00f222992d581245e687b70aaeb766334", restore)
        self.assertIn("7925fea70502a33195d7fb6d516bb76e0646c6f3", restore)


if __name__ == "__main__":
    unittest.main()
