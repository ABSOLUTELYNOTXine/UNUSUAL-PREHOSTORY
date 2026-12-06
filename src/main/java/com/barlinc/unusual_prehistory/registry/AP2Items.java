package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.items.TyrantBladeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class AP2Items {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AP2Entities.MOD_ID);

    public static final RegistryObject<Item> TYRANNOSAURUS_SPAWN_EGG = ITEMS.register("tyrannosaurus_spawn_egg",
            () -> new ForgeSpawnEggItem(AP2Entities.TYRANNOSAURUS, 0x421f2a, 0xd94e00, new Item.Properties()));
    public static final RegistryObject<Item> TYRANT_FOSSIL = ITEMS.register("tyrant_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TRI_HORNED_FOSSIL = ITEMS.register("tri_horned_fossil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANT_CROWN = ITEMS.register("tyrant_crown",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANT_BLADE = ITEMS.register("tyrant_blade",
            () -> new TyrantBladeItem(new Item.Properties().stacksTo(1)));

    private AP2Items() {}
}
