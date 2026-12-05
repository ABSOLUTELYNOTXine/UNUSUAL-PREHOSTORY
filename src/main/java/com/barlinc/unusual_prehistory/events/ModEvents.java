package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;
import com.barlinc.unusual_prehistory.registry.AP2Entities;


import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;
import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Therizinosaurus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Leedsichthys;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Concavenator;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Cotylorhynchus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Henodus;
import com.barlinc.unusual_prehistory.entity.mob.update_1.*;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Anurognathus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Aquilolamna;
import com.barlinc.unusual_prehistory.entity.mob.multi_era.Ammonite;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Cameroceras;
import com.barlinc.unusual_prehistory.entity.mob.cenozoic.GiantCampanile;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Saltopus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Coelophysis;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Bananogmius;
import com.barlinc.unusual_prehistory.entity.mob.cenozoic.Nihohae;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Hesperornis;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Pachyrhinosaurus;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Hynerpeton;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Arthropleura;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Brontoscorpio;
import com.barlinc.unusual_prehistory.entity.mob.paleozoic.Rhizodus;
import com.barlinc.unusual_prehistory.entity.mob.recently_extinct.Thylacine;
import com.barlinc.unusual_prehistory.entity.mob.cenozoic.WoollyMammoth;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Ichthyosaurus;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Mosasaurus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Lorrainosaurus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Cryptoclidus;
import com.barlinc.unusual_prehistory.entity.mob.ambient.Ampyx;
import com.barlinc.unusual_prehistory.entity.mob.ambient.Setapedites;
import com.barlinc.unusual_prehistory.entity.mob.update_2.Onchopristis;
import com.barlinc.unusual_prehistory.entity.mob.update_3.LivingOoze;
import com.barlinc.unusual_prehistory.entity.mob.update_3.Metriorhynchus;
import com.barlinc.unusual_prehistory.entity.mob.update_3.Tartuosteus;
import com.barlinc.unusual_prehistory.entity.mob.update_4.*;
import com.barlinc.unusual_prehistory.entity.mob.update_5.*;
import com.barlinc.unusual_prehistory.entity.mob.update_5.ambient.Delitzschala;
import com.barlinc.unusual_prehistory.entity.mob.update_5.ambient.Zhangsolva;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = UnusualPrehistory2.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        // Update 1
        event.register(UP2Entities.CARNOTAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Carnotaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.DIPLOCAULUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Diplocaulus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.DROMAEOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Dromaeosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.DUNKLEOSTEUS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Dunkleosteus::checkSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.JAWLESS_FISH.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, JawlessFish::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.KENTROSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Kentrosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Kimmeridgebrachypteraeschnidium::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM_NYMPH.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, KimmeridgebrachypteraeschnidiumNymph::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.MAJUNGASAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Majungasaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.MEGALANIA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Megalania::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.STETHACANTHUS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Stethacanthus::checkSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.TALPANAS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Talpanas::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.TELECREX.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Telecrex::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.UNICORN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Unicorn::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);

        // Update 2
        event.register(UP2Entities.ONCHOPRISTIS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Onchopristis::checkSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);

        // Update 3
        event.register(UP2Entities.METRIORHYNCHUS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Metriorhynchus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.TARTUOSTEUS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Tartuosteus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);

        // Update 4
        event.register(UP2Entities.BRACHIOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Brachiosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.COELACANTHUS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Coelacanthus::checkSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.HIBBERTOPTERUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Hibbertopterus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.KAPROSUCHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Kaprosuchus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.LEPTICTIDIUM.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Leptictidium::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.LOBE_FINNED_FISH.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, LobeFinnedFish::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.LYSTROSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Lystrosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.PACHYCEPHALOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Pachycephalosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.PRAEPUSA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Praepusa::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.PTERODACTYLUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Pterodactylus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.ULUGHBEGSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Ulughbegsaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);

        // Update 5
        event.register(UP2Entities.AEGIROCASSIS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Aegirocassis::checkSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.DESMATOSUCHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Desmatosuchus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.PSILOPTERUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Psilopterus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(UP2Entities.VELOCIRAPTOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Velociraptor::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);

        // Future
//        event.register(UP2Entities.BARINASUCHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Barinasuchus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.COTYLORHYNCHUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Cotylorhynchus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.DIMORPHODON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Dimorphodon::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.ERYON.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Eryon::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.MAMMOTH.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mammoth::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.MANIPULATOR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Manipulator::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.PALAEOPHIS.get(), SpawnPlacements.Type.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Palaeophis::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.THERIZINOSAURUS.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Therizinosaurus::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
//        event.register(UP2Entities.WONAMBI.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Wonambi::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        // Update 1
        event.put(UP2Entities.CARNOTAURUS.get(), Carnotaurus.createAttributes().build());
        event.put(UP2Entities.DIPLOCAULUS.get(), Diplocaulus.createAttributes().build());
        event.put(UP2Entities.DROMAEOSAURUS.get(), Dromaeosaurus.createAttributes().build());
        event.put(UP2Entities.DUNKLEOSTEUS.get(), Dunkleosteus.createAttributes().build());
        event.put(UP2Entities.JAWLESS_FISH.get(), JawlessFish.createAttributes().build());
        event.put(UP2Entities.KENTROSAURUS.get(), Kentrosaurus.createAttributes().build());
        event.put(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM.get(), Kimmeridgebrachypteraeschnidium.createAttributes().build());
        event.put(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM_NYMPH.get(), KimmeridgebrachypteraeschnidiumNymph.createAttributes().build());
        event.put(UP2Entities.MAJUNGASAURUS.get(), Majungasaurus.createAttributes().build());
        event.put(UP2Entities.MEGALANIA.get(), Megalania.createAttributes().build());
        event.put(UP2Entities.STETHACANTHUS.get(), Stethacanthus.createAttributes().build());
        event.put(UP2Entities.TALPANAS.get(), Talpanas.createAttributes().build());
        event.put(UP2Entities.TELECREX.get(), Telecrex.createAttributes().build());
        event.put(UP2Entities.UNICORN.get(), Unicorn.createAttributes().build());

        // Update 2
        event.put(UP2Entities.ONCHOPRISTIS.get(), Onchopristis.createAttributes().build());

        // Update 3
        event.put(UP2Entities.LIVING_OOZE.get(), LivingOoze.createAttributes().build());
        event.put(UP2Entities.METRIORHYNCHUS.get(), Metriorhynchus.createAttributes().build());
        event.put(UP2Entities.TARTUOSTEUS.get(), Tartuosteus.createAttributes().build());

        // Update 4
        event.put(UP2Entities.BRACHIOSAURUS.get(), Brachiosaurus.createAttributes().build());
        event.put(UP2Entities.COELACANTHUS.get(), Coelacanthus.createAttributes().build());
        event.put(UP2Entities.HIBBERTOPTERUS.get(), Hibbertopterus.createAttributes().build());
        event.put(UP2Entities.KAPROSUCHUS.get(), Kaprosuchus.createAttributes().build());
        event.put(UP2Entities.LEPTICTIDIUM.get(), Leptictidium.createAttributes().build());
        event.put(UP2Entities.LOBE_FINNED_FISH.get(), LobeFinnedFish.createAttributes().build());
        event.put(UP2Entities.LYSTROSAURUS.get(), Lystrosaurus.createAttributes().build());
        event.put(UP2Entities.PACHYCEPHALOSAURUS.get(), Pachycephalosaurus.createAttributes().build());
        event.put(UP2Entities.PACHYRHINOSAURUS.get(), Pachyrhinosaurus.createAttributes().build());
        event.put(UP2Entities.PRAEPUSA.get(), Praepusa.createAttributes().build());
        event.put(UP2Entities.PSILOPTERUS.get(), Psilopterus.createAttributes().build());
        event.put(UP2Entities.PTERODACTYLUS.get(), Pterodactylus.createAttributes().build());
        event.put(UP2Entities.ULUGHBEGSAURUS.get(), Ulughbegsaurus.createAttributes().build());

        // Update 5
        event.put(UP2Entities.AEGIROCASSIS.get(), Aegirocassis.createAttributes().build());
        event.put(UP2Entities.DELITZSCHALA.get(), Delitzschala.createAttributes().build());
        event.put(UP2Entities.DESMATOSUCHUS.get(), Desmatosuchus.createAttributes().build());
        event.put(UP2Entities.ZHANGSOLVA.get(), Zhangsolva.createAttributes().build());

        event.put(UP2Entities.ANUROGNATHUS.get(), Anurognathus.createAttributes().build());
        event.put(UP2Entities.AQUILOLAMNA.get(), Aquilolamna.createAttributes().build());
        event.put(UP2Entities.AMMONITE.get(), Ammonite.createAttributes().build());
        event.put(UP2Entities.CAMEROCERAS.get(), Cameroceras.createAttributes().build());
        event.put(UP2Entities.GIANT_CAMPANILE.get(), GiantCampanile.createAttributes().build());
        event.put(UP2Entities.NIHOHAE.get(), Nihohae.createAttributes().build());
        event.put(UP2Entities.HESPERORNIS.get(), Hesperornis.createAttributes().build());
        event.put(UP2Entities.HYNERPETON.get(), Hynerpeton.createAttributes().build());
        event.put(UP2Entities.ARTHROPLEURA.get(), Arthropleura.createAttributes().build());
        event.put(UP2Entities.LORRAINOSAURUS.get(), Lorrainosaurus.createAttributes().build());
        event.put(UP2Entities.CRYPTOCLIDUS.get(), Cryptoclidus.createAttributes().build());
        event.put(UP2Entities.AMPYX.get(), Ampyx.createAttributes().build());
        event.put(UP2Entities.SETAPEDITES.get(), Setapedites.createAttributes().build());
        event.put(UP2Entities.SALTOPUS.get(), Saltopus.createAttributes().build());
        event.put(UP2Entities.COELOPHYSIS.get(), Coelophysis.createAttributes().build());
        event.put(UP2Entities.BANANOGMIUS.get(), Bananogmius.createAttributes().build());

        event.put(UP2Entities.BRONTOSCORPIO.get(), Brontoscorpio.createAttributes().build());
        event.put(UP2Entities.RHIZODUS.get(), Rhizodus.createAttributes().build());
        event.put(UP2Entities.THYLACINE.get(), Thylacine.createAttributes().build());
        event.put(UP2Entities.WOOLLY_MAMMOTH.get(), WoollyMammoth.createAttributes().build());
        event.put(UP2Entities.ICHTHYOSAURUS.get(), Ichthyosaurus.createAttributes().build());
        event.put(UP2Entities.MOSASAURUS.get(), Mosasaurus.createAttributes().build());
        event.put(AP2Entities.TYRANNOSAURUS.get(), Tyrannosaurus.createAttributes().build());
        event.put(UP2Entities.TRICERATOPS.get(), Triceratops.createAttributes().build());
        event.put(UP2Entities.THERIZINOSAURUS.get(), Therizinosaurus.createAttributes().build());
        event.put(UP2Entities.LEEDSICHTHYS.get(), Leedsichthys.createAttributes().build());
        event.put(UP2Entities.CONCAVENATOR.get(), Concavenator.createAttributes().build());
        event.put(UP2Entities.COTYLORHYNCHUS.get(), Cotylorhynchus.createAttributes().build());
        event.put(UP2Entities.HENODUS.get(), Henodus.createAttributes().build());

        // Future
//        event.put(UP2Entities.BARINASUCHUS.get(), Barinasuchus.createAttributes().build());
//        event.put(UP2Entities.COTYLORHYNCHUS.get(), Cotylorhynchus.createAttributes().build());
//        event.put(UP2Entities.DIMORPHODON.get(), Dimorphodon.createAttributes().build());
//        event.put(UP2Entities.ERYON.get(), Eryon.createAttributes().build());
//        event.put(UP2Entities.MAMMOTH.get(), Mammoth.createAttributes().build());
//        event.put(UP2Entities.MANIPULATOR.get(), Manipulator.createAttributes().build());
//        event.put(UP2Entities.PALAEOPHIS.get(), Palaeophis.createAttributes().build());
//        event.put(UP2Entities.THERIZINOSAURUS.get(), Therizinosaurus.createAttributes().build());
//        event.put(UP2Entities.WONAMBI.get(), Wonambi.createAttributes().build());
    
        event.put(UP2Entities.VELOCIRAPTOR.get(), Velociraptor.createAttributes().build());
    }

    
    



}