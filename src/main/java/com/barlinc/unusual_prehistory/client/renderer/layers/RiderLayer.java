package com.barlinc.unusual_prehistory.client.renderer.layers;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.Entity;

public abstract class RiderLayer<T extends Entity, M extends EntityModel<T>> extends com.barlinc.unusual_prehistory.client.renderer.entity.layers.RiderLayer<T, M> {

    public RiderLayer(RenderLayerParent<T, M> parent) {
        super(parent);
    }
}
