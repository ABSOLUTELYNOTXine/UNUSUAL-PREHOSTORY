package com.barlinc.unusual_prehistory.registry;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class AP2ModelLayers {
    public static final ModelLayerLocation TYRANNOSAURUS =
            new ModelLayerLocation(new ResourceLocation(AP2Entities.MOD_ID, "tyrannosaurus"), "main");

    private AP2ModelLayers() {}
}
