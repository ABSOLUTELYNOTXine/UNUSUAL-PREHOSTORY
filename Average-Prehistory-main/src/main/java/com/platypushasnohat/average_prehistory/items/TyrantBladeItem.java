package com.platypushasnohat.average_prehistory.items;

import com.platypushasnohat.average_prehistory.registry.enums.APTiers;
import net.minecraft.world.item.SwordItem;

public class TyrantBladeItem extends SwordItem {

    public TyrantBladeItem(Properties properties) {
        super(APTiers.APItemTiers.TYRANT, 4, -3.0F, properties);
    }
}
