package com.platypushasnohat.average_prehistory.registry.tags;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class APEntityTags {

    // AP tags
    public static final TagKey<EntityType<?>> TYRANNOSAURUS_CAN_PICK_UP = modEntityTag("tyrannosaurus_can_pick_up");
    public static final TagKey<EntityType<?>> TYRANNOSAURUS_CANT_PICK_UP = modEntityTag("tyrannosaurus_cant_pick_up");

    private static TagKey<EntityType<?>> modEntityTag(String name) {
        return entityTag(AveragePrehistory.MOD_ID, name);
    }

    private static TagKey<EntityType<?>> forgeEntityTag(String name) {
        return entityTag("forge", name);
    }

    public static TagKey<EntityType<?>> entityTag(String modid, String name) {
        return TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(modid, name));
    }
}
