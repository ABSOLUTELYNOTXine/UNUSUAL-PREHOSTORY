package com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.layers;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.client.renderer.layers.RiderLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory.MosasaurusModel;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Mosasaurus;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class MosasaurusHeldMobLayer extends RiderLayer<Mosasaurus, MosasaurusModel> {

    public MosasaurusHeldMobLayer(RenderLayerParent<Mosasaurus, MosasaurusModel> parent) {
        super(parent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int packedLight, Mosasaurus entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        Entity heldMob = entity.getHeldMob(entity);
        if (heldMob != null) {
            float riderRot = heldMob.yRotO + (heldMob.getYRot() - heldMob.yRotO) * partialTicks;
            UnusualPrehistory2.PROXY.releaseRenderingEntity(heldMob.getUUID());
            poseStack.pushPose();
            this.getParentModel().translateToMouth(poseStack);
            poseStack.translate(0.0F, -0.95F * entity.getScale(), -1.9F * entity.getScale());
            poseStack.mulPose(Axis.XN.rotationDegrees(180F));
            poseStack.mulPose(Axis.XN.rotationDegrees(-10F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(90F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(180F));
            poseStack.mulPose(Axis.YP.rotationDegrees(riderRot + 180F));
            poseStack.translate(0, -heldMob.getBbHeight() * 0.6F, 0);
            if (!UnusualPrehistory2.PROXY.isFirstPersonPlayer(heldMob)) {
                renderPassenger(heldMob, 0, 0, 0, 0, partialTicks, poseStack, bufferSource, packedLight);
            }
            poseStack.popPose();
            UnusualPrehistory2.PROXY.blockRenderingEntity(heldMob.getUUID());
        }
    }
}