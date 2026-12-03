from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import verify_model_texture_pairs as pairs


class ModelTexturePairTests(unittest.TestCase):
    def test_bananogmius_forge_pathfinding_type_is_normalized_to_historical_source(self):
        project_root = Path(__file__).resolve().parents[2]
        target = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Bananogmius.java").read_text(encoding="utf-8")
        normalized = pairs.normalize_bananogmius_entity_source(target)
        self.assertIn("import net.minecraft.world.level.pathfinder.PathType;", normalized)
        self.assertIn("PathType.WATER", normalized)
        self.assertNotIn("BlockPathTypes", normalized)
        self.assertNotIn("getStandingEyeHeight", normalized)

    def test_hesperornis_uses_shared_variant_spawn_selection_only_once(self):
        project_root = Path(__file__).resolve().parents[2]
        hesperornis = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Hesperornis.java").read_text(encoding="utf-8")
        prehistoric_mob = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java").read_text(encoding="utf-8")
        self.assertNotIn("finalizeSpawn(", hesperornis)
        shared_finalize = pairs.extract_braced_declaration(prehistoric_mob, "finalizeSpawn(")
        self.assertIn("this.pickVariantForSpawn(level)", shared_finalize)
        self.assertIn("hasExplicitVariant", shared_finalize)

    def test_henodus_partial_tick_idle_calls_normalize_only_the_two_expected_adapters(self):
        target = """\
this.animateIdleSmooth(entity.idleAnimationState, HenodusAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 1.5F);
this.animateIdleSmooth(entity.swimIdleAnimationState, HenodusAnimations.SWIM_IDLE, ageInTicks, partialTicks, limbSwingAmount, 1.5F);
"""
        expected = """\
this.animateIdleSmooth(entity.idleAnimationState, HenodusAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount);
this.animateIdleSmooth(entity.swimIdleAnimationState, HenodusAnimations.SWIM_IDLE, ageInTicks, partialTicks, limbSwingAmount);
"""
        self.assertEqual(pairs.normalize_henodus_partial_tick_animation_helper(target, "HenodusModel"), expected)
        with self.assertRaises(AssertionError):
            pairs.normalize_henodus_partial_tick_animation_helper(target.replace("1.5F", "1.0F", 1), "HenodusModel")
        with self.assertRaises(AssertionError):
            pairs.normalize_henodus_partial_tick_animation_helper(target.replace("SWIM_IDLE", "IDLE", 1), "HenodusModel")

    def test_body_layer_whitespace_normalization(self):
        a = "public static LayerDefinition createBodyLayer(){return LayerDefinition.create(mesh,128,128);}"
        b = "public static LayerDefinition createBodyLayer() { return LayerDefinition.create(mesh, 128, 128); }"
        self.assertEqual(pairs.create_body_layer(a), pairs.create_body_layer(b))

    def test_partial_tick_animation_helper_is_normalized_only_at_expected_call_count(self):
        target = (
            "this.animateSmoothWithPartialTicks(state, animation, ageInTicks, partialTicks);\n" * 4
        )
        expected = "this.animateSmooth(state, animation, ageInTicks, partialTicks);\n" * 4
        self.assertEqual(pairs.normalize_partial_tick_animation_helper(target, 4, "Leedsichthys"), expected)
        with self.assertRaises(AssertionError):
            pairs.normalize_partial_tick_animation_helper(target, 3, "Leedsichthys")

    def test_body_layer_changed_uv_is_detected(self):
        a = "public static LayerDefinition createBodyLayer(){CubeListBuilder.create().texOffs(0,0).addBox(0,0,0,1,1,1);return LayerDefinition.create(mesh,16,16);}"
        b = "public static LayerDefinition createBodyLayer(){CubeListBuilder.create().texOffs(1,0).addBox(0,0,0,1,1,1);return LayerDefinition.create(mesh,16,16);}"
        self.assertNotEqual(pairs.create_body_layer(a), pairs.create_body_layer(b))

    def test_static_resource_literal_is_extracted(self):
        source = 'UnusualPrehistory2.modPrefix("textures/entity/mob/example.png")'
        self.assertEqual(pairs.resource_refs(source), ["textures/entity/mob/example.png"])

    def test_coelophysis_eepy_texture_is_selected_and_historical_renderer_is_normalized(self):
        import json
        project_root = Path(__file__).resolve().parents[2]
        renderer_path = project_root / "src/main/java/com/barlinc/unusual_prehistory/client/renderer/entity/mob/mesozoic/CoelophysisRenderer.java"
        renderer = renderer_path.read_text(encoding="utf-8")
        manifest = json.loads((project_root / "tools/model_texture_pair_manifest.json").read_text(encoding="utf-8"))
        entry = next(item for item in manifest["species"] if item["id"] == "coelophysis")

        self.assertEqual(
            pairs.validate_renderer(renderer, entry, "Coelophysis/target", "target_renderer_mode"),
            [entry["target_resource"], entry["sleep_resource"]],
        )
        normalized = pairs.normalize_coelophysis_renderer_source(renderer)
        self.assertIn('textures/entity/mob/coelophysis.png', normalized)
        self.assertIn('return TEXTURE;', normalized)
        self.assertNotIn('coelophysis_eepy.png', normalized)
        self.assertNotIn('entity.isEepy()', normalized)

    def test_coelophysis_combat_entity_extension_is_strictly_normalized_for_historical_parity(self):
        project_root = Path(__file__).resolve().parents[2]
        entity = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Coelophysis.java").read_text(encoding="utf-8")
        normalized = pairs.normalize_coelophysis_entity_source(entity)

        self.assertIn("Coelophysis.this.getTarget() == player", entity)
        self.assertIn("!Coelophysis.this.isOnFire()", entity)
        self.assertIn("!Coelophysis.this.isFreezing()", entity)
        self.assertIn("UP2EntityTags.DROMAEOSAURUS_TARGETS", normalized)
        self.assertIn("import com.barlinc.unusual_prehistory.tags.UP2EntityTags;", normalized)
        self.assertNotIn("CoelophysisAttackGoal", normalized)
        self.assertNotIn("HurtByTargetGoal", normalized)
        self.assertNotIn("Rabbit.class", normalized)
        self.assertNotIn("canRetaliateAgainst", normalized)
        self.assertNotIn("attack1AnimationState.animateWhen", normalized)

        changed_extension = entity.replace("new CoelophysisAttackGoal(this)", "new OtherGoal(this)", 1)
        with self.assertRaises(AssertionError):
            pairs.normalize_coelophysis_entity_source(changed_extension)

    def test_coelophysis_attack_state_model_adapter_normalizes_only_the_run_idle_split_and_tail_calls(self):
        project_root = Path(__file__).resolve().parents[2]
        model = (project_root / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/CoelophysisModel.java").read_text(encoding="utf-8")
        normalized = pairs.normalize_coelophysis_model_source(model)
        self.assertNotIn("TAIL_WHIP_BLEND1", normalized)
        self.assertNotIn("TAIL_WHIP_BLEND2", normalized)
        self.assertNotIn("getAttackState()", normalized)
        self.assertIn("CoelophysisAnimations.WALK", normalized)
        self.assertIn("partialTicks, limbSwingAmount, 2.5F", normalized)
        self.assertNotIn("net.minecraftforge.api.distmarker", normalized)
        self.assertIn("net.neoforged.api.distmarker", normalized)

        changed_chase_gate = model.replace(
            "entity.isRunning() || entity.getAttackState() != 0",
            "entity.getAttackState() != 0",
            1,
        )
        with self.assertRaises(AssertionError):
            pairs.normalize_coelophysis_model_source(changed_chase_gate)

        changed_run_base = model.replace("CoelophysisAnimations.RUN", "CoelophysisAnimations.WALK", 1)
        with self.assertRaises(AssertionError):
            pairs.normalize_coelophysis_model_source(changed_run_base)

        changed_stopped_base = model.replace(
            "1.0F - locomotionWeight",
            "0.0F",
            1,
        )
        with self.assertRaises(AssertionError):
            pairs.normalize_coelophysis_model_source(changed_stopped_base)

        changed_extension = model.replace("TAIL_WHIP_BLEND2", "UNKNOWN_ATTACK", 1)
        with self.assertRaises(AssertionError):
            pairs.normalize_coelophysis_model_source(changed_extension)

    def test_future_model_without_manifest_entry_is_discovered(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            folder = root / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic"
            folder.mkdir(parents=True)
            (folder / "FutureMobModel.java").write_text("class FutureMobModel {}", encoding="utf-8")
            self.assertEqual(len(pairs.discovered_models(root, ["mesozoic"])), 1)

    def test_windows_texture_path_is_valid(self):
        self.assertTrue(pairs.safe_texture_path(Path("textures/entity/mob/cryptoclidus.png")))

    def test_parent_traversal_texture_path_is_rejected(self):
        self.assertFalse(pairs.safe_texture_path(Path("textures/../secrets.png")))

    def test_out_of_bounds_uv_fails_gate(self):
        source = """
        public static LayerDefinition createBodyLayer() {
            CubeListBuilder.create().texOffs(120, 120).addBox(0, 0, 0, 8, 8, 8);
            return LayerDefinition.create(mesh, 128, 128);
        }
        """
        with self.assertRaises(AssertionError):
            pairs.validate_uv_bounds(source, (128, 128), "test")

    def test_multipart_model_layer_validation_uses_donor_layer_ids(self):
        layers = 'public static final ModelLayerLocation ARTHROPLEURA_HEAD = mainLayer("arthropleura_head");'
        events = 'event.registerLayerDefinition(UP2ModelLayers.ARTHROPLEURA_HEAD, ArthropleuraHeadModel::createBodyLayer);'
        pairs.validate_named_layer(layers, events, "ARTHROPLEURA_HEAD", "arthropleura_head", "ArthropleuraHeadModel", "test/head")
        with self.assertRaises(AssertionError):
            pairs.validate_named_layer(layers, events, "ARTHROPLEURA_HEAD", "arthropleura", "ArthropleuraHeadModel", "test/head")

    def test_arthropleura_source_normalization_removes_only_known_target_api_adaptations(self):
        target = """
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeMod;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
public class Arthropleura extends PrehistoricMob implements ItemSteerable {
    public static void attributes() {
        builder.add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.55D);
    }

    public void move() {
        this.floatWhileRidden(travelVector);
    }

    public void yeet(Entity passenger) {
        double x = passenger.level().getRandom().nextDouble();
    }

    public ArthropleuraVariant getArthropleuraVariant() { return null; }
    public void setArthropleuraVariant(ArthropleuraVariant variant) {}

    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag compoundTag) {
        return super.finalizeSpawn(level, difficulty, spawnType, spawnData, compoundTag);
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 0.375F;
    }

    protected void travelRidden(Player player, Vec3 travelVector) {
    }

    @Override
    protected boolean usesDonorFoodInteractionRules() {
        return true;
    }

    @Override
    protected boolean usesDonorSittingSleepDamageRules() {
        return true;
    }

    @Override
    protected boolean shouldAutoEatFromMainHand() {
        return false;
    }

    @Override
    public float getWalkAnimationSpeed() {
        return this.isBaby() ? 5.0F : 10.0F;
    }

    @Override
    public Vec3 getEepyParticleVec() {
        return new Vec3(0.0D, 0.25D, this.getBbWidth()).yRot(-this.yBodyRot * ((float) Math.PI / 180F));
    }

    @Override
    protected void clampRotation(LivingEntity livingEntity, float clampRange) {
        livingEntity.setYBodyRot(this.yBodyRot);
    }

    @Override
    protected BodyRotationControl createBodyControl() {
        return new ArthropleuraBodyRotationControl(this);
    }

    @Override
    public boolean isPushable() {
        return this.isAlive();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VARIANT, 0);
        this.entityData.define(BOOST_TIME, 0);
        this.entityData.define(SEGMENTS, 0);
    }

    private static class ArthropleuraBodyRotationControl extends BodyRotationControl {

        private final Arthropleura arthropleura;

        public ArthropleuraBodyRotationControl(Arthropleura arthropleura) {
            super(arthropleura);
            this.arthropleura = arthropleura;
        }

        @Override
        public void clientTick() {
            if (!this.arthropleura.refuseToLook()) {
                super.clientTick();
            }
        }
    }

}
"""
        normalized = pairs.normalize_arthropleura_target_source(target, "entity/mob/paleozoic/Arthropleura.java")
        self.assertIn("net.neoforged.api.distmarker.Dist", normalized)
        self.assertIn("UP2ItemTags", normalized)
        self.assertIn("SmoothAnimationState", normalized)
        self.assertIn("Attributes.STEP_HEIGHT, 1.15D", normalized)
        self.assertIn("floatWhileRidden(this, travelVector)", normalized)
        self.assertIn("implements ItemSteerable, VariantHolder<Arthropleura.ArthropleuraVariant>", normalized)
        self.assertIn("@Override", normalized)
        self.assertIn("getVariant()", normalized)
        self.assertIn("setVariant(ArthropleuraVariant variant)", normalized)
        self.assertIn("passenger.getRandom().nextDouble()", normalized)
        self.assertIn("finalizeSpawn(level, difficulty, spawnType, spawnData)", normalized)
        self.assertIn("defineSynchedData(SynchedEntityData.Builder builder)", normalized)
        self.assertNotIn("usesDonorFoodInteractionRules", normalized)
        self.assertNotIn("getEyeHeight", normalized)
        self.assertNotIn("usesDonorSittingSleepDamageRules", normalized)
        self.assertNotIn("shouldAutoEatFromMainHand", normalized)
        self.assertNotIn("getWalkAnimationSpeed", normalized)
        self.assertNotIn("getEepyParticleVec", normalized)
        self.assertNotIn("clampRotation", normalized)
        self.assertNotIn("createBodyControl", normalized)
        self.assertNotIn("ArthropleuraBodyRotationControl", normalized)
        self.assertNotIn("BodyRotationControl", normalized)

    def test_arthropleura_part_synced_data_normalization_checks_all_links(self):
        source = """
package com.barlinc.unusual_prehistory.entity.mob.paleozoic;

public class ArthropleuraPart {
    @Override
    public boolean isPushable() {
        return this.isAlive();
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(HEAD_ENTITY_UUID, Optional.empty());
        this.entityData.define(HEAD_ENTITY_ID, -1);
        this.entityData.define(FRONT_ENTITY_UUID, Optional.empty());
        this.entityData.define(FRONT_ENTITY_ID, -1);
        this.entityData.define(BACK_ENTITY_UUID, Optional.empty());
        this.entityData.define(BACK_ENTITY_ID, -1);
        this.entityData.define(INDEX, 0);
    }

    @Override
    public void lerpTo(double x, double y, double z, float yr, float xr, int steps, boolean teleport) {
    }
}
"""
        normalized = pairs.normalize_arthropleura_target_source(source, "entity/mob/paleozoic/ArthropleuraPart.java")
        self.assertIn("defineSynchedData(SynchedEntityData.Builder builder)", normalized)
        self.assertIn("HEAD_ENTITY_UUID", normalized)
        self.assertIn("FRONT_ENTITY_UUID", normalized)
        self.assertIn("BACK_ENTITY_UUID", normalized)
        self.assertIn("INDEX", normalized)
        self.assertIn("package com.barl_inc.unusual_prehistory.entity.mob.paleozoic;", normalized)

    def test_arthropleura_part_models_and_renderer_keep_donor_rotation(self):
        model_target = """
public class ArthropleuraBodyModel {
    private float rotationX;
    private float rotationY;

    public void setBodyRotation(float rotationX, float rotationY) {
        this.rotationX = rotationX;
        this.rotationY = rotationY;
    }

    public void setupAnim() {
        rotation_control.yRot += this.rotationY * ((float) Math.PI / 180F);
        rotation_control.xRot += this.rotationX * ((float) Math.PI / 180F);
    }
}
"""
        model_normalized = pairs.normalize_arthropleura_target_source(model_target, "client/models/entity/mob/paleozoic/ArthropleuraBodyModel.java")
        self.assertIn("this.look(rotation_control, rotationY, rotationX, 1.0F, 1.0F)", model_normalized)
        self.assertNotIn("setBodyRotation", model_normalized)
        self.assertNotIn("rotationX;", model_normalized)

        renderer_target = """
        if (this.model == this.tailModel) {
            this.tailModel.setBodyRotation(bodyRotationX, bodyRotationY);
        } else {
            this.bodyModel.setBodyRotation(bodyRotationX, bodyRotationY);
        }
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, i, 1.0F, 1.0F, 1.0F, 1.0F);
"""
        renderer_normalized = pairs.normalize_arthropleura_target_source(renderer_target, "client/renderer/entity/mob/paleozoic/ArthropleuraPartRenderer.java")
        self.assertIn("this.model.setBodyRotation(bodyRotationX, bodyRotationY)", renderer_normalized)
        self.assertIn("this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, i, -1)", renderer_normalized)

    def test_arthropleura_multipart_models_map_to_the_shared_renderers(self):
        self.assertEqual(pairs.verify_model_uvs.MODEL_RENDERER_OVERRIDES["paleozoic/ArthropleuraHeadModel.java"], "paleozoic/ArthropleuraRenderer.java")
        self.assertEqual(pairs.verify_model_uvs.MODEL_RENDERER_OVERRIDES["paleozoic/ArthropleuraBodyModel.java"], "paleozoic/ArthropleuraPartRenderer.java")
        self.assertEqual(pairs.verify_model_uvs.MODEL_RENDERER_OVERRIDES["paleozoic/ArthropleuraTailModel.java"], "paleozoic/ArthropleuraPartRenderer.java")

    def test_variant_renderer_cannot_silently_fall_back_to_wrong_static_texture(self):
        good = "return entity.getVariantTexture();"
        bad = "return TEXTURE;"
        import re
        pattern = r"return\s+entity\.getVariantTexture\s*\(\s*\)\s*;"
        self.assertRegex(good, pattern)
        self.assertNotRegex(bad, pattern)


    def test_glow_layer_must_be_registered_on_renderer(self):
        renderer = "this.addLayer(new ExampleGlowLayer(this));"
        layer = "class ExampleGlowLayer extends RenderLayer<Example, ExampleModel> { RenderType.eyes(TEXTURE); }"
        entry = {"class": "Example"}
        asset = {"renderer_layer_class": "ExampleGlowLayer", "render_type": "eyes"}
        pairs.validate_renderer_layer(renderer, layer, entry, asset, "example/glow")

    def test_unregistered_glow_layer_fails(self):
        renderer = "super(context, model, 0.5F);"
        layer = "class ExampleGlowLayer extends RenderLayer<Example, ExampleModel> { RenderType.eyes(TEXTURE); }"
        entry = {"class": "Example"}
        asset = {"renderer_layer_class": "ExampleGlowLayer", "render_type": "eyes"}
        with self.assertRaises(AssertionError):
            pairs.validate_renderer_layer(renderer, layer, entry, asset, "example/glow")

    def test_glow_layer_must_use_expected_render_type(self):
        renderer = "this.addLayer(new ExampleGlowLayer(this));"
        layer = "class ExampleGlowLayer extends RenderLayer<Example, ExampleModel> { RenderType.entityCutout(TEXTURE); }"
        entry = {"class": "Example"}
        asset = {"renderer_layer_class": "ExampleGlowLayer", "render_type": "eyes"}
        with self.assertRaises(AssertionError):
            pairs.validate_renderer_layer(renderer, layer, entry, asset, "example/glow")


    def test_arthropleura_egg_hatch_scheduler_and_soil_whitelist(self):
        project_root = Path(__file__).resolve().parents[2]
        egg_source = (project_root / "src/main/java/com/barlinc/unusual_prehistory/blocks/egg/ArthropleuraEggBlock.java").read_text(encoding="utf-8")
        block_tags = (project_root / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2BlockTagProvider.java").read_text(encoding="utf-8")

        self.assertIn("level.scheduleTick(pos, this", egg_source)
        self.assertIn("8000", egg_source)
        self.assertIn("4000", egg_source)
        self.assertIn("ARTHROPLEURA_EGG_PLANTABLE_ON", egg_source)
        support = block_tags.split("this.tag(UP2BlockTags.ARTHROPLEURA_EGG_PLANTABLE_ON)", 1)[1].split(");", 1)[0]
        for block in ("BlockTags.DIRT", "Blocks.PODZOL", "Blocks.GRASS_BLOCK", "Blocks.MOSS_BLOCK", "Blocks.MUD", "MOSSY_DIRT.get()"):
            self.assertIn(block, support)
        self.assertNotIn("Blocks.STONE", support)
        self.assertNotIn("Blocks.COBBLESTONE", support)

        block_registry = (project_root / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2Blocks.java").read_text(encoding="utf-8")
        block_properties = (project_root / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2BlockProperties.java").read_text(encoding="utf-8")
        registration = next(line for line in block_registry.splitlines() if "ARTHROPLEURA_EGGS =" in line)
        water_egg_properties = block_properties.split("WATER_EGG =", 1)[1].split(";", 1)[0]

        self.assertIn('registerEggBlock("arthropleura_eggs"', registration)
        self.assertIn("UP2BlockProperties.WATER_EGG", registration)
        self.assertNotIn("registerWaterEggBlock", registration)
        self.assertIn(".instabreak()", water_egg_properties)
        self.assertIn(".noCollission()", water_egg_properties)
        self.assertIn(".sound(SoundType.FROGSPAWN)", water_egg_properties)

    def test_arthropleura_spawns_segments_after_root_is_in_the_world_tick_list(self):
        project_root = Path(__file__).resolve().parents[2]
        source = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/paleozoic/Arthropleura.java").read_text(encoding="utf-8")
        finalize = pairs.extract_braced_declaration(source, "public SpawnGroupData finalizeSpawn")
        added = pairs.extract_braced_declaration(source, "public void onAddedToWorld()")

        self.assertIn("this.pendingSegmentAmount = segmentAmount;", finalize)
        self.assertNotIn("createArthropleuraSegments", finalize)
        self.assertIn("super.onAddedToWorld();", added)
        self.assertIn("this.pendingSegmentAmount > 0", added)
        self.assertIn("ArthropleuraPart.createArthropleuraSegments(this, segmentAmount);", added)
        self.assertIn("this.pendingSegmentAmount = 0;", added)

        normalized = pairs.normalize_arthropleura_target_source(source, "entity/mob/paleozoic/Arthropleura.java")
        self.assertIn("ArthropleuraPart.createArthropleuraSegments(this, segmentAmount);", normalized)
        self.assertNotIn("pendingSegmentAmount", normalized)
        self.assertNotIn("onAddedToWorld", normalized)
        self.assertNotIn("EggHatchable", normalized)
        self.assertNotIn("ensureEggHatchInitialization", normalized)


    def test_arthropleura_build79_dimensions_movement_and_collision_baseline(self):
        root = """
        public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
            return new Vec3(this.getX(), this.getBoundingBox().maxY + 0.1F, this.getZ());
        }
        @Override
        public boolean isPushable() {
            return false;
        }
        """
        part = """
        public EntityDimensions getDimensions(Pose pose) {
            return super.getDimensions(pose).scale(scale);
        }
        @Override
        public boolean isPushable() {
            return false;
        }
        public void tick() {
                this.tickPartPosition(head, front, back);
                if (this.isHeadMoving()) {
                    this.tickPartRotation(front, Math.max(0.1F, 0.18F - (this.getIndex() * 0.001F)));
                }
        }
        """
        pairs.validate_arthropleura_build79_runtime_baseline(root, part)

        with self.assertRaises(AssertionError):
            pairs.validate_arthropleura_build79_runtime_baseline(
                root.replace("return false;", "return this.isAlive();", 1), part
            )
        with self.assertRaises(AssertionError):
            pairs.validate_arthropleura_build79_runtime_baseline(
                root,
                part.replace("scale(scale);", "scale(scale).scale(1.0F, 2.0F / 3.0F);", 1),
            )
        with self.assertRaises(AssertionError):
            pairs.validate_arthropleura_build79_runtime_baseline(
                root,
                part.replace(
                    "if (this.isHeadMoving()) {",
                    "if (this.getIndex() == 0) { this.setXRot(front.getXRot()); } else if (this.isHeadMoving()) {",
                    1,
                ),
            )


    def test_arthropleura_restores_donor_multipart_spacing(self):
        project_root = Path(__file__).resolve().parents[2]
        source = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/paleozoic/ArthropleuraPart.java").read_text(encoding="utf-8")

        pairs.validate_arthropleura_donor_segment_spacing(source)
        self.assertIn("private double prevHeadSpeed;", source)
        self.assertIn("Mth.lerp(0.5D, prevHeadSpeed, headSpeed)", source)
        self.assertIn("Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)", source)
        self.assertNotIn("Mth.clamp(speedDelta * 6.0D, 0.0D, 1.0D)", source)
        self.assertIn("1.0F + (this.getIndex() * 0.08F)", source)
        self.assertIn("float offset = 0.9F * scale;", source)
        normalized = pairs.normalize_arthropleura_target_source(source, "entity/mob/paleozoic/ArthropleuraPart.java")
        self.assertIn("float offset = 1.35F * scale;", normalized)
        self.assertIn("float offset = 0.9F * scale;", normalized)
        self.assertNotIn("localOffset.normalize()", source)
        tick_method = pairs.extract_braced_declaration(source, "public void tick()")
        client_tick = tick_method.split("if (this.level().isClientSide) {", 1)[1].split("\n        }\n        else", 1)[0]
        self.assertIn("this.reapplyPosition();", client_tick)
        self.assertNotIn("tickPartPosition", client_tick)



    def test_historical_anurognathus_model_is_registered_and_animated(self):
        import json
        project_root = Path(__file__).resolve().parents[2]
        manifest = json.loads((project_root / "tools/model_texture_pair_manifest.json").read_text(encoding="utf-8"))
        entry = next(item for item in manifest["historical_models"] if item["id"] == "anurognathus")
        layers = (project_root / "src/main/java/com/barlinc/unusual_prehistory/registry/UP2ModelLayers.java").read_text(encoding="utf-8")
        events = (project_root / "src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java").read_text(encoding="utf-8")
        report = pairs.validate_historical_model(project_root, layers, events, entry)
        self.assertEqual(len(report["variants"]), 5)
        self.assertTrue(report["wires_yawn_and_defensive_bite"])


    def test_anurognathus_yawn_is_rare_night_only_and_stationary(self):
        project_root = Path(__file__).resolve().parents[2]
        source = (project_root / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Anurognathus.java").read_text(encoding="utf-8")
        self.assertIn("NIGHT_YAWN_CHANCE_DENOMINATOR = 30000", source)
        self.assertIn("this.random.nextInt(NIGHT_YAWN_CHANCE_DENOMINATOR) == 0", source)
        self.assertIn("YAWN_DURATION = 40", source)
        self.assertNotIn("MIN_YAWN_INTERVAL", source)
        self.assertNotIn("MAX_YAWN_INTERVAL", source)
        self.assertNotIn("nextYawnTicks", source)
        self.assertNotIn("canYawnNow()", source)

        yawn_gate = pairs.extract_braced_declaration(source, "private boolean canNightYawnNow()")
        self.assertIn("this.level().isNight()", yawn_gate)
        self.assertIn("this.onGround()", yawn_gate)
        self.assertIn("this.getNavigation().isDone()", yawn_gate)
        self.assertIn("movement.horizontalDistanceSqr() <= 0.0025D", yawn_gate)
        self.assertIn("Math.abs(movement.y) <= 0.02D", yawn_gate)

        ai_step = pairs.extract_braced_declaration(source, "public void aiStep()")
        self.assertIn("this.canNightYawnNow()", ai_step)
        self.assertNotIn("this.canYawnNow()", ai_step)
