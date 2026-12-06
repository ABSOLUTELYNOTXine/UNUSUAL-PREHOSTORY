package com.barlinc.unusual_prehistory.registry;

import com.barlinc.unusual_prehistory.blocks.egg.EggBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public final class AP2Blocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, AP2Entities.MOD_ID);

    public static final RegistryObject<Block> TRICERATOPS_EGG = registerEggBlock("triceratops_egg",
            () -> new EggBlock(UP2BlockProperties.EGG, UP2Entities.TRICERATOPS::get, 12, 14, false));
    public static final RegistryObject<Block> TYRANNOSAURUS_EGG = registerEggBlock("tyrannosaurus_egg",
            () -> new EggBlock(UP2BlockProperties.EGG, AP2Entities.TYRANNOSAURUS::get, 14, 16, false));

    private static RegistryObject<Block> registerEggBlock(String name, Supplier<? extends Block> supplier) {
        RegistryObject<Block> block = BLOCKS.register(name, supplier);
        AP2Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private AP2Blocks() {}
}
