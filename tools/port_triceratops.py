from pathlib import Path
import json
import hashlib
import subprocess
import urllib.request
import zipfile
import shutil

ROOT = Path(".")
BRANCH = "ai/triceratops-alpha-port"
ALPHA_URL = "https://raw.githubusercontent.com/ABSOLUTELYNOTXine/UP-old/main/Unusual-Prehistory-main-final.zip"
EXPECTED_BLOB = "4dddf59c7fc47e0984907959db62ac294f884e0b"
EXPECTED_SIZE = 23115837

def patch(path, old, new, label):
    p = ROOT / path
    text = p.read_text(encoding="utf-8")
    count = text.count(old)
    if count != 1:
        raise RuntimeError(f"{label}: expected exactly one match in {path}, got {count}")
    p.write_text(text.replace(old, new, 1), encoding="utf-8")

def insert_before_last(path, marker, addition, label):
    p = ROOT / path
    text = p.read_text(encoding="utf-8")
    idx = text.rfind(marker)
    if idx < 0:
        class_close = text.rfind("}")
        method_close = text.rfind("}", 0, class_close)
        if class_close < 0 or method_close < 0:
            raise RuntimeError(f"{label}: could not locate method closing brace in {path}")
        idx = text.rfind("\n", 0, method_close) + 1
    p.write_text(text[:idx] + addition + text[idx:], encoding="utf-8")

