package com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.layers;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.client.renderer.entity.layers.RiderLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory.TyrannosaurusModel;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class TyrannosaurusHeldMobLayer extends RiderLayer<Tyrannosaurus, TyrannosaurusModel> {

    public TyrannosaurusHeldMobLayer(RenderLayerParent<Tyrannosaurus, TyrannosaurusModel> parent) {
        super(parent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int packedLight, Tyrannosaurus entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        Entity heldMob = entity.getHeldMob();
        if (heldMob != null) {
            float riderRot = heldMob.yRotO + (heldMob.getYRot() - heldMob.yRotO) * partialTicks;
            boolean holdSideways = heldMob.getBbHeight() > heldMob.getBbWidth() + 0.2F;
            UnusualPrehistory2.PROXY.releaseRenderingEntity(heldMob.getUUID());
            poseStack.pushPose();
            try {
                getParentModel().translateToMouth(poseStack);
                poseStack.translate(0, heldMob.getBbWidth() * 0.35F - 0.38F, -0.2F);
                if (holdSideways) {
                    poseStack.mulPose(Axis.ZP.rotationDegrees(90F));
                }
                poseStack.mulPose(Axis.ZP.rotationDegrees(180F));
                poseStack.mulPose(Axis.YP.rotationDegrees(riderRot + 180F));
                if (!holdSideways) {
                    poseStack.mulPose(Axis.YP.rotationDegrees(90F));
                }
                poseStack.translate(0, -heldMob.getBbHeight() * 0.5F, 0);
                if (!UnusualPrehistory2.PROXY.isFirstPersonPlayer(heldMob)) {
                    renderPassenger(heldMob, 0, 0, 0, 0, partialTicks, poseStack, bufferSource, packedLight);
                }
            } finally {
                poseStack.popPose();
                UnusualPrehistory2.PROXY.blockRenderingEntity(heldMob.getUUID());
            }
        }
    }
}