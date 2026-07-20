package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.DarkAura;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.network.SyncCooldownPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class TacticalAbility {
    public static final Map<UUID, Integer> cooldown1 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown2 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown3 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown4 = new HashMap<>();

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown1.replaceAll((uuid, value) -> Math.max(0, value - 1));
        cooldown2.replaceAll((uuid, value) -> Math.max(0, value - 1));
        cooldown3.replaceAll((uuid, value) -> Math.max(0, value - 1));
        cooldown4.replaceAll((uuid, value) -> Math.max(0, value - 1));

        var server = event.getServer();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            UUID id = player.getUUID();

            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncCooldownPacket(
                            cooldown1.getOrDefault(id, 0),
                            cooldown2.getOrDefault(id, 0),
                            cooldown3.getOrDefault(id, 0),
                            cooldown4.getOrDefault(id, 0)
                    )
            );
        }
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown1.remove(id);
        cooldown2.remove(id);
        cooldown3.remove(id);
        cooldown4.remove(id);
    }
}
