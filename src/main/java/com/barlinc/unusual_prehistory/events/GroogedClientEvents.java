package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.mixins.client.PostChainAccessor;
import com.barlinc.unusual_prehistory.registry.UP2MobEffects;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.SheepFurModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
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
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Client-only alternate-reality presentation for Grooged.
 * Apparitions are detached render objects: they are never inserted into ClientLevel
 * and have no server presence, AI updates, collision, hitbox or gameplay interaction.
 */
public class GroogedClientEvents {
    private static final ResourceLocation GROOGED_SHADER =
            UnusualPrehistory2.modPrefix("shaders/post/grooged.json");
    private static final ResourceLocation SHEEP_FUR_TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/sheep/sheep_fur.png");

    private static final int INTRO_TICKS = 100;
    private static final int FLOCK_SIZE = 60;
    private static final int FLOCK_HOLD_TICKS = 100;
    private static final int DISSOLVE_TICKS = 54;
    private static final int FOG_START_TICK = 930;
    private static final int SOUND_START_TICK = 990;
    private static final int PHANTOM_START_TICK = 1200;
    private static final int LENS_START_TICK = 1300;

    private static final double GOLDEN_ANGLE = 2.399963229728653D;

    private static final DyeColor[] STRANGE_COLORS = {
            DyeColor.MAGENTA, DyeColor.CYAN, DyeColor.LIME,
            DyeColor.PURPLE, DyeColor.PINK, DyeColor.BLUE
    };

    private static List<EntityType<?>> apparitionTypes = List.of();

    private static final float[][] APPARITION_TINTS = {
            {0.62F, 0.88F, 1.00F},
            {1.00F, 0.58F, 0.79F},
            {0.62F, 1.00F, 0.72F},
            {0.82F, 0.66F, 1.00F},
            {1.00F, 0.83F, 0.52F},
            {0.53F, 0.94F, 0.92F},
            {0.94F, 0.70F, 0.54F}
    };

    private static final float[][] FOG_PALETTE = {
            {0.17F, 0.08F, 0.36F},
            {0.04F, 0.23F, 0.31F},
            {0.31F, 0.10F, 0.24F},
            {0.20F, 0.25F, 0.09F},
            {0.28F, 0.17F, 0.38F}
    };

    private static final List<PhantomMob> PHANTOMS = new ArrayList<>();
    private static final Map<LivingEntity, PhantomMob> PHANTOM_LOOKUP = new IdentityHashMap<>();
    private static final RandomSource RANDOM = RandomSource.create();

    private static boolean active;
    private static int shaderRetryCooldown;
    private static int age;
    private static int amplifier;
    private static int flockCount;
    private static int nextFlockTick = INTRO_TICKS;
    private static int lastFlockTick = -1;
    private static int nextApparitionTick = PHANTOM_START_TICK;
    private static int nextEchoTick = PHANTOM_START_TICK + 45;
    private static int nextRealityGlitchTick = FOG_START_TICK + 80;
    private static int lastApparitionType = -1;
    private static ClientLevel activeLevel;
    private static float fogStrength;
    private static float soundStrength;
    private static float lensStrength;
    private static SheepFurModel<Sheep> sheepFurModel;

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
        updateApparitions(player, level);
        updateEchoes(player, level);
        updateRealityGlitches(player, level);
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
        nextApparitionTick = PHANTOM_START_TICK;
        nextEchoTick = PHANTOM_START_TICK + 45;
        nextRealityGlitchTick = FOG_START_TICK + 80;
        lastApparitionType = -1;
        apparitionTypes = collectApparitionTypes();
        fogStrength = 0.0F;
        soundStrength = 0.0F;
        lensStrength = 0.0F;
        shaderRetryCooldown = 0;
        PHANTOMS.clear();
        PHANTOM_LOOKUP.clear();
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
        PHANTOM_LOOKUP.clear();
        apparitionTypes = List.of();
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

        if (spawnApparition(player, level, EntityType.SHEEP, flockCount, false)) {
            flockCount++;
            lastFlockTick = age;
        }

