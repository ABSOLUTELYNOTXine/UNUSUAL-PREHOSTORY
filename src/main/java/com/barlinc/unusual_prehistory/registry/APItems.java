package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.items.EmbryoItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class APItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "average_prehistory");

    public static final RegistryObject<Item> MOSASAURUS_SPAWN_EGG = ITEMS.register("mosasaurus_spawn_egg",
            () -> new ForgeSpawnEggItem(APEntities.MOSASAURUS, 0x0a100d, 0x808584, new Item.Properties()));
    public static final RegistryObject<Item> MOSASAURUS_EMBRYO = ITEMS.register("mosasaurus_embryo",
            () -> new EmbryoItem(new Item.Properties(), APEntities.MOSASAURUS));
    public static final RegistryObject<Item> SURGE_FOSSIL = ITEMS.register("surge_fossil",
            () -> new Item(new Item.Properties()));

    private APItems() {
    }
}
