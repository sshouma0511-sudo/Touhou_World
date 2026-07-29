package com.touhou_world.touhou_world_mod.capability;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorProvider;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeProvider;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerProvider;
import com.touhou_world.touhou_world_mod.capability.PlayerInvisible.PlayerInvisibleProvider;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusProvider;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointProvider;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeProvider;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentProvider;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingProvider;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityCirnoToClientPacket;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityRumiaToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentMinusToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentToClientPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CapabilityEvents {

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(new ResourceLocation("touhou_world", "magical_power"), new MagicalPowerProvider());
            event.addCapability(new ResourceLocation("touhou_world", "bullet_color"), new BulletColorProvider());
            event.addCapability(new ResourceLocation("touhou_world", "player_status"), new PlayerStatusProvider());
            event.addCapability(new ResourceLocation("touhou_world", "bullet_power_type"), new BulletPowerTypeProvider());
            event.addCapability(new ResourceLocation("touhou_world", "touhou_world_setting"), new TouhouWorldSettingProvider());
            event.addCapability(new ResourceLocation("touhou_world", "tactical_ability_type"), new TacticalAbilityTypeProvider());
            event.addCapability(new ResourceLocation("touhou_world", "player_invisible"), new PlayerInvisibleProvider());
        }
        if (event.getObject() instanceof LivingEntity) {
            event.addCapability(new ResourceLocation("touhou_world", "temperament"), new TemperamentProvider());
            event.addCapability(new ResourceLocation("touhou_world", "spell_point"), new SpellPointProvider());
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        ServerPlayer player = (ServerPlayer) event.getEntity();

        // BulletColor 同期
        player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            for (int slot = 0; slot < 4; slot++) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncBulletColorToClientPacket(slot, cap.getColor(slot))
                );
            }
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncSelectedBulletTypeToClientPacket(cap.getSelectedBulletType())
            );
        });

        // MagicalPower 同期
        player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncMagicalPowerPacket(cap.getMagicalPower())
            );
        });

        // SpellPoint 同期
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncSpellPointPacket(cap.getSpellPoint())
            );
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncSpellSlotToClientPacket(cap.getSpellGauge())
            );
        });

        // PlayerStatus 同期
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            for (int slot = 0; slot < 8; slot++) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncPlayerStatusToClientPacket(slot, cap.getStatus(slot))
                );
            }
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                    new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia()));
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                    new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno()));
        });

        // BulletPowerType 同期
        player.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
            for (int slot = 0; slot < 4; slot++) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncBulletPowerTypeToClientPacket(slot, cap.getBulletPowerType(slot))
                );
            }
        });

        // Temperament 同期
        player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            for (int slot = 0; slot < 7; slot++) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncTemperamentToClientPacket(slot, cap.getTemperament(slot))
                );
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentPlusToClientPacket(slot, cap.getEffectTemperamentPlus(slot))
                );
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new SyncEffectTemperamentMinusToClientPacket(slot, cap.getEffectTemperamentMinus(slot))
                );
            }
        });

        // TouhouWorldSetting 同期
        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncTouhouWorldSettingToClientPacket(cap.getNotification(), cap.getCompactUI(), cap.getOffhandItem()));
        });

        // TouhouWorldSetting 同期
        player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncTacticalAbilityTypeToClientPacket(cap.getType()));
        });
    }
}