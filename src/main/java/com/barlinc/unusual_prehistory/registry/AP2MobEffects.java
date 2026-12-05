package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.effects.TyrantRampage;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class AP2MobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, AP2Entities.MOD_ID);
    public static final RegistryObject<MobEffect> TYRANT_RAMPAGE = MOB_EFFECTS.register("tyrant_rampage", TyrantRampage::new);

    private AP2MobEffects() {}
}
