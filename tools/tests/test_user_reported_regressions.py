import json
import re
import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/CoelophysisModel.java"
HESPERORNIS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Hesperornis.java"
ANIMATIONS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/animations/entity/mob/mesozoic/CoelophysisAnimations.java"
ENTITIES = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java"
ITEMS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java"
CLIENT_EVENTS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java"
LANGUAGE = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2LanguageProvider.java"
VARIANTS = ROOT / "src/main/resources/data/unusual_prehistory/unusual_prehistory/mob_variant"
TEXTURES = ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob"


class UserReportedRegressionsTest(unittest.TestCase):
    def test_coelophysis_keeps_running_locomotion_under_tail_whip(self):
        model = MODEL.read_text(encoding="utf-8")
        entity = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Coelophysis.java").read_text(encoding="utf-8")
        locomotion = model.split("if (entity.isRunning())", 1)[1].split(
            "this.animateIdleSmooth", 1
        )[0]
        self.assertIn("CoelophysisAnimations.RUN", locomotion)
        self.assertIn("CoelophysisAnimations.WALK", locomotion)
        self.assertNotIn("getAttackState()", locomotion)
        self.assertIn(
            "this.animateIdleSmooth(entity.idleAnimationState, CoelophysisAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 2.5F)",
            model,
        )
        self.assertIn("idleAnimationState.animateWhen(!this.isEepy() && !this.isRunning()", entity)
        idle_layer = model.index("this.animateIdleSmooth(entity.idleAnimationState, CoelophysisAnimations.IDLE")
        first_tail_layer = model.index("this.animateSmooth(entity.attack1AnimationState")
        second_tail_layer = model.index("this.animateSmooth(entity.attack2AnimationState")
        self.assertLess(idle_layer, first_tail_layer)
        self.assertLess(first_tail_layer, second_tail_layer)

        animations = ANIMATIONS.read_text(encoding="utf-8")
        clips = (
            animations.split("public static final AnimationDefinition TAIL_WHIP_BLEND1", 1)[1].split(
                "public static final AnimationDefinition TAIL_WHIP_BLEND2", 1
            )[0],
            animations.split("public static final AnimationDefinition TAIL_WHIP_BLEND2", 1)[1],
        )
        for clip_source in clips:
            bones = set(re.findall(r'addAnimation\("([^"]+)"', clip_source))
            self.assertEqual(bones, {"tail1", "tail2", "tail3"})

    def test_hesperornis_land_wander_uses_the_standard_turn_controller(self):
        source = HESPERORNIS.read_text(encoding="utf-8")
        self.assertIn("new AmphibiousWanderGoal(this, 1.0D)", source)
        self.assertIn("new PrehistoricMoveControl(this, 35.0F)", source)
        self.assertNotIn("LAND_TURN_MAX_YAW_CHANGE", source)
        self.assertNotIn("new PrehistoricMoveControl(this)", source)
        self.assertNotIn("new PrehistoricMoveControl(this, 10.0F)", source)
        self.assertIn("new PrehistoricLookControl(this)", source)
        self.assertIn("new PrehistoricSwimmingMoveControl(this, 85, 10, 0.4F)", source)

    def test_hesperornis_egg_uses_talpanas_throwable_item_entity_and_renderer_path(self):
        items = ITEMS.read_text(encoding="utf-8")
        entities = ENTITIES.read_text(encoding="utf-8")
        client_events = CLIENT_EVENTS.read_text(encoding="utf-8")
        self.assertIn(
            'HESPERORNIS_EGG = registerEggItem("hesperornis", UP2Entities.HESPERORNIS_EGG)',
            items,
        )
        self.assertIn(
            'HESPERORNIS_EGG = registerEntity("hesperornis_egg", (entityType, level) -> new ThrowableEgg(',
            entities,
        )
        self.assertIn("UP2Items.HESPERORNIS_EGG, UP2Entities.HESPERORNIS::get", entities)
        self.assertIn(
            "event.registerEntityRenderer(UP2Entities.HESPERORNIS_EGG.get(), ThrownItemRenderer::new)",
            client_events,
        )
        self.assertIn(
            "new ThrowableEggItem(new Item.Properties().stacksTo(16), entityType)",
            items,
        )

    def test_ammonite_and_hesperornis_have_complete_data_driven_variant_resources(self):
        expected = {
            "ammonite": {
                "ammonite": ("hoplites", "hoplites"),
                "crioceratites": ("crioceratites", "crioceratites"),
                "nostoceras": ("nostoceras", "nostoceras"),
                "pinacoceras": ("pinacoceras", "pinacoceras"),
                "tropites": ("tropites", "tropites"),
            },
            "hesperornis": {
                "hesperornis": ("hesperornis_orange", None),
                "red": ("hesperornis_red", None),
            },
        }
        for mob, variants in expected.items():
            mob_dir = VARIANTS / mob
            self.assertTrue(mob_dir.is_dir(), mob)
            self.assertEqual({path.stem for path in mob_dir.glob("*.json")}, set(variants))
            for variant_id, (texture_name, model_key) in variants.items():
                with self.subTest(mob=mob, variant=variant_id):
                    data = json.loads((mob_dir / f"{variant_id}.json").read_text(encoding="utf-8"))
                    self.assertEqual(
                        data["texture"],
                        f"unusual_prehistory:entity/mob/{mob}/{texture_name}",
                    )
                    self.assertTrue((TEXTURES / mob / f"{texture_name}.png").is_file())
                    self.assertEqual(data.get("model_key"), model_key)
                    self.assertEqual(data.get("weight", 1), 1)
                    self.assertNotIn("biomes", data)
                    self.assertNotIn("time", data)
                    self.assertNotIn("weather", data)

    def test_footprint_fossil_uses_new_id_plain_item_and_has_no_age_tooltip(self):
        items = ITEMS.read_text(encoding="utf-8")
        language = LANGUAGE.read_text(encoding="utf-8")
        model_provider = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemModelProvider.java").read_text(encoding="utf-8")
        mod = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2.java").read_text(encoding="utf-8")
        self.assertIn('FOOTPRINT_FOSSIL = registerItem("footprint_fossil", () -> new Item(new Item.Properties()))', items)
        tab = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java").read_text(encoding="utf-8")
        self.assertIn("output.accept(FOOTPRINT_FOSSIL.get())", tab)
        self.assertNotIn("FOSSILIZED_FOOTPRINT", tab)
        self.assertNotIn("FOSSILIZED_FOOTPRINT", items)
        self.assertNotIn("RelicItem", items)
        self.assertIn('itemPath.equals("footprint_fossil")', language)
        self.assertIn('this.generated("footprint_fossil", modLoc("item/fossilized_footprint"))', model_provider)
        self.assertIn('mapping.getKey().equals(new ResourceLocation(MOD_ID, "fossilized_footprint"))', mod)
        self.assertIn("mapping.remap(UP2Items.FOOTPRINT_FOSSIL.get())", mod)

        generated = json.loads((ROOT / "src/generated/resources/assets/unusual_prehistory/lang/en_us.json").read_text(encoding="utf-8"))
        self.assertEqual(generated["item.unusual_prehistory.footprint_fossil"], "Footprint Fossil")
        self.assertNotIn("item.unusual_prehistory.fossilized_footprint", generated)
        self.assertFalse(any(key.endswith(".desc") and "footprint_fossil" in key for key in generated))
        model = json.loads((ROOT / "src/generated/resources/assets/unusual_prehistory/models/item/footprint_fossil.json").read_text(encoding="utf-8"))
        self.assertEqual(model["textures"]["layer0"], "unusual_prehistory:item/fossilized_footprint")


if __name__ == "__main__":
    unittest.main()
