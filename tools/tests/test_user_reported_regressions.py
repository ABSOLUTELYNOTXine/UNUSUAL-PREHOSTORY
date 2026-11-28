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
RELIC = ROOT / "src/main/java/com/barlinc/unusual_prehistory/items/RelicItem.java"
VARIANTS = ROOT / "src/main/resources/data/unusual_prehistory/unusual_prehistory/mob_variant"
TEXTURES = ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob"


class UserReportedRegressionsTest(unittest.TestCase):
    def test_coelophysis_attack_uses_run_pose_as_base_before_tail_only_whip(self):
        model = MODEL.read_text(encoding="utf-8")
        attack_branch = model.index("if (entity.getAttackState() != 0)")
        run_base = model.index("this.animateWalk(CoelophysisAnimations.RUN, ageInTicks, 1.0F, 1.0F, 2.5F);")
        first_tail_layer = model.index("this.animateSmooth(entity.attack1AnimationState")
        second_tail_layer = model.index("this.animateSmooth(entity.attack2AnimationState")
        self.assertLess(attack_branch, run_base)
        self.assertLess(run_base, first_tail_layer)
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

    def test_hesperornis_ground_wander_turning_is_smoothed_without_changing_swimming(self):
        source = HESPERORNIS.read_text(encoding="utf-8")
        self.assertIn("LAND_TURN_MAX_YAW_CHANGE = 10.0F", source)
        self.assertIn("new AmphibiousWanderGoal(this, 1.0D)", source)
        self.assertIn("new PrehistoricMoveControl(this, LAND_TURN_MAX_YAW_CHANGE)", source)
        self.assertIn("new PrehistoricLookControl(this)", source)
        self.assertNotIn("new PrehistoricMoveControl(this);", source)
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

    def test_footprint_has_common_rarity_and_custom_display_name(self):
        relic = RELIC.read_text(encoding="utf-8")
        language = LANGUAGE.read_text(encoding="utf-8")
        self.assertIn("rarity(Rarity.COMMON)", relic)
        self.assertNotIn("rarity(Rarity.RARE)", relic)
        self.assertIn('itemPath.equals("fossilized_footprint")', language)
        self.assertIn('"Footprint Fossil"', language)
        self.assertNotIn("fossilized_footprint.desc", language)

        generated = json.loads((ROOT / "src/generated/resources/assets/unusual_prehistory/lang/en_us.json").read_text(encoding="utf-8"))
        self.assertNotIn("item.unusual_prehistory.fossilized_footprint.desc", generated)


if __name__ == "__main__":
    unittest.main()
