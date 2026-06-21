package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.client.ClientDarkSideManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

// java.util.function.Supplier を使うのが安全です
import java.util.function.Supplier;
import java.util.UUID;

public class SyncDarkSidePacket {
    private final UUID playerId;
    private final boolean invisible;

    public SyncDarkSidePacket(UUID playerId, boolean invisible) {
        this.playerId = playerId;
        this.invisible = invisible;
    }

    public static void encode(SyncDarkSidePacket msg, FriendlyByteBuf buf) {
        buf.writeUUID(msg.playerId);
        buf.writeBoolean(msg.invisible);
    }

    public static SyncDarkSidePacket decode(FriendlyByteBuf buf) {
        return new SyncDarkSidePacket(buf.readUUID(), buf.readBoolean());
    }

    // ★ここの引数の型を明確に指定します
    public static void handle(SyncDarkSidePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (msg.invisible) {
                ClientDarkSideManager.add(msg.playerId);
            } else {
                ClientDarkSideManager.remove(msg.playerId);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}