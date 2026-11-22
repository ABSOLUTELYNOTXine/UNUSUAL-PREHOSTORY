package com.platypushasnohat.average_prehistory.events;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.registry.APItems;
import com.platypushasnohat.average_prehistory.registry.APMobEffects;
import com.platypushasnohat.average_prehistory.registry.APSoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = AveragePrehistory.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEvents {

    @SubscribeEvent
    public static void onLivingHurt(final LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();
        DamageSource source = event.getSource();

        if (source.getEntity() instanceof LivingEntity attacker && attacker.getItemInHand(InteractionHand.MAIN_HAND).getItem() == APItems.TYRANT_BLADE.get()) {
            if (entity.getRandom().nextFloat() < 0.25F) {
                attacker.level().playSound(null, attacker.blockPosition(), APSoundEvents.TYRANNOSAURUS_BITE.get(), SoundSource.PLAYERS, 1.0F, 1.0F / (attacker.level().getRandom().nextFloat() * 0.4F + 0.8F));
                event.setAmount(event.getAmount() * 2);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(final LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (source.getEntity() instanceof LivingEntity attacker && attacker.getItemInHand(InteractionHand.MAIN_HAND).getItem() == APItems.TYRANT_BLADE.get()) {
            attacker.addEffect(new MobEffectInstance(APMobEffects.TYRANT_RAMPAGE.get(), 200));
        }
    }
}
