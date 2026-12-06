package com.barlinc.unusual_prehistory.registry.tags;

import com.barlinc.unusual_prehistory.registry.AP2Entities;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public final class AP2EntityTags {
    public static final TagKey<EntityType<?>> TYRANNOSAURUS_CAN_PICK_UP = tag("tyrannosaurus_can_pick_up");
    public static final TagKey<EntityType<?>> TYRANNOSAURUS_CANT_PICK_UP = tag("tyrannosaurus_cant_pick_up");

    private static TagKey<EntityType<?>> tag(String name) {
        return TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(AP2Entities.MOD_ID, name));
    }

    private AP2EntityTags() {}
}
