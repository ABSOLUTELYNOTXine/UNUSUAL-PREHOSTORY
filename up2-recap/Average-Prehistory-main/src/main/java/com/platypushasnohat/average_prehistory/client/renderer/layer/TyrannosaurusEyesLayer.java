package com.platypushasnohat.average_prehistory.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.client.models.entity.TyrannosaurusModel;
import com.platypushasnohat.average_prehistory.entity.Tyrannosaurus;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class TyrannosaurusEyesLayer extends RenderLayer<Tyrannosaurus, TyrannosaurusModel> {

    private static final RenderType EYES = RenderType.eyes(AveragePrehistory.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus_eyes.png"));
    private static final RenderType ANGRY_EYES = RenderType.eyes(AveragePrehistory.modPrefix("textures/entity/tyrannosaurus/tyrannosaurus_eyes_enraged.png"));

    public TyrannosaurusEyesLayer(RenderLayerParent<Tyrannosaurus, TyrannosaurusModel> parent) {
        super(parent);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, @NotNull Tyrannosaurus entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        VertexConsumer vertexconsumer = bufferSource.getBuffer(this.renderType(entity));
        if (!entity.isKnockedOut()) {
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, 15728640, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    public @NotNull RenderType renderType(Tyrannosaurus entity) {
        return entity.isAngry() ? ANGRY_EYES : EYES;
    }
}