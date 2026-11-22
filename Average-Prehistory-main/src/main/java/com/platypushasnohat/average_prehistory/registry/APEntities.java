package com.platypushasnohat.average_prehistory.registry;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.entity.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = AveragePrehistory.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class APEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, AveragePrehistory.MOD_ID);

    public static final RegistryObject<EntityType<Mosasaurus>> MOSASAURUS = ENTITY_TYPE.register(
            "mosasaurus", () ->
            EntityType.Builder.of(Mosasaurus::new, MobCategory.CREATURE)
                    .sized(3.1F, 2.7F)
                    .clientTrackingRange(10)
                    .build(new ResourceLocation(AveragePrehistory.MOD_ID, "mosasaurus").toString())
    );

    public static final RegistryObject<EntityType<Triceratops>> TRICERATOPS = ENTITY_TYPE.register(
            "triceratops", () ->
            EntityType.Builder.of(Triceratops::new, MobCategory.CREATURE)
                    .sized(2.8F, 3.7F)
                    .clientTrackingRange(10)
                    .build(new ResourceLocation(AveragePrehistory.MOD_ID, "triceratops").toString())
    );

    public static final RegistryObject<EntityType<Tyrannosaurus>> TYRANNOSAURUS = ENTITY_TYPE.register(
            "tyrannosaurus", () ->
            EntityType.Builder.of(Tyrannosaurus::new, MobCategory.CREATURE)
                    .sized(3.1F, 4.5F)
                    .clientTrackingRange(10)
                    .build(new ResourceLocation(AveragePrehistory.MOD_ID, "tyrannosaurus").toString())
    );
}
