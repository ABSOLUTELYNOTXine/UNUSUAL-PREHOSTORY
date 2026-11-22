package com.platypushasnohat.average_prehistory.registry;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class APSoundEvents {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, AveragePrehistory.MOD_ID);

    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_HURT = registerSoundEvent("tyrannosaurus_hurt");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_DEATH = registerSoundEvent("tyrannosaurus_death");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_IDLE = registerSoundEvent("tyrannosaurus_idle");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_BITE = registerSoundEvent("tyrannosaurus_bite");
    public static final RegistryObject<SoundEvent> TYRANNOSAURUS_STEP = registerSoundEvent("tyrannosaurus_step");

    private static RegistryObject<SoundEvent> registerSoundEvent(final String soundName) {
        return SOUND_EVENTS.register(soundName, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AveragePrehistory.MOD_ID, soundName)));
    }
}
