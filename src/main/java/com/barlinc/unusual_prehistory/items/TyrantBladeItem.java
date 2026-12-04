package com.barlinc.unusual_prehistory.items;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;

public class TyrantBladeItem extends SwordItem {
    private static final Tier TYRANT_TIER = new Tier() {
        @Override public int getUses() { return 1561; }
        @Override public float getSpeed() { return 8.0F; }
        @Override public float getAttackDamageBonus() { return 3.0F; }
        @Override public int getLevel() { return 3; }
        @Override public int getEnchantmentValue() { return 15; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Tags.Items.GEMS_DIAMOND); }
    };

    public TyrantBladeItem(Properties properties) {
        super(TYRANT_TIER, 4, -3.0F, properties);
    }
}
