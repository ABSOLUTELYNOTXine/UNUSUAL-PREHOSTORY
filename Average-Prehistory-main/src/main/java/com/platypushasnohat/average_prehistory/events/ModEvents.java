package com.platypushasnohat.average_prehistory.events;

import com.platypushasnohat.average_prehistory.AveragePrehistory;
import com.platypushasnohat.average_prehistory.entity.Mosasaurus;
import com.platypushasnohat.average_prehistory.entity.Triceratops;
import com.platypushasnohat.average_prehistory.entity.Tyrannosaurus;
import com.platypushasnohat.average_prehistory.registry.APEntities;
import com.barlinc.unusual_prehistory.entity.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = AveragePrehistory.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(APEntities.MOSASAURUS.get(), Mosasaurus.createAttributes().build());
        event.put(APEntities.TRICERATOPS.get(), Triceratops.createAttributes().build());
        event.put(APEntities.TYRANNOSAURUS.get(), Tyrannosaurus.createAttributes().build());
    }
}
