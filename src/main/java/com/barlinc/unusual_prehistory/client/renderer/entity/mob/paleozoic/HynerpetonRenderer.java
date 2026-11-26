package com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic;

import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.HynerpetonModel;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Hynerpeton;
import com.barlinc.unusual_prehistory.registry.UP2ModelLayers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class HynerpetonRenderer extends MobRenderer<Hynerpeton, HynerpetonModel> {

    public HynerpetonRenderer(EntityRendererProvider.Context context) {
        super(context, new HynerpetonModel(context.bakeLayer(UP2ModelLayers.HYNERPETON)), 0.3F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Hynerpeton entity) {
        return entity.getVariantTexture();
    }
}