def append_to_json(path, entries):
    p = ROOT / path
    data = json.loads(p.read_text(encoding="utf-8"))
    for key, value in entries.items():
        if key in data:
            raise RuntimeError(f"JSON key already exists: {key}")
        data[key] = value
    p.write_text(json.dumps(data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

# Download and verify the exact Alpha archive from UP-old.
archive = Path("alpha-donor.zip")
urllib.request.urlretrieve(ALPHA_URL, archive)
if archive.stat().st_size != EXPECTED_SIZE:
    raise RuntimeError(f"Unexpected Alpha archive size: {archive.stat().st_size}")
blob_hash = hashlib.sha1(b"blob " + str(archive.stat().st_size).encode("ascii") + b"\0" + archive.read_bytes()).hexdigest()
if blob_hash != EXPECTED_BLOB:
    raise RuntimeError(f"Alpha Git blob SHA mismatch: {blob_hash}")
alpha_root = Path("alpha-donor")
with zipfile.ZipFile(archive) as zf:
    zf.extractall(alpha_root)

alpha_java_file = next(alpha_root.rglob("TriceratopsEntity.java"), None)
alpha_goal_source = next(alpha_root.rglob("TriceratopsAttackGoal.java"), None)
alpha_idle_sound = next(alpha_root.rglob("triceratops_idle_0.ogg"), None)
if alpha_java_file is None:
    raise RuntimeError("Alpha TriceratopsEntity.java missing")
if alpha_goal_source is None:
    raise RuntimeError("Alpha TriceratopsAttackGoal.java missing")
if alpha_idle_sound is None:
    raise RuntimeError("Alpha Triceratops idle OGG missing")
alpha_java = alpha_java_file.parent
alpha_resources = alpha_idle_sound.parent


# Copy the AP visual rig and its complete animation definitions from the pinned checkout.
ap_root = ROOT / "ap-reference" / "Average-Prehistory-main" / "src" / "main"
ap_java = ap_root / "java" / "com" / "platypushasnohat" / "average_prehistory"
ap_anim_source = ap_java / "client" / "animations" / "triceratops"
ap_model_source = ap_java / "client" / "models" / "entity" / "TriceratopsModel.java"
ap_renderer_source = ap_java / "client" / "renderer" / "TriceratopsRenderer.java"
ap_texture_source = ap_root / "resources" / "assets" / "average_prehistory" / "textures" / "entity" / "triceratops" / "triceratops.png"
for required in [ap_anim_source / "TriceratopsAnimations.java", ap_anim_source / "TriceratopsAttackAnimations.java", ap_model_source, ap_renderer_source, ap_texture_source]:
    if not required.exists():
        raise RuntimeError(f"Pinned AP visual source missing: {required}")

anim_target = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/animations/triceratops"
anim_target.mkdir(parents=True, exist_ok=True)
for name in ["TriceratopsAnimations.java", "TriceratopsAttackAnimations.java"]:
    content = (ap_anim_source / name).read_text(encoding="utf-8")
    content = content.replace(
        "package com.platypushasnohat.average_prehistory.client.animations.triceratops;",
        "package com.barlinc.unusual_prehistory.client.animations.triceratops;"
    )
    (anim_target / name).write_text(content, encoding="utf-8")

model_target = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/TriceratopsModel.java"
model_target.parent.mkdir(parents=True, exist_ok=True)
model_text = ap_model_source.read_text(encoding="utf-8")
model_text = model_text.replace(
    "package com.platypushasnohat.average_prehistory.client.models.entity;",
    "package com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic;"
)
model_text = model_text.replace(
    "import com.barlinc.unusual_prehistory.client.models.entity.base.UP2Model;",
    "import com.barlinc.unusual_prehistory.client.models.entity.UP2Model;"
)
model_text = model_text.replace(
    "import com.platypushasnohat.average_prehistory.client.animations.triceratops.TriceratopsAnimations;",
    "import com.barlinc.unusual_prehistory.client.animations.triceratops.TriceratopsAnimations;\nimport com.barlinc.unusual_prehistory.client.animations.triceratops.TriceratopsAttackAnimations;"
)
model_text = model_text.replace(
    "import com.platypushasnohat.average_prehistory.entity.Triceratops;",
    "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;"
)
old_idle = "        this.animateIdle(entity.idleAnimationState, TriceratopsAnimations.IDLE, ageInTicks, 1, limbSwingAmount * 4);"
new_idle = """        this.animateIdle(entity.idleAnimationState, TriceratopsAnimations.IDLE, ageInTicks, 1, limbSwingAmount * 4);
        if (entity.isGrazing()) this.animate(entity.grazeAnimationState, TriceratopsAnimations.GRAZE_BLEND, ageInTicks);
        if (entity.isHeadShaking()) this.animate(entity.headShakeAnimationState, TriceratopsAnimations.SHAKE_BLEND, ageInTicks);
        if (entity.isChattering()) this.animate(entity.chatterAnimationState, TriceratopsAnimations.CHATTER_BLEND, ageInTicks);
        if (entity.getAttackState() == 21) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.SWIPE_LEFT_BLEND, ageInTicks);
        if (entity.getAttackState() == 22) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.SWIPE_RIGHT_BLEND, ageInTicks);
        if (entity.getAttackState() == 23 && !entity.isCharging()) this.animate(entity.attackAnimationState, TriceratopsAttackAnimations.WARN_BLEND, ageInTicks);
        if (entity.isCharging()) this.animate(entity.chargeAnimationState, TriceratopsAttackAnimations.CHARGE, ageInTicks);"""
if model_text.count(old_idle) != 1:
    raise RuntimeError("AP model idle animation insertion point changed")
model_text = model_text.replace(old_idle, new_idle, 1)
model_target.write_text(model_text, encoding="utf-8")

renderer_target = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/renderer/entity/mob/mesozoic/TriceratopsRenderer.java"
renderer_target.parent.mkdir(parents=True, exist_ok=True)
renderer_text = ap_renderer_source.read_text(encoding="utf-8")
renderer_text = renderer_text.replace(
    "package com.platypushasnohat.average_prehistory.client.renderer;",
    "package com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic;"
)
renderer_text = renderer_text.replace("import com.platypushasnohat.average_prehistory.AveragePrehistory;", "import com.barlinc.unusual_prehistory.UnusualPrehistory2;")
renderer_text = renderer_text.replace(
    "import com.platypushasnohat.average_prehistory.client.models.entity.TriceratopsModel;",
    "import com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.TriceratopsModel;"
)
renderer_text = renderer_text.replace(
    "import com.platypushasnohat.average_prehistory.entity.Triceratops;",
    "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;"
)
renderer_text = renderer_text.replace("import com.platypushasnohat.average_prehistory.registry.APModelLayers;", "import com.barlinc.unusual_prehistory.registry.UP2ModelLayers;")
renderer_text = renderer_text.replace('AveragePrehistory.modPrefix("textures/entity/triceratops/triceratops.png")', 'UnusualPrehistory2.modPrefix("textures/entity/mob/triceratops/triceratops.png")')
renderer_text = renderer_text.replace("APModelLayers.TRICERATOPS", "UP2ModelLayers.TRICERATOPS")
renderer_target.write_text(renderer_text, encoding="utf-8")

texture_target = ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob/triceratops/triceratops.png"
texture_target.parent.mkdir(parents=True, exist_ok=True)
shutil.copy2(ap_texture_source, texture_target)

# Copy all 13 original Alpha OGG files without re-encoding.
sound_target = ROOT / "src/main/resources/assets/unusual_prehistory/sounds/entity/mob/triceratops"
sound_target.mkdir(parents=True, exist_ok=True)
ogg_files = list(alpha_resources.glob("*.ogg"))
if len(ogg_files) != 13:
    raise RuntimeError(f"Expected 13 Alpha Triceratops OGGs, found {len(ogg_files)}")
for ogg in ogg_files:
    shutil.copy2(ogg, sound_target / ogg.name)

# Triceratops entity, using the existing UP3 TamableAnimal base and its synced command/attack state.
entity_source = r'''package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.TriceratopsBodyRotationControl;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2BlockTags;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Triceratops extends PrehistoricMob {
    private static final EntityDataAccessor<Boolean> CHARGING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> GRAZING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> HEAD_SHAKING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> CHATTERING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState grazeAnimationState = new AnimationState();
    public final AnimationState headShakeAnimationState = new AnimationState();
    public final AnimationState chatterAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState chargeAnimationState = new AnimationState();

    public Triceratops(EntityType<? extends PrehistoricMob> type, Level level) {
        super(type, level);
        this.setMaxUpStep(1.25F);
        this.refreshDimensions();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.5D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(1, new IdleStateGoal(this));
        this.goalSelector.addGoal(2, new TriceratopsAttackGoal(this));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TriceratopsFollowOwnerGoal(this, 1.2D, 5.0F, 2.0F, false));
        this.goalSelector.addGoal(6, new TemptGoal(this, 1.1D, Ingredient.of(UP2ItemTags.TRICERATOPS_FOOD), false));
        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new TriceratopsBodyRotationControl(this);
    }

    @Override
    protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
        return new SmoothGroundNavigation(this, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CHARGING, false);
        this.entityData.define(GRAZING, false);
        this.entityData.define(HEAD_SHAKING, false);
        this.entityData.define(CHATTERING, false);
        this.entityData.define(SADDLED, false);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            updateAnimation(this.grazeAnimationState, this.isGrazing());
            updateAnimation(this.headShakeAnimationState, this.isHeadShaking());
            updateAnimation(this.chatterAnimationState, this.isChattering());
            updateAnimation(this.attackAnimationState, this.getAttackState() == 21 || this.getAttackState() == 22 || (this.getAttackState() == 23 && !this.isCharging()));
            updateAnimation(this.chargeAnimationState, this.isCharging());
            boolean idle = this.getDeltaMovement().horizontalDistanceSqr() < 1.0E-6D && !this.isInWater() && !this.isSitting();
            if (idle) this.idleAnimationState.startIfStopped(this.tickCount);
            else this.idleAnimationState.stop();
        }
    }

    private static void updateAnimation(AnimationState state, boolean active) {
        if (active) state.startIfStopped(0);
        else state.stop();
    }

    public void setCharging(boolean value) { this.entityData.set(CHARGING, value); }
    public boolean isCharging() { return this.entityData.get(CHARGING); }
    public void setGrazing(boolean value) { this.entityData.set(GRAZING, value); }
    public boolean isGrazing() { return this.entityData.get(GRAZING); }
    public void setHeadShaking(boolean value) { this.entityData.set(HEAD_SHAKING, value); }
    public boolean isHeadShaking() { return this.entityData.get(HEAD_SHAKING); }
    public void setChattering(boolean value) { this.entityData.set(CHATTERING, value); }
    public boolean isChattering() { return this.entityData.get(CHATTERING); }
    public void setSaddled(boolean value) { this.entityData.set(SADDLED, value); }
    public boolean isSaddled() { return this.entityData.get(SADDLED); }

    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.TRICERATOPS_FOOD);
    }

    @Override
    public boolean canOwnerCommand(Player ownerPlayer) {
        return true;
    }

    @Override
    public InteractionResult interactTameCommands(Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (this.isTame() && this.isOwnedBy(player) && !this.isFood(stack)) {
            this.setCommand((this.getCommand() + 1) % 3);
            player.displayClientMessage(Component.translatable("entity.unusual_prehistory.all.command_" + this.getCommand(), this.getName()), true);
            this.setOrderedToSit(this.getCommand() == 2);
            return InteractionResult.SUCCESS;
        }
        return super.interactTameCommands(player, hand);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand == InteractionHand.MAIN_HAND && !this.isTame() && !this.isBaby() && stack.is(UP2ItemTags.TRICERATOPS_TAMES)) {
            if (!player.getAbilities().instabuild) stack.shrink(1);
            this.playSound(SoundEvents.HORSE_EAT);
            if (!this.level().isClientSide) {
                if (this.random.nextInt(5) == 0) {
                    this.tame(player);
                    this.navigation.stop();
                    this.level().broadcastEntityEvent(this, (byte) 7);
                } else {
                    this.level().broadcastEntityEvent(this, (byte) 6);
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        if (this.isTame() && this.isOwnedBy(player)) {
            if (hand == InteractionHand.MAIN_HAND && stack.is(Items.SADDLE) && !this.isSaddled()) {
                this.usePlayerItem(player, hand, stack);
                this.setSaddled(true);
                this.playSound(SoundEvents.HORSE_SADDLE);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (hand == InteractionHand.MAIN_HAND && stack.is(Items.SHEARS) && this.isSaddled()) {
                this.setSaddled(false);
                this.playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.0F);
                if (!this.level().isClientSide) this.spawnAtLocation(Items.SADDLE);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (hand == InteractionHand.MAIN_HAND && !player.isShiftKeyDown() && !this.isBaby() && this.isSaddled() && !this.isInWater() && !this.isOrderedToSit()) {
                if (!this.level().isClientSide && player.startRiding(this)) return InteractionResult.CONSUME;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean isPushable() {
        return !this.isOrderedToSit() && !this.isVehicle();
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public int getMaxHeadYRot() {
        return 15;
    }

    @Override
    protected SoundEvent getAmbientSound() { return UP2SoundEvents.TRICERATOPS_IDLE.get(); }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return UP2SoundEvents.TRICERATOPS_HURT.get(); }

    @Override
    protected SoundEvent getDeathSound() { return UP2SoundEvents.TRICERATOPS_DEATH.get(); }

    @Override
    public float getSoundVolume() { return 0.9F; }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) return false;
        Entity attacker = source.getEntity();
        if (attacker != null && this.isTame() && !(attacker instanceof Player) && !(attacker instanceof net.minecraft.world.entity.projectile.AbstractArrow)) {
            amount = (amount + 1.0F) / 3.0F;
        }
        return super.hurt(source, amount);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return UP2Entities.TRICERATOPS.get().create(level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Charging", this.isCharging());
        tag.putBoolean("Saddled", this.isSaddled());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setCharging(tag.getBoolean("Charging"));
        this.setSaddled(tag.getBoolean("Saddled"));
    }

    @Override
    protected void playStepSound(BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        this.playSound(UP2SoundEvents.MAJUNGASAURUS_STEP.get(), this.isCharging() ? 0.5F : 0.25F, 1.25F);
    }

    @Override
    protected void dropEquipment() {
        super.dropEquipment();
        if (this.isSaddled() && !this.level().isClientSide) this.spawnAtLocation(Items.SADDLE);
        this.setSaddled(false);
    }

    private static final class TriceratopsFollowOwnerGoal extends FollowOwnerGoal {
        private final Triceratops triceratops;
        private TriceratopsFollowOwnerGoal(Triceratops mob, double speed, float startDistance, float stopDistance, boolean teleport) {
            super(mob, speed, startDistance, stopDistance, teleport);
            this.triceratops = mob;
        }
        @Override
        public boolean canUse() {
            return this.triceratops.getCommand() == 1 && super.canUse();
        }
        @Override
        public boolean canContinueToUse() {
            return this.triceratops.getCommand() == 1 && super.canContinueToUse();
        }
    }

    private static final class IdleStateGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final Triceratops trike;
        private int duration;
        private int cooldown;
        private int state;
        private IdleStateGoal(Triceratops trike) {
            this.trike = trike;
        }
        @Override
        public boolean canUse() {
            if (this.cooldown > 0 || this.trike.getTarget() != null || this.trike.isInWater() || this.trike.isRunning() || this.trike.isSprinting()
                    || this.trike.isOrderedToSit() || this.trike.isGrazing() || this.trike.isHeadShaking() || this.trike.isChattering()) return false;
            if (this.trike.getRandom().nextInt(80) != 0) return false;
            boolean canGraze = this.trike.level().getBlockState(this.trike.blockPosition().below()).is(UP2BlockTags.TRICERATOPS_GRAZING_BLOCKS);
            int roll = this.trike.getRandom().nextInt(canGraze ? 35 : 25);
            if (canGraze && roll < 10) {
                this.state = 1;
                this.duration = 60;
                this.setFlags(java.util.EnumSet.of(Flag.MOVE, Flag.LOOK));
            } else if (roll < (canGraze ? 22 : 12)) {
                this.state = 2;
                this.duration = 40;
                this.setFlags(java.util.EnumSet.noneOf(Flag.class));
            } else {
                this.state = 3;
                this.duration = 60;
                this.setFlags(java.util.EnumSet.noneOf(Flag.class));
            }
            return true;
        }
        @Override
        public void start() {
            this.cooldown = this.state == 1 ? 150 : this.state == 2 ? 120 : 100;
            if (this.state == 1) this.trike.setGrazing(true);
            else if (this.state == 2) this.trike.setHeadShaking(true);
            else this.trike.setChattering(true);
            if (this.state == 1) this.trike.getNavigation().stop();
            if (this.state == 3) this.trike.playSound(UP2SoundEvents.TRICERATOPS_CHATTER.get(), 1.5F, this.trike.getVoicePitch());
        }
        @Override
        public boolean canContinueToUse() { return this.duration > 0; }
        @Override
        public void tick() { this.duration--; }
        @Override
        public void stop() {
            this.trike.setGrazing(false);
            this.trike.setHeadShaking(false);
            this.trike.setChattering(false);
        }
    }
}
'''
entity_path = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Triceratops.java"
entity_path.parent.mkdir(parents=True, exist_ok=True)
entity_path.write_text(entity_source, encoding="utf-8")

goal_source = r'''package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.awt.geom.AffineTransform;
import java.util.EnumSet;
import java.util.List;

public class TriceratopsAttackGoal extends Goal {
    private final Triceratops triceratops;
    private int animTime;
    private int chargeCooldown;
    private Vec3 chargeMotion = Vec3.ZERO;
    private final Vec3 chargeOffset = new Vec3(0.0D, 1.4D, 3.5D);
    private final Vec3 strikeOffset = new Vec3(0.0D, 1.4D, 3.3D);

    public TriceratopsAttackGoal(Triceratops mob) {
        this.triceratops = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return this.triceratops.getTarget() != null && this.triceratops.getTarget().isAlive();
    }

    @Override
    public void start() {
        this.triceratops.setRunning(!this.triceratops.isVehicle());
        this.triceratops.setAttackState(0);
        this.animTime = 0;
        this.chargeCooldown = 0;
    }

    @Override
    public void stop() {
        this.triceratops.setRunning(false);
        this.triceratops.setCharging(false);
        this.triceratops.setAttackState(0);
    }

    @Override
    public void tick() {
        LivingEntity target = this.triceratops.getTarget();
        if (target == null || !target.isAlive()) return;
        this.triceratops.lookAt(target, 30.0F, 30.0F);
        double distance = this.triceratops.distanceToSqr(target.getX(), target.getY(), target.getZ());
        switch (this.triceratops.getAttackState()) {
            case 21, 22 -> {
                this.tickStrikeAttack();
                this.triceratops.getNavigation().moveTo(target, 1.0D);
            }
            case 23 -> this.tickChargeAttack(target);
            default -> {
                this.chargeCooldown = Math.max(this.chargeCooldown - 1, 0);
                this.triceratops.getLookControl().setLookAt(target, 30.0F, 30.0F);
                this.triceratops.getNavigation().moveTo(target, 1.0D);
                if (distance <= 36.0D) {
                    this.triceratops.setAttackState(this.triceratops.getRandom().nextInt(100) < 50 ? 21 : 22);
                    this.animTime = 0;
                } else if (this.chargeCooldown <= 0 && !this.triceratops.isInWater()) {
                    this.triceratops.setAttackState(23);
                    this.animTime = 0;
                }
            }
        }
    }

    private void tickStrikeAttack() {
        this.animTime++;
        if (this.animTime == 10) {
            hitbox(this.strikeOffset, 0.6D, 0.75D, 0.6D,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE), 1.5F, false, true);
            this.triceratops.playSound(UP2SoundEvents.VELOCIRAPTOR_KICK.get(), 0.75F, this.triceratops.getVoicePitch());
        }
        if (this.animTime >= 11) {
            this.animTime = 0;
            this.triceratops.setAttackState(0);
        }
    }

    private void tickChargeAttack(Entity target) {
        this.animTime++;
        this.triceratops.getNavigation().stop();
        this.triceratops.setCharging(true);
        this.triceratops.lookAt(target, 360.0F, 30.0F);
        this.triceratops.yBodyRot = this.triceratops.getYRot();

        if (this.animTime == 5 || this.animTime == 45) {
            this.triceratops.playSound(UP2SoundEvents.TRICERATOPS_WARN.get(), 1.75F, this.triceratops.getVoicePitch());
        }
        if (this.animTime == 18 || this.animTime == 58) {
            this.triceratops.playSound(UP2SoundEvents.MAJUNGASAURUS_STEP.get(), 1.25F, 0.8F);
        }
        if (this.animTime == 46) {
            Vec3 delta = target.position().subtract(this.triceratops.position());
            this.chargeMotion = new Vec3(delta.x, this.triceratops.getDeltaMovement().y, delta.z).normalize();
        }
        if (this.animTime >= 48 && this.animTime < 64) {
            this.triceratops.setDeltaMovement(this.chargeMotion.x * 0.88D, this.triceratops.getDeltaMovement().y, this.chargeMotion.z * 0.88D);
            hitbox(this.chargeOffset, 0.6D, 0.75D, 0.6D,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F, 2.5F, true, false);
        }
        if (this.animTime >= 64) {
            this.animTime = 0;
            this.triceratops.setCharging(false);
            this.triceratops.setAttackState(0);
            this.chargeCooldown = this.triceratops.getRandom().nextInt(100) + 50;
        }
    }

    private void hitbox(Vec3 offset, double width, double height, double length, float damage, float knockback, boolean disableShield, boolean targetOnly) {
        if (!(this.triceratops.level() instanceof ServerLevel level)) return;
        Vec3 sourcePos = this.triceratops.position();
        Vec3 truePos = sourcePos.add(offset);
        double[] xz = {truePos.x, truePos.z};
        AffineTransform.getRotateInstance(Math.toRadians(this.triceratops.getYRot()), sourcePos.x, sourcePos.z).transform(xz, 0, xz, 0, 1);
        BlockPos center = BlockPos.containing(xz[0], truePos.y, xz[1]);
        AABB area = new AABB(center).inflate(width, height, length);
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area);
        for (LivingEntity target : targets) {
            if (target == this.triceratops || (targetOnly && target != this.triceratops.getTarget()) || target.invulnerableTime != 0) continue;
            if (disableShield && target instanceof Player player && player.isBlocking()) {
                if (player.getMainHandItem().is(Items.SHIELD) || player.getOffhandItem().is(Items.SHIELD)) {
                    player.getCooldowns().addCooldown(Items.SHIELD, 100);
                    level.broadcastEntityEvent(player, (byte) 30);
                }
            }
            if (target.hurt(this.triceratops.damageSources().mobAttack(this.triceratops), damage)) {
                target.setLastHurtByMob(this.triceratops);
                Vec3 away = this.triceratops.position().subtract(target.position()).normalize();
                target.knockback(knockback, away.x, away.z);
            }
        }
    }
}
'''
goal_path = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/TriceratopsAttackGoal.java"
goal_path.write_text(goal_source, encoding="utf-8")

# Alpha SmartBodyHelper adapted to the UP3 entity package.
body_control_source = r'''package com.barlinc.unusual_prehistory.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;

public class TriceratopsBodyRotationControl extends BodyRotationControl {
    private static final int HISTORY_SIZE = 10;
    private static final double MOVE_THRESHOLD = 2.5E-7D;
    private final double[] historyX = new double[HISTORY_SIZE];
    private final double[] historyZ = new double[HISTORY_SIZE];
    private final Mob entity;
    private final float movingLag = 0.3F;
    private final float headLag = 0.2F;
    private final float stillLag = 0.05F;
    private final float bodyMax = 45.0F;
    private final float headMax = 22.5F;

    public TriceratopsBodyRotationControl(Mob entity) {
        super(entity);
        this.entity = entity;
    }

    @Override
    public void clientTick() {
        for (int i = HISTORY_SIZE - 1; i > 0; i--) {
            this.historyX[i] = this.historyX[i - 1];
            this.historyZ[i] = this.historyZ[i - 1];
        }
        this.historyX[0] = this.entity.getX();
        this.historyZ[0] = this.entity.getZ();
        double dx = mean(this.historyX, 0) - mean(this.historyX, HISTORY_SIZE / 2);
        double dz = mean(this.historyZ, 0) - mean(this.historyZ, HISTORY_SIZE / 2);
        double distanceSquared = dx * dx + dz * dz;

        if (this.entity.getTarget() != null) {
            double tx = this.entity.getTarget().getX() - this.entity.getX();
            double tz = this.entity.getTarget().getZ() - this.entity.getZ();
            float angle = (float) (Mth.atan2(tz, tx) * (180.0F / Math.PI)) - 90.0F;
            this.entity.yBodyRot = approach(this.entity.yBodyRot, angle, this.movingLag, this.bodyMax);
            this.entity.yHeadRot = approach(this.entity.yHeadRot, angle, this.headLag, this.headMax);
        } else if (distanceSquared > MOVE_THRESHOLD) {
            float angle = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
            this.entity.yBodyRot = approach(this.entity.yBodyRot, angle, this.movingLag, this.bodyMax);
            this.entity.yHeadRot = approach(this.entity.yHeadRot, this.entity.yBodyRot, this.headLag, this.headMax);
        } else {
            this.entity.yBodyRot = approach(this.entity.yBodyRot, this.entity.yHeadRot, this.stillLag, this.bodyMax);
        }
        float difference = Mth.wrapDegrees(this.entity.yHeadRot - this.entity.yBodyRot);
        this.entity.yHeadRot = this.entity.yBodyRot + Mth.clamp(difference, -this.headMax, this.headMax);
    }

    private static double mean(double[] values, int start) {
        double total = 0.0D;
        for (int i = 0; i < HISTORY_SIZE / 2; i++) total += values[start + i];
        return total / (HISTORY_SIZE / 2);
    }

    private static float approach(float current, float target, float factor, float limit) {
        float difference = Mth.clamp(Mth.wrapDegrees(target - current), -limit, limit);
        return current + difference * factor;
    }
}
'''
body_path = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/TriceratopsBodyRotationControl.java"
body_path.parent.mkdir(parents=True, exist_ok=True)
body_path.write_text(body_control_source, encoding="utf-8")

# Core entity registration and client rendering.
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java",
      "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Henodus;",
      "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Henodus;\nimport com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;",
      "entity import")
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Entities.java",
      '    public static final RegistryObject<EntityType<Henodus>> HENODUS = registerLivingEntity("henodus", Henodus::new, MobCategory.CREATURE, builder -> builder.sized(2.25F, 0.4F).setTrackingRange(10));',
      '    public static final RegistryObject<EntityType<Henodus>> HENODUS = registerLivingEntity("henodus", Henodus::new, MobCategory.CREATURE, builder -> builder.sized(2.25F, 0.4F).setTrackingRange(10));\n    public static final RegistryObject<EntityType<Triceratops>> TRICERATOPS = registerLivingEntity("triceratops", Triceratops::new, MobCategory.CREATURE, builder -> builder.sized(3.0F, 3.75F).setTrackingRange(10));\n    public static final RegistryObject<EntityType<ThrowableEgg>> TRICERATOPS_EGG = registerEntity("triceratops_egg", (entityType, level) -> new ThrowableEgg(entityType, level, UP2Items.TRICERATOPS_EGG, UP2Entities.TRICERATOPS::get), MobCategory.MISC, 0.25F, 0.25F);',
      "entity registration")
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java",
      '    public static final RegistryObject<Item> VELOCIRAPTOR_SPAWN_EGG = registerSpawnEggItem("velociraptor", UP2Entities.VELOCIRAPTOR, 0x827158, 0x4a4242);',
      '    public static final RegistryObject<Item> VELOCIRAPTOR_SPAWN_EGG = registerSpawnEggItem("velociraptor", UP2Entities.VELOCIRAPTOR, 0x827158, 0x4a4242);\n    public static final RegistryObject<Item> TRICERATOPS_SPAWN_EGG = registerSpawnEggItem("triceratops", UP2Entities.TRICERATOPS, 0x45452a, 0x9c2f2f);',
      "spawn egg registration")
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2Items.java",
      '    public static final RegistryObject<Item> VELOCIRAPTOR_EGG = registerEggItem("velociraptor", UP2Entities.VELOCIRAPTOR_EGG);',
      '    public static final RegistryObject<Item> VELOCIRAPTOR_EGG = registerEggItem("velociraptor", UP2Entities.VELOCIRAPTOR_EGG);\n    public static final RegistryObject<Item> TRICERATOPS_EGG = registerEggItem("triceratops", UP2Entities.TRICERATOPS_EGG);',
      "throwable egg item")
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2ModelLayers.java",
      '    public static final ModelLayerLocation CONCAVENATOR = mainLayer("concavenator");',
      '    public static final ModelLayerLocation CONCAVENATOR = mainLayer("concavenator");\n    public static final ModelLayerLocation TRICERATOPS = mainLayer("triceratops");',
      "model layer")
