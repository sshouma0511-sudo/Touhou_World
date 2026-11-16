package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.HUDOverlay;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.SendPrivateMessage;
import com.touhou_world.touhou_world_mod.ShootBulletPacket;
import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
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

    private static boolean statusB = false;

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

    public static void checkStatus(Player player) {
        if (statusB) return;
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int xp = cap.getStatus(0);
            int xpNeedAdd = cap.getStatus(1);
            int xpNeed = cap.getStatus(2);
            int statusPoint = cap.getStatus(3);
            int maxHP = cap.getStatus(4);
            int lightPower = cap.getStatus(5);
            int darkPower = cap.getStatus(6);
            int maxMana = cap.getStatus(7);

            int correctStatusPoint = 0;
            int correctXpNeedAdd = 100;
            int correctXpNeed = 100;
            for (int n = 1; xp >= 25 * n * n + 25 * n + 50; n++) {
                correctStatusPoint++;
                correctXpNeedAdd += 50;
                correctXpNeed = 25 * (n + 1) * (n + 1) + 25 * (n + 1) + 50;
            }
            System.out.println("correctStatusPoint: " + correctStatusPoint);
            System.out.println("correctXpNeedAdd: " + correctXpNeedAdd);
            System.out.println("correctXpNeed: " + correctXpNeed);

            correctStatusPoint = Math.min(100 , correctStatusPoint);
            int allStatusPoint = 0;
            allStatusPoint += statusPoint;
            allStatusPoint += (maxHP-20)/4;
            allStatusPoint += lightPower;
            allStatusPoint += darkPower;
            allStatusPoint += (maxMana-100)/50;
            boolean statusBool = allStatusPoint == correctStatusPoint && allStatusPoint <= 100;
            boolean xpNeedAddBool = xpNeedAdd == correctXpNeedAdd;
            boolean xpNeedBool = xpNeed == correctXpNeed;
            if (statusBool && xpNeedAddBool && xpNeedBool && statusPoint <= 100) {
                //NetworkHandler.sendToServer(new SendPrivateMessage("Your status is Correct!"));
            } else {
                int statusPointOld = statusPoint;
                int maxHPOld = maxHP;
                int lightPowerOld = lightPower;
                int darkPowerOld = darkPower;
                int maxManaOld = maxMana;
                NetworkHandler.sendToServer(new SendPrivateMessage("Your status is NOT Correct!"));
                //XpNeedAdd
                NetworkHandler.sendToServer(new SendPrivateMessage("IncreaseNecessaryXp: " + xpNeedAdd + " => " + correctXpNeedAdd));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(1, correctXpNeedAdd));
                //XpNeed
                NetworkHandler.sendToServer(new SendPrivateMessage("NecessaryXp: " + xpNeed + " => " + correctXpNeed));
                NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(2, correctXpNeed));

                if (allStatusPoint - correctStatusPoint > 0) {
                    int exStatus = allStatusPoint - correctStatusPoint + Math.max(0, allStatusPoint - 100);
                    for (int i = 0; exStatus > 0; exStatus--) {
                        if (statusPoint > 0) {
                            statusPoint--;
                        } else if ((maxHP - 20) / 4 >= lightPower && (maxHP - 20) / 4 >= darkPower && (maxHP - 20) / 4 >= (maxMana - 100) / 50) {
                            maxHP -= 4;
                        } else if (lightPower >= (maxHP - 20) / 4 && lightPower >= darkPower && lightPower >= (maxMana - 100) / 50) {
                            lightPower--;
                        } else if (darkPower >= (maxHP - 20) / 4 && darkPower >= lightPower && darkPower >= (maxMana - 100) / 50) {
                            darkPower--;
                        } else {
                            maxMana -= 50;
                        }
                    }
                    //StatusPoint
                    NetworkHandler.sendToServer(new SendPrivateMessage("StatusPoint: " + statusPointOld + " => " + statusPoint));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint));
                    //MaxHP
                    NetworkHandler.sendToServer(new SendPrivateMessage("MaxHP: " + maxHPOld + " => " + maxHP));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(4, maxHP));
                    //LightPower
                    NetworkHandler.sendToServer(new SendPrivateMessage("LightPower: " + lightPowerOld + " => " + lightPower));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(5, lightPower));
                    //DarkPower
                    NetworkHandler.sendToServer(new SendPrivateMessage("DarkPower: " + darkPowerOld + " => " + darkPower));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(6, darkPower));
                    //MaxMana
                    NetworkHandler.sendToServer(new SendPrivateMessage("MaxMana: " + maxManaOld + " => " + maxMana));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(7, maxMana));
                }else {
                    int exStatus = correctStatusPoint - allStatusPoint;
                    NetworkHandler.sendToServer(new SendPrivateMessage("StatusPoint: " + statusPointOld + " => " + statusPoint + exStatus));
                    NetworkHandler.INSTANCE.sendToServer(new SyncPlayerStatusPacket(3, statusPoint + exStatus));
                }
            }
        });
        statusB = true;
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





