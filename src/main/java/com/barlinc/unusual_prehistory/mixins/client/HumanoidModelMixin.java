package com.barlinc.unusual_prehistory.mixins.client;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Ichthyosaurus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin<T extends LivingEntity> {

    @Shadow public ModelPart rightArm;
    @Shadow public ModelPart leftArm;
    @Shadow public ModelPart head;
    @Shadow public ModelPart hat;
    @Shadow public ModelPart leftLeg;
    @Shadow public ModelPart rightLeg;

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void unusualPrehistory$applyIchthyosaurusRiderPose(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (!(entity instanceof Player player) || !player.isPassenger() || !(player.getVehicle() instanceof Ichthyosaurus)) {
            return;
        }

        if (Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            this.rightArm.zRot = Mth.DEG_TO_RAD * -12.0F;
            this.leftArm.zRot = Mth.DEG_TO_RAD * 12.0F;
            return;
        }

        this.leftArm.xRot = Mth.DEG_TO_RAD * 200.0F;
        this.rightArm.xRot = Mth.DEG_TO_RAD * 200.0F;
        this.rightArm.zRot = Mth.DEG_TO_RAD * 25.0F;
        this.leftArm.zRot = Mth.DEG_TO_RAD * -25.0F;
        this.head.xRot = Mth.DEG_TO_RAD * -85.0F;
        this.hat.copyFrom(this.head);
        this.leftLeg.xRot = Mth.DEG_TO_RAD * (15.0F * Mth.cos(ageInTicks * 0.4F + Mth.PI));
        this.rightLeg.xRot = Mth.DEG_TO_RAD * (15.0F * Mth.cos(ageInTicks * 0.4F));
    }
}
