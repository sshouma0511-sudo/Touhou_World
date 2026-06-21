package com.touhou_world.touhou_world_mod.client.renderer;

import com.touhou_world.touhou_world_mod.client.ClientDarkSideManager;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class PlayerRenderHandler {

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();

        if (ClientDarkSideManager.isInvisible(player.getUUID())) {
            event.setCanceled(true);
        }
    }
}

