package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class AP2Entities {
    public static final String MOD_ID = "average_prehistory";
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MOD_ID);

    public static final RegistryObject<EntityType<Tyrannosaurus>> TYRANNOSAURUS = ENTITY_TYPE.register(
            "tyrannosaurus", () -> EntityType.Builder.of(Tyrannosaurus::new, MobCategory.CREATURE)
                    .sized(3.1F, 4.5F)
                    .clientTrackingRange(10)
                    .build(new ResourceLocation(MOD_ID, "tyrannosaurus").toString())
    );

    private AP2Entities() {}
}
