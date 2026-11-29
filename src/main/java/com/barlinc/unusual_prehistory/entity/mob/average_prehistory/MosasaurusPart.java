package com.barlinc.unusual_prehistory.entity.mob.average_prehistory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import org.jetbrains.annotations.NotNull;

public class MosasaurusPart extends PartEntity<Mosasaurus> {

    public final Mosasaurus parent;
    private final EntityDimensions dimensions;
    private final Entity connectedTo;

    public MosasaurusPart(Mosasaurus parent, Entity connectedTo, float width, float height) {
        super(parent);
        this.parent = parent;
        this.connectedTo = connectedTo;
        this.dimensions = EntityDimensions.scalable(width, height);
        this.refreshDimensions();
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        return this.parent == null ? this.dimensions : this.dimensions.scale(this.parent.getScale());
    }

    @Override
    public @NotNull InteractionResult interact(@NotNull Player player, @NotNull InteractionHand interactionHand) {
        if (this.parent == null) return InteractionResult.PASS;
        else return this.parent.interact(player, interactionHand);
    }

    @Override
    public boolean save(@NotNull CompoundTag compoundTag) {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return this.parent != null && this.parent.canBeCollidedWith();
    }

    @Override
    public boolean isPickable() {
        return this.parent != null && this.parent.isPickable();
    }

    @Override
    public boolean is(@NotNull Entity entity) {
        return this == entity || this.parent == entity;
    }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        return !this.isInvulnerableTo(source) && this.parent != null && this.parent.hurt(source, amount);
    }

    @Override
    public @NotNull AABB getBoundingBoxForCulling() {
        return this.getBoundingBox().inflate(2.0D, 1.0D, 2.0D);
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    public void setPosCenteredY(Vec3 position) {
        this.setPos(position.x, position.y - this.getBbHeight() * 0.5F, position.z);
    }

    public Vec3 centeredPosition() {
        return this.position().add(0.0D, this.getBbHeight() * 0.5F, 0.0D);
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
    }
}
