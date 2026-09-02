package com.touhou_world.touhou_world_mod.network.AllPacket;

import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentToClientPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncTemperamentAllPacket {
    public final int[] temperament;
    public final int[] effectPlus;
    public final int[] effectMinus;

    public SyncTemperamentAllPacket(int[] temperament, int[] effectPlus, int[] effectMinus) {
        this.temperament = temperament;
        this.effectPlus = effectPlus;
        this.effectMinus = effectMinus;
    }

    public static void encode(SyncTemperamentAllPacket msg, FriendlyByteBuf buf) {
        for (int i = 0; i < 7; i++) buf.writeInt(msg.temperament[i]);
        for (int i = 0; i < 7; i++) buf.writeInt(msg.effectPlus[i]);
        for (int i = 0; i < 7; i++) buf.writeInt(msg.effectMinus[i]);
    }

    public static SyncTemperamentAllPacket decode(FriendlyByteBuf buf) {
        int[] temperament = new int[7];
        int[] effectPlus = new int[7];
        int[] effectMinus = new int[7];

        for (int i = 0; i < 7; i++) temperament[i] = buf.readInt();
        for (int i = 0; i < 7; i++) effectPlus[i] = buf.readInt();
        for (int i = 0; i < 7; i++) effectMinus[i] = buf.readInt();

        return new SyncTemperamentAllPacket(temperament, effectPlus, effectMinus);
    }

    public static void handle(SyncTemperamentAllPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    com.touhou_world.touhou_world_mod.client.network.ClientPacketHandlers.handleTemperamentAll(msg)
            );
        });

        context.setPacketHandled(true);
    }
}
