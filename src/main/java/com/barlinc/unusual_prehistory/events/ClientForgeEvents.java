package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Tyrannosaurus;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.mob.future.Barinasuchus;
import com.barlinc.unusual_prehistory.entity.mob.future.Manipulator;
import com.barlinc.unusual_prehistory.entity.mob.update_1.Megalania;
import com.barlinc.unusual_prehistory.entity.mob.update_4.Ulughbegsaurus;
import com.barlinc.unusual_prehistory.network.ManipulatorOpenInventoryPacket;
import com.barlinc.unusual_prehistory.registry.UP2MobEffects;
import com.barlinc.unusual_prehistory.screens.ManipulatorContainer;
import com.barlinc.unusual_prehistory.screens.ManipulatorInventoryScreen;
import com.barlinc.unusual_prehistory.utils.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = UnusualPrehistory2.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientForgeEvents {

    private static final ResourceLocation TRANQUILITY_SHADER = UnusualPrehistory2.modPrefix("shaders/post/tranquility.json");
    private static int shaderLoadAttemptCooldown;

    private static float shakeAmount;
    private static float prevShakeAmount;

    public static final List<ScreenShakeEvent> SCREEN_SHAKE_EVENTS = new ArrayList<>();

    @SubscribeEvent
    public void preRenderLiving(RenderLivingEvent.Pre event) {
        if (ClientProxy.blockedEntityRenders.contains(event.getEntity().getUUID())) {
            if (!UnusualPrehistory2.PROXY.isFirstPersonPlayer(event.getEntity())) {
                MinecraftForge.EVENT_BUS.post(new RenderLivingEvent.Post(event.getEntity(), event.getRenderer(), event.getPartialTick(), event.getPoseStack(), event.getMultiBufferSource(), event.getPackedLight()));
                event.setCanceled(true);
            }
            ClientProxy.blockedEntityRenders.remove(event.getEntity().getUUID());
        }
    }

    @SubscribeEvent
    public void clientTick(TickEvent.ClientTickEvent event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (event.phase == TickEvent.Phase.END) {
            if (shaderLoadAttemptCooldown > 0) {
                shaderLoadAttemptCooldown--;
            }
            Entity cameraEntity = minecraft.getCameraEntity();
            prevShakeAmount = shakeAmount;
            float shake = 0.0F;
            Iterator<ScreenShakeEvent> groundShakeMomentIterator = SCREEN_SHAKE_EVENTS.iterator();
            while (groundShakeMomentIterator.hasNext()) {
                ScreenShakeEvent groundShakeMoment = groundShakeMomentIterator.next();
                groundShakeMoment.tick();
                if (groundShakeMoment.isDone()) {
                    groundShakeMomentIterator.remove();
                }
                else if (cameraEntity != null) {
                    shake = Math.max(shake, groundShakeMoment.getDegree(cameraEntity, 1.0F));
                }
            }
            shakeAmount = shake * minecraft.options.screenEffectScale().get().floatValue();
        }
    }

    @SubscribeEvent
    public void postRenderStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) {
            return;
        }

        Entity cameraEntity = Minecraft.getInstance().getCameraEntity();
        GameRenderer renderer = Minecraft.getInstance().gameRenderer;

        if (cameraEntity instanceof LivingEntity livingEntity && livingEntity.hasEffect(UP2MobEffects.TRANQUILITY.get())) {
            if (renderer.currentEffect() == null || !TRANQUILITY_SHADER.toString().equals(renderer.currentEffect().getName())) {
                attemptLoadShader(TRANQUILITY_SHADER);
            }
        } else if (renderer.currentEffect() != null && TRANQUILITY_SHADER.toString().equals(renderer.currentEffect().getName())) {
            renderer.checkEntityPostEffect(null);
        }
    }

    private static void attemptLoadShader(ResourceLocation resourceLocation) {
        if (shaderLoadAttemptCooldown > 0) {
            return;
        }

        GameRenderer renderer = Minecraft.getInstance().gameRenderer;
        renderer.loadEffect(resourceLocation);
        if (renderer.currentEffect() == null || !resourceLocation.toString().equals(renderer.currentEffect().getName())) {
            shaderLoadAttemptCooldown = 12000;
            UnusualPrehistory2.LOGGER.warn("Unusual Prehistory could not load the shader {}, will attempt to load shader in 30 seconds", resourceLocation);
        }
    }

    @SubscribeEvent
    public void computeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft minecraft = Minecraft.getInstance();
        Entity player = Minecraft.getInstance().getCameraEntity();
        float partialTicks = (float) event.getPartialTick();

        float lerpedShakeAmount = Mth.clamp(prevShakeAmount + (shakeAmount - prevShakeAmount) * partialTicks, 0, 4.0F);
        if (lerpedShakeAmount > 0) {
            float time = minecraft.cameraEntity == null ? 0.0F : minecraft.cameraEntity.tickCount + minecraft.getPartialTick();
            event.setRoll((float) (lerpedShakeAmount * Math.sin(2.0F * time)));
        }

        if (player != null && player.isPassenger() && event.getCamera().isDetached()) {
            if (player.getVehicle() instanceof Ulughbegsaurus) event.getCamera().move(-event.getCamera().getMaxZoom(1.9F), 0, 0);
            if (player.getVehicle() instanceof Megalania) event.getCamera().move(-event.getCamera().getMaxZoom(1.7F), 0, 0);
            if (player.getVehicle() instanceof Barinasuchus) event.getCamera().move(-event.getCamera().getMaxZoom(1.5F), 0, 0);
            if (player.getVehicle() instanceof Tyrannosaurus) event.getCamera().move(-event.getCamera().getMaxZoom(3.5F), 0, 0);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static void openManipulatorInventory(ManipulatorOpenInventoryPacket packet) {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            Entity entity = player.level().getEntity(packet.getEntityId());
            if (entity instanceof Manipulator manipulator) {
                LocalPlayer localPlayer = Minecraft.getInstance().player;
                ManipulatorContainer container = new ManipulatorContainer(packet.getId(), player.getInventory(), manipulator.manipulatorInventory, manipulator);
                localPlayer.containerMenu = container;
                Minecraft.getInstance().setScreen(new ManipulatorInventoryScreen(container, player.getInventory(), manipulator));
            }
        }
    }
}
