package com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory;

import com.barlinc.unusual_prehistory.client.models.entity.base.UP2Model;
import com.mojang.blaze3d.vertex.PoseStack;
import com.barlinc.unusual_prehistory.client.animations.entity.mob.average_prehistory.TyrannosaurusAnimations;
import com.barlinc.unusual_prehistory.client.animations.entity.mob.average_prehistory.TyrannosaurusAttackAnimations;
import com.barlinc.unusual_prehistory.client.animations.entity.mob.average_prehistory.TyrannosaurusIdleAnimations;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

@SuppressWarnings("unused, FieldCanBeLocal")
public class TyrannosaurusModel extends UP2Model<Tyrannosaurus> {

    private final ModelPart root;
    private final ModelPart body_main;
    private final ModelPart body;
    private final ModelPart torso;
    private final ModelPart neck;
    private final ModelPart neck_expand;
    private final ModelPart head;
    private final ModelPart jaw_upper;
    private final ModelPart snout;
    private final ModelPart jaw;
    private final ModelPart masseter;
    private final ModelPart dewlap;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart leg_control;
    private final ModelPart left_leg1;
    private final ModelPart left_leg2;
    private final ModelPart left_leg3;
    private final ModelPart left_toe;
    private final ModelPart right_leg1;
    private final ModelPart right_leg2;
    private final ModelPart right_leg3;
    private final ModelPart right_toe;

