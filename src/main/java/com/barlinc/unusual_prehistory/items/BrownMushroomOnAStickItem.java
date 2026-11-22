package com.barlinc.unusual_prehistory.items;

import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Arthropleura;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class BrownMushroomOnAStickItem extends UP2FoodOnAStickItem {

    private final int consumeItemDamage;

    public BrownMushroomOnAStickItem(Properties properties, int consumeItemDamage) {
        super(properties, consumeItemDamage);
        this.consumeItemDamage = consumeItemDamage;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            if (player.getVehicle() instanceof Arthropleura arthropleura
                    && arthropleura.getRidingPlayer() == player
                    && player.isPassenger()
                    && arthropleura.boost()) {
                itemStack.hurtAndBreak(this.consumeItemDamage, player, brokenPlayer -> brokenPlayer.broadcastBreakEvent(hand));
                arthropleura.playSound(arthropleura.getEatingSound());
                if (itemStack.isEmpty()) {
                    ItemStack replacement = new ItemStack(Items.FISHING_ROD);
                    replacement.setTag(itemStack.getTag());
                    return InteractionResultHolder.success(replacement);
                }
                return InteractionResultHolder.success(itemStack);
            }
            player.awardStat(Stats.ITEM_USED.get(this));
        }
        return InteractionResultHolder.pass(itemStack);
    }
}
