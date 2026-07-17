package com.touhou_world.touhou_world_mod.network;

import com.touhou_world.touhou_world_mod.SeasonManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncSeasonPacket {

    public final int month;

    public SyncSeasonPacket(int month) {
        this.month = month;
    }

    // 送信データを書き込む
    public static void encode(SyncSeasonPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.month);
    }

    // 受信データを読み込む
    public static SyncSeasonPacket decode(FriendlyByteBuf buf) {
        return new SyncSeasonPacket(buf.readInt());
    }

    // クライアント側で処理
    public static void handle(SyncSeasonPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () ->
                    SeasonManager.setMonth(msg.month)
            );
            //System.out.println("Client received month: " + msg.month);
        });

        context.setPacketHandled(true);
    }
}
