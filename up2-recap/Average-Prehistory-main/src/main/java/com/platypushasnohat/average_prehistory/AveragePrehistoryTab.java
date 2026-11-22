package com.platypushasnohat.average_prehistory;

import com.platypushasnohat.average_prehistory.registry.APBlocks;
import com.platypushasnohat.average_prehistory.registry.APItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class AveragePrehistoryTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AveragePrehistory.MOD_ID);

    public static final RegistryObject<CreativeModeTab> AVERAGE_PREHISTORY_TAB = CREATIVE_TABS.register("average_prehistory",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(APItems.AVERAGE_PREHISTORY.get()))
                    .title(Component.translatable("itemGroup.average_prehistory"))
                    .displayItems((parameters, output) -> {

                        // Spawn eggs
                        APItems.ITEMS.getEntries().forEach(spawnEgg -> {
                            if ((spawnEgg.get() instanceof ForgeSpawnEggItem)) {
                                output.accept(spawnEgg.get());
                            }
                        });

                        output.accept(APItems.SURGE_FOSSIL.get());
//                        output.accept(APItems.TRI_HORNED_FOSSIL.get());
                        output.accept(APItems.TYRANT_FOSSIL.get());
                        output.accept(APItems.MOSASAURUS_EMBRYO.get());
//                        output.accept(APBlocks.TRICERATOPS_EGG.get());
                        output.accept(APBlocks.TYRANNOSAURUS_EGG.get());
//                        output.accept(APItems.HORRID_HORN.get());
                        output.accept(APItems.TYRANT_CROWN.get());
                        output.accept(APItems.TYRANT_BLADE.get());

                    }).build());
}