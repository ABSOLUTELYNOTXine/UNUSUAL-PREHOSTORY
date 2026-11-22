package com.barlinc.unusual_prehistory.client.models.entity.base;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

import java.util.function.Function;

public abstract class UP2Model<E extends Entity> extends com.barlinc.unusual_prehistory.client.models.entity.UP2Model<E> {

    public UP2Model(float youngScaleFactor, float youngBodyYOffset) {
        super(youngScaleFactor, youngBodyYOffset);
    }

    public UP2Model(float youngScaleFactor, float youngBodyYOffset, Function<ResourceLocation, RenderType> renderType) {
        super(youngScaleFactor, youngBodyYOffset, renderType);
    }
}
