package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.mixins.client.PostChainAccessor;
import com.barlinc.unusual_prehistory.registry.UP2MobEffects;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Client-only staged presentation for Grooged. Phantom sheep are detached render
 * objects: they are never inserted into ClientLevel or sent to a server.
 */
public class GroogedClientEvents {
    private static final ResourceLocation GROOGED_SHADER =
            UnusualPrehistory2.modPrefix("shaders/post/grooged.json");

    private static final int INTRO_TICKS = 100;
    private static final int FLOCK_SIZE = 60;
    private static final int FLOCK_HOLD_TICKS = 100;
    private static final int DISSOLVE_TICKS = 22;
    private static final int FOG_START_TICK = 930;
    private static final int SOUND_START_TICK = 990;
    private static final int PHANTOM_START_TICK = 1200;
    private static final int LENS_START_TICK = 1300;

    private static final DyeColor[] STRANGE_COLORS = {
            DyeColor.MAGENTA, DyeColor.CYAN, DyeColor.LIME,
            DyeColor.PURPLE, DyeColor.PINK, DyeColor.BLUE
    };

    private static final List<PhantomSheep> PHANTOMS = new ArrayList<>();
    private static final RandomSource RANDOM = RandomSource.create();

    private static boolean active;
    private static int shaderRetryCooldown;
    private static int age;
    private static int amplifier;
    private static int flockCount;
    private static int nextFlockTick = INTRO_TICKS;
    private static int lastFlockTick = -1;
    private static int nextSpectralSheepTick = PHANTOM_START_TICK;
    private static int nextEchoTick = PHANTOM_START_TICK + 45;
    private static ClientLevel activeLevel;
    private static float fogStrength;
    private static float soundStrength;
    private static float lensStrength;

    @SubscribeEvent
    public void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;

        if (shaderRetryCooldown > 0) {
            shaderRetryCooldown--;
        }

        if (player == null || level == null || !player.hasEffect(UP2MobEffects.GROOGED.get())) {
            resetSequence(minecraft);
            return;
        }

        if (!active || activeLevel != level) {
            beginSequence(level);
        }

        age++;
        amplifier = player.getEffect(UP2MobEffects.GROOGED.get()).getAmplifier();
        fogStrength = getFogStrength(age);
        soundStrength = getSoundStrength(age);
        lensStrength = getLensStrength(age);

