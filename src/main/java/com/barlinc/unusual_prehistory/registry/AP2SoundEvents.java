package com.barlinc.unusual_prehistory.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class AP2SoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, AP2Entities.MOD_ID);
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_BITE = register("tyrannosaurus_bite");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_DEATH = register("tyrannosaurus_death");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_HURT = register("tyrannosaurus_hurt");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_IDLE = register("tyrannosaurus_idle");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_STEP = register("tyrannosaurus_step");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AP2Entities.MOD_ID, name)));
    }

    private AP2SoundEvents() {}
}
