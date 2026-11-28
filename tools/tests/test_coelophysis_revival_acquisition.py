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


class CoelophysisAcquisitionScopeTest(unittest.TestCase):
    def test_coelophysis_and_spawn_egg_remain_registered(self):
        items = ITEMS.read_text(encoding="utf-8")
        self.assertIn(
            'COELOPHYSIS_SPAWN_EGG = registerSpawnEggItem("coelophysis", UP2Entities.COELOPHYSIS',
            items,
        )
        self.assertNotIn("LONG_FOSSIL", items)
        self.assertNotIn("COELOPHYSIS_EGG", items)

        entities = ENTITIES.read_text(encoding="utf-8")
        self.assertIn('COELOPHYSIS = registerLivingEntity("coelophysis"', entities)
        self.assertNotIn("COELOPHYSIS_EGG", entities)

    def test_no_fossil_to_throwable_egg_recipe_or_projectile_remains(self):
        recipes = RECIPES.read_text(encoding="utf-8")
        self.assertNotIn("LONG_FOSSIL", recipes)
        self.assertNotIn("COELOPHYSIS_EGG", recipes)

        client = CLIENT_EVENTS.read_text(encoding="utf-8")
        self.assertNotIn("COELOPHYSIS_EGG", client)
        self.assertIn("UP2Entities.COELOPHYSIS.get(), CoelophysisRenderer::new", client)

    def test_only_spawn_egg_remains_in_coelophysis_content_mapping(self):
        tags = TAGS.read_text(encoding="utf-8")
        mapping_line = next(
            line for line in tags.splitlines()
            if "UP2ItemTags.COELOPHYSIS_RECIPE_MAPPINGS" in line
        )
        self.assertIn(".add(COELOPHYSIS_SPAWN_EGG.get());", mapping_line)
        self.assertNotIn("LONG_FOSSIL", tags)
        self.assertNotIn("COELOPHYSIS_EGG", tags)

        tab = CREATIVE_TAB.read_text(encoding="utf-8")
        self.assertIn("output.accept(COELOPHYSIS_SPAWN_EGG.get())", tab)
        self.assertNotIn("LONG_FOSSIL", tab)
        self.assertNotIn("COELOPHYSIS_EGG", tab)

        models = ITEM_MODELS.read_text(encoding="utf-8")
        self.assertNotIn("LONG_FOSSIL", models)
        self.assertNotIn("COELOPHYSIS_EGG", models)

    def test_discarded_developer_art_is_not_packaged_as_item_art(self):
        self.assertFalse((ASSETS / "long_fossil.png").exists())
        self.assertFalse((ASSETS / "coelophysis_egg.png").exists())


if __name__ == "__main__":
    unittest.main()
