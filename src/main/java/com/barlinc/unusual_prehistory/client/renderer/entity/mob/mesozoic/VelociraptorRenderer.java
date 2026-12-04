package com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.client.models.entity.geckolib.VelociraptorGeoModel;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class VelociraptorRenderer extends GeoEntityRenderer<Velociraptor> {
    public VelociraptorRenderer(EntityRendererProvider.Context context) {
        super(context, new VelociraptorGeoModel());
        this.shadowRadius = 0.45F;
    }

    @Override
    public float getMotionAnimThreshold(Velociraptor animatable) {
        return 0.008F;
    }

    @Override
    public void preRender(PoseStack poseStack, Velociraptor animatable, BakedGeoModel model,
                          MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender,
                          float partialTick, int packedLight, int packedOverlay,
                          float red, float green, float blue, float alpha) {
        float ageScale = animatable.isBaby() ? 0.5F : 1.0F;
        this.scaleWidth = ageScale;
        this.scaleHeight = ageScale;
        super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender,
                partialTick, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