patch("src/main/java/com/barlinc/unusual_prehistory/events/ModEvents.java",
      "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;",
      "import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Velociraptor;\nimport com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;",
      "attribute import")
patch("src/main/java/com/barlinc/unusual_prehistory/events/ModEvents.java",
      "        event.put(UP2Entities.VELOCIRAPTOR.get(), Velociraptor.createAttributes().build());",
      "        event.put(UP2Entities.VELOCIRAPTOR.get(), Velociraptor.createAttributes().build());\n        event.put(UP2Entities.TRICERATOPS.get(), Triceratops.createAttributes().build());",
      "attribute registration")
patch("src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java",
      "package com.barlinc.unusual_prehistory.events;",
      "package com.barlinc.unusual_prehistory.events;\n\nimport com.barlinc.unusual_prehistory.client.models.entity.mob.mesozoic.TriceratopsModel;\nimport com.barlinc.unusual_prehistory.client.renderer.entity.mob.mesozoic.TriceratopsRenderer;",
      "client imports")
patch("src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java",
      "        event.registerEntityRenderer(UP2Entities.HENODUS.get(), HenodusRenderer::new);",
      "        event.registerEntityRenderer(UP2Entities.HENODUS.get(), HenodusRenderer::new);\n        event.registerEntityRenderer(UP2Entities.TRICERATOPS.get(), TriceratopsRenderer::new);",
      "renderer registration")
