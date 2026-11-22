package com.platypushasnohat.average_prehistory.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class TyrantRampage extends MobEffect {

    private static final UUID RAMPAGE_ATTACK_DAMAGE_UUID = UUID.fromString("aee92b75-7a67-4e44-97b6-05df946d604d");
    private static final UUID RAMPAGE_ARMOR_UUID = UUID.fromString("c44a37f6-b1a0-401b-a094-b181e9578414");

    public TyrantRampage() {
        super(MobEffectCategory.BENEFICIAL, 0xff2d00);
    }

    public void applyEffectTick(LivingEntity entity, int level) {
        AttributeInstance armorInstance = entity.getAttribute(Attributes.ARMOR);
        AttributeInstance attackInstance = entity.getAttribute(Attributes.ATTACK_DAMAGE);
        float levelScale = (1F - (entity.getHealth() / entity.getMaxHealth())) * ((1 + level) * 2.5F);

        if (attackInstance != null) {
            this.removeRampageModifiers(entity);
            attackInstance.addTransientModifier(new AttributeModifier(RAMPAGE_ATTACK_DAMAGE_UUID, "Tyrant Rampage attack boost", levelScale, AttributeModifier.Operation.ADDITION));
        }
        if (armorInstance != null) {
            this.removeRampageModifiers(entity);
            armorInstance.addTransientModifier(new AttributeModifier(RAMPAGE_ARMOR_UUID, "Tyrant Rampage armor", levelScale, AttributeModifier.Operation.ADDITION));
        }
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration > 0;
    }

    protected void removeRampageModifiers(LivingEntity living) {
        AttributeInstance attackAttribute = living.getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance speedAttribute = living.getAttribute(Attributes.ARMOR);
        if (attackAttribute != null) {
            if (attackAttribute.getModifier(RAMPAGE_ATTACK_DAMAGE_UUID) != null) {
                attackAttribute.removeModifier(RAMPAGE_ATTACK_DAMAGE_UUID);
            }
        }
        if (speedAttribute != null) {
            if (speedAttribute.getModifier(RAMPAGE_ARMOR_UUID) != null) {
                speedAttribute.removeModifier(RAMPAGE_ARMOR_UUID);
            }
        }
    }

    @Override
    public void addAttributeModifiers(@NotNull LivingEntity entity, @NotNull AttributeMap map, int i) {
        super.addAttributeModifiers(entity, map, i);
    }

    @Override
    public void removeAttributeModifiers(@NotNull LivingEntity entity, @NotNull AttributeMap map, int i) {
        super.removeAttributeModifiers(entity, map, i);
        this.removeRampageModifiers(entity);
    }
}