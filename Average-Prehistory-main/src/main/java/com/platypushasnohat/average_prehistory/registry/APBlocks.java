package com.platypushasnohat.average_prehistory.registry;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.barlinc.unusual_prehistory.blocks.EggBlock;
import com.barlinc.unusual_prehistory.registry.UP2BlockProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class APBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, AveragePrehistory.MOD_ID);
    public static List<RegistryObject<? extends Block>> BLOCK_TRANSLATIONS = new ArrayList<>();

    public static final RegistryObject<Block> TRICERATOPS_EGG = registerBlock("triceratops_egg", () -> new EggBlock(UP2BlockProperties.EGG, APEntities.TRICERATOPS::get, 12, 14, false));
    public static final RegistryObject<Block> TYRANNOSAURUS_EGG = registerBlock("tyrannosaurus_egg", () -> new EggBlock(UP2BlockProperties.EGG, APEntities.TYRANNOSAURUS::get, 14, 16, false));

    private static <B extends Block> RegistryObject<B> registerBlock(String name, Supplier<? extends B> supplier) {
        RegistryObject<B> block = BLOCKS.register(name, supplier);
        APItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        BLOCK_TRANSLATIONS.add(block);
        return block;
    }
}