patch("src/main/java/com/barlinc/unusual_prehistory/events/ClientModEvents.java",
      "        event.registerLayerDefinition(UP2ModelLayers.HENODUS, HenodusModel::createBodyLayer);",
      "        event.registerLayerDefinition(UP2ModelLayers.HENODUS, HenodusModel::createBodyLayer);\n        event.registerLayerDefinition(UP2ModelLayers.TRICERATOPS, TriceratopsModel::createBodyLayer);",
      "layer registration")

# Alpha sound events, plus use the existing UP3 tail-swipe sample for the Alpha swipe keyframe.
patch("src/main/java/com/barlinc/unusual_prehistory/registry/UP2SoundEvents.java",
      "    public static final RegistryObject<SoundEvent> VELOCIRAPTOR_SEARCH = registerSoundEvent(\"velociraptor_search\");",
      "    public static final RegistryObject<SoundEvent> VELOCIRAPTOR_SEARCH = registerSoundEvent(\"velociraptor_search\");\n\n    public static final RegistryObject<SoundEvent> TRICERATOPS_IDLE = registerSoundEvent(\"triceratops_idle\");\n    public static final RegistryObject<SoundEvent> TRICERATOPS_HURT = registerSoundEvent(\"triceratops_hurt\");\n    public static final RegistryObject<SoundEvent> TRICERATOPS_DEATH = registerSoundEvent(\"triceratops_death\");\n    public static final RegistryObject<SoundEvent> TRICERATOPS_CHATTER = registerSoundEvent(\"triceratops_chatter\");\n    public static final RegistryObject<SoundEvent> TRICERATOPS_WARN = registerSoundEvent(\"triceratops_warn\");",
      "sound events")
