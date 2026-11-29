package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Mosasaurus;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class APEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "average_prehistory");

    public static final RegistryObject<EntityType<Mosasaurus>> MOSASAURUS = ENTITY_TYPE.register("mosasaurus", () ->
            EntityType.Builder.of(Mosasaurus::new, MobCategory.CREATURE)
                    .sized(3.1F, 2.7F)
                    .setTrackingRange(10)
                    .build("average_prehistory:mosasaurus"));

    private APEntities() {
    }
}
