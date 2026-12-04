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

@OnlyIn(Dist.CLIENT)
public class VelociraptorModel extends UP2Model<Velociraptor> {
    private final ModelPart root, body, neck, head, jaw, leftArm, rightArm, tail, leftLeg, rightLeg;

    public VelociraptorModel(ModelPart bakedRoot) {
        super(0.55F, 18.0F);
        this.root = bakedRoot.getChild("root");
        this.body = this.root.getChild("body");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.leftArm = this.body.getChild("left_arm");
        this.rightArm = this.body.getChild("right_arm");
        this.tail = this.body.getChild("tail");
        this.leftLeg = this.root.getChild("left_leg");
        this.rightLeg = this.root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4, -4, -7, 8, 8, 14)
                .texOffs(0, 23).addBox(-3, -3, -9, 6, 6, 3), PartPose.offset(0, -12, 1));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2, -2, -6, 4, 5, 7), PartPose.offset(0, -1, -6));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(32, 13).addBox(-2.5F, -2.5F, -5, 5, 5, 5)
                .texOffs(32, 23).addBox(-1.5F, -1, -9, 3, 2, 4)
                .texOffs(48, 13).addBox(-2, -2.25F, -3, 1, 1, 1)
                .texOffs(48, 13).addBox(1, -2.25F, -3, 1, 1, 1), PartPose.offset(0, -1.5F, -5));
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(48, 18).addBox(-1.5F, 0, -4, 3, 1, 4), PartPose.offset(0, 1.3F, -1));
        body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 33).addBox(0, -0.5F, -1, 2, 5, 2)
                .texOffs(8, 33).addBox(0, 3.5F, -2, 1, 2, 2), PartPose.offset(3.5F, -1, -4));
        body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 33).mirror().addBox(-2, -0.5F, -1, 2, 5, 2)
                .texOffs(8, 33).mirror().addBox(-1, 3.5F, -2, 1, 2, 2).mirror(false), PartPose.offset(-3.5F, -1, -4));
        body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 33).addBox(-1.5F, -1.5F, 0, 3, 3, 10)
                .texOffs(42, 33).addBox(-1, -1, 9, 2, 2, 8), PartPose.offset(0, 1, 6.5F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 43).addBox(-1.5F, 0, -2, 3, 6, 4)
                .texOffs(14, 43).addBox(-1, 5, -3, 2, 5, 2).texOffs(23, 43).addBox(-1.5F, 9, -5, 3, 1, 4),
                PartPose.offset(2.5F, -10, 3));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 43).mirror().addBox(-1.5F, 0, -2, 3, 6, 4)
                .texOffs(14, 43).mirror().addBox(-1, 5, -3, 2, 5, 2).texOffs(23, 43).mirror().addBox(-1.5F, 9, -5, 3, 1, 4).mirror(false),
                PartPose.offset(-2.5F, -10, 3));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(@NotNull Velociraptor entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        float partial = ageInTicks - entity.tickCount;
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.55F;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD * 0.45F;
        this.tail.yRot = Mth.sin(ageInTicks * 0.11F) * 0.12F;

        if (entity.isInWaterOrBubble()) {
            this.body.xRot = 1.15F;
            this.animateSmooth(entity.fallAnimationState, VelociraptorAnimations.SWIM, ageInTicks);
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
            AnimationDefinition poke = switch (entity.getIdleState() % 10) {
                case 1 -> VelociraptorAnimations.POKE_1;
                case 2 -> VelociraptorAnimations.POKE_2;
                default -> VelociraptorAnimations.POKE_3;
            };
            this.animateSmooth(entity.buttonAnimationState, poke, ageInTicks);
        } else if (entity.getIdleState() > 0) {
            AnimationDefinition gesture = switch (entity.getIdleState()) {
                case 1 -> VelociraptorAnimations.LOOKOUT_1;
                case 2 -> VelociraptorAnimations.LOOKOUT_2;
                case 3 -> VelociraptorAnimations.CHATTER;
                case 4 -> VelociraptorAnimations.SCRATCH_1;
                case 5 -> VelociraptorAnimations.SCRATCH_2;
                case 6 -> VelociraptorAnimations.PREEN_1;
                case 7 -> VelociraptorAnimations.PREEN_2;
                default -> VelociraptorAnimations.SIT;
            };
            this.animateSmooth(entity.gestureAnimationState, gesture, ageInTicks);
        } else {
            this.animateIdleSmooth(entity.idleAnimationState, VelociraptorAnimations.IDLE, ageInTicks, partial, limbSwingAmount, 1.0F);
            if (limbSwingAmount > 0.01F) {
                this.animateWalk(entity.isRunning() ? VelociraptorAnimations.RUN : VelociraptorAnimations.WALK,
                        limbSwing, limbSwingAmount, entity.isRunning() ? 1.4F : 1.0F, 1.0F);
            }
        }
        this.leftArm.xRot += Mth.sin(ageInTicks * 0.08F) * 0.025F;
        this.rightArm.xRot -= Mth.sin(ageInTicks * 0.08F) * 0.025F;
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