patch("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2SoundDefinitionsProvider.java",
      "        // Update 5\n",
      """        // Triceratops Alpha vocalizations
        this.sound(UP2SoundEvents.TRICERATOPS_IDLE,
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_idle_0")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_idle_1")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_idle_2")));
        this.sound(UP2SoundEvents.TRICERATOPS_HURT,
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_hurt_0")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_hurt_1")));
        this.sound(UP2SoundEvents.TRICERATOPS_DEATH,
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_death_0")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_death_1")));
        this.sound(UP2SoundEvents.TRICERATOPS_CHATTER,
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_chatter_0")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_chatter_1")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_chatter_2")));
        this.sound(UP2SoundEvents.TRICERATOPS_WARN,
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_warn_0")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_warn_1")),
                sound(UnusualPrehistory2.modPrefix("entity/mob/triceratops/triceratops_warn_2")));

        // Update 5
""",
      "sound data generation")
patch("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2LanguageProvider.java",
      '        this.sound(UP2SoundEvents.TAR_POP, "Tar pops");',
      '        this.sound(UP2SoundEvents.TAR_POP, "Tar pops");\n        this.sound(UP2SoundEvents.TRICERATOPS_IDLE, "Triceratops calls");\n        this.sound(UP2SoundEvents.TRICERATOPS_HURT, "Triceratops hurts");\n        this.sound(UP2SoundEvents.TRICERATOPS_DEATH, "Triceratops dies");\n        this.sound(UP2SoundEvents.TRICERATOPS_CHATTER, "Triceratops chatters");\n        this.sound(UP2SoundEvents.TRICERATOPS_WARN, "Triceratops warns");',
      "sound subtitles")

