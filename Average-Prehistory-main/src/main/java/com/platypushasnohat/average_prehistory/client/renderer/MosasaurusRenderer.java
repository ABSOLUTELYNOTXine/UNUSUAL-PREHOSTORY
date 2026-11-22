package com.platypushasnohat.average_prehistory.client.renderer;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.client.models.entity.MosasaurusModel;
import com.platypushasnohat.average_prehistory.client.renderer.layer.MosasaurusHeldMobLayer;
import com.platypushasnohat.average_prehistory.entity.Mosasaurus;
import com.platypushasnohat.average_prehistory.registry.APModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public class MosasaurusRenderer extends MobRenderer<Mosasaurus, MosasaurusModel> {

    private static final ResourceLocation TEXTURE = AveragePrehistory.modPrefix("textures/entity/mosasaurus.png");

    public MosasaurusRenderer(EntityRendererProvider.Context context) {
        super(context, new MosasaurusModel(context.bakeLayer(APModelLayers.MOSASAURUS)), 1.0F);
        this.addLayer(new MosasaurusHeldMobLayer(this));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Mosasaurus entity) {
        return TEXTURE;
    }

    @Override
    protected @Nullable RenderType getRenderType(@NotNull Mosasaurus entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        return RenderType.entityCutoutNoCull(this.getTextureLocation(entity));
    }
}
