package com.platypushasnohat.average_prehistory.registry.enums;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;

public class APTiers {

    public static class APItemTiers {
        public static final Tier TYRANT = new APItemTier(3, 1561, 8.0F, 3.0F, 15, () -> Ingredient.of(Tags.Items.GEMS_DIAMOND));
    }
}
