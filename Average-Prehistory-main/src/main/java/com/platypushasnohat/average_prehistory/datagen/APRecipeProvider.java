package com.platypushasnohat.average_prehistory.datagen;

import com.barlinc.unusual_prehistory.datagen.UP2RecipeProvider;
import com.platypushasnohat.average_prehistory.registry.APBlocks;
import com.platypushasnohat.average_prehistory.registry.APItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraftforge.common.Tags;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

import static net.minecraft.data.recipes.RecipeCategory.COMBAT;

public class APRecipeProvider extends UP2RecipeProvider {

    public APRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> consumer) {
        ShapedRecipeBuilder.shaped(COMBAT, APItems.TYRANT_BLADE.get()).define('O', Tags.Items.OBSIDIAN).define('T', APItems.TYRANT_CROWN.get()).define('D', Tags.Items.GEMS_DIAMOND).define('R', Tags.Items.RODS_WOODEN).pattern(" OD").pattern("ODT").pattern("RT ").unlockedBy("has_tyrant_crown", has(APItems.TYRANT_CROWN.get())).save(consumer);

        transmogrification(consumer, APItems.SURGE_FOSSIL.get(), APItems.MOSASAURUS_EMBRYO.get(), 2400);
        transmogrification(consumer, APItems.TRI_HORNED_FOSSIL.get(), APBlocks.TRICERATOPS_EGG.get().asItem(), 2400);
        transmogrification(consumer, APItems.TYRANT_FOSSIL.get(), APBlocks.TYRANNOSAURUS_EGG.get().asItem(), 2400);
    }
}
