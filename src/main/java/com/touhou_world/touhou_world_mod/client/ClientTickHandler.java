package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world", value = Dist.CLIENT)
public class ClientTickHandler {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.player != null && event.player.level().isClientSide) {
            event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                if ("Reimu".equals(cap.getSoul())) {
                    event.player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capP -> {
                        if (capP.getCompatibilityReimu() >= 100.0F) {
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_SUN.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_MOON.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_FIRE.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_WATER.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_TREE.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_GOLD.get());
                            event.player.removeEffect(Touhou_World_Effects.TEMPERAMENT_DOWN_DIRT.get());
                        }
                    });
                }
                if ("Rumia".equals(soul)) {
                    if (event.player.hasEffect(MobEffects.DARKNESS)) {
                        event.player.removeEffect(MobEffects.DARKNESS);
                    }
                }
            });
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return;

            // ★ここを修正：ワールド内の全プレイヤーのUUIDをチェックする
            for (Player player : mc.level.players()) {
                if (ClientDarkSideManager.isInvisible(player.getUUID())) {
                    mc.level.addParticle(
                            ParticleTypes.DRAGON_BREATH,
                            player.getX(),
                            player.getY() + 1.0,
                            player.getZ(),
                            0, 0.02, 0
                    );
                }
            }
        }
    }
}