        updateFlock(player, level);
        updateSpectralSheep(player, level);
        updateEchoes(player, level);
        tickPhantoms(player, level);
    }

    private static void beginSequence(ClientLevel level) {
        active = true;
        activeLevel = level;
        age = 0;
        amplifier = 0;
        flockCount = 0;
        nextFlockTick = INTRO_TICKS;
        lastFlockTick = -1;
        nextSpectralSheepTick = PHANTOM_START_TICK;
        nextEchoTick = PHANTOM_START_TICK + 45;
        fogStrength = 0.0F;
        soundStrength = 0.0F;
        lensStrength = 0.0F;
        shaderRetryCooldown = 0;
        PHANTOMS.clear();
    }

    private static void resetSequence(Minecraft minecraft) {
        active = false;
        activeLevel = null;
        age = 0;
        fogStrength = 0.0F;
        soundStrength = 0.0F;
        lensStrength = 0.0F;
        flockCount = 0;
        lastFlockTick = -1;
        PHANTOMS.clear();
        shaderRetryCooldown = 0;

        if (minecraft.gameRenderer != null) {
            PostChain current = minecraft.gameRenderer.currentEffect();
            if (current != null && GROOGED_SHADER.toString().equals(current.getName())) {
                minecraft.gameRenderer.checkEntityPostEffect(null);
            }
        }
    }

    private static void updateFlock(LocalPlayer player, ClientLevel level) {
        if (flockCount >= FLOCK_SIZE || age < nextFlockTick) {
            return;
        }

        spawnSheep(player, level, flockCount, false);
        flockCount++;
        lastFlockTick = age;

        // Starts with long pauses and accelerates down to a three-tick gap.
        int delay = Math.max(3, 22 - flockCount / 3);
        nextFlockTick = age + delay;
    }

    private static void updateSpectralSheep(LocalPlayer player, ClientLevel level) {
        if (age < nextSpectralSheepTick || age < PHANTOM_START_TICK || age > 2440) {
            return;
        }

        long visibleSpectral = PHANTOMS.stream()
                .filter(phantom -> phantom.spectral && !phantom.isFading())
                .count();

        if (visibleSpectral < 4) {
            spawnSheep(player, level, flockCount + age, true);
        }
        nextSpectralSheepTick = age + 115 + RANDOM.nextInt(70);
    }

    private static void updateEchoes(LocalPlayer player, ClientLevel level) {
        if (age < nextEchoTick || age < SOUND_START_TICK) {
            return;
        }

        Vec3 look = player.getLookAngle();
        Vec3 horizontal = new Vec3(look.x, 0.0D, look.z);
        if (horizontal.lengthSqr() < 1.0E-4D) {
            horizontal = new Vec3(0.0D, 0.0D, 1.0D);
        } else {
            horizontal = horizontal.normalize();
        }

        Vec3 echo = player.position().subtract(horizontal.scale(6.5D));
        level.playLocalSound(echo.x, echo.y + 0.8D, echo.z,
                SoundEvents.SHEEP_AMBIENT, SoundSource.AMBIENT,
                0.6F, 1.0F, false);

        nextEchoTick = age + 100 + RANDOM.nextInt(90);
    }

    private static void tickPhantoms(LocalPlayer player, ClientLevel level) {
        boolean dissolveFlock = flockCount >= FLOCK_SIZE
                && lastFlockTick >= 0
                && age >= lastFlockTick + FLOCK_HOLD_TICKS;

        Iterator<PhantomSheep> iterator = PHANTOMS.iterator();
        while (iterator.hasNext()) {
            PhantomSheep phantom = iterator.next();
            phantom.tick(player, level, dissolveFlock && !phantom.spectral);
            if (phantom.isDone()) {
                iterator.remove();
            }
        }
    }

    private static void spawnSheep(LocalPlayer player, ClientLevel level, int index, boolean spectral) {
        Sheep sheep = EntityType.SHEEP.create(level);
        if (sheep == null) {
            return;
        }

        Vec3 look = player.getLookAngle();
        Vec3 forward = new Vec3(look.x, 0.0D, look.z);
        if (forward.lengthSqr() < 1.0E-4D) {
            forward = new Vec3(0.0D, 0.0D, 1.0D);
        } else {
            forward = forward.normalize();
        }
        Vec3 right = new Vec3(-forward.z, 0.0D, forward.x);

        double x;
        double z;
        if (spectral) {
            double angle = RANDOM.nextDouble() * Math.PI * 2.0D;
            double distance = 6.5D + RANDOM.nextDouble() * 2.0D;
            x = player.getX() + Math.cos(angle) * distance;
            z = player.getZ() + Math.sin(angle) * distance;
        } else {
            double distance = 4.3D + RANDOM.nextDouble() * 1.2D;
            double side = (RANDOM.nextDouble() - 0.5D) * 3.8D;
            x = player.getX() + forward.x * distance + right.x * side;
            z = player.getZ() + forward.z * distance + right.z * side;
        }

        double y = findGroundY(level, x, z, player.getY());
        sheep.setPos(x, y, z);
        sheep.setNoAi(true);
        sheep.setNoGravity(true);
        sheep.setDeltaMovement(Vec3.ZERO);
        sheep.setColor(selectColor(index, spectral));

        float yaw = (float) (Math.atan2(player.getZ() - z, player.getX() - x) * Mth.RAD_TO_DEG) - 90.0F;
        sheep.setYRot(yaw);
        sheep.setYHeadRot(yaw);
        sheep.setYBodyRot(yaw);
        sheep.yRotO = yaw;

        PHANTOMS.add(new PhantomSheep(sheep, spectral,
                spectral ? 90 + RANDOM.nextInt(55) : Integer.MAX_VALUE));

        level.playLocalSound(x, y + 0.6D, z, SoundEvents.SHEEP_AMBIENT,
                SoundSource.NEUTRAL, 0.72F, spectral ? 0.78F : 1.0F, false);
    }

    private static DyeColor selectColor(int index, boolean spectral) {
        if (!spectral && index < 18) {
            return DyeColor.WHITE;
        }
        if (!spectral && index < 36) {
            return DyeColor.LIGHT_GRAY;
        }
        return STRANGE_COLORS[RANDOM.nextInt(STRANGE_COLORS.length)];
    }

    private static double findGroundY(ClientLevel level, double x, double z, double fallbackY) {
        int centerY = Mth.floor(fallbackY);
        int blockX = Mth.floor(x);
        int blockZ = Mth.floor(z);

        for (int offset = 2; offset >= -5; offset--) {
            BlockPos feet = new BlockPos(blockX, centerY + offset, blockZ);
            BlockPos head = feet.above();
            if (level.getBlockState(feet.below()).blocksMotion()
                    && level.getBlockState(feet).getCollisionShape(level, feet).isEmpty()
                    && level.getBlockState(head).getCollisionShape(level, head).isEmpty()) {
                return feet.getY();
            }
        }
        return fallbackY;
    }

    @SubscribeEvent
    public void renderPhantoms(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES || PHANTOMS.isEmpty()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (player == null || level == null || visualScale(minecraft) < 0.05F) {
            return;
        }

        Vec3 camera = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        var buffers = minecraft.renderBuffers().bufferSource();
        var dispatcher = minecraft.getEntityRenderDispatcher();
        boolean renderedAny = false;

        for (PhantomSheep phantom : PHANTOMS) {
            Sheep sheep = phantom.entity;
            float scale = phantom.getRenderScale();
            if (scale <= 0.04F || player.distanceToSqr(sheep) > 225.0D) {
                continue;
            }

            Vec3 target = sheep.position().add(0.0D, 0.75D, 0.0D);
            HitResult obstruction = level.clip(new ClipContext(
                    camera,
                    target,
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE,
                    player
            ));
            if (obstruction.getType() != HitResult.Type.MISS) {
                continue;
            }

            double x = sheep.getX() - camera.x;
            double y = sheep.getY() - camera.y;
            double z = sheep.getZ() - camera.z;

            poseStack.pushPose();
            poseStack.translate(x * (1.0D - scale), y * (1.0D - scale), z * (1.0D - scale));
            poseStack.scale(scale, scale, scale);
            dispatcher.render(sheep, x, y, z, sheep.getYRot(),
                    event.getPartialTick(), poseStack, buffers, LightTexture.FULL_BRIGHT);
            poseStack.popPose();
            renderedAny = true;
        }

        if (renderedAny) {
            buffers.endBatch();
        }
    }

    @SubscribeEvent
    public void renderGroogedShader(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        var renderer = minecraft.gameRenderer;
        boolean shouldRender = active && lensStrength > 0.01F && visualScale(minecraft) > 0.01F;
        PostChain current = renderer.currentEffect();
        boolean currentIsGrooged = current != null && GROOGED_SHADER.toString().equals(current.getName());

        if (shouldRender && currentIsGrooged) {
            updateShaderUniforms(current, lensStrength * visualScale(minecraft));
        } else if (shouldRender && current == null && shaderRetryCooldown <= 0) {
            renderer.loadEffect(GROOGED_SHADER);
            current = renderer.currentEffect();
            currentIsGrooged = current != null && GROOGED_SHADER.toString().equals(current.getName());
            if (currentIsGrooged) {
                updateShaderUniforms(current, lensStrength * visualScale(minecraft));
            } else {
                shaderRetryCooldown = 100;
                UnusualPrehistory2.LOGGER.warn("Could not load the Grooged post shader; it will retry after a short delay");
            }
        } else if (!shouldRender && currentIsGrooged) {
            renderer.checkEntityPostEffect(null);
        }
    }

    private static void updateShaderUniforms(PostChain chain, float strength) {
        float time = age / 20.0F;
        for (PostPass pass : ((PostChainAccessor) chain).unusualPrehistory$getPasses()) {
            Uniform timeUniform = pass.getEffect().getUniform("Time");
            if (timeUniform != null) {
                timeUniform.set(time);
            }
            Uniform strengthUniform = pass.getEffect().getUniform("Strength");
            if (strengthUniform != null) {
                strengthUniform.set(strength * (amplifier > 0 ? 1.12F : 1.0F));
            }
        }
    }

    @SubscribeEvent
    public void renderFog(ViewportEvent.RenderFog event) {
        float strength = fogStrength * visualScale(Minecraft.getInstance());
        if (!active || strength <= 0.01F) {
            return;
        }

        event.setNearPlaneDistance(0.0F);
        event.setFarPlaneDistance(Mth.lerp(strength, event.getFarPlaneDistance(), amplifier > 0 ? 7.0F : 10.0F));
        event.setCanceled(true);
    }

    @SubscribeEvent
    public void tintFog(ViewportEvent.ComputeFogColor event) {
        float strength = fogStrength * visualScale(Minecraft.getInstance());
        if (!active || strength <= 0.01F) {
            return;
        }

        float red = amplifier > 0 ? 0.24F : 0.17F;
        float green = amplifier > 0 ? 0.10F : 0.08F;
        float blue = amplifier > 0 ? 0.30F : 0.36F;
        event.setRed(Mth.lerp(strength, event.getRed(), red));
        event.setGreen(Mth.lerp(strength, event.getGreen(), green));
        event.setBlue(Mth.lerp(strength, event.getBlue(), blue));
    }

    @SubscribeEvent
    public void warpCamera(ViewportEvent.ComputeCameraAngles event) {
        float strength = lensStrength * visualScale(Minecraft.getInstance());
        if (!active || strength <= 0.01F) {
            return;
        }

        float time = age + (float) event.getPartialTick();
        float roll = (Mth.sin(time * 0.021F) * 0.28F
                + Mth.sin(time * 0.008F) * 0.52F) * strength;
        event.setRoll(event.getRoll() + roll);
        event.setYaw(event.getYaw() + Mth.sin(time * 0.009F) * strength * 0.35F);
    }

    @SubscribeEvent
    public void distortWorldSounds(PlaySoundEvent event) {
        if (!active || soundStrength <= 0.01F || event.getSound() == null) {
            return;
        }

        SoundInstance original = event.getSound();
        if (original instanceof TickableSoundInstance
                || original.getSource() == SoundSource.MUSIC
                || original.getSource() == SoundSource.RECORDS
                || original.getSource() == SoundSource.UI
                || original.getSource() == SoundSource.MASTER) {
            return;
        }

        float targetPitch = amplifier > 0 ? 0.34F : 0.48F;
        float pitchScale = Mth.lerp(soundStrength, 1.0F, targetPitch);
        event.setSound(new PitchShiftedSound(original, pitchScale));
    }

    private static float visualScale(Minecraft minecraft) {
        return Mth.clamp(minecraft.options.screenEffectScale().get().floatValue(), 0.0F, 1.0F);
    }

    private static float getFogStrength(int tick) {
        if (tick < FOG_START_TICK) return 0.0F;
        if (tick < 1160) return smooth((tick - FOG_START_TICK) / 230.0F);
        if (tick < 2350) return 1.0F;
        return 1.0F - smooth((tick - 2350) / 250.0F);
    }

    private static float getSoundStrength(int tick) {
        if (tick < SOUND_START_TICK) return 0.0F;
        if (tick < 1210) return smooth((tick - SOUND_START_TICK) / 220.0F);
        if (tick < 2350) return 1.0F;
        return 1.0F - smooth((tick - 2350) / 250.0F);
    }

    private static float getLensStrength(int tick) {
        if (tick < LENS_START_TICK) return 0.0F;
        if (tick < 1780) return smooth((tick - LENS_START_TICK) / 480.0F);
        if (tick < 2300) return 1.0F;
        return 1.0F - smooth((tick - 2300) / 300.0F);
    }

    private static float smooth(float value) {
        float clamped = Mth.clamp(value, 0.0F, 1.0F);
        return clamped * clamped * (3.0F - 2.0F * clamped);
    }

    private static class PhantomSheep {
        private final Sheep entity;
        private final boolean spectral;
        private final int maximumAge;
        private int age;
        private int fadeTicks = -1;

        private PhantomSheep(Sheep entity, boolean spectral, int maximumAge) {
            this.entity = entity;
            this.spectral = spectral;
            this.maximumAge = maximumAge;
        }

        private void tick(LocalPlayer player, ClientLevel level, boolean forceDissolve) {
            age++;
            float yaw = (float) (Math.atan2(player.getZ() - entity.getZ(),
                    player.getX() - entity.getX()) * Mth.RAD_TO_DEG) - 90.0F;
            entity.setYRot(yaw);
            entity.setYHeadRot(yaw);
            entity.setYBodyRot(yaw);
            entity.yRotO = yaw;

            if (fadeTicks < 0 && (forceDissolve
                    || age >= maximumAge
                    || player.distanceToSqr(entity) <= 4.0D)) {
                fadeTicks = 0;
            }

            if (fadeTicks >= 0) {
                if (fadeTicks % 5 == 0) {
                    level.addParticle(ParticleTypes.PORTAL,
                            entity.getX() + (RANDOM.nextDouble() - 0.5D) * 0.55D,
                            entity.getY() + 0.45D + RANDOM.nextDouble() * 0.8D,
                            entity.getZ() + (RANDOM.nextDouble() - 0.5D) * 0.55D,
                            0.0D, 0.015D, 0.0D);
                }
                fadeTicks++;
            }
        }

        private boolean isFading() {
            return fadeTicks >= 0;
        }

        private boolean isDone() {
            return fadeTicks > DISSOLVE_TICKS;
        }

        private float getRenderScale() {
            if (fadeTicks < 0) {
                return 1.0F;
            }
            return Mth.clamp(1.0F - (float) fadeTicks / DISSOLVE_TICKS, 0.0F, 1.0F);
        }
    }

    private static class PitchShiftedSound implements SoundInstance {
        private final SoundInstance original;
        private final float pitchScale;

        private PitchShiftedSound(SoundInstance original, float pitchScale) {
            this.original = original;
            this.pitchScale = pitchScale;
        }

        @Override
        public ResourceLocation getLocation() {
            return original.getLocation();
        }

        @Override
        public WeighedSoundEvents resolve(SoundManager soundManager) {
            return original.resolve(soundManager);
        }

        @Override
        public net.minecraft.client.resources.sounds.Sound getSound() {
            return original.getSound();
        }

        @Override
        public SoundSource getSource() {
            return original.getSource();
        }

        @Override
        public boolean isLooping() {
            return original.isLooping();
        }

        @Override
        public boolean isRelative() {
            return original.isRelative();
        }

        @Override
        public int getDelay() {
            return original.getDelay();
        }

        @Override
        public float getVolume() {
            return original.getVolume();
        }

        @Override
        public float getPitch() {
            return original.getPitch() * pitchScale;
        }

        @Override
        public double getX() {
            return original.getX();
        }

        @Override
        public double getY() {
            return original.getY();
        }

        @Override
        public double getZ() {
            return original.getZ();
        }

        @Override
        public SoundInstance.Attenuation getAttenuation() {
            return original.getAttenuation();
        }

        @Override
        public boolean canStartSilent() {
            return original.canStartSilent();
        }

        @Override
        public boolean canPlaySound() {
            return original.canPlaySound();
        }
    }
}