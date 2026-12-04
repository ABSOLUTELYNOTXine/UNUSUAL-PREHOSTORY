package com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_1;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.VelociraptorModel;
import com.barlinc.unusual_prehistory.entity.mob.update_1.Velociraptor;
import com.barlinc.unusual_prehistory.registry.UP2ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class VelociraptorRenderer extends MobRenderer<Velociraptor, VelociraptorModel> {
    private static final ResourceLocation NORMAL = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor.png");
    private static final ResourceLocation SPOTTED = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_spotted.png");
    private static final ResourceLocation STRIPED = UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_striped.png");

    public VelociraptorRenderer(EntityRendererProvider.Context context) {
        super(context, new VelociraptorModel(context.bakeLayer(UP2ModelLayers.VELOCIRAPTOR)), 0.45F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Velociraptor entity) {
        return switch (entity.getVariant()) {
            case 1 -> SPOTTED;
            case 2 -> STRIPED;
            default -> NORMAL;
        };
    }
}
