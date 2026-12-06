package com.barlinc.unusual_prehistory.registry;

import net.minecraft.resources.ResourceLocation;

public final class AP2Resources {
    public static ResourceLocation modPrefix(String path) {
        return new ResourceLocation(AP2Entities.MOD_ID, path);
    }

    private AP2Resources() {}
}