# Feeding, taming and grazing tags from the Alpha data provider.
patch("src/main/java/com/barlinc/unusual_prehistory/registry/tags/UP2ItemTags.java",
      "    private static TagKey<Item> modItemTag(String name) {",
      '    public static final TagKey<Item> TRICERATOPS_FOOD = modItemTag("triceratops_food");\n    public static final TagKey<Item> TRICERATOPS_TAMES = modItemTag("triceratops_tames");\n\n    private static TagKey<Item> modItemTag(String name) {',
      "item tag keys")
patch("src/main/java/com/barlinc/unusual_prehistory/registry/tags/UP2BlockTags.java",
      "    public static final TagKey<Block> COTYLORHYNCHUS_FOOD_BLOCKS = modBlockTag(\"cotylorhynchus_food_blocks\");",
      "    public static final TagKey<Block> TRICERATOPS_GRAZING_BLOCKS = modBlockTag(\"triceratops_grazing_blocks\");\n    public static final TagKey<Block> COTYLORHYNCHUS_FOOD_BLOCKS = modBlockTag(\"cotylorhynchus_food_blocks\");",
      "grazing block tag")
insert_before_last("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java",
                   "\n    }\n}",
                   """
        this.tag(UP2ItemTags.TRICERATOPS_FOOD).add(
                UP2Items.GINKGO_FRUIT.get(),
                UP2Blocks.HORSETAIL.get().asItem(),
                UP2Blocks.LARGE_HORSETAIL.get().asItem(),
                Items.SWEET_BERRIES
        );
        this.tag(UP2ItemTags.TRICERATOPS_TAMES).add(UP2Items.GINKGO_FRUIT.get());
""",
                   "feeding tag data")
