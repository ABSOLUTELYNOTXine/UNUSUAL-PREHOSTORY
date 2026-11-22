package com.platypushasnohat.average_prehistory.registry;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.effects.TyrantRampage;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class APMobEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, AveragePrehistory.MOD_ID);

    public static final RegistryObject<MobEffect> TYRANT_RAMPAGE = MOB_EFFECTS.register("tyrant_rampage", TyrantRampage::new);

}
