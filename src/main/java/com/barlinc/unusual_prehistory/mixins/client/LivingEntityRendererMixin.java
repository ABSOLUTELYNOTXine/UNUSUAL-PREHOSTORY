package com.barlinc.unusual_prehistory.mixins.client;

import com.barlinc.unusual_prehistory.client.renderer.entity.layers.CustomPlayerRidePose;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

    @Inject(method = "setupRotations(Lnet/minecraft/world/entity/LivingEntity;Lcom/mojang/blaze3d/vertex/PoseStack;FFF)V", at = @At("HEAD"), cancellable = true)
    private void unusualPrehistory$skipVanillaPassengerRotation(LivingEntity entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks, CallbackInfo ci) {
        if (entity instanceof Player && entity.getVehicle() != null
                && Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity.getVehicle()) instanceof CustomPlayerRidePose) {
            ci.cancel();
        }
    }
}
