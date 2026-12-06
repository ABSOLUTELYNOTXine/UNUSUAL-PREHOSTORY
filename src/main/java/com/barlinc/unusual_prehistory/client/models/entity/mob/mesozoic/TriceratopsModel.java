package com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.client.models.entity.UP2Model;
import com.barlinc.unusual_prehistory.client.animations.triceratops.TriceratopsAnimations;
import com.barlinc.unusual_prehistory.client.animations.triceratops.TriceratopsAttackAnimations;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused, FieldCanBeLocal")
public class TriceratopsModel extends UP2Model<Triceratops> {

    private final ModelPart root;
    private final ModelPart body_main;
    private final ModelPart leg_control;
    private final ModelPart left_leg1;
    private final ModelPart left_leg2;
    private final ModelPart right_leg1;
    private final ModelPart right_leg2;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail2;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart arm_control;
    private final ModelPart right_arm1;
    private final ModelPart right_arm2;
    private final ModelPart left_arm1;
    private final ModelPart left_arm2;

	public TriceratopsModel(ModelPart root) {
        super(0.5F, 24);
        this.root = root.getChild("root");
        this.body_main = this.root.getChild("body_main");
        this.leg_control = this.body_main.getChild("leg_control");
        this.left_leg1 = this.leg_control.getChild("left_leg1");
        this.left_leg2 = this.left_leg1.getChild("left_leg2");
        this.right_leg1 = this.leg_control.getChild("right_leg1");
        this.right_leg2 = this.right_leg1.getChild("right_leg2");
        this.body = this.body_main.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tail2 = this.tail.getChild("tail2");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.arm_control = this.body_main.getChild("arm_control");
        this.right_arm1 = this.arm_control.getChild("right_arm1");
        this.right_arm2 = this.right_arm1.getChild("right_arm2");
        this.left_arm1 = this.arm_control.getChild("left_arm1");
        this.left_arm2 = this.left_arm1.getChild("left_arm2");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 7.25F));

        PartDefinition body_main = root.addOrReplaceChild("body_main", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg_control = body_main.addOrReplaceChild("leg_control", CubeListBuilder.create(), PartPose.offset(0.0F, 4.0F, 6.0F));

        PartDefinition left_leg1 = leg_control.addOrReplaceChild("left_leg1", CubeListBuilder.create().texOffs(168, 169).mirror().addBox(-8.0F, -7.0F, -8.0F, 16.0F, 28.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(20.0F, 0.0F, 0.0F));

        PartDefinition left_leg2 = left_leg1.addOrReplaceChild("left_leg2", CubeListBuilder.create().texOffs(204, 0).addBox(-6.0F, -7.0F, -8.0F, 12.0F, 31.0F, 13.0F, new CubeDeformation(0.0F))
                .texOffs(0, 248).addBox(-5.5F, 20.0F, -11.0F, 11.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 10.0F));

        PartDefinition right_leg1 = leg_control.addOrReplaceChild("right_leg1", CubeListBuilder.create().texOffs(168, 169).addBox(-8.0F, -7.0F, -8.0F, 16.0F, 28.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offset(-20.0F, 0.0F, 0.0F));

        PartDefinition right_leg2 = right_leg1.addOrReplaceChild("right_leg2", CubeListBuilder.create().texOffs(190, 250).addBox(-5.5F, 20.0F, -11.0F, 11.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(204, 0).mirror().addBox(-6.0F, -7.0F, -8.0F, 12.0F, 31.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 12.0F, 10.0F));

        PartDefinition body = body_main.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-21.0F, -34.0F, -52.0F, 42.0F, 49.0F, 60.0F, new CubeDeformation(0.0F))
                .texOffs(200, 218).addBox(6.0F, -41.0F, -10.0F, 0.0F, 12.0F, 20.0F, new CubeDeformation(0.0F))
                .texOffs(200, 218).addBox(-6.0F, -41.0F, -10.0F, 0.0F, 12.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 11.0F, 17.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(90, 169).addBox(-8.0F, -15.0F, -3.0F, 16.0F, 25.0F, 23.0F, new CubeDeformation(0.0F))
                .texOffs(48, 225).addBox(0.0F, -24.0F, -1.0F, 0.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -16.0F, 7.0F));

        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(200, 109).addBox(-5.0F, -7.0F, -3.0F, 10.0F, 13.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 20.0F));

        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 169).addBox(-7.0F, -15.0F, -25.75F, 14.0F, 25.0F, 31.0F, new CubeDeformation(0.0F))
                .texOffs(240, 218).addBox(0.0F, 10.0F, -23.75F, 0.0F, 2.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -49.25F));

        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(204, 81).addBox(-6.0F, -11.0F, -33.0F, 12.0F, 10.0F, 18.0F, new CubeDeformation(0.1F))
                .texOffs(240, 240).addBox(-6.0F, -11.0F, -36.1F, 12.0F, 18.0F, 3.0F, new CubeDeformation(0.1F))
                .texOffs(90, 217).addBox(-8.0F, -11.0F, -15.0F, 16.0F, 16.0F, 13.0F, new CubeDeformation(0.0F))
                .texOffs(86, 246).addBox(-6.0F, -0.9F, -29.0F, 0.0F, 6.0F, 14.0F, new CubeDeformation(0.1F))
                .texOffs(242, 184).addBox(6.0F, -0.9F, -29.0F, 0.0F, 8.0F, 14.0F, new CubeDeformation(0.1F))
                .texOffs(242, 165).addBox(-11.0F, -3.0F, -15.0F, 3.0F, 6.0F, 13.0F, new CubeDeformation(0.0F))
                .texOffs(0, 109).addBox(-15.0F, -35.0F, -3.0F, 30.0F, 40.0F, 20.0F, new CubeDeformation(0.0F))
                .texOffs(100, 109).addBox(-15.0F, -35.0F, -3.0F, 30.0F, 40.0F, 20.0F, new CubeDeformation(-0.1F))
                .texOffs(242, 206).addBox(-8.0F, -12.0F, -13.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(28, 248).addBox(-7.5F, -20.0F, -11.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(148, 238).addBox(-7.5F, -20.0F, -28.0F, 4.0F, 5.0F, 17.0F, new CubeDeformation(0.0F))
                .texOffs(48, 253).addBox(-7.5F, -26.0F, -28.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(28, 248).mirror().addBox(3.5F, -20.0F, -11.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(148, 238).mirror().addBox(3.5F, -20.0F, -28.0F, 4.0F, 5.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(48, 253).mirror().addBox(3.5F, -26.0F, -28.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(242, 206).addBox(3.0F, -12.0F, -13.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(242, 165).mirror().addBox(8.0F, -3.0F, -15.0F, 3.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(218, 250).addBox(-2.0F, -16.0F, -36.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -22.0F));

        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(148, 218).addBox(-6.0F, 2.0F, -24.0F, 12.0F, 6.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 225).addBox(-6.0F, -3.0F, -10.0F, 12.0F, 11.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(114, 246).addBox(-6.0F, -1.0F, -28.0F, 12.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -5.0F));

        PartDefinition arm_control = body_main.addOrReplaceChild("arm_control", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, -24.75F));

        PartDefinition right_arm1 = arm_control.addOrReplaceChild("right_arm1", CubeListBuilder.create().texOffs(204, 44).mirror().addBox(-6.5F, -4.0F, -6.5F, 13.0F, 24.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-18.5F, 0.0F, 1.25F));

        PartDefinition right_arm2 = right_arm1.addOrReplaceChild("right_arm2", CubeListBuilder.create().texOffs(200, 143).addBox(-8.5F, -2.0F, -8.5F, 17.0F, 5.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 21.0F, 0.0F));

        PartDefinition left_arm1 = arm_control.addOrReplaceChild("left_arm1", CubeListBuilder.create().texOffs(204, 44).addBox(-6.5F, -4.0F, -6.5F, 13.0F, 24.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(19.5F, 0.0F, 1.25F));

        PartDefinition left_arm2 = left_arm1.addOrReplaceChild("left_arm2", CubeListBuilder.create().texOffs(200, 143).addBox(-8.5F, -2.0F, -8.5F, 17.0F, 5.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 21.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(@NotNull Triceratops entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        float partialTicks = ageInTicks - entity.tickCount;

        int attackState = entity.getAttackState();

        if (attackState != 23) {
            if (entity.isInWater()) {
                this.animateWalk(TriceratopsAnimations.SWIM, limbSwing, limbSwingAmount, 3, 6);
            } else if (!entity.isOrderedToSit()) {
                if (entity.isRunning()) {
                    this.animateWalk(TriceratopsAnimations.RUN, limbSwing, limbSwingAmount, 1.5F, 3);
                } else {
                    this.animateWalk(TriceratopsAnimations.WALK, limbSwing, limbSwingAmount, 1.5F, 3);
                }
            }
        }

        if (this.young) {
            this.applyStatic(TriceratopsAnimations.BABY_TRANSFORM);
        }

        this.animateIdleSmooth(entity.idleAnimationState, TriceratopsAnimations.IDLE, ageInTicks, partialTicks, limbSwingAmount, 4.0F);
        if (entity.isGrazing()) this.animate(entity.grazeAnimationState, TriceratopsAnimations.GRAZE_BLEND, ageInTicks);
        if (entity.isHeadShaking()) this.animate(entity.headShakeAnimationState, TriceratopsAnimations.SHAKE_BLEND, ageInTicks);
        if (entity.isChattering()) this.animate(entity.chatterAnimationState, TriceratopsAnimations.CHATTER_BLEND, ageInTicks);

        this.animateSmoothWithPartialTicks(entity.sitStartAnimationState, TriceratopsAnimations.SIT_START, ageInTicks, partialTicks);
        this.animateSmoothWithPartialTicks(entity.sitAnimationState, TriceratopsAnimations.SIT, ageInTicks, partialTicks);
        this.animateSmoothWithPartialTicks(entity.sitEndAnimationState, TriceratopsAnimations.SIT_END, ageInTicks, partialTicks);

        if (attackState == 21) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.SWIPE_LEFT_BLEND, ageInTicks, Triceratops.SWIPE_ANIMATION_SPEED);
        if (attackState == 22) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.SWIPE_RIGHT_BLEND, ageInTicks, Triceratops.SWIPE_ANIMATION_SPEED);
        if (attackState == 23 && entity.isChargeWindup()) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.WARN_BLEND, ageInTicks, 1.0F);
        if (attackState == 23 && entity.isCharging() && !entity.isChargeWindup()) this.animate(entity.chargeAnimationState, TriceratopsAttackAnimations.CHARGE, ageInTicks, 1.25F);

        this.neck.xRot += headPitch * ((float) Math.PI / 180F) / 2;
        this.neck.yRot += netHeadYaw * ((float) Math.PI / 180F) - (netHeadYaw * ((float) Math.PI / 180F)) / 2;
	}

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}