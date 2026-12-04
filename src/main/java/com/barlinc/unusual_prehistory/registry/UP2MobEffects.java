package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.effects.Fury;
import com.barlinc.unusual_prehistory.effects.Paralysis;
import com.barlinc.unusual_prehistory.effects.Tranquility;
import com.barlinc.unusual_prehistory.effects.Grooged;
import com.barlinc.unusual_prehistory.effects.TyrantRampage;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class UP2MobEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<MobEffect> FURY = MOB_EFFECTS.register("fury", Fury::new);
    public static final RegistryObject<MobEffect> TRANQUILITY = MOB_EFFECTS.register("tranquility", Tranquility::new);
    public static final RegistryObject<MobEffect> PARALYSIS = MOB_EFFECTS.register("paralysis", Paralysis::new);
    public static final RegistryObject<MobEffect> GROOGED = MOB_EFFECTS.register("grooged", Grooged::new);
    public static final RegistryObject<MobEffect> TYRANT_RAMPAGE = MOB_EFFECTS.register("tyrant_rampage", TyrantRampage::new);

}
