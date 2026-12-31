package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.gacha.RequestGachaPacket;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.AllPacket.*;
import com.touhou_world.touhou_world_mod.network.Compatibility.*;
import com.touhou_world.touhou_world_mod.network.Temperament.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class NetworkHandler {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation("touhou_world", "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void register() {
        AtomicInteger id = new AtomicInteger();

        // サーバー向けパケット

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncPlayerStatusPacket.class,
                SyncPlayerStatusPacket::encode,
                SyncPlayerStatusPacket::decode,
                SyncPlayerStatusPacket::handle);

        INSTANCE.registerMessage(
                id.getAndIncrement(),
                ShootBulletPacket.class,
                ShootBulletPacket::encode,
                ShootBulletPacket::decode,
                ShootBulletPacket::handle
        );

        INSTANCE.registerMessage(
                id.getAndIncrement(),
                SendPrivateMessage.class,
                SendPrivateMessage::toBytes,
                SendPrivateMessage::new,
                SendPrivateMessage::handle
        );


        INSTANCE.messageBuilder(UseSpellCardPacket.class, id.getAndIncrement(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(UseSpellCardPacket::encode)
                .decoder(UseSpellCardPacket::decode)
                .consumerMainThread(UseSpellCardPacket::handle)
                .add();

        INSTANCE.messageBuilder(TacticalAbilityPacket.class, id.getAndIncrement(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(TacticalAbilityPacket::encode)
                .decoder(TacticalAbilityPacket::decode)
                .consumerMainThread(TacticalAbilityPacket::handle)
                .add();

        INSTANCE.messageBuilder(RequestGachaPacket.class, id.getAndIncrement(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(RequestGachaPacket::encode)
                .decoder(RequestGachaPacket::decode)
                .consumerMainThread(RequestGachaPacket::handle)
                .add();

        INSTANCE.registerMessage(id.getAndIncrement(),
                RequestSetSpellGaugePacket.class,
                RequestSetSpellGaugePacket::encode,
                RequestSetSpellGaugePacket::decode,
                RequestSetSpellGaugePacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                RequestSetSpellPointPacket.class,
                RequestSetSpellPointPacket::encode,
                RequestSetSpellPointPacket::decode,
                RequestSetSpellPointPacket::handle
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncTemperamentPacket.class,
                SyncTemperamentPacket::encode,
                SyncTemperamentPacket::decode,
                SyncTemperamentPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncEffectTemperamentPlusPacket.class,
                SyncEffectTemperamentPlusPacket::encode,
                SyncEffectTemperamentPlusPacket::decode,
                SyncEffectTemperamentPlusPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncEffectTemperamentMinusPacket.class,
                SyncEffectTemperamentMinusPacket::encode,
                SyncEffectTemperamentMinusPacket::decode,
                SyncEffectTemperamentMinusPacket::handle
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncTacticalAbilityTypePacket.class,
                SyncTacticalAbilityTypePacket::encode,
                SyncTacticalAbilityTypePacket::decode,
                SyncTacticalAbilityTypePacket::handle
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityReimuPacket.class,
                SyncCompatibilityReimuPacket::encode,
                SyncCompatibilityReimuPacket::decode,
                SyncCompatibilityReimuPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityMarisaPacket.class,
                SyncCompatibilityMarisaPacket::encode,
                SyncCompatibilityMarisaPacket::decode,
                SyncCompatibilityMarisaPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityRumiaPacket.class,
                SyncCompatibilityRumiaPacket::encode,
                SyncCompatibilityRumiaPacket::decode,
                SyncCompatibilityRumiaPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityCirnoPacket.class,
                SyncCompatibilityCirnoPacket::encode,
                SyncCompatibilityCirnoPacket::decode,
                SyncCompatibilityCirnoPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityMeirinPacket.class,
                SyncCompatibilityMeirinPacket::encode,
                SyncCompatibilityMeirinPacket::decode,
                SyncCompatibilityMeirinPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityPatchouliPacket.class,
                SyncCompatibilityPatchouliPacket::encode,
                SyncCompatibilityPatchouliPacket::decode,
                SyncCompatibilityPatchouliPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilitySakuyaPacket.class,
                SyncCompatibilitySakuyaPacket::encode,
                SyncCompatibilitySakuyaPacket::decode,
                SyncCompatibilitySakuyaPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityRemiliaPacket.class,
                SyncCompatibilityRemiliaPacket::encode,
                SyncCompatibilityRemiliaPacket::decode,
                SyncCompatibilityRemiliaPacket::handle
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityFlandrePacket.class,
                SyncCompatibilityFlandrePacket::encode,
                SyncCompatibilityFlandrePacket::decode,
                SyncCompatibilityFlandrePacket::handle
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSpellSlotPacket.class,
                SyncSpellSlotPacket::encode,
                SyncSpellSlotPacket::decode,
                SyncSpellSlotPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_SERVER)
        );


        // クライアント向けパケット

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncPlayerStatusToClientPacket.class,
                SyncPlayerStatusToClientPacket::encode,
                SyncPlayerStatusToClientPacket::decode,
                SyncPlayerStatusToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncTemperamentAllPacket.class,
                SyncTemperamentAllPacket::encode,
                SyncTemperamentAllPacket::decode,
                SyncTemperamentAllPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSpellPointAllPacket.class,
                SyncSpellPointAllPacket::encode,
                SyncSpellPointAllPacket::decode,
                SyncSpellPointAllPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncPlayerStatusAllPacket.class,
                SyncPlayerStatusAllPacket::encode,
                SyncPlayerStatusAllPacket::decode,
                SyncPlayerStatusAllPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncMagicalPowerPacket.class,
                SyncMagicalPowerPacket::encode,
                SyncMagicalPowerPacket::decode,
                SyncMagicalPowerPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSoulPacket.class,
                SyncSoulPacket::encode,
                SyncSoulPacket::decode,
                SyncSoulPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSpellPointPacket.class,
                SyncSpellPointPacket::encode,
                SyncSpellPointPacket::decode,
                SyncSpellPointPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSpellGaugePacket.class,
                SyncSpellGaugePacket::encode,
                SyncSpellGaugePacket::decode,
                SyncSpellGaugePacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncPointPacket.class,
                SyncPointPacket::encode,
                SyncPointPacket::decode,
                SyncPointPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncTemperamentToClientPacket.class,
                SyncTemperamentToClientPacket::encode,
                SyncTemperamentToClientPacket::decode,
                SyncTemperamentToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncEffectTemperamentPlusToClientPacket.class,
                SyncEffectTemperamentPlusToClientPacket::encode,
                SyncEffectTemperamentPlusToClientPacket::decode,
                SyncEffectTemperamentPlusToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncEffectTemperamentMinusToClientPacket.class,
                SyncEffectTemperamentMinusToClientPacket::encode,
                SyncEffectTemperamentMinusToClientPacket::decode,
                SyncEffectTemperamentMinusToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncTacticalAbilityTypeToClientPacket.class,
                SyncTacticalAbilityTypeToClientPacket::encode,
                SyncTacticalAbilityTypeToClientPacket::decode,
                SyncTacticalAbilityTypeToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.messageBuilder(SyncCooldownPacket.class, id.getAndIncrement(), NetworkDirection.PLAY_TO_CLIENT)
                .encoder(SyncCooldownPacket::encode)
                .decoder(SyncCooldownPacket::decode)
                .consumerMainThread(SyncCooldownPacket::handle)
                .add();

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityReimuToClientPacket.class,
                SyncCompatibilityReimuToClientPacket::encode,
                SyncCompatibilityReimuToClientPacket::decode,
                SyncCompatibilityReimuToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityMarisaToClientPacket.class,
                SyncCompatibilityMarisaToClientPacket::encode,
                SyncCompatibilityMarisaToClientPacket::decode,
                SyncCompatibilityMarisaToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityRumiaToClientPacket.class,
                SyncCompatibilityRumiaToClientPacket::encode,
                SyncCompatibilityRumiaToClientPacket::decode,
                SyncCompatibilityRumiaToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityCirnoToClientPacket.class,
                SyncCompatibilityCirnoToClientPacket::encode,
                SyncCompatibilityCirnoToClientPacket::decode,
                SyncCompatibilityCirnoToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityMeirinToClientPacket.class,
                SyncCompatibilityMeirinToClientPacket::encode,
                SyncCompatibilityMeirinToClientPacket::decode,
                SyncCompatibilityMeirinToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityPatchouliToClientPacket.class,
                SyncCompatibilityPatchouliToClientPacket::encode,
                SyncCompatibilityPatchouliToClientPacket::decode,
                SyncCompatibilityPatchouliToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilitySakuyaToClientPacket.class,
                SyncCompatibilitySakuyaToClientPacket::encode,
                SyncCompatibilitySakuyaToClientPacket::decode,
                SyncCompatibilitySakuyaToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityRemiliaToClientPacket.class,
                SyncCompatibilityRemiliaToClientPacket::encode,
                SyncCompatibilityRemiliaToClientPacket::decode,
                SyncCompatibilityRemiliaToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncCompatibilityFlandreToClientPacket.class,
                SyncCompatibilityFlandreToClientPacket::encode,
                SyncCompatibilityFlandreToClientPacket::decode,
                SyncCompatibilityFlandreToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSeasonPacket.class,
                SyncSeasonPacket::encode,
                SyncSeasonPacket::decode,
                SyncSeasonPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );
        INSTANCE.registerMessage(id.getAndIncrement(),
                SyncSpellSlotToClientPacket.class,
                SyncSpellSlotToClientPacket::encode,
                SyncSpellSlotToClientPacket::decode,
                SyncSpellSlotToClientPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );


        INSTANCE.registerMessage(id.getAndIncrement(),
                ChunkBorderPacket.class,
                ChunkBorderPacket::encode,
                ChunkBorderPacket::decode,
                ChunkBorderPacket::handle,
                Optional.of(NetworkDirection.PLAY_TO_CLIENT)
        );

    }

    public static void sendToServer(Object msg) {
        INSTANCE.sendToServer(msg);
    }
}