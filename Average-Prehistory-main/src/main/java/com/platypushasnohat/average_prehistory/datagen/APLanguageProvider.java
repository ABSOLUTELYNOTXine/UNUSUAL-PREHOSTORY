package com.platypushasnohat.average_prehistory.datagen;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.AveragePrehistoryTab;
import com.platypushasnohat.average_prehistory.registry.*;
import com.barlinc.unusual_prehistory.utils.UP2TextUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import org.apache.commons.lang3.text.WordUtils;
import org.codehaus.plexus.util.StringUtils;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class APLanguageProvider extends LanguageProvider {

    public APLanguageProvider(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), AveragePrehistory.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {

        // creative tab
        creativeTab(AveragePrehistoryTab.AVERAGE_PREHISTORY_TAB.get(), "Average Prehistory");

        // blocks
        APBlocks.BLOCK_TRANSLATIONS.forEach(this::forBlock);

        // items
        APItems.ITEM_TRANSLATIONS.forEach(this::forItem);

        this.addItem(APItems.TRI_HORNED_FOSSIL, "Tri-Horned Fossil");

        // entities
        this.forEntity(APEntities.MOSASAURUS);
        this.forEntity(APEntities.TRICERATOPS);
        this.forEntity(APEntities.TYRANNOSAURUS);

        this.sound(APSoundEvents.TYRANNOSAURUS_IDLE, "Tyrannosaurus grumbles");
        this.sound(APSoundEvents.TYRANNOSAURUS_HURT, "Tyrannosaurus hurts");
        this.sound(APSoundEvents.TYRANNOSAURUS_DEATH, "Tyrannosaurus dies");
        this.sound(APSoundEvents.TYRANNOSAURUS_BITE, "Tyrannosaurus bites");
        this.sound(APSoundEvents.TYRANNOSAURUS_STEP, "Tyrannosaurus steps");

        this.translateEffect(APMobEffects.TYRANT_RAMPAGE, "Gain increased armor and damage as your health gets lower");
    }

    private void forBlock(Supplier<? extends Block> block) {
        addBlock(block, UP2TextUtils.createTranslation(Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(block.get())).getPath()));
    }

    private void forItem(Supplier<? extends Item> item) {
        addItem(item, UP2TextUtils.createTranslation(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item.get())).getPath()));
    }

    private void forEntity(Supplier<? extends EntityType<?>> entity) {
        addEntityType(entity, UP2TextUtils.createTranslation(Objects.requireNonNull(ForgeRegistries.ENTITY_TYPES.getKey(entity.get())).getPath()));
    }

    private void translateEffect(RegistryObject<? extends MobEffect> effect, String desc) {
        this.add(effect.get(), toUpper(ForgeRegistries.MOB_EFFECTS, effect));
        this.add(effect.get().getDescriptionId() + ".description", desc);
    }

    private void translateDamageType(ResourceKey<DamageType> source, Function<String, String> death, BiFunction<String, String, String> killed) {
        String msgId = source.location().getPath();
        this.add("death.attack." + msgId, death.apply("%1$s"));
        this.add("death.attack." + msgId + ".player", killed.apply("%1$s", "%2$s"));
    }

    private String format(ResourceLocation registryName) {
        return WordUtils.capitalizeFully(registryName.getPath().replace("_", " "));
    }

    protected void painting(String name, String author) {
        add("painting." + AveragePrehistory.MOD_ID + "." + name + ".title",  UP2TextUtils.createTranslation(name));
        add("painting." + AveragePrehistory.MOD_ID + "." + name + ".author",  author);
    }

    protected void musicDisc(Supplier<? extends Item> item, String description) {
        String disc = item.get().getDescriptionId();
        add(disc, "Music Disc");
        add(disc + ".desc", description);
    }

    public void creativeTab(CreativeModeTab key, String name){
        add(key.getDisplayName().getString(), name);
    }

    public void sound(Supplier<? extends SoundEvent> key, String subtitle){
        add("subtitles." + key.get().getLocation().getPath(), subtitle);
    }

    private static <T> String toUpper(IForgeRegistry<T> registry, RegistryObject<? extends T> object) {
        return toUpper(registry.getKey(object.get()).getPath());
    }

    private static String toUpper(String string) {
        return StringUtils.capitaliseAllWords(string.replace('_', ' '));
    }
}
