package com.barlinc.unusual_prehistory.network;

import com.barlinc.unusual_prehistory.entity.mob.cenozoic.GiantCampanile;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public final class GiantCampanilePartPacket {
    private final int entityId;
    private final int attackerId;

    public GiantCampanilePartPacket(int entityId, int attackerId) {
        this.entityId = entityId;
        this.attackerId = attackerId;
    }

    public static void encode(GiantCampanilePartPacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.entityId);
        buffer.writeVarInt(packet.attackerId);
    }

    public static GiantCampanilePartPacket decode(FriendlyByteBuf buffer) {
        return new GiantCampanilePartPacket(buffer.readVarInt(), buffer.readVarInt());
    }

    public static void handle(GiantCampanilePartPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null
                    && player.getId() == packet.attackerId
                    && player.level().getEntity(packet.entityId) instanceof GiantCampanile campanile
                    && player.distanceToSqr(campanile) < 256.0D) {
                campanile.playPartHitSound();
            }
        });
        context.setPacketHandled(true);
    }
}
