package com.barlinc.unusual_prehistory.network;

import com.barlinc.unusual_prehistory.entity.mob.cenozoic.GiantCampanile;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public final class GiantCampanilePartInteractionPacket {
    private final int entityId;
    private final int playerId;
    private final InteractionHand hand;

    public GiantCampanilePartInteractionPacket(int entityId, int playerId, InteractionHand hand) {
        this.entityId = entityId;
        this.playerId = playerId;
        this.hand = hand;
    }

    public static void encode(GiantCampanilePartInteractionPacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.entityId);
        buffer.writeVarInt(packet.playerId);
        buffer.writeEnum(packet.hand);
    }

    public static GiantCampanilePartInteractionPacket decode(FriendlyByteBuf buffer) {
        return new GiantCampanilePartInteractionPacket(buffer.readVarInt(), buffer.readVarInt(), buffer.readEnum(InteractionHand.class));
    }

    public static void handle(GiantCampanilePartInteractionPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null
                    && player.getId() == packet.playerId
                    && player.level().getEntity(packet.entityId) instanceof GiantCampanile campanile
                    && player.distanceTo(campanile) < 16.0D) {
                campanile.interact(player, packet.hand);
            }
        });
        context.setPacketHandled(true);
    }
}
