package com.touhou_world.touhou_world_mod.network;

import java.util.function.Supplier;
import com.touhou_world.touhou_world_mod.client.TouhouWorldClientData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.ChunkPos;
import net.minecraftforge.network.NetworkEvent;


public class ChunkBorderPacket {
    public final ChunkPos pos;

    public ChunkBorderPacket(ChunkPos pos) {
        this.pos = pos;
    }

    public static void encode(ChunkBorderPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.pos.x);
        buf.writeInt(msg.pos.z);
    }

    public static ChunkBorderPacket decode(FriendlyByteBuf buf) {
        return new ChunkBorderPacket(new ChunkPos(buf.readInt(), buf.readInt()));
    }

    public static void handle(ChunkBorderPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            TouhouWorldClientData.addChunkToRender(msg.pos);
        });
        ctx.get().setPacketHandled(true);
    }
}
