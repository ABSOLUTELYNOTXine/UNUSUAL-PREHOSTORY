package com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.client.models.entity.bedrock.VelociraptorModel;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;
import com.barlinc.unusual_prehistory.registry.UP2ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class VelociraptorRenderer extends MobRenderer<Velociraptor, VelociraptorModel> {
    private static final ResourceLocation NORMAL = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor.png");
    private static final ResourceLocation SPOTTED = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_spotted.png");
    private static final ResourceLocation STRIPED = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_striped.png");

    public VelociraptorRenderer(EntityRendererProvider.Context context) {
        super(context, new VelociraptorModel(context.bakeLayer(UP2ModelLayers.VELOCIRAPTOR)), 0.45F);
    }

    @Override
    public ResourceLocation getTextureLocation(Velociraptor entity) {
        return switch (entity.getAppearanceVariant()) {
            case 1 -> SPOTTED;
            case 2 -> STRIPED;
            default -> NORMAL;
        };
    }
}
