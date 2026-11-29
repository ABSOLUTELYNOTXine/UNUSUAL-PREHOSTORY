package com.barlinc.unusual_prehistory.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public final class MultipartEntityPacket {
    private final int parentId;
    private final int playerId;
    private final int type;
    private final InteractionHand hand;

    private MultipartEntityPacket(int parentId, int playerId, int type, InteractionHand hand) {
        this.parentId = parentId;
        this.playerId = playerId;
        this.type = type;
        this.hand = hand;
    }

    public static MultipartEntityPacket interaction(int parentId, int playerId, InteractionHand hand) {
        return new MultipartEntityPacket(parentId, playerId, 0, hand);
    }

    public static MultipartEntityPacket attack(int parentId, int playerId) {
        return new MultipartEntityPacket(parentId, playerId, 1, InteractionHand.MAIN_HAND);
    }

    public static void encode(MultipartEntityPacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.parentId);
        buffer.writeVarInt(packet.playerId);
        buffer.writeVarInt(packet.type);
        buffer.writeEnum(packet.hand);
    }

    public static MultipartEntityPacket decode(FriendlyByteBuf buffer) {
        return new MultipartEntityPacket(buffer.readVarInt(), buffer.readVarInt(), buffer.readVarInt(), buffer.readEnum(InteractionHand.class));
    }

    public static void handle(MultipartEntityPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null || player.getId() != packet.playerId) {
                return;
            }
            Entity parent = player.level().getEntity(packet.parentId);
            if (parent == null || !parent.isMultipartEntity() || player.distanceTo(parent) >= 16.0D) {
                return;
            }
            if (packet.type == 0) {
                parent.interact(player, packet.hand);
            } else if (packet.type == 1) {
                player.attack(parent);
            }
        });
        context.setPacketHandled(true);
    }
}
