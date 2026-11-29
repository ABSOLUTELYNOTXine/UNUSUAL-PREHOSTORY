package com.barlinc.unusual_prehistory.effects;

import com.barlinc.unusual_prehistory.registry.tags.UP2EntityTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class Paralysis extends MobEffect {

    private static final UUID PARALYSIS_MODIFIER = UUID.fromString("9c5dce41-14db-46a7-a6e0-665c3bc6b907");

    public Paralysis() {
        super(MobEffectCategory.HARMFUL, 0xffd649);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.getType().is(UP2EntityTags.UNAFFECTED_BY_PARALYSIS)) {
            return;
        }
        if (!(entity instanceof Player player && player.getAbilities().invulnerable) && entity.getHealth() > 1.0F) {
            entity.hurt(entity.damageSources().magic(), 1.0F);
        }
        AttributeInstance speed = entity.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            speed.removeModifier(PARALYSIS_MODIFIER);
            speed.addTransientModifier(new AttributeModifier(PARALYSIS_MODIFIER, "Paralysis movement speed decrease", -0.8F, AttributeModifier.Operation.MULTIPLY_TOTAL));
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        int interval = 60 >> amplifier;
        return interval <= 0 || duration % interval == 0;
    }

    @Override
    public void removeAttributeModifiers(@NotNull LivingEntity entity, @NotNull AttributeMap attributeMap, int amplifier) {
        super.removeAttributeModifiers(entity, attributeMap, amplifier);
        AttributeInstance speed = entity.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            speed.removeModifier(PARALYSIS_MODIFIER);
        }
    }
}
