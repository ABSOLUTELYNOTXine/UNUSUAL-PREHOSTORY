package com.barlinc.unusual_prehistory.items;

import com.barlinc.unusual_prehistory.registry.UP2MobEffects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

/**
 * A fictional travel tonic that temporarily reveals an unstable alternate reality.
 * Sweet and Foul variants retain their original registry IDs.
 */
public class GroogedBottleItem extends Item {
    private static final int DURATION_TICKS = 2600;
    private final boolean strongerPresentation;

    public GroogedBottleItem(Properties properties, boolean strongerPresentation) {
        super(properties);
        this.strongerPresentation = strongerPresentation;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide && entity instanceof Player player) {
            player.addEffect(new MobEffectInstance(
                    UP2MobEffects.GROOGED.get(),
                    DURATION_TICKS,
                    strongerPresentation ? 1 : 0,
                    false,
                    false,
                    false
            ));
        }

        if (entity instanceof Player player) {
            return ItemUtils.createFilledResult(stack, player, new ItemStack(Items.GLASS_BOTTLE));
        }
        return stack;
    }
}