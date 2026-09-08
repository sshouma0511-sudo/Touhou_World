package com.touhou_world.touhou_world_mod.client.network;

import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import com.touhou_world.touhou_world_mod.client.ClientEvents;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.AllPacket.*;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityCirnoToClientPacket;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityRumiaToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentMinusToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentToClientPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public class ClientPacketHandlers {

    public static void handlePlayerStatusAll(SyncPlayerStatusAllPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            for (int i = 0; i < 8; i++) {
                cap.setStatus(i, msg.status[i]);
            }
        });
        ClientEvents.checkStatus(player);
    }

    public static void handleBulletColor(SyncBulletColorToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            cap.setColor(msg.slot, msg.color);
        });
    }

    public static void handleSelectedBulletType(SyncSelectedBulletTypeToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            cap.setSelectedBulletType(msg.selectedType);
        });
    }

    public static void handleBulletColorAll(SyncBulletColorAllPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            for (int i = 0; i < 4; i++) {
                cap.setColor(i, msg.color[i]);
            }
            cap.setSelectedBulletType(msg.selectedType);
        });
    }

    public static void handleMagicalPower(SyncMagicalPowerPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
            cap.setMagicalPower(msg.mp);
        });
    }

    public static void handleSpellPoint(SyncSpellPointPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setSpellPoint(msg.sp);
        });
    }

    public static void handleSpellPointAll(SyncSpellPointAllPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setSoul(msg.soul);
            cap.setSpellGauge(msg.gauge);
            cap.setSpellPoint(msg.spellPoint);
            cap.setPoint(msg.point);
            cap.setSpellSlot(msg.spellSlot);
        });
    }

    public static void handleSpellGauge(SyncSpellGaugePacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setSpellGauge(msg.gauge);
        });
    }

    public static void handlePoint(SyncPointPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setPoint(msg.point);
        });
    }

    public static void handleSpellSlot(SyncSpellSlotToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setSpellSlot(msg.spellSlot);
        });
    }

    public static void handlePlayerStatus(SyncPlayerStatusToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            cap.setStatus(msg.slot, msg.value);
        });
    }
    public static void handleCompatibilityRumia(SyncCompatibilityRumiaToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            cap.setCompatibilityRumia(msg.value);
        });
    }
    public static void handleCompatibilityCirno(SyncCompatibilityCirnoToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            cap.setCompatibilityCirno(msg.value);
        });
    }

    public static void handleBulletPowerType(SyncBulletPowerTypeToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
            cap.setBulletPowerType(msg.slot, msg.type);
        });
    }

    public static void handleBulletPowerAll(SyncBulletPowerAllPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
            for (int i = 0; i < 4; i++) {
                cap.setBulletPowerType(i, msg.power[i]);
            }
        });
    }

    public static void handleTemperament(SyncTemperamentToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            cap.setTemperament(msg.slot, msg.value);
        });
    }

    public static void handleEffectTemperamentPlus(SyncEffectTemperamentPlusToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            cap.setEffectTemperamentPlus(msg.slot, msg.value);
        });
    }

    public static void handleEffectTemperamentMinus(SyncEffectTemperamentMinusToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            cap.setEffectTemperamentMinus(msg.slot, msg.value);
        });
    }

    public static void handleTemperamentAll(SyncTemperamentAllPacket msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        mc.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            for (int i = 0; i < 7; i++) {
                cap.setTemperament(i, msg.temperament[i]);
                cap.setEffectTemperamentPlus(i, msg.effectPlus[i]);
                cap.setEffectTemperamentMinus(i, msg.effectMinus[i]);
            }
        });
    }

    public static void handleTouhouWorldSetting(SyncTouhouWorldSettingToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            cap.setNotification(msg.notification);
            cap.setCompactUI(msg.compactUI);
            cap.setOffhandItem(msg.offhandItem);
        });
    }

    public static void handleTacticalAbilityType(SyncTacticalAbilityTypeToClientPacket msg) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        player.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            cap.setType(msg.type);
        });
    }
}
