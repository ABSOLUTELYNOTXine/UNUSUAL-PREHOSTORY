package com.barlinc.unusual_prehistory.blocks;

import net.minecraft.world.entity.EntityType;

import java.util.function.Supplier;

public class EggBlock extends com.barlinc.unusual_prehistory.blocks.egg.EggBlock {

    public EggBlock(Properties properties, Supplier<EntityType<?>> hatchedEntity, int widthPx, int heightPx, boolean canTrample) {
        super(properties, hatchedEntity, widthPx, heightPx, canTrample);
    }
}