patch("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2BlockTagProvider.java",
      "        this.tag(UP2BlockTags.PACHYCEPHALOSAURUS_GRAZING_BLOCKS).add(\n                MOSSY_DIRT.get(),\n                Blocks.GRASS_BLOCK\n        );",
      "        this.tag(UP2BlockTags.PACHYCEPHALOSAURUS_GRAZING_BLOCKS).add(\n                MOSSY_DIRT.get(),\n                Blocks.GRASS_BLOCK\n        );\n\n        this.tag(UP2BlockTags.TRICERATOPS_GRAZING_BLOCKS).add(\n                Blocks.GRASS_BLOCK,\n                Blocks.FERN,\n                Blocks.LARGE_FERN,\n                Blocks.SHORT_GRASS,\n                UP2Blocks.HORSETAIL.get(),\n                UP2Blocks.LARGE_HORSETAIL.get()\n        );",
      "grazing tag data")

# Creative inventory and item model.
patch("src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java",
      "                        output.accept(ULUGHBEGSAURUS_SPAWN_EGG.get());",
      "                        output.accept(ULUGHBEGSAURUS_SPAWN_EGG.get());\n                        output.accept(TRICERATOPS_SPAWN_EGG.get());",
      "spawn egg creative tab")
patch("src/main/java/com/barlinc/unusual_prehistory/UnusualPrehistory2Tab.java",
      "                        output.accept(VELOCIRAPTOR_EGG.get());",
      "                        output.accept(VELOCIRAPTOR_EGG.get());\n                        output.accept(TRICERATOPS_EGG.get());",
      "egg creative tab")
