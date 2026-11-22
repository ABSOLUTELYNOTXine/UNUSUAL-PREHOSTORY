package com.platypushasnohat.average_prehistory.registry;

import com.barlinc.unusual_prehistory.items.EmbryoItem;
import com.barlinc.unusual_prehistory.items.ThrowableEggItem;
import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.items.TyrantBladeItem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class APItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AveragePrehistory.MOD_ID);
    public static List<RegistryObject<? extends Item>> ITEM_TRANSLATIONS = new ArrayList<>();

    public static final RegistryObject<Item> AVERAGE_PREHISTORY = registerItem("average_prehistory", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MOSASAURUS_SPAWN_EGG = registerSpawnEggItem("mosasaurus", APEntities.MOSASAURUS, 0x0a100d, 0x808584);
    //    public static final RegistryObject<Item> TRICERATOPS_SPAWN_EGG = registerSpawnEggItem("triceratops", APEntities.TRICERATOPS, 0x43471e, 0xd6c613);
    public static final RegistryObject<Item> TYRANNOSAURUS_SPAWN_EGG = registerSpawnEggItem("tyrannosaurus", APEntities.TYRANNOSAURUS, 0x421f2a, 0xd94e00);

    public static final RegistryObject<Item> MOSASAURUS_EMBRYO = registerEmbryoItem("mosasaurus", APEntities.MOSASAURUS);
    public static final RegistryObject<Item> SURGE_FOSSIL = registerFossilItem("surge");

    public static final RegistryObject<Item> TRI_HORNED_FOSSIL = registerFossilItemNoLang("tri_horned");
    public static final RegistryObject<Item> TYRANT_FOSSIL = registerFossilItem("tyrant");

    public static final RegistryObject<Item> HORRID_HORN = registerItem("horrid_horn", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANT_CROWN = registerItem("tyrant_crown", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TYRANT_BLADE = registerItem("tyrant_blade", () -> new TyrantBladeItem(new Item.Properties().stacksTo(1)));

    private static <I extends Item> RegistryObject<I> registerItem(String name, Supplier<? extends I> supplier) {
        RegistryObject<I> item = ITEMS.register(name, supplier);
        ITEM_TRANSLATIONS.add(item);
        return item;
    }

    private static RegistryObject<Item> registerEggItem(String name, Supplier<? extends EntityType<?>> entityType) {
        return registerItem(name + "_egg", () -> new ThrowableEggItem(new Item.Properties().stacksTo(16), entityType));
    }

    private static RegistryObject<Item> registerEmbryoItem(String name, Supplier<? extends EntityType<?>> entityType) {
        return registerItem(name + "_embryo", () -> new EmbryoItem(new Item.Properties(), entityType));
    }

    private static <I extends Item> RegistryObject<I> registerItemNoLang(String name, Supplier<? extends I> supplier) {
        return ITEMS.register(name, supplier);
    }

    private static RegistryObject<Item> registerSpawnEggItem(String name, Supplier<? extends EntityType<? extends Mob>> type, int baseColor, int spotColor) {
        return registerItem(name + "_spawn_egg", () -> new ForgeSpawnEggItem(type, baseColor, spotColor, new Item.Properties()));
    }

    private static RegistryObject<Item> registerFossilItem(String name) {
        return registerItem(name + "_fossil", () -> new Item(new Item.Properties()));
    }

    private static RegistryObject<Item> registerFossilItemNoLang(String name) {
        return registerItemNoLang(name + "_fossil", () -> new Item(new Item.Properties()));
    }

    public static Item.Properties registerFoodValue(FoodProperties food) {
        return new Item.Properties().food(food);
    }
}
