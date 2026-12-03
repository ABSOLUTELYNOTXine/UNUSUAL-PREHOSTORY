package com.barlinc.unusual_prehistory.events;

import com.barlinc.unusual_prehistory.registry.UP2MobEffects;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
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
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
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
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Client-only apparition presentation for Grooged.
 * Apparitions are detached render objects: they are never inserted into ClientLevel
 * and have no server presence, AI updates, collision, hitbox or gameplay interaction.
 * Grooged does not modify world rendering, fog, camera motion or ambient sound pitch.
 */
public class GroogedClientEvents {
    private static final ResourceLocation SHEEP_FUR_TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/sheep/sheep_fur.png");

    private static final int INTRO_TICKS = 100;
    private static final int FLOCK_SIZE = 60;
    private static final int FLOCK_HOLD_TICKS = 100;
    private static final int DISSOLVE_TICKS = 16;
    private static final int ECHO_START_TICK = 990;
    private static final int PHANTOM_START_TICK = 1200;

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

    private static final List<PhantomMob> PHANTOMS = new ArrayList<>();
    private static final Map<LivingEntity, PhantomMob> PHANTOM_LOOKUP = new IdentityHashMap<>();
    private static final RandomSource RANDOM = RandomSource.create();

    private static boolean active;
    private static int age;
    private static int flockCount;
    private static int nextFlockTick = INTRO_TICKS;
    private static int lastFlockTick = -1;
    private static int nextApparitionTick = PHANTOM_START_TICK;
    private static int nextEchoTick = PHANTOM_START_TICK + 45;
    private static int lastApparitionType = -1;
    private static ClientLevel activeLevel;
    private static SheepFurModel<Sheep> sheepFurModel;

    @SubscribeEvent
    public void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;

        if (player == null || level == null || !player.hasEffect(UP2MobEffects.GROOGED.get())) {
            resetSequence();
            return;
        }

        if (!active || activeLevel != level) {
            beginSequence(level);
        }

        age++;

        updateFlock(player, level);
        updateApparitions(player, level);
        updateEchoes(player, level);
        tickPhantoms(player);
    }

    private static void beginSequence(ClientLevel level) {
        active = true;
        activeLevel = level;
        age = 0;
        flockCount = 0;
        nextFlockTick = INTRO_TICKS;
        lastFlockTick = -1;
        nextApparitionTick = PHANTOM_START_TICK;
        nextEchoTick = PHANTOM_START_TICK + 45;
        lastApparitionType = -1;
        apparitionTypes = collectApparitionTypes();
        PHANTOMS.clear();
        PHANTOM_LOOKUP.clear();
    }

    private static void resetSequence() {
        active = false;
        activeLevel = null;
        age = 0;
        flockCount = 0;
        lastFlockTick = -1;
        PHANTOMS.clear();
        PHANTOM_LOOKUP.clear();
        apparitionTypes = List.of();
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
        if (age < nextEchoTick || age < ECHO_START_TICK) {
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

    private static void tickPhantoms(LocalPlayer player) {
        boolean dissolveFlock = flockCount >= FLOCK_SIZE
                && lastFlockTick >= 0
                && age >= lastFlockTick + FLOCK_HOLD_TICKS;

        Iterator<PhantomMob> iterator = PHANTOMS.iterator();
        while (iterator.hasNext()) {
            PhantomMob phantom = iterator.next();
            phantom.tick(player, dissolveFlock && !phantom.spectral);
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

    private static float visualScale(Minecraft minecraft) {
        return Mth.clamp(minecraft.options.screenEffectScale().get().floatValue(), 0.0F, 1.0F);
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

        private void tick(LocalPlayer player, boolean forceDissolve) {
            age++;
            if (fadeTicks < 0 && (forceDissolve
                    || age >= maximumAge
                    || player.distanceToSqr(entity) <= 6.25D)) {
                fadeTicks = 0;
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

}
