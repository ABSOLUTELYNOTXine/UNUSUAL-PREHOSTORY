package com.barlinc.unusual_prehistory.registry;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class APModelLayers {

    public static final ModelLayerLocation MOSASAURUS = new ModelLayerLocation(new ResourceLocation("average_prehistory", "mosasaurus"), "main");

    private APModelLayers() {
    }
}
