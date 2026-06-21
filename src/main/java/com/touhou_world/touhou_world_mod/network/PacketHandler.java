package com.touhou_world.touhou_world_mod.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class PacketHandler {

    private static final String PROTOCOL_VERSION = "1";

    // SimpleChannelの定義
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation("touhou_world_mod", "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    // Modの初期化時（FMLCommonSetupEvent など）にこのメソッドを呼び出してください
    public static void register() {
        int id = 0;
        INSTANCE.registerMessage(
                id++,
                SyncDarkSidePacket.class,
                SyncDarkSidePacket::encode,
                SyncDarkSidePacket::decode,
                SyncDarkSidePacket::handle
        );
    }

    // パケット送信メソッドの修正
    public static void sendDarkSideSync(ServerPlayer player, java.util.UUID target, boolean invisible) {
        // 生のバッファやPacketクラスを手動で作る必要がなくなります
        INSTANCE.sendTo(
                new SyncDarkSidePacket(target, invisible),
                player.connection.connection,
                NetworkDirection.PLAY_TO_CLIENT
        );
    }

    // 周囲でそのプレイヤーを視界に入れている（追跡している）全プレイヤーに同期する
    public static void sendToTrackingPlayers(ServerPlayer targetPlayer, java.util.UUID uuid, boolean invisible) {
        INSTANCE.send(
                net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> targetPlayer),
                new SyncDarkSidePacket(uuid, invisible)
        );
    }
}