patch("src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemModelProvider.java",
      "        this.item(VELOCIRAPTOR_EGG);",
      "        this.item(VELOCIRAPTOR_EGG);\n        this.item(TRICERATOPS_EGG);",
      "egg item model")

# Sound JSON is committed as generated output too; update it without replacing unrelated definitions.
sound_json = ROOT / "src/generated/resources/assets/unusual_prehistory/sounds.json"
sound_entries = {}
for key, count in [("idle", 3), ("hurt", 2), ("death", 2), ("chatter", 3), ("warn", 3)]:
    sound_entries[f"triceratops_{key}"] = {
        "sounds": [f"unusual_prehistory:entity/mob/triceratops/triceratops_{key}_{i}" for i in range(count)],
        "subtitle": f"sound.subtitle.triceratops_{key}"
    }
append_to_json(sound_json, sound_entries)

# Existing language resources are generated/overlaid differently in this repo. Patch present files only.
en_path = ROOT / "src/generated/resources/assets/unusual_prehistory/lang/en_us.json"
if en_path.exists():
    append_to_json(en_path, {
        "entity.unusual_prehistory.triceratops": "Triceratops",
        "item.unusual_prehistory.triceratops_spawn_egg": "Triceratops Spawn Egg",
        "item.unusual_prehistory.triceratops_egg": "Triceratops Egg",
        "sound.subtitle.triceratops_idle": "Triceratops calls",
        "sound.subtitle.triceratops_hurt": "Triceratops hurts",
        "sound.subtitle.triceratops_death": "Triceratops dies",
        "sound.subtitle.triceratops_chatter": "Triceratops chatters",
        "sound.subtitle.triceratops_warn": "Triceratops warns"
    })

# Ensure future CI builds include sound files when only they change.
workflow_files = list((ROOT / ".github/workflows").glob("*.yml"))
for p in workflow_files:
    t = p.read_text(encoding="utf-8")
    if "UP2SoundEvents.java" in t and "src/main/resources/assets/unusual_prehistory/sounds/entity/mob/triceratops/**" not in t:
        # Existing filters vary, so add the folder to every matching filter section.
        t = t.replace("      - 'src/main/java/com/barlinc/unusual_prehistory/registry/UP2SoundEvents.java'",
                      "      - 'src/main/java/com/barlinc/unusual_prehistory/registry/UP2SoundEvents.java'\n      - 'src/main/resources/assets/unusual_prehistory/sounds/entity/mob/triceratops/**'")
        p.write_text(t, encoding="utf-8")

print("Triceratops Alpha AI + AP visuals integrated.")
print(f"Alpha Git blob: {blob_hash}; OGG files: {len(ogg_files)}; AP animation classes: 2; atlas: {texture_target}")
