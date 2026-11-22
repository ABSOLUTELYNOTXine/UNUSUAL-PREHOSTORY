package com.platypushasnohat.average_prehistory;

import com.platypushasnohat.average_prehistory.datagen.*;
import com.platypushasnohat.average_prehistory.registry.*;
import com.platypushasnohat.average_prehistory.utils.ClientProxy;
import com.platypushasnohat.average_prehistory.utils.CommonProxy;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

@Mod(AveragePrehistory.MOD_ID)
public class AveragePrehistory {

    public static final String MOD_ID = "average_prehistory";
    public static final CommonProxy PROXY = DistExecutor.safeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);

    public AveragePrehistory() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        IEventBus eventBus = MinecraftForge.EVENT_BUS;
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::dataSetup);

        AveragePrehistoryTab.CREATIVE_TABS.register(bus);
        APEntities.ENTITY_TYPE.register(bus);
        APItems.ITEMS.register(bus);
        APBlocks.BLOCKS.register(bus);
        APMobEffects.MOB_EFFECTS.register(bus);
        APSoundEvents.SOUND_EVENTS.register(bus);

        eventBus.register(this);
        MinecraftForge.EVENT_BUS.register(PROXY);
        PROXY.init();
    }

    public void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(PROXY::clientInit);
    }

    private void dataSetup(GatherDataEvent data) {
        DataGenerator generator = data.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = data.getLookupProvider();
        ExistingFileHelper helper = data.getExistingFileHelper();

        boolean client = data.includeClient();
        generator.addProvider(client, new APItemModelProvider(data));
        generator.addProvider(client, new APLanguageProvider(data));
        generator.addProvider(client, new APSoundDefinitionsProvider(output, helper));

        boolean server = data.includeServer();
        generator.addProvider(server, new APEntityTagProvider(output, provider, helper));
        generator.addProvider(server, new APRecipeProvider(output));
    }

    public static ResourceLocation modPrefix(String name) {
        return new ResourceLocation(MOD_ID, name.toLowerCase(Locale.ROOT));
    }
}