	public TyrannosaurusModel(ModelPart root) {
        super(0.5F, 24);
        this.root = root.getChild("root");
        this.body_main = this.root.getChild("body_main");
        this.body = this.body_main.getChild("body");
        this.torso = this.body.getChild("torso");
        this.neck = this.body.getChild("neck");
        this.neck_expand = this.neck.getChild("neck_expand");
        this.head = this.neck.getChild("head");
        this.jaw_upper = this.head.getChild("jaw_upper");
        this.snout = this.jaw_upper.getChild("snout");
        this.jaw = this.head.getChild("jaw");
        this.masseter = this.jaw.getChild("masseter");
        this.dewlap = this.jaw.getChild("dewlap");
        this.left_arm = this.body.getChild("left_arm");
        this.right_arm = this.body.getChild("right_arm");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.leg_control = this.body_main.getChild("leg_control");
        this.left_leg1 = this.leg_control.getChild("left_leg1");
        this.left_leg2 = this.left_leg1.getChild("left_leg2");
        this.left_leg3 = this.left_leg2.getChild("left_leg3");
        this.left_toe = this.left_leg2.getChild("left_toe");
        this.right_leg1 = this.leg_control.getChild("right_leg1");
        this.right_leg2 = this.right_leg1.getChild("right_leg2");
        this.right_leg3 = this.right_leg2.getChild("right_leg3");
        this.right_toe = this.right_leg2.getChild("right_toe");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body_main = root.addOrReplaceChild("body_main", CubeListBuilder.create(), PartPose.offset(0.0F, -41.0F, 7.0F));

        PartDefinition body = body_main.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-19.0F, -30.0F, -22.0F, 38.0F, 43.0F, 56.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, -20.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, -12.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, 4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, 12.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, 20.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -32.0F, 28.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -14.0F));

        PartDefinition cube_r1 = torso.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -22.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r2 = torso.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.0F, -22.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r3 = torso.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -26.0F, -22.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -5.0F, -35.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition neck_expand = neck.addOrReplaceChild("neck_expand", CubeListBuilder.create().texOffs(188, 0).addBox(-8.0F, -19.0F, -14.0F, 16.0F, 41.0F, 27.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -21.0F, 7.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -21.0F, 1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -19.0F, 3.0F));

        PartDefinition cube_r4 = neck_expand.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 13.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r5 = neck_expand.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 13.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r6 = neck_expand.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 13.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r7 = neck_expand.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 13.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r8 = neck_expand.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 13.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -32.0F, -7.0F, -0.2618F, 0.0F, 0.0F));

        PartDefinition jaw_upper = head.addOrReplaceChild("jaw_upper", CubeListBuilder.create().texOffs(220, 147).addBox(-8.0F, 5.0F, -36.0F, 16.0F, 6.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(196, 200).addBox(-13.0F, -17.0F, -13.0F, 26.0F, 17.0F, 20.0F, new CubeDeformation(0.0F))
                .texOffs(94, 168).addBox(13.0F, -4.0F, -6.0F, 3.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(94, 168).mirror().addBox(-16.0F, -4.0F, -6.0F, 3.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(42, 261).addBox(-1.0F, -19.0F, 2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -19.0F, -4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(94, 179).addBox(9.0F, -17.0F, -19.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(94, 156).addBox(-13.0F, -23.0F, -19.0F, 4.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(94, 156).mirror().addBox(9.0F, -23.0F, -19.0F, 4.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(94, 179).mirror().addBox(-13.0F, -17.0F, -19.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(54, 261).addBox(10.0F, -19.0F, -12.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(54, 261).mirror().addBox(-12.0F, -19.0F, -12.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(254, 237).mirror().addBox(9.0F, -21.0F, -19.0F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(254, 237).addBox(-13.0F, -21.0F, -19.0F, 4.0F, 4.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, 1.0F));

        PartDefinition snout = jaw_upper.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(0, 218).addBox(-9.0F, -19.0F, -24.0F, 18.0F, 19.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(94, 189).addBox(9.0F, -21.0F, -20.0F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0025F))
                .texOffs(94, 189).addBox(-9.0F, -21.0F, -20.0F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0025F))
                .texOffs(254, 254).addBox(5.0F, -21.0F, -11.0F, 4.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(254, 254).mirror().addBox(-9.0F, -21.0F, -11.0F, 4.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 5.0F, -13.0F));

        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(114, 99).addBox(-9.0F, 4.0F, -37.0F, 18.0F, 7.0F, 41.0F, new CubeDeformation(0.0F))
                .texOffs(220, 175).addBox(-13.0F, -1.0F, -13.0F, 26.0F, 8.0F, 13.0F, new CubeDeformation(0.2F))
                .texOffs(232, 99).addBox(-8.0F, -2.0F, -36.0F, 16.0F, 6.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(232, 127).addBox(-13.0F, -1.0F, 0.0F, 26.0F, 8.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 10.0F, 1.0F));

        PartDefinition masseter = jaw.addOrReplaceChild("masseter", CubeListBuilder.create().texOffs(136, 251).addBox(-12.0F, -9.0F, 0.0F, 3.0F, 14.0F, 13.0F, new CubeDeformation(-0.1F))
                .texOffs(136, 251).mirror().addBox(9.0F, -9.0F, 0.0F, 3.0F, 14.0F, 13.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offset(0.0F, -1.0F, -6.0F));

        PartDefinition dewlap = jaw.addOrReplaceChild("dewlap", CubeListBuilder.create().texOffs(196, 237).addBox(0.0F, -3.0F, -10.0F, 0.0F, 17.0F, 29.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 11.0F, -16.0F));

        PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(168, 251).mirror().addBox(-3.0F, -1.0F, -3.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(220, 196).mirror().addBox(0.0F, 14.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(220, 196).mirror().addBox(0.0F, 14.0F, 1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(84, 218).mirror().addBox(1.0F, 13.0F, 1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(84, 218).mirror().addBox(1.0F, 13.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(18.0F, 7.0F, -30.0F));

        PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(168, 251).addBox(-3.0F, -1.0F, -3.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(220, 196).addBox(-1.0F, 14.0F, -3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(220, 196).addBox(-1.0F, 14.0F, 1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(84, 218).addBox(-3.0F, 13.0F, 1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(84, 218).addBox(-3.0F, 13.0F, -3.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-18.0F, 7.0F, -30.0F));

        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 99).addBox(-9.0F, -9.0F, -1.0F, 18.0F, 18.0F, 39.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -11.0F, 4.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -11.0F, 16.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -11.0F, 28.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -21.0F, 18.0F));

        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(94, 200).addBox(-6.0F, -6.0F, -1.0F, 12.0F, 12.0F, 39.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -8.0F, 2.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -8.0F, 12.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -8.0F, 23.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -8.0F, 33.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 35.0F));

        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(42, 261).addBox(-1.0F, -6.0F, 39.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(114, 147).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 8.0F, 45.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -6.0F, 2.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -6.0F, 15.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(42, 261).addBox(-1.0F, -6.0F, 27.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 36.0F));

        PartDefinition leg_control = body_main.addOrReplaceChild("leg_control", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 4.0F));

        PartDefinition left_leg1 = leg_control.addOrReplaceChild("left_leg1", CubeListBuilder.create().texOffs(0, 156).mirror().addBox(-8.5F, -16.0F, -12.0F, 17.0F, 32.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(19.5F, 0.0F, 0.0F));

        PartDefinition left_leg2 = left_leg1.addOrReplaceChild("left_leg2", CubeListBuilder.create().texOffs(84, 251).mirror().addBox(-5.5F, -8.0F, -7.0F, 11.0F, 28.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 16.0F, 16.0F));

        PartDefinition left_leg3 = left_leg2.addOrReplaceChild("left_leg3", CubeListBuilder.create().texOffs(188, 68).mirror().addBox(-10.5F, -3.0F, -17.0F, 21.0F, 6.0F, 25.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(22, 261).mirror().addBox(-3.5F, -3.0F, -20.0F, 7.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 23.0F, 0.0F));

        PartDefinition left_toe = left_leg2.addOrReplaceChild("left_toe", CubeListBuilder.create().texOffs(0, 261).mirror().addBox(-2.5F, -3.0F, -1.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-6.0F, 21.0F, 7.0F));

        PartDefinition right_leg1 = leg_control.addOrReplaceChild("right_leg1", CubeListBuilder.create().texOffs(0, 156).addBox(-8.5F, -16.0F, -12.0F, 17.0F, 32.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offset(-19.5F, 0.0F, 0.0F));

        PartDefinition right_leg2 = right_leg1.addOrReplaceChild("right_leg2", CubeListBuilder.create().texOffs(84, 251).addBox(-5.5F, -8.0F, -7.0F, 11.0F, 28.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 16.0F));

        PartDefinition right_leg3 = right_leg2.addOrReplaceChild("right_leg3", CubeListBuilder.create().texOffs(188, 68).addBox(-10.5F, -3.0F, -17.0F, 21.0F, 6.0F, 25.0F, new CubeDeformation(0.0F))
                .texOffs(22, 261).addBox(-3.5F, -3.0F, -20.0F, 7.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, 0.0F));

        PartDefinition right_toe = right_leg2.addOrReplaceChild("right_toe", CubeListBuilder.create().texOffs(0, 261).addBox(-2.5F, -3.0F, -1.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, 21.0F, 7.0F));

        return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(@NotNull Tyrannosaurus entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        if (!entity.isKnockedOut() && this.canAnimateWalk(entity) && !entity.isInWaterOrBubble()) {
            if (this.young) this.animateWalk(TyrannosaurusAnimations.WALK, limbSwing, limbSwingAmount, 2, 4);
            else this.animateWalk(TyrannosaurusAnimations.WALK, limbSwing, limbSwingAmount, 3, 6);
        }

        if (this.young) {
            this.applyStatic(TyrannosaurusAnimations.BABY_TRANSFORM);
        }

        this.animateIdle(entity.idleAnimationState, TyrannosaurusAnimations.IDLE, ageInTicks, 0.7F, limbSwingAmount * 4);
        this.animate(entity.shakeAnimationState, TyrannosaurusIdleAnimations.SHAKE_BLEND, ageInTicks);
        this.animate(entity.bite1AnimationState, TyrannosaurusAttackAnimations.BITE_BLEND1, ageInTicks);
        this.animate(entity.bite2AnimationState, TyrannosaurusAttackAnimations.BITE_BLEND2, ageInTicks);
        this.animate(entity.roarAnimationState, TyrannosaurusIdleAnimations.ROAR_BLEND, ageInTicks);
        this.animate(entity.sitStartAnimationState, TyrannosaurusIdleAnimations.SIT_START, ageInTicks);
        this.animate(entity.sitAnimationState, TyrannosaurusIdleAnimations.SIT, ageInTicks);
        this.animate(entity.sitEndAnimationState, TyrannosaurusIdleAnimations.SIT_END, ageInTicks);
        this.animate(entity.knockoutAnimationState, TyrannosaurusAnimations.KNOCKOUT_START, ageInTicks);
        this.animate(entity.knockedOutAnimationState, TyrannosaurusAnimations.KNOCKOUT, ageInTicks);
        this.animate(entity.reviveAnimationState, TyrannosaurusAnimations.KNOCKOUT_END, ageInTicks);
        this.animate(entity.swimAnimationState, TyrannosaurusAnimations.SWIM, ageInTicks);

        this.animate(entity.stompLeftAnimationState, TyrannosaurusAttackAnimations.STOMP_LEFT, ageInTicks);
        this.animate(entity.stompRightAnimationState, TyrannosaurusAttackAnimations.STOMP_RIGHT, ageInTicks);

        this.animate(entity.maulStartAnimationState, TyrannosaurusAttackAnimations.MAUL_START, ageInTicks);
        this.animate(entity.maulChargeAnimationState, TyrannosaurusAttackAnimations.CHARGE_MAUL, ageInTicks);
        this.animate(entity.maulAnimationState, TyrannosaurusAttackAnimations.MAUL_END, ageInTicks);
        this.animate(entity.maulFailAnimationState, TyrannosaurusAttackAnimations.MAUL_FAIL, ageInTicks);

        this.animate(entity.tackleAnimationState, TyrannosaurusAttackAnimations.TACKLE_STANDALONE, ageInTicks);

        if (!entity.isKnockedOut() && entity.getIdleState() != 1) {
            this.neck.xRot += headPitch * ((float) Math.PI / 180F) / 2;
            this.neck.yRot += netHeadYaw * ((float) Math.PI / 180F) - (netHeadYaw * ((float) Math.PI / 180F)) / 2;
        }

        float partialTicks = ageInTicks - entity.tickCount;
        float tailYaw = entity.getTailYaw(partialTicks);
        this.tail1.yRot = Mth.lerp(0.2F, this.tail1.yRot, tailYaw * 0.35F);
        this.tail2.yRot = Mth.lerp(0.2F, this.tail2.yRot, tailYaw * 0.30F);
        this.tail3.yRot = Mth.lerp(0.2F, this.tail3.yRot, tailYaw * 0.25F);
	}

    private boolean canAnimateWalk(Tyrannosaurus entity) {
        return !entity.isMaulCharging() && entity.getPose() != UP3Poses.MAUL_CHARGE.get();
    }

    public Vec3 getRiderPosition(Vec3 offset) {
        PoseStack poseStack = new PoseStack();
        poseStack.pushPose();
        this.body_main.translateAndRotate(poseStack);
        this.body.translateAndRotate(poseStack);
        this.torso.translateAndRotate(poseStack);
        Vector4f armOffsetVec = new Vector4f((float) offset.x, (float) offset.y, (float) offset.z, 1.0F);
        armOffsetVec.mul(poseStack.last().pose());
        Vec3 vec3 = new Vec3(armOffsetVec.x(), armOffsetVec.y(), armOffsetVec.z());
        poseStack.popPose();
        return vec3;
    }

    public void translateToMouth(PoseStack poseStack) {
        this.body.translateAndRotate(poseStack);
        this.neck.translateAndRotate(poseStack);
        this.head.translateAndRotate(poseStack);
        this.snout.translateAndRotate(poseStack);
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}