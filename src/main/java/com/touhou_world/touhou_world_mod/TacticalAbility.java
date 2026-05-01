package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.DarkAura;
import com.touhou_world.touhou_world_mod.entity.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.network.SyncCooldownPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class TacticalAbility {
    public static final Map<UUID, Integer> cooldown1 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown2 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown3 = new HashMap<>();
    public static final Map<UUID, Integer> cooldown4 = new HashMap<>();

    public static void RumiaAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            Block block = Touhou_World_Blocks.DARKNESS_BLOCK.get();
            BlockPos center = user.blockPosition();
            // Darkness Room
            if (type == 1 && cooldown1.get(id) <= 0) {
                int radius = 10;

                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (!level.getBlockState(pos).isAir()) continue;

                            level.setBlock(pos, block.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown1.put(id, 10*20);
            }
            // Collect Darkness
            if (type == 2 && cooldown2.get(id) <= 0) {
                int radius = 10;

                for (int x = -radius; x <= radius; x++) {
                    for (int y = -radius; y <= radius; y++) {
                        for (int z = -radius; z <= radius; z++) {

                            BlockPos pos = center.offset(x, y, z);
                            if (!level.getBlockState(pos).is(Touhou_World_Blocks.DARKNESS_BLOCK.get())) continue;

                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                        }
                    }
                }
                cooldown2.put(id, 2*20);
            }
            // Dark Aura
            if (type == 3 && cooldown3.get(id) <= 0) {
                Vec3 look = user.getLookAngle();
                DarkAura darkaura = new DarkAura(Touhou_World_Entities.DARK_AURA.get(), level);
                darkaura.moveTo(user.getX() + look.x * 0.5F, user.getEyeY() - 1.0F, user.getZ() + look.z * 0.5F, user.getYRot(), user.getXRot());
                darkaura.setDeltaMovement(look.scale(2.0));
                darkaura.setOwner(user);
                level.addFreshEntity(darkaura);
                cooldown3.put(id, 5*20);
            }
            // Dark Side
            if (type == 4 && cooldown4.get(id) <= 0) {
                user.addEffect(new MobEffectInstance(Touhou_World_Effects.DARK_SIDE.get(), 15*20, 0, true, false));
                user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 15*20, 2, true, false));
                cooldown4.put(id, 30*20);
            }
        });
    }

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
