package com.barlinc.unusual_prehistory.client.models.entity.mob.update_1;

import com.barlinc.unusual_prehistory.client.animations.entity.mob.update_1.VelociraptorAnimations;
import com.barlinc.unusual_prehistory.client.models.entity.UP2Model;
import com.barlinc.unusual_prehistory.entity.mob.update_1.Velociraptor;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class VelociraptorModel extends UP2Model<Velociraptor> {
    private final ModelPart root, body, head, jaw, leftArm, rightArm, tail1, tail2;

    public VelociraptorModel(ModelPart bakedRoot) {
        super(0.55F, 18.0F);
        this.root = bakedRoot.getChild("root");
        this.body = this.root.getChild("body_main").getChild("body_overlay").getChild("body");
        this.head = this.body.getChild("neck1_overlay").getChild("neck1").getChild("neck2_overlay").getChild("neck2").getChild("head_overlay").getChild("head");
        this.jaw = this.head.getChild("jaw_overlay").getChild("jaw");
        this.leftArm = this.body.getChild("left_arm1_overlay").getChild("left_arm1");
        this.rightArm = this.body.getChild("right_arm1_overlay").getChild("right_arm1");
        this.tail1 = this.body.getChild("tail1_overlay").getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2_overlay").getChild("tail2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        Map<String, PartDefinition> parts = new HashMap<>();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        parts.put("root", root);
        PartDefinition body_main = parts.get("root").addOrReplaceChild("body_main", CubeListBuilder.create(), PartPose.offset(0.0F, -8.5F, 2.5F));
        parts.put("body_main", body_main);
        PartDefinition body_overlay = parts.get("body_main").addOrReplaceChild("body_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("body_overlay", body_overlay);
        PartDefinition body = parts.get("body_overlay").addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 37).mirror(false).addBox(-3.5F, -4.5F, -8.5F, 7.0F, 6.0F, 10.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("body", body);
        PartDefinition neck1_overlay = parts.get("body").addOrReplaceChild("neck1_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, -8.5F));
        parts.put("neck1_overlay", neck1_overlay);
        PartDefinition neck1 = parts.get("neck1_overlay").addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(14, 60).mirror(false).addBox(-1.5F, -4.5F, -3.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.02F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("neck1", neck1);
        PartDefinition neck2_overlay = parts.get("neck1").addOrReplaceChild("neck2_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, -4.5F, 0.0F));
        parts.put("neck2_overlay", neck2_overlay);
        PartDefinition neck2 = parts.get("neck2_overlay").addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(34, 47).mirror(false).addBox(-1.5F, -5.0F, -1.0F, 3.0F, 8.0F, 4.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("neck2", neck2);
        PartDefinition head_overlay = parts.get("neck2").addOrReplaceChild("head_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 0.0F));
        parts.put("head_overlay", head_overlay);
        PartDefinition head = parts.get("head_overlay").addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 47).mirror(false).addBox(-2.5F, -2.009999999999998F, -3.0F, 5.0F, 4.0F, 4.0F).texOffs(0, 65).mirror(false).addBox(-1.5F, -2.0F, -5.0F, 3.0F, 1.0F, 2.0F).texOffs(52, 37).mirror(false).addBox(-1.5F, -1.0F, -9.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.01F)).texOffs(48, 55).mirror(false).addBox(-1.5F, 1.0F, -9.0F, 3.0F, 1.0F, 6.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("head", head);
        PartDefinition jaw_overlay = parts.get("head").addOrReplaceChild("jaw_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -3.0F));
        parts.put("jaw_overlay", jaw_overlay);
        PartDefinition jaw = parts.get("jaw_overlay").addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(14, 53).mirror(false).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("jaw", jaw);
        PartDefinition left_arm1_overlay = parts.get("body").addOrReplaceChild("left_arm1_overlay", CubeListBuilder.create(), PartPose.offset(3.5F, -2.0F, -8.25F));
        parts.put("left_arm1_overlay", left_arm1_overlay);
        PartDefinition left_arm1 = parts.get("left_arm1_overlay").addOrReplaceChild("left_arm1", CubeListBuilder.create().texOffs(0, 53).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("left_arm1", left_arm1);
        PartDefinition left_arm2_overlay = parts.get("left_arm1").addOrReplaceChild("left_arm2_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, 5.5F, -0.5F));
        parts.put("left_arm2_overlay", left_arm2_overlay);
        PartDefinition left_arm2 = parts.get("left_arm2_overlay").addOrReplaceChild("left_arm2", CubeListBuilder.create().texOffs(32, 59).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("left_arm2", left_arm2);
        PartDefinition left_hand_overlay = parts.get("left_arm1").addOrReplaceChild("left_hand_overlay", CubeListBuilder.create(), PartPose.offset(-0.5F, 4.0F, -0.5F));
        parts.put("left_hand_overlay", left_hand_overlay);
        PartDefinition left_hand = parts.get("left_hand_overlay").addOrReplaceChild("left_hand", CubeListBuilder.create().texOffs(26, 66).mirror(false).addBox(-1.0F, -1.5F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("left_hand", left_hand);
        PartDefinition right_arm1_overlay = parts.get("body").addOrReplaceChild("right_arm1_overlay", CubeListBuilder.create(), PartPose.offset(-3.5F, -2.0F, -8.25F));
        parts.put("right_arm1_overlay", right_arm1_overlay);
        PartDefinition right_arm1 = parts.get("right_arm1_overlay").addOrReplaceChild("right_arm1", CubeListBuilder.create().texOffs(0, 53).mirror(true).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("right_arm1", right_arm1);
        PartDefinition right_arm2_overlay = parts.get("right_arm1").addOrReplaceChild("right_arm2_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, 5.5F, -0.5F));
        parts.put("right_arm2_overlay", right_arm2_overlay);
        PartDefinition right_arm2 = parts.get("right_arm2_overlay").addOrReplaceChild("right_arm2", CubeListBuilder.create().texOffs(32, 59).mirror(true).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("right_arm2", right_arm2);
        PartDefinition right_hand_overlay = parts.get("right_arm1").addOrReplaceChild("right_hand_overlay", CubeListBuilder.create(), PartPose.offset(0.5F, 4.0F, -0.5F));
        parts.put("right_hand_overlay", right_hand_overlay);
        PartDefinition right_hand = parts.get("right_hand_overlay").addOrReplaceChild("right_hand", CubeListBuilder.create().texOffs(26, 66).mirror(true).addBox(0.0F, -1.5F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("right_hand", right_hand);
        PartDefinition tail1_overlay = parts.get("body").addOrReplaceChild("tail1_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, 1.5F));
        parts.put("tail1_overlay", tail1_overlay);
        PartDefinition tail1 = parts.get("tail1_overlay").addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("tail1", tail1);
        PartDefinition left_tail1 = parts.get("tail1").addOrReplaceChild("left_tail1", CubeListBuilder.create().texOffs(20, 20).mirror(false).addBox(0.0F, 0.0F, -24.0F, 9.0F, 0.0F, 17.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, -0.5F, 24.0F));
        parts.put("left_tail1", left_tail1);
        PartDefinition right_tail1 = parts.get("tail1").addOrReplaceChild("right_tail1", CubeListBuilder.create().texOffs(20, 20).mirror(true).addBox(-9.0F, 0.0F, -24.0F, 9.0F, 0.0F, 17.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, -0.5F, 24.0F));
        parts.put("right_tail1", right_tail1);
        PartDefinition tail2_overlay = parts.get("tail1").addOrReplaceChild("tail2_overlay", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 17.0F));
        parts.put("tail2_overlay", tail2_overlay);
        PartDefinition tail2 = parts.get("tail2_overlay").addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("tail2", tail2);
        PartDefinition left_tail2 = parts.get("tail2").addOrReplaceChild("left_tail2", CubeListBuilder.create().texOffs(17, 0).mirror(false).addBox(0.0F, 0.0F, -24.0F, 9.0F, 0.0F, 20.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, -0.5F, 24.0F));
        parts.put("left_tail2", left_tail2);
        PartDefinition right_tail2 = parts.get("tail2").addOrReplaceChild("right_tail2", CubeListBuilder.create().texOffs(17, 0).mirror(true).addBox(-9.0F, 0.0F, -24.0F, 9.0F, 0.0F, 20.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, -0.5F, 24.0F));
        parts.put("right_tail2", right_tail2);
        PartDefinition leg_control = parts.get("body_main").addOrReplaceChild("leg_control", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        parts.put("leg_control", leg_control);
        PartDefinition left_leg1 = parts.get("leg_control").addOrReplaceChild("left_leg1", CubeListBuilder.create().texOffs(34, 37).mirror(false).addBox(-2.0F, -1.5F, -2.5F, 4.0F, 5.0F, 5.0F), PartPose.offset(3.0F, 0.0F, 0.0F));
        parts.put("left_leg1", left_leg1);
        PartDefinition left_leg2 = parts.get("left_leg1").addOrReplaceChild("left_leg2", CubeListBuilder.create().texOffs(60, 62).mirror(false).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(0.0F, 2.0F, 2.5F));
        parts.put("left_leg2", left_leg2);
        PartDefinition left_leg3 = parts.get("left_leg2").addOrReplaceChild("left_leg3", CubeListBuilder.create().texOffs(44, 62).mirror(false).addBox(-1.01F, 0.0F, -4.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, 6.49F, 1.0F));
        parts.put("left_leg3", left_leg3);
        PartDefinition left_claw = parts.get("left_leg3").addOrReplaceChild("left_claw", CubeListBuilder.create().texOffs(26, 60).mirror(false).addBox(-0.51F, -2.99F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0025F)), PartPose.offset(-0.5F, 0.0F, -2.5F));
        parts.put("left_claw", left_claw);
        PartDefinition right_leg1 = parts.get("leg_control").addOrReplaceChild("right_leg1", CubeListBuilder.create().texOffs(34, 37).mirror(true).addBox(-2.0F, -1.5F, -2.5F, 4.0F, 5.0F, 5.0F), PartPose.offset(-3.0F, 0.0F, 0.0F));
        parts.put("right_leg1", right_leg1);
        PartDefinition right_leg2 = parts.get("right_leg1").addOrReplaceChild("right_leg2", CubeListBuilder.create().texOffs(60, 62).mirror(true).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 8.0F, 2.0F), PartPose.offset(0.0F, 2.0F, 2.5F));
        parts.put("right_leg2", right_leg2);
        PartDefinition right_leg3 = parts.get("right_leg2").addOrReplaceChild("right_leg3", CubeListBuilder.create().texOffs(44, 62).mirror(true).addBox(-2.99F, 0.0F, -4.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.0F, 6.49F, 1.0F));
        parts.put("right_leg3", right_leg3);
        PartDefinition right_claw = parts.get("right_leg3").addOrReplaceChild("right_claw", CubeListBuilder.create().texOffs(26, 60).mirror(true).addBox(0.51F, -2.99F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0025F)), PartPose.offset(0.5F, 0.0F, -2.5F));
        parts.put("right_claw", right_claw);
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(@NotNull Velociraptor entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (!entity.isSprinting()) {
            this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        }
        if (entity.isBaby()) { this.head.xScale = 1.75F; this.head.yScale = 1.75F; this.head.zScale = 1.75F; }
        this.tail1.yRot += Mth.sin(ageInTicks * 0.11F) * 0.08F;
        this.tail2.yRot -= Mth.sin(ageInTicks * 0.11F) * 0.05F;
        if (entity.isInWaterOrBubble()) {
            this.body.xRot = 1.15F;
            this.animateSmooth(entity.swimAnimationState, VelociraptorAnimations.SWIM, ageInTicks);
        } else if (!entity.onGround() && !entity.isPassenger()) {
            this.body.xRot = -0.25F;
            this.animateSmooth(entity.fallAnimationState, VelociraptorAnimations.JUMP, ageInTicks);
        } else if (entity.getAttackState() == 1) {
            this.animateSmooth(entity.attackAnimationState, VelociraptorAnimations.BITE, ageInTicks);
        } else if (entity.getAttackState() == 2) {
            this.animateSmooth(entity.attackAnimationState, VelociraptorAnimations.KICK, ageInTicks);
        } else if (entity.isEepy()) {
            this.animateSmooth(entity.sleepAnimationState, VelociraptorAnimations.SLEEP, ageInTicks);
        } else if (entity.getIdleState() >= 10) {
            AnimationDefinition poke = switch (entity.getIdleState() % 10) { case 1 -> VelociraptorAnimations.POKE_1; case 2 -> VelociraptorAnimations.POKE_2; default -> VelociraptorAnimations.POKE_3; };
            this.animateSmooth(entity.buttonAnimationState, poke, ageInTicks);
        } else if (entity.getIdleState() > 0) {
            AnimationDefinition gesture = switch (entity.getIdleState()) { case 1 -> VelociraptorAnimations.LOOKOUT_1; case 2 -> VelociraptorAnimations.LOOKOUT_2; case 3 -> VelociraptorAnimations.CHATTER; case 4 -> VelociraptorAnimations.SCRATCH_1; case 5 -> VelociraptorAnimations.SCRATCH_2; case 6 -> VelociraptorAnimations.PREEN_1; default -> VelociraptorAnimations.PREEN_2; };
            this.animateSmooth(entity.gestureAnimationState, gesture, ageInTicks);
        } else {
            this.animateIdleSmooth(entity.idleAnimationState, VelociraptorAnimations.IDLE, ageInTicks, ageInTicks - entity.tickCount, limbSwingAmount, 1.0F);
            if (limbSwingAmount > 0.01F) this.animateWalk(entity.isRunning() ? VelociraptorAnimations.RUN : VelociraptorAnimations.WALK, limbSwing, limbSwingAmount, entity.isRunning() ? 1.4F : 1.0F, 1.0F);
        }
    }

    @Override public @NotNull ModelPart root() { return this.root; }
}