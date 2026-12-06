package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory.TyrannosaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.TriceratopsModel;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.TyrannosaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.TriceratopsRenderer;
import com.barlinc.unusual_prehistory.registry.AP2Entities;
import com.barlinc.unusual_prehistory.registry.AP2ModelLayers;


import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Therizinosaurus;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Leedsichthys;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Concavenator;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.TherizinosaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.TherizinosaurusBabyModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.LeedsichthysModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.LeedsichthysBabyModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.ConcavenatorModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.CotylorhynchusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.HenodusModel;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.TherizinosaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.LeedsichthysRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.ConcavenatorRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.CotylorhynchusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.HenodusRenderer;
import com.barlinc.unusual_prehistory.client.models.entity.mob.multi_era.AmmoniteCrioceratitesModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.multi_era.AmmoniteHoplitesModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.multi_era.AmmoniteNostocerasModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.multi_era.AmmonitePinacocerasModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.multi_era.AmmoniteTropitesModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.CamerocerasModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.cenozoic.GiantCampanileModel;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.multi_era.AmmoniteRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.CamerocerasRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.cenozoic.GiantCampanileRenderer;

import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.*;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.AnurognathusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.AquilolamnaModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.SaltopusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.CoelophysisModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.BananogmiusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.cenozoic.NihohaeModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.HesperornisModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.PachyrhinosaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.LorrainosaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.CryptoclidusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.HynerpetonModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.ArthropleuraHeadModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.ArthropleuraBodyModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.ArthropleuraTailModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.BrontoscorpioModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.paleozoic.RhizodusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.recently_extinct.ThylacineModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.cenozoic.WoollyMammothModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.IchthyosaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.ambient.AmpyxModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.ambient.SetapeditesModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.diplocaulus.DiplocaulusDwarfModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.diplocaulus.DiplocaulusMuddyModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.diplocaulus.DiplocaulusSwampyModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.diplocaulus.DiplocaulusTigerModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.dunkelosteus.DunkleosteusLargeModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.dunkelosteus.DunkleosteusMediumModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.dunkelosteus.DunkleosteusSmallModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_1.jawless_fish.*;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_2.OnchopristisModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_3.LivingOozeModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_3.MetriorhynchusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_3.TartuosteusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_4.*;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_4.lobe_finned_fish.*;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_5.*;
import com.barlinc.unusual_prehistory.client.models.entity.mob.average_prehistory.MosasaurusModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_5.ambient.DelitzschalaModel;
import com.barlinc.unusual_prehistory.client.models.entity.mob.update_5.ambient.ZhangsolvaModel;
import com.barlinc.unusual_prehistory.client.particles.*;
import com.barlinc.unusual_prehistory.client.renderer.entity.UP2BoatRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.UP2ChestBoatRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_1.*;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.AnurognathusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.AquilolamnaRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.SaltopusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.CoelophysisRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.BananogmiusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.cenozoic.NihohaeRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.HesperornisRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.PachyrhinosaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.LorrainosaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.CryptoclidusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.HynerpetonRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.ArthropleuraRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.BrontoscorpioRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.RhizodusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.recently_extinct.ThylacineRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.cenozoic.WoollyMammothRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.IchthyosaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.paleozoic.ArthropleuraPartRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.ambient.AmpyxRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.ambient.SetapeditesRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_2.OnchopristisRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_3.LivingOozeRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_3.MetriorhynchusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_3.TartuosteusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_4.*;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_5.*;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.average_prehistory.MosasaurusRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_5.ambient.DelitzschalaRenderer;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.update_5.ambient.ZhangsolvaRenderer;
import com.barlinc.unusual_prehistory.registry.*;
import com.barlinc.unusual_prehistory.screens.TransmogrifierScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.VelociraptorRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = UnusualPrehistory2.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void init(final FMLClientSetupEvent event) {
        event.enqueueWork(UP2ItemProperties::registerItemProperties);
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.PACHYRHINOSAURUS_EGG.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.AMMONITE_EGGS.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.CAMEROCERAS_EGGS.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.GIANT_CAMPANILE_EGGS.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.RHIZODUS_ROE.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.CONCAVENATOR_EGG.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.LEEDSICHTHYS_ROE.get(), RenderType.cutout()));
        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(UP2Blocks.THERIZINOSAURUS_EGG.get(), RenderType.cutout()));
        Sheets.addWoodType(UP2BlockProperties.DRYOPHYLLUM_WOOD_TYPE);
        Sheets.addWoodType(UP2BlockProperties.GINKGO_WOOD_TYPE);
        Sheets.addWoodType(UP2BlockProperties.LEPIDODENDRON_WOOD_TYPE);
        Sheets.addWoodType(UP2BlockProperties.METASEQUOIA_WOOD_TYPE);
        MenuScreens.register(UP2MenuTypes.TRANSMOGRIFIER.get(), TransmogrifierScreen::new);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(UP2Particles.GINKGO_LEAVES.get(), FallingLeafParticle.GinkgoProvider::new);
        event.registerSpriteSet(UP2Particles.GOLDEN_GINKGO_LEAVES.get(), FallingLeafParticle.GinkgoProvider::new);
        event.registerSpriteSet(UP2Particles.EEPY.get(), EepyParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.OOZE_BUBBLE.get(), OozeBubbleParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.TAR_BUBBLE.get(), TarBubbleParticle.TarBubbleFactory::new);
        event.registerSpriteSet(UP2Particles.GOLDEN_HEART.get(), GrowingHeartParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.SNOWFLAKE.get(), SnowflakeParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.IMPACT_STUN.get(), ImpactStunParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.POPPING_BUBBLE.get(), PoppingBubbleParticle.BubbleFactory::new);
        event.registerSpriteSet(UP2Particles.SAND_SNORT.get(), SandSnortParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.SWEET_GROG.get(), SpellParticle.Provider::new);
        event.registerSpriteSet(UP2Particles.FOUL_GROG.get(), SpellParticle.Provider::new);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Update 1
        event.registerEntityRenderer(UP2Entities.CARNOTAURUS.get(), CarnotaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.DIPLOCAULUS.get(), DiplocaulusRenderer::new);
        event.registerEntityRenderer(UP2Entities.DROMAEOSAURUS.get(), DromaeosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.DUNKLEOSTEUS.get(), DunkleosteusRenderer::new);
        event.registerEntityRenderer(UP2Entities.JAWLESS_FISH.get(), JawlessFishRenderer::new);
        event.registerEntityRenderer(UP2Entities.KENTROSAURUS.get(), KentrosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM.get(), KimmeridgebrachypteraeschnidiumRenderer::new);
        event.registerEntityRenderer(UP2Entities.KIMMERIDGEBRACHYPTERAESCHNIDIUM_NYMPH.get(), KimmeridgebrachypteraeschnidiumNymphRenderer::new);
        event.registerEntityRenderer(UP2Entities.MAJUNGASAURUS.get(), MajungasaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.MEGALANIA.get(), MegalaniaRenderer::new);
        event.registerEntityRenderer(UP2Entities.STETHACANTHUS.get(), StethacanthusRenderer::new);
        event.registerEntityRenderer(UP2Entities.TALPANAS.get(), TalpanasRenderer::new);
        event.registerEntityRenderer(UP2Entities.TELECREX.get(), TelecrexRenderer::new);
        event.registerEntityRenderer(UP2Entities.UNICORN.get(), UnicornRenderer::new);

        event.registerEntityRenderer(UP2Entities.DROMAEOSAURUS_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.TALPANAS_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.TELECREX_EGG.get(), ThrownItemRenderer::new);

        // Update 2
        event.registerEntityRenderer(UP2Entities.ONCHOPRISTIS.get(), OnchopristisRenderer::new);

        // Update 3
        event.registerEntityRenderer(UP2Entities.LIVING_OOZE.get(), LivingOozeRenderer::new);
        event.registerEntityRenderer(UP2Entities.METRIORHYNCHUS.get(), MetriorhynchusRenderer::new);
        event.registerEntityRenderer(UP2Entities.TARTUOSTEUS.get(), TartuosteusRenderer::new);

        // Update 4
        event.registerEntityRenderer(UP2Entities.BRACHIOSAURUS.get(), BrachiosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.COELACANTHUS.get(), CoelacanthusRenderer::new);
        event.registerEntityRenderer(UP2Entities.HIBBERTOPTERUS.get(), HibbertopterusRenderer::new);
        event.registerEntityRenderer(UP2Entities.KAPROSUCHUS.get(), KaprosuchusRenderer::new);
        event.registerEntityRenderer(UP2Entities.LEPTICTIDIUM.get(), LeptictidiumRenderer::new);
        event.registerEntityRenderer(UP2Entities.LOBE_FINNED_FISH.get(), LobeFinnedFishRenderer::new);
        event.registerEntityRenderer(UP2Entities.LYSTROSAURUS.get(), LystrosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.PACHYCEPHALOSAURUS.get(), PachycephalosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.PACHYRHINOSAURUS.get(), PachyrhinosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.PRAEPUSA.get(), PraepusaRenderer::new);
        event.registerEntityRenderer(UP2Entities.PSILOPTERUS.get(), PsilopterusRenderer::new);
        event.registerEntityRenderer(UP2Entities.VELOCIRAPTOR.get(), VelociraptorRenderer::new);
        event.registerEntityRenderer(UP2Entities.PTERODACTYLUS.get(), PterodactylusRenderer::new);
        event.registerEntityRenderer(UP2Entities.ULUGHBEGSAURUS.get(), UlughbegsaurusRenderer::new);

        event.registerEntityRenderer(UP2Entities.HESPERORNIS_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.ANUROGNATHUS_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.PSILOPTERUS_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.VELOCIRAPTOR_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(UP2Entities.PTERODACTYLUS_EGG.get(), ThrownItemRenderer::new);

        // Update 5
        event.registerEntityRenderer(UP2Entities.AEGIROCASSIS.get(), AegirocassisRenderer::new);
        event.registerEntityRenderer(UP2Entities.DELITZSCHALA.get(), DelitzschalaRenderer::new);
        event.registerEntityRenderer(UP2Entities.DESMATOSUCHUS.get(), DesmatosuchusRenderer::new);
        event.registerEntityRenderer(UP2Entities.AMMONITE.get(), AmmoniteRenderer::new);
        event.registerEntityRenderer(UP2Entities.CAMEROCERAS.get(), CamerocerasRenderer::new);
        event.registerEntityRenderer(UP2Entities.GIANT_CAMPANILE.get(), GiantCampanileRenderer::new);
        event.registerEntityRenderer(UP2Entities.ZHANGSOLVA.get(), ZhangsolvaRenderer::new);

        event.registerEntityRenderer(UP2Entities.AQUILOLAMNA.get(), AquilolamnaRenderer::new);
        event.registerEntityRenderer(UP2Entities.ANUROGNATHUS.get(), AnurognathusRenderer::new);
        event.registerEntityRenderer(UP2Entities.NIHOHAE.get(), NihohaeRenderer::new);
        event.registerEntityRenderer(UP2Entities.HESPERORNIS.get(), HesperornisRenderer::new);
        event.registerEntityRenderer(UP2Entities.HYNERPETON.get(), HynerpetonRenderer::new);
        event.registerEntityRenderer(UP2Entities.ARTHROPLEURA.get(), ArthropleuraRenderer::new);
        event.registerEntityRenderer(UP2Entities.ARTHROPLEURA_PART.get(), ArthropleuraPartRenderer::new);
        event.registerEntityRenderer(UP2Entities.LORRAINOSAURUS.get(), LorrainosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.CRYPTOCLIDUS.get(), CryptoclidusRenderer::new);
        event.registerEntityRenderer(UP2Entities.AMPYX.get(), AmpyxRenderer::new);
        event.registerEntityRenderer(UP2Entities.SETAPEDITES.get(), SetapeditesRenderer::new);
        event.registerEntityRenderer(UP2Entities.SALTOPUS.get(), SaltopusRenderer::new);
        event.registerEntityRenderer(UP2Entities.COELOPHYSIS.get(), CoelophysisRenderer::new);
        event.registerEntityRenderer(UP2Entities.BANANOGMIUS.get(), BananogmiusRenderer::new);

        event.registerEntityRenderer(UP2Entities.BRONTOSCORPIO.get(), BrontoscorpioRenderer::new);
        event.registerEntityRenderer(UP2Entities.RHIZODUS.get(), RhizodusRenderer::new);
        event.registerEntityRenderer(UP2Entities.THYLACINE.get(), ThylacineRenderer::new);
        event.registerEntityRenderer(UP2Entities.WOOLLY_MAMMOTH.get(), WoollyMammothRenderer::new);
        event.registerEntityRenderer(UP2Entities.ICHTHYOSAURUS.get(), IchthyosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.MOSASAURUS.get(), MosasaurusRenderer::new);
        event.registerEntityRenderer(AP2Entities.TYRANNOSAURUS.get(), TyrannosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.TRICERATOPS.get(), TriceratopsRenderer::new);
        event.registerEntityRenderer(UP2Entities.THERIZINOSAURUS.get(), TherizinosaurusRenderer::new);
        event.registerEntityRenderer(UP2Entities.LEEDSICHTHYS.get(), LeedsichthysRenderer::new);
        event.registerEntityRenderer(UP2Entities.CONCAVENATOR.get(), ConcavenatorRenderer::new);
        event.registerEntityRenderer(UP2Entities.COTYLORHYNCHUS.get(), CotylorhynchusRenderer::new);
        event.registerEntityRenderer(UP2Entities.HENODUS.get(), HenodusRenderer::new);

        // Future
//        event.registerEntityRenderer(UP2Entities.BARINASUCHUS.get(), BarinasuchusRenderer::new);
//        event.registerEntityRenderer(UP2Entities.DIMORPHODON.get(), DimorphodonRenderer::new);
//        event.registerEntityRenderer(UP2Entities.ERYON.get(), EryonRenderer::new);
//        event.registerEntityRenderer(UP2Entities.MAMMOTH.get(), MammothRenderer::new);
//        event.registerEntityRenderer(UP2Entities.MANIPULATOR.get(), ManipulatorRenderer::new);
//        event.registerEntityRenderer(UP2Entities.PALAEOPHIS.get(), PalaeophisRenderer::new);
//        event.registerEntityRenderer(UP2Entities.THERIZINOSAURUS.get(), TherizinosaurusRenderer::new);
//        event.registerEntityRenderer(UP2Entities.WONAMBI.get(), WonambiRenderer::new);

//        event.registerEntityRenderer(UP2Entities.DIMORPHODON_EGG.get(), ThrownItemRenderer::new);

        // Misc
        event.registerEntityRenderer(UP2Entities.BOAT.get(), UP2BoatRenderer::new);
        event.registerEntityRenderer(UP2Entities.CHEST_BOAT.get(), UP2ChestBoatRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        // Update 1
        event.registerLayerDefinition(UP2ModelLayers.CARNOTAURUS, CarnotaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DIPLOCAULUS_TIGER, DiplocaulusTigerModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DIPLOCAULUS_SWAMPY, DiplocaulusSwampyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DIPLOCAULUS_MUDDY, DiplocaulusMuddyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DIPLOCAULUS_DWARF, DiplocaulusDwarfModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DROMAEOSAURUS, DromaeosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DUNKLEOSTEUS_LARGE, DunkleosteusLargeModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DUNKLEOSTEUS_MEDIUM, DunkleosteusMediumModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DUNKLEOSTEUS_SMALL, DunkleosteusSmallModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.JAWLESS_FISH_ARANDASPIS, ArandaspisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.JAWLESS_FISH_CEPHALASPIS, CephalaspisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.JAWLESS_FISH_DORYASPIS, DoryaspisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.JAWLESS_FISH_FURACACAUDA, FurcacaudaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.JAWLESS_FISH_SACABAMBASPIS, SacabambaspisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.KENTROSAURUS, KentrosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.KIMMERIDGEBRACHYPTERAESCHNIDIUM, KimmeridgebrachypteraeschnidiumModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.KIMMERIDGEBRACHYPTERAESCHNIDIUM_NYMPH, KimmeridgebrachypteraeschnidiumNymphModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.MAJUNGASAURUS, MajungasaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.MEGALANIA, MegalaniaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.STETHACANTHUS, StethacanthusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.TALPANAS, TalpanasModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.TELECREX, TelecrexModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.UNICORN, UnicornModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.UNICORN_SKELETON, UnicornSkeletonModel::createBodyLayer);

        // Update 2
        event.registerLayerDefinition(UP2ModelLayers.ONCHOPRISTIS, OnchopristisModel::createBodyLayer);

        // Update 3
        event.registerLayerDefinition(UP2ModelLayers.LIVING_OOZE, LivingOozeModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.METRIORHYNCHUS, MetriorhynchusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.TARTUOSTEUS, TartuosteusModel::createBodyLayer);

        // Update 4
        event.registerLayerDefinition(UP2ModelLayers.BRACHIOSAURUS, BrachiosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.BRACHIOSAURUS_BABY, BrachiosaurusBabyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.COELACANTHUS, CoelacanthusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.HIBBERTOPTERUS, HibbertopterusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.KAPROSUCHUS, KaprosuchusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LEPTICTIDIUM, LeptictidiumModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LOBE_FINNED_FISH_ALLENYPTERUS, AllenypterusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LOBE_FINNED_FISH_EUSTHENOPTERON, EusthenopteronModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LOBE_FINNED_FISH_GOOLOOGONGIA, GooloogongiaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LOBE_FINNED_FISH_LACCOGNATHUS, LaccognathusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LOBE_FINNED_FISH_SCAUMENACIA, ScaumenaciaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LYSTROSAURUS, LystrosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.PACHYCEPHALOSAURUS, PachycephalosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.PACHYRHINOSAURUS, PachyrhinosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.PRAEPUSA, PraepusaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.PTERODACTYLUS, PterodactylusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ULUGHBEGSAURUS, UlughbegsaurusModel::createBodyLayer);

        // Update 5
        event.registerLayerDefinition(UP2ModelLayers.AEGIROCASSIS, AegirocassisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AEGIROCASSIS_BABY, AegirocassisBabyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DESMATOSUCHUS, DesmatosuchusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_CRIOCERATITES, AmmoniteCrioceratitesModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_HOPLITES, AmmoniteHoplitesModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_NOSTOCERAS, AmmoniteNostocerasModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_PINACOCERAS, AmmonitePinacocerasModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMMONITE_TROPITES, AmmoniteTropitesModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.CAMEROCERAS, CamerocerasModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.GIANT_CAMPANILE, GiantCampanileModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.DELITZSCHALA, DelitzschalaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.PSILOPTERUS, PsilopterusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ZHANGSOLVA, ZhangsolvaModel::createBodyLayer);

        event.registerLayerDefinition(UP2ModelLayers.AQUILOLAMNA, AquilolamnaModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ANUROGNATHUS, AnurognathusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.NIHOHAE, NihohaeModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.HESPERORNIS, HesperornisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.HYNERPETON, HynerpetonModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ARTHROPLEURA_HEAD, ArthropleuraHeadModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ARTHROPLEURA_BODY, ArthropleuraBodyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ARTHROPLEURA_TAIL, ArthropleuraTailModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LORRAINOSAURUS, LorrainosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.CRYPTOCLIDUS, CryptoclidusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.AMPYX, AmpyxModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.SETAPEDITES, SetapeditesModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.SALTOPUS, SaltopusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.COELOPHYSIS, CoelophysisModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.BANANOGMIUS, BananogmiusModel::createBodyLayer);

        event.registerLayerDefinition(UP2ModelLayers.BRONTOSCORPIO, BrontoscorpioModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.RHIZODUS, RhizodusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.THYLACINE, ThylacineModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.WOOLLY_MAMMOTH, WoollyMammothModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.ICHTHYOSAURUS, IchthyosaurusModel::createBodyLayer);

        // Future
//        event.registerLayerDefinition(UP2ModelLayers.BARINASUCHUS, BarinasuchusModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.DIMORPHODON, DimorphodonModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.ERYON, EryonModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.MAMMOTH, MammothModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.MANIPULATOR, ManipulatorModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.PALAEOPHIS, PalaeophisModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.THERIZINOSAURUS, TherizinosaurusModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.THERIZINOSAURUS_BABY, TherizinosaurusBabyModel::createBodyLayer);
//        event.registerLayerDefinition(UP2ModelLayers.WONAMBI, WonambiModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.MOSASAURUS, MosasaurusModel::createBodyLayer);
        event.registerLayerDefinition(AP2ModelLayers.TYRANNOSAURUS, TyrannosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.TRICERATOPS, TriceratopsModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.THERIZINOSAURUS, TherizinosaurusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.THERIZINOSAURUS_BABY, TherizinosaurusBabyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LEEDSICHTHYS, LeedsichthysModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.LEEDSICHTHYS_BABY, LeedsichthysBabyModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.CONCAVENATOR, ConcavenatorModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.COTYLORHYNCHUS, CotylorhynchusModel::createBodyLayer);
        event.registerLayerDefinition(UP2ModelLayers.HENODUS, HenodusModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, world, pos, tintIndex) -> {
                    if (world == null || pos == null) {
                        return FoliageColor.getDefaultColor();
                    }
                    return BiomeColors.getAverageFoliageColor(world, pos);
                },
                UP2Blocks.CLADOPHLEBIS.get()
        );
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
                    BlockState blockstate = ((BlockItem)stack.getItem()).getBlock().defaultBlockState();
                    return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
                },
                UP2Blocks.CLADOPHLEBIS.get()
        );
    }
}