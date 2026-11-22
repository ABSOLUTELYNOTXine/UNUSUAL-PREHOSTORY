package com.platypushasnohat.average_prehistory.datagen;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.registry.APEntities;
import com.platypushasnohat.average_prehistory.registry.tags.APEntityTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class APEntityTagProvider extends EntityTypeTagsProvider {

    public APEntityTagProvider(PackOutput packOutput, CompletableFuture<Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, provider, AveragePrehistory.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(@NotNull Provider provider) {

        this.tag(APEntityTags.TYRANNOSAURUS_CAN_PICK_UP)
            .addOptional(new ResourceLocation("twilightforest", "alpha_yeti"))
            .addOptional(new ResourceLocation("species", "quake"))
            .addOptional(new ResourceLocation("alexscaves", "tremorsaurus"));

        this.tag(APEntityTags.TYRANNOSAURUS_CANT_PICK_UP).add(
                APEntities.TRICERATOPS.get(),
                APEntities.TYRANNOSAURUS.get(),
                EntityType.ENDER_DRAGON
        ).addOptional(new ResourceLocation("species", "quake"))
                .addOptional(new ResourceLocation("species", "cruncher"));
    }
}
