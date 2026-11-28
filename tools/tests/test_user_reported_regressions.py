import json
import re
import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/CoelophysisModel.java"
COELOPHYSIS_GOAL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/goals/CoelophysisAttackGoal.java"
HESPERORNIS_MOVE = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/HesperornisLandMoveControl.java"
HESPERORNIS_LOOK = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/HesperornisLandLookControl.java"
HESPERORNIS_BODY = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/HesperornisBodyRotationControl.java"
PREHISTORIC_MOB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java"
HESPERORNIS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Hesperornis.java"
ANIMATIONS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/animations/entity/mob/mesozoic/CoelophysisAnimations.java"
ENTITIES = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java"
ITEMS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java"
CLIENT_EVENTS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java"
LANGUAGE = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2LanguageProvider.java"
VARIANTS = ROOT / "src/main/resources/data/unusual_prehistory/unusual_prehistory/mob_variant"
TEXTURES = ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob"


class UserReportedRegressionsTest(unittest.TestCase):
    def test_coelophysis_keeps_complete_pose_through_chase_attack_and_recovery(self):
        model = MODEL.read_text(encoding="utf-8")
        entity = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Coelophysis.java").read_text(encoding="utf-8")

        active_locomotion_branch = model.split(
            "if (entity.isRunning() || entity.getAttackState() != 0)", 1
        )[1].split("\n        } else {", 1)[0]
        self.assertIn("if (entity.isRunning())", active_locomotion_branch)
        self.assertIn("CoelophysisAnimations.RUN", active_locomotion_branch)
        self.assertIn("CoelophysisAnimations.WALK", active_locomotion_branch)

        locomotion_weight = "float locomotionWeight = limbSwing != 0.0F ? Mth.clamp(limbSwingAmount * 2.5F, 0.0F, 1.0F) : 0.0F;"
        idle_layer = "entity.idleAnimationState.animate(this, CoelophysisAnimations.IDLE, ageInTicks, 1.0F - locomotionWeight, 1.0F);"
        self.assertIn(locomotion_weight, active_locomotion_branch)
        self.assertIn(idle_layer, active_locomotion_branch)
        self.assertNotIn("animateIdleSmooth", active_locomotion_branch)
        self.assertLess(active_locomotion_branch.index("this.animateWalk("), active_locomotion_branch.index(idle_layer))

        normal_branch = model.split("\n        } else {", 1)[1].split(
            "this.animateSmooth(entity.attack1AnimationState", 1
        )[0]
        self.assertIn("CoelophysisAnimations.RUN", normal_branch)
        self.assertIn("CoelophysisAnimations.WALK", normal_branch)
        self.assertIn("partialTicks, limbSwingAmount, 2.5F", normal_branch)

        first_tail = model.index("this.animateSmooth(entity.attack1AnimationState")
        second_tail = model.index("this.animateSmooth(entity.attack2AnimationState")
        self.assertLess(model.index(idle_layer), first_tail)
        self.assertLess(first_tail, second_tail)

        self.assertIn("idleAnimationState.animateWhen(!this.isEepy(), tickCount)", entity)
        self.assertNotIn("(!this.isRunning() || this.getAttackState() != 0)", entity)

        animations = ANIMATIONS.read_text(encoding="utf-8")
        idle_clip = animations.split("public static final AnimationDefinition IDLE", 1)[1].split(
            "public static final AnimationDefinition WALK", 1
        )[0]
        idle_bones = set(re.findall(r'addAnimation\("([^"]+)"', idle_clip))
        self.assertTrue(
            {"head", "neck", "arm_left", "arm_right", "body_upper", "leg_left1", "leg_right1"}.issubset(idle_bones)
        )

        clips = (
            animations.split("public static final AnimationDefinition TAIL_WHIP_BLEND1", 1)[1].split(
                "public static final AnimationDefinition TAIL_WHIP_BLEND2", 1
            )[0],
            animations.split("public static final AnimationDefinition TAIL_WHIP_BLEND2", 1)[1],
        )
        for clip_source in clips:
            bones = set(re.findall(r'addAnimation\("([^"]+)"', clip_source))
            self.assertEqual(bones, {"tail1", "tail2", "tail3"})

    def test_hesperornis_restores_original_land_controllers(self):
        source = HESPERORNIS.read_text(encoding="utf-8")
        self.assertIn("new AmphibiousWanderGoal(this, 1.0D)", source)
        self.assertIn("new PrehistoricMoveControl(this)", source)
        self.assertIn("new PrehistoricLookControl(this)", source)
        self.assertNotIn("HesperornisLandMoveControl", source)
        self.assertNotIn("HesperornisLandLookControl", source)
        self.assertFalse(HESPERORNIS_MOVE.exists())
        self.assertFalse(HESPERORNIS_LOOK.exists())

        self.assertIn("new PrehistoricSwimmingMoveControl(this, 85, 10, 0.4F)", source)
        self.assertIn("new PrehistoricSwimmingLookControl(this, 10)", source)

    def test_hesperornis_uses_donor_body_rotation_without_displacement_smoothing(self):
        source = HESPERORNIS.read_text(encoding="utf-8")
        base = PREHISTORIC_MOB.read_text(encoding="utf-8")
        body_control = HESPERORNIS_BODY.read_text(encoding="utf-8")

        self.assertIn("protected @NotNull BodyRotationControl createBodyControl()", source)
        self.assertIn("return new HesperornisBodyRotationControl(this)", source)
        self.assertIn(
            "class HesperornisBodyRotationControl extends BodyRotationControl",
            body_control,
        )
        self.assertIn("super(hesperornis)", body_control)
        self.assertIn("if (!hesperornis.refuseToLook())", body_control)
        self.assertIn("super.clientTick()", body_control)
        self.assertNotIn("SmoothBodyRotationControl", body_control)
        self.assertNotIn("Math.atan2", body_control)
        self.assertNotIn("entity.getX() - entity.xo", body_control)

        # Keep the shared controller unchanged for every other prehistoric mob.
        self.assertIn(
            "protected @NotNull BodyRotationControl createBodyControl()",
            base,
        )
        self.assertIn("return new PrehistoricBodyRotationControl(this)", base)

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
