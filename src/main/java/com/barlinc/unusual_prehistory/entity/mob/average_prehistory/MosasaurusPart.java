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
    public EntityDimensions getDimensions(Pose pose) {
        return this.parent == null
                ? this.dimensions
                : this.dimensions.scale(this.parent.getScale());
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        return this.parent == null ? InteractionResult.PASS : this.parent.interact(player, hand);
    }

    @Override
    public boolean save(CompoundTag tag) {
        return false;
    }

    @Override
    public boolean isPickable() {
        return this.parent != null && this.parent.isPickable();
    }

    @Override
    public boolean isPushable() {
        return this.parent != null && this.parent.isPushable();
    }

    @Override
    public boolean is(Entity entity) {
        return this == entity || this.parent == entity;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean hurt(DamageSource damageSource, float amount) {
        return !this.isInvulnerableTo(damageSource)
                && this.parent != null
                && this.parent.hurt(damageSource, amount);
    }

    @Override
    public AABB getBoundingBox() {
        return super.getBoundingBox().inflate(2.0D, 1.0D, 2.0D);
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
    protected void readAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
    }
}
