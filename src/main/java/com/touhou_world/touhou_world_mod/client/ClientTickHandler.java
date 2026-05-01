package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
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
                if ("Rumia".equals(soul)) {
                    if (event.player.hasEffect(MobEffects.DARKNESS)) {
                        event.player.removeEffect(MobEffects.DARKNESS);
                    }
                }
            });
        }
    }
}