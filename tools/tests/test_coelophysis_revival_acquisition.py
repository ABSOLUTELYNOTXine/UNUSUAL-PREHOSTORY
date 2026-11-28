import struct
import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
ITEMS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java"
ENTITIES = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java"
CLIENT_EVENTS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java"
RECIPES = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2RecipeProvider.java"
TAGS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java"
ITEM_MODELS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemModelProvider.java"
CREATIVE_TAB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java"
ASSETS = ROOT / "src/main/resources/assets/unusual_prehistory/textures/item"


class CoelophysisRevivalAcquisitionTest(unittest.TestCase):
    def test_fossil_and_throwable_egg_items_are_registered(self):
        items = ITEMS.read_text(encoding="utf-8")
        self.assertIn('LONG_FOSSIL = registerFossilItem("long")', items)
        self.assertIn(
            'COELOPHYSIS_EGG = registerEggItem("coelophysis", UP2Entities.COELOPHYSIS_EGG)',
            items,
        )

    def test_throwable_projectile_is_bound_to_coelophysis_and_its_egg_item(self):
        entities = ENTITIES.read_text(encoding="utf-8")
        self.assertIn('COELOPHYSIS_EGG = registerEntity("coelophysis_egg"', entities)
        self.assertIn(
            "new ThrowableEgg(entityType, level, UP2Items.COELOPHYSIS_EGG, UP2Entities.COELOPHYSIS::get)",
            entities,
        )
        client = CLIENT_EVENTS.read_text(encoding="utf-8")
        self.assertIn(
            "event.registerEntityRenderer(UP2Entities.COELOPHYSIS_EGG.get(), ThrownItemRenderer::new)",
            client,
        )

    def test_transmogrifier_converts_long_fossil_into_coelophysis_egg(self):
        recipes = RECIPES.read_text(encoding="utf-8")
        self.assertIn(
            "transmogrification(consumer, UP2Items.LONG_FOSSIL.get(), UP2Items.COELOPHYSIS_EGG.get(), 1.0F, 1200)",
            recipes,
        )

    def test_items_are_in_mesozoic_tags_recipe_mapping_and_creative_tab(self):
        tags = TAGS.read_text(encoding="utf-8")
        self.assertIn("LONG_FOSSIL.get()", tags.split("UP2ItemTags.MESOZOIC_FOSSILS", 1)[1].split("UP2ItemTags.CENOZOIC_FOSSILS", 1)[0])
        self.assertIn("COELOPHYSIS_EGG.get()", tags.split("UP2ItemTags.MESOZOIC_EGGS", 1)[1].split("UP2ItemTags.CENOZOIC_EGGS", 1)[0])
        mapping = tags.split("UP2ItemTags.COELOPHYSIS_RECIPE_MAPPINGS", 1)[1].split(";", 1)[0]
        self.assertIn("COELOPHYSIS_SPAWN_EGG.get()", mapping)
        self.assertIn("LONG_FOSSIL.get()", mapping)
        self.assertIn("COELOPHYSIS_EGG.get()", mapping)

        tab = CREATIVE_TAB.read_text(encoding="utf-8")
        self.assertIn("output.accept(LONG_FOSSIL.get())", tab)
        self.assertIn("output.accept(COELOPHYSIS_EGG.get())", tab)

        models = ITEM_MODELS.read_text(encoding="utf-8")
        self.assertIn("this.item(LONG_FOSSIL)", models)
        self.assertIn("this.item(COELOPHYSIS_EGG)", models)

    def test_developer_art_is_preserved_as_16_by_16_png(self):
        for filename in ("long_fossil.png", "coelophysis_egg.png"):
            path = ASSETS / filename
            self.assertTrue(path.is_file(), filename)
            with path.open("rb") as stream:
                header = stream.read(24)
            self.assertEqual(header[:8], b"\x89PNG\r\n\x1a\n")
            self.assertEqual(struct.unpack(">II", header[16:24]), (16, 16), filename)


if __name__ == "__main__":
    unittest.main()
