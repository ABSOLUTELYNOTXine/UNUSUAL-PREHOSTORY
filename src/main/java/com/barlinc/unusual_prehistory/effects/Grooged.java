package com.barlinc.unusual_prehistory.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * A short-lived portal-travel state for the Sweet and Foul Grog bottles.
 * All presentation is client-side; this effect does not modify gameplay stats.
 */
public class Grooged extends MobEffect {
    public Grooged() {
        super(MobEffectCategory.NEUTRAL, 0x7548B8);
    }
}