        int delay = Math.max(3, 22 - flockCount / 3);
        nextFlockTick = age + delay;
    }

    private static void updateApparitions(LocalPlayer player, ClientLevel level) {
        if (age < nextApparitionTick || age < PHANTOM_START_TICK || age > 2440) {
            return;
        }

        long visible = PHANTOMS.stream()
                .filter(phantom -> phantom.spectral && !phantom.isFading())
                .count();

        if (visible < 5 && !apparitionTypes.isEmpty()) {
            int typeIndex = RANDOM.nextInt(apparitionTypes.size());
            if (apparitionTypes.size() > 1 && typeIndex == lastApparitionType) {
                typeIndex = (typeIndex + 1 + RANDOM.nextInt(apparitionTypes.size() - 1))
                        % apparitionTypes.size();
            }
            lastApparitionType = typeIndex;
            spawnApparition(player, level, apparitionTypes.get(typeIndex), flockCount + age, true);
        }

        nextApparitionTick = age + 78 + RANDOM.nextInt(90);
    }

    private static List<EntityType<?>> collectApparitionTypes() {
        List<EntityType<?>> types = new ArrayList<>();

        for (EntityType<?> type : ForgeRegistries.ENTITY_TYPES.getValues()) {
            ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(type);
            if (id != null && "minecraft".equals(id.getNamespace())
                    && type.getCategory() != MobCategory.MISC) {
                types.add(type);
            }
        }

        for (var entry : UP2Entities.ENTITY_TYPE.getEntries()) {
            if (!entry.isPresent()) {
                continue;
            }

            EntityType<?> type = entry.get();
            if (type.getCategory() != MobCategory.MISC && !types.contains(type)) {
                types.add(type);
            }
        }

        return List.copyOf(types);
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
                0.55F, 0.55F + RANDOM.nextFloat() * 0.5F, false);

        nextEchoTick = age + 100 + RANDOM.nextInt(90);
    }

    private static void updateRealityGlitches(LocalPlayer player, ClientLevel level) {
        if (age < nextRealityGlitchTick || age < FOG_START_TICK) {
            return;
        }

        double baseAngle = RANDOM.nextDouble() * Math.PI * 2.0D;
        double radius = 2.8D + RANDOM.nextDouble() * 3.2D;
        for (int i = 0; i < 9; i++) {
            double angle = baseAngle + i * (Math.PI * 2.0D / 9.0D);
            double x = player.getX() + Math.cos(angle) * radius;
            double z = player.getZ() + Math.sin(angle) * radius;
            double y = player.getY() + 0.25D + RANDOM.nextDouble() * 1.8D;
            double drift = 0.018D + RANDOM.nextDouble() * 0.035D;

            level.addParticle(ParticleTypes.PORTAL, x, y, z,
                    -Math.sin(angle) * drift,
                    0.025D + RANDOM.nextDouble() * 0.035D,
                    Math.cos(angle) * drift);
            if (i % 3 == 0) {
                level.addParticle(ParticleTypes.END_ROD, x, y + 0.25D, z,
                        0.0D, 0.035D, 0.0D);
            }
        }

        nextRealityGlitchTick = age + 105 + RANDOM.nextInt(115);
    }

    private static void tickPhantoms(LocalPlayer player, ClientLevel level) {
        boolean dissolveFlock = flockCount >= FLOCK_SIZE
                && lastFlockTick >= 0
                && age >= lastFlockTick + FLOCK_HOLD_TICKS;

        Iterator<PhantomMob> iterator = PHANTOMS.iterator();
        while (iterator.hasNext()) {
            PhantomMob phantom = iterator.next();
            phantom.tick(player, level, dissolveFlock && !phantom.spectral);
            if (phantom.isDone()) {
                PHANTOM_LOOKUP.remove(phantom.entity);
                iterator.remove();
            }
        }
    }

    private static boolean spawnApparition(LocalPlayer player, ClientLevel level,
                                           EntityType<?> type, int index, boolean spectral) {
        var created = type.create(level);
        if (!(created instanceof Mob mob)) {
            return false;
        }

        double angle;
        double radius;
        if (spectral) {
            angle = RANDOM.nextDouble() * Math.PI * 2.0D;
            radius = 6.0D + RANDOM.nextDouble() * 2.6D;
        } else {
            angle = index * GOLDEN_ANGLE + (RANDOM.nextDouble() - 0.5D) * 0.16D;
            radius = 4.8D + RANDOM.nextDouble() * 2.5D;
        }

        double x = player.getX() + Math.cos(angle) * radius;
        double z = player.getZ() + Math.sin(angle) * radius;
        double y = findGroundY(level, x, z, player.getY(), mob);

        mob.setPos(x, y, z);
        mob.setNoAi(true);
        mob.setNoGravity(true);
        mob.setInvulnerable(true);
        mob.setSilent(true);
        mob.setDeltaMovement(Vec3.ZERO);

        if (mob instanceof Sheep sheep) {
            sheep.setColor(spectral ? STRANGE_COLORS[RANDOM.nextInt(STRANGE_COLORS.length)]
                    : selectColor(index));
        }

        float yaw = (float) (Math.atan2(player.getZ() - z, player.getX() - x) * Mth.RAD_TO_DEG) - 90.0F;
        double horizontalDistance = Math.sqrt(
                (player.getX() - x) * (player.getX() - x)
                        + (player.getZ() - z) * (player.getZ() - z));
        float pitch = (float) (-Math.atan2(
                player.getEyeY() - (y + mob.getBbHeight() * 0.55D),
                Math.max(0.01D, horizontalDistance)) * Mth.RAD_TO_DEG);

        mob.setYRot(yaw);
        mob.yRotO = yaw;
        mob.setYBodyRot(yaw);
        mob.yBodyRotO = yaw;
        mob.setYHeadRot(yaw);
        mob.yHeadRotO = yaw;
        mob.setXRot(pitch);
        mob.xRotO = pitch;

        float[] tint = spectral
                ? APPARITION_TINTS[RANDOM.nextInt(APPARITION_TINTS.length)]
                : new float[]{1.0F, 1.0F, 1.0F};

        PhantomMob phantom = new PhantomMob(mob, spectral,
                spectral ? 145 + RANDOM.nextInt(95) : Integer.MAX_VALUE,
                yaw, pitch, tint[0], tint[1], tint[2]);
        PHANTOMS.add(phantom);
        PHANTOM_LOOKUP.put(mob, phantom);

        if (type == EntityType.SHEEP) {
            level.playLocalSound(x, y + 0.6D, z, SoundEvents.SHEEP_AMBIENT,
                    SoundSource.NEUTRAL, 0.70F, spectral ? 0.72F : 1.0F, false);
        } else if (spectral && RANDOM.nextInt(3) == 0) {
            level.playLocalSound(x, y + 0.7D, z, SoundEvents.SHEEP_AMBIENT,
                    SoundSource.AMBIENT, 0.32F, 0.42F + RANDOM.nextFloat() * 0.5F, false);
        }
        return true;
    }

    private static DyeColor selectColor(int index) {
        if (index < 18) {
            return DyeColor.WHITE;
        }
        if (index < 36) {
            return DyeColor.LIGHT_GRAY;
        }
        return STRANGE_COLORS[RANDOM.nextInt(STRANGE_COLORS.length)];
    }

    private static double findGroundY(ClientLevel level, double x, double z,
                                      double fallbackY, Mob mob) {
        int centerY = Mth.floor(fallbackY);
        int blockX = Mth.floor(x);
        int blockZ = Mth.floor(z);
        int clearance = Mth.ceil(mob.getBbHeight());

        for (int offset = 2; offset >= -6; offset--) {
            BlockPos feet = new BlockPos(blockX, centerY + offset, blockZ);
            if (!level.getBlockState(feet.below()).blocksMotion()) {
                continue;
            }

            boolean clear = true;
            for (int height = 0; height < clearance; height++) {
                BlockPos occupied = feet.above(height);
                if (!level.getBlockState(occupied)
                        .getCollisionShape(level, occupied).isEmpty()) {
                    clear = false;
                    break;
                }
            }

            if (clear) {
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

        for (PhantomMob phantom : PHANTOMS) {
            Mob mob = phantom.entity;
            if (phantom.getAlpha(event.getPartialTick()) <= 0.02F
                    || player.distanceToSqr(mob) > 400.0D) {
                continue;
            }

            Vec3 target = mob.position().add(0.0D, mob.getBbHeight() * 0.55D, 0.0D);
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

            double x = mob.getX() - camera.x;
            double y = mob.getY() - camera.y;
            double z = mob.getZ() - camera.z;
            dispatcher.render(mob, x, y, z, mob.getYRot(),
                    event.getPartialTick(), poseStack, buffers, LightTexture.FULL_BRIGHT);
            renderedAny = true;
        }

        if (renderedAny) {
            buffers.endBatch();
        }
    }

    @SubscribeEvent
    public void renderPhantomLiving(RenderLivingEvent.Pre<?, ?> event) {
        PhantomMob phantom = PHANTOM_LOOKUP.get(event.getEntity());
        if (phantom == null) {
            return;
        }

        event.setCanceled(true);
        renderPhantomModel(event, phantom);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void renderPhantomModel(RenderLivingEvent.Pre<?, ?> event, PhantomMob phantom) {
        LivingEntity entity = event.getEntity();
        LivingEntityRenderer renderer = event.getRenderer();
        EntityModel model = renderer.getModel();
        float partialTick = event.getPartialTick();
        float alpha = phantom.getAlpha(partialTick);
        if (alpha <= 0.01F) {
            return;
        }

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - phantom.bodyYaw));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        model.attackTime = 0.0F;
        model.riding = false;
        model.young = entity.isBaby();
        model.prepareMobModel(entity, 0.0F, 0.0F, 0.0F);
        model.setupAnim(entity, 0.0F, 0.0F, 0.0F, 0.0F, phantom.headPitch);

        VertexConsumer consumer = event.getMultiBufferSource().getBuffer(
                RenderType.entityTranslucent(renderer.getTextureLocation(entity)));
        model.renderToBuffer(poseStack, consumer, event.getPackedLight(),
                OverlayTexture.NO_OVERLAY, phantom.red, phantom.green, phantom.blue, alpha);

        if (entity instanceof Sheep sheep && !sheep.isSheared()) {
            renderSheepWool(event, phantom, sheep, poseStack, alpha);
        }

        poseStack.popPose();
    }

    private static void renderSheepWool(RenderLivingEvent.Pre<?, ?> event, PhantomMob phantom,
                                        Sheep sheep, PoseStack poseStack, float alpha) {
        Minecraft minecraft = Minecraft.getInstance();
        if (sheepFurModel == null) {
            sheepFurModel = new SheepFurModel<>(
                    minecraft.getEntityModels().bakeLayer(ModelLayers.SHEEP_FUR));
        }

        sheepFurModel.prepareMobModel(sheep, 0.0F, 0.0F, 0.0F);
        sheepFurModel.setupAnim(sheep, 0.0F, 0.0F, 0.0F, 0.0F, phantom.headPitch);
        float[] woolColor = sheep.getColor().getTextureDiffuseColors();
        VertexConsumer wool = event.getMultiBufferSource().getBuffer(
                RenderType.entityTranslucent(SHEEP_FUR_TEXTURE));
        sheepFurModel.renderToBuffer(poseStack, wool, event.getPackedLight(),
                OverlayTexture.NO_OVERLAY,
                woolColor[0] * phantom.red,
                woolColor[1] * phantom.green,
                woolColor[2] * phantom.blue,
                alpha);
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
        float mode = Math.max(0.0F, (age - LENS_START_TICK) / 230.0F);
        for (PostPass pass : ((PostChainAccessor) chain).unusualPrehistory$getPasses()) {
            Uniform timeUniform = pass.getEffect().getUniform("Time");
            if (timeUniform != null) {
                timeUniform.set(time);
            }
            Uniform strengthUniform = pass.getEffect().getUniform("Strength");
            if (strengthUniform != null) {
                strengthUniform.set(strength * (amplifier > 0 ? 1.12F : 1.0F));
            }
            Uniform modeUniform = pass.getEffect().getUniform("Mode");
            if (modeUniform != null) {
                modeUniform.set(mode);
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
        event.setFarPlaneDistance(Mth.lerp(strength, event.getFarPlaneDistance(),
                amplifier > 0 ? 6.5F : 9.0F));
        event.setCanceled(true);
    }

    @SubscribeEvent
    public void tintFog(ViewportEvent.ComputeFogColor event) {
        float strength = fogStrength * visualScale(Minecraft.getInstance());
        if (!active || strength <= 0.01F) {
            return;
        }

        int paletteIndex = Math.floorMod(age / 260, FOG_PALETTE.length);
        int nextIndex = (paletteIndex + 1) % FOG_PALETTE.length;
        float blend = smooth((age % 260) / 260.0F);
        float red = Mth.lerp(blend, FOG_PALETTE[paletteIndex][0], FOG_PALETTE[nextIndex][0]);
        float green = Mth.lerp(blend, FOG_PALETTE[paletteIndex][1], FOG_PALETTE[nextIndex][1]);
        float blue = Mth.lerp(blend, FOG_PALETTE[paletteIndex][2], FOG_PALETTE[nextIndex][2]);

        if (amplifier > 0) {
            red = Mth.clamp(red * 1.16F, 0.0F, 1.0F);
            green *= 0.82F;
            blue = Mth.clamp(blue * 1.08F, 0.0F, 1.0F);
        }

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
        float slowDrift = Mth.sin(time * 0.006F);
        float secondaryDrift = Mth.sin(time * 0.017F + 1.7F);
        event.setRoll(event.getRoll() + (slowDrift * 0.42F + secondaryDrift * 0.16F) * strength);
        event.setYaw(event.getYaw() + Mth.sin(time * 0.008F + 0.4F) * strength * 0.65F);
        event.setPitch(event.getPitch() + Mth.sin(time * 0.011F + 2.0F) * strength * 0.42F);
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
                || original.getSource() == SoundSource.MASTER) {
            return;
        }

        float targetPitch = amplifier > 0 ? 0.34F : 0.48F;
        float pulse = Mth.sin(age * 0.035F) * 0.055F;
        float pitchScale = Mth.lerp(soundStrength, 1.0F, targetPitch + pulse);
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

    private static class PhantomMob {
        private final Mob entity;
        private final boolean spectral;
        private final int maximumAge;
        private final float bodyYaw;
        private final float headPitch;
        private final float red;
        private final float green;
        private final float blue;
        private int age;
        private int fadeTicks = -1;

        private PhantomMob(Mob entity, boolean spectral, int maximumAge,
                           float bodyYaw, float headPitch, float red, float green, float blue) {
            this.entity = entity;
            this.spectral = spectral;
            this.maximumAge = maximumAge;
            this.bodyYaw = bodyYaw;
            this.headPitch = headPitch;
            this.red = red;
            this.green = green;
            this.blue = blue;
        }

        private void tick(LocalPlayer player, ClientLevel level, boolean forceDissolve) {
            age++;
            if (fadeTicks < 0 && (forceDissolve
                    || age >= maximumAge
                    || player.distanceToSqr(entity) <= 6.25D)) {
                fadeTicks = 0;
            }

            if (fadeTicks >= 0 && fadeTicks % 5 == 0) {
                double x = entity.getX() + (RANDOM.nextDouble() - 0.5D) * entity.getBbWidth();
                double y = entity.getY() + RANDOM.nextDouble() * entity.getBbHeight();
                double z = entity.getZ() + (RANDOM.nextDouble() - 0.5D) * entity.getBbWidth();
                level.addParticle(ParticleTypes.PORTAL, x, y, z,
                        (RANDOM.nextDouble() - 0.5D) * 0.025D,
                        0.025D + RANDOM.nextDouble() * 0.045D,
                        (RANDOM.nextDouble() - 0.5D) * 0.025D);
                if (RANDOM.nextInt(4) == 0) {
                    level.addParticle(ParticleTypes.END_ROD, x, y + 0.15D, z,
                            0.0D, 0.025D, 0.0D);
                }
            }

            if (fadeTicks >= 0) {
                fadeTicks++;
            }
        }

        private boolean isFading() {
            return fadeTicks >= 0;
        }

        private boolean isDone() {
            return fadeTicks > DISSOLVE_TICKS;
        }

        private float getAlpha(float partialTick) {
            if (fadeTicks < 0) {
                return 1.0F;
            }
            float progress = (fadeTicks + partialTick) / DISSOLVE_TICKS;
            return 1.0F - smooth(progress);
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
