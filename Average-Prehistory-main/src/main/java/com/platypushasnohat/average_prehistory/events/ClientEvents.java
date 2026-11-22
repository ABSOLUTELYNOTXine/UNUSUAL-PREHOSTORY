package com.platypushasnohat.average_prehistory.events;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.client.models.entity.*;
import com.platypushasnohat.average_prehistory.client.renderer.*;
import com.platypushasnohat.average_prehistory.registry.APEntities;
import com.platypushasnohat.average_prehistory.registry.APModelLayers;
import com.barlinc.unusual_prehistory.client.renderer.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = AveragePrehistory.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(APEntities.MOSASAURUS.get(), MosasaurusRenderer::new);
        event.registerEntityRenderer(APEntities.TRICERATOPS.get(), TriceratopsRenderer::new);
        event.registerEntityRenderer(APEntities.TYRANNOSAURUS.get(), TyrannosaurusRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(APModelLayers.MOSASAURUS, MosasaurusModel::createBodyLayer);
        event.registerLayerDefinition(APModelLayers.TRICERATOPS, TriceratopsModel::createBodyLayer);
        event.registerLayerDefinition(APModelLayers.TYRANNOSAURUS, TyrannosaurusModel::createBodyLayer);
    }
}
