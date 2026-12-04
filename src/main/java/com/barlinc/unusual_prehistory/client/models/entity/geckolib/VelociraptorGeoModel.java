package com.barlinc.unusual_prehistory.client.models.entity.geckolib;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class VelociraptorGeoModel extends GeoModel<Velociraptor> {
    private static final ResourceLocation MODEL =
            UnusualPrehistory2.modPrefix("geo/velociraptor.geo.json");
    private static final ResourceLocation ANIMATIONS =
            UnusualPrehistory2.modPrefix("animations/velociraptor.animation.json");
    private static final ResourceLocation NORMAL =
            UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor.png");
    private static final ResourceLocation SPOTTED =
            UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_spotted.png");
    private static final ResourceLocation STRIPED =
            UnusualPrehistory2.modPrefix("textures/entity/mob/velociraptor/velociraptor_striped.png");

    @Override
    public ResourceLocation getModelResource(Velociraptor animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(Velociraptor animatable) {
        return switch (animatable.getAppearanceVariant()) {
            case 1 -> SPOTTED;
            case 2 -> STRIPED;
            default -> NORMAL;
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Velociraptor animatable) {
        return ANIMATIONS;
    }
}
