package com.platypushasnohat.average_prehistory.registry;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class APModelLayers {

    public static final ModelLayerLocation MOSASAURUS = mainLayer("mosasaurus");
    public static final ModelLayerLocation TRICERATOPS = mainLayer("triceratops");
    public static final ModelLayerLocation TYRANNOSAURUS = mainLayer("tyrannosaurus");

    private static ModelLayerLocation register(String id, String name) {
        return new ModelLayerLocation(AveragePrehistory.modPrefix(id), name);
    }

    private static ModelLayerLocation mainLayer(String id) {
        return register(id, "main");
    }
}
