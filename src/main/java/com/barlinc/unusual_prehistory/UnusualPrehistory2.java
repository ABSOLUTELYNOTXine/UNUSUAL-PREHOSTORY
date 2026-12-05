package com.barlinc.unusual_prehistory;

import com.barlinc.unusual_prehistory.datagen.*;
import com.barlinc.unusual_prehistory.registry.*;
import com.barlinc.unusual_prehistory.utils.ClientProxy;
import com.barlinc.unusual_prehistory.utils.CommonProxy;
import com.barlinc.unusual_prehistory.utils.UP2LoadedMods;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

@Mod(UnusualPrehistory2.MOD_ID)
public class UnusualPrehistory2 {

    public static final String MOD_ID = "unusual_prehistory";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static CommonProxy PROXY = DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);

    public UnusualPrehistory2() {
        GeckoLib.initialize();
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus eventBus = MinecraftForge.EVENT_BUS;
        eventBus.addListener(this::onMissingMappings);
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::loadComplete);
        bus.addListener(this::dataSetup);
        bus.addListener(UP2MobVariants::registerVariantRegistries);

        UP2Entities.ENTITY_TYPE.register(bus);
        AP2Entities.ENTITY_TYPE.register(bus);
        UP2Blocks.BLOCKS.register(bus);
        AP2Blocks.BLOCKS.register(bus);
        UP2Items.ITEMS.register(bus);
        AP2Items.ITEMS.register(bus);
        UP2Fluids.FLUIDS.register(bus);
        UP2Fluids.TYPES.register(bus);
        UP2BlockEntities.BLOCK_ENTITIES.register(bus);
        UP2MobEffects.MOB_EFFECTS.register(bus);
        AP2MobEffects.MOB_EFFECTS.register(bus);
        UP2MenuTypes.MENUS.register(bus);
        UP2Recipes.RECIPE_TYPES.register(bus);
        UP2Recipes.RECIPE_SERIALIZERS.register(bus);
        UP2Features.FEATURES.register(bus);
        UP2Trees.TREE_DECORATORS.register(bus);
        UP2Trees.TRUNK_PLACERS.register(bus);
        UP2Trees.FOLIAGE_PLACERS.register(bus);
        UP2Structures.STRUCTURE_TYPES.register(bus);
        UP2StructureProcessors.PROCESSOR_TYPES.register(bus);
        UP2LootModifiers.LOOT_MODIFIERS.register(bus);
        UP2SoundEvents.SOUND_EVENTS.register(bus);
        AP2SoundEvents.SOUND_EVENTS.register(bus);
        UP2Particles.PARTICLE_TYPES.register(bus);
        UnusualPrehistory2Tab.CREATIVE_TABS.register(bus);
        UP2BannerPatterns.BANNER_PATTERNS.register(bus);
        PROXY.commonInit();
        eventBus.register(this);
    }

    private void onMissingMappings(MissingMappingsEvent event) {
        for (MissingMappingsEvent.Mapping<Item> mapping :
                event.getMappings(ForgeRegistries.Keys.ITEMS, MOD_ID)) {
            if (mapping.getKey().equals(new ResourceLocation(MOD_ID, "fossilized_footprint"))) {
                mapping.remap(UP2Items.FOOTPRINT_FOSSIL.get());
            }
        }
    }

    public void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(UP2Compat::registerCompat);
        UP2Network.registerNetwork();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> PROXY.clientInit());
    }

    private void loadComplete(FMLLoadCompleteEvent event) {
        event.enqueueWork(UP2Fluids::postInit);
        event.enqueueWork(UP2LoadedMods::afterAllModsLoaded);
        event.enqueueWork(UnusualPrehistory2::validateCustomPoses);
    }

    private static void validateCustomPoses() {
        for (UP3Poses pose : UP3Poses.values()) {
            try {
                Pose.valueOf(pose.name());
            } catch (IllegalArgumentException exception) {
                throw new IllegalStateException("PoseMixin did not register required pose: " + pose.name(), exception);
            }
        }
        LOGGER.info("Validated {} custom entity pose names.", UP3Poses.values().length);
    }

    private void dataSetup(GatherDataEvent data) {
        DataGenerator generator = data.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = data.getLookupProvider();
        ExistingFileHelper helper = data.getExistingFileHelper();

        boolean client = data.includeClient();
        generator.addProvider(client, new UP2BlockstateProvider(data));
        generator.addProvider(client, new UP2ItemModelProvider(data));
        generator.addProvider(client, new UP2SoundDefinitionsProvider(output, helper));
        generator.addProvider(client, new UP2LanguageProvider(data));

        boolean server = data.includeServer();

        UP2DatapackProvider datapackEntries = new UP2DatapackProvider(output, provider);
        generator.addProvider(server, datapackEntries);
        provider = datapackEntries.getRegistryProvider();

        UP2BlockTagProvider blockTags = new UP2BlockTagProvider(output, provider, helper);
        generator.addProvider(server, blockTags);
        generator.addProvider(server, new UP2ItemTagProvider(output, provider, blockTags.contentsGetter(), helper));
        generator.addProvider(server, new UP2EntityTagProvider(output, provider, helper));
        generator.addProvider(server, new UP2BiomeTagProvider(output, provider, helper));
        generator.addProvider(server, new UP2BannerPatternTagProvider(output, provider, helper));
        generator.addProvider(server, new UP2DamageTypeTagProvider(output, provider, helper));
        generator.addProvider(server, UP2LootProvider.register(output));
        generator.addProvider(server, new UP2RecipeProvider(output));
        generator.addProvider(server, UP2AdvancementProvider.register(output, provider, helper));
    }

    public static ResourceLocation modPrefix(String name) {
        return new ResourceLocation(MOD_ID, name.toLowerCase(Locale.ROOT));
    }
}

