package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.HUDOverlay;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.SendPrivateMessage;
import com.touhou_world.touhou_world_mod.ShootBulletPacket;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world", value = Dist.CLIENT)
public class ClientEvents {

    private static boolean initialized = false;

    private static boolean notification = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        mc.player.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean bool = cap.getNotification();

            if (!notification && bool) {
                Component text = Component.translatable("messeage.touhou_world.notification");
                NetworkHandler.sendToServer(new SendPrivateMessage(text.getString()));
                notification = true;
            }
        });

        mc.player.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            String c0 = cap.getColor(0);

            // ★ 同期されていない場合は null や "" が返ることがある
            if (!initialized && c0 != null && !c0.isEmpty()) {
                HUDOverlay.setBulletRGB();
                initialized = true;
            }
        });
    }

    @SubscribeEvent
    public static void onClientClone(ClientPlayerNetworkEvent.Clone event) {
        initialized = false; // リスポーン時
    }

    @SubscribeEvent
    public static void onClientChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity().level().isClientSide()) {
            initialized = false; // ディメンション移動時
        }
    }
}





