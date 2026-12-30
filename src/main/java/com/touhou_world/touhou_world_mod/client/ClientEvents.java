package com.touhou_world.touhou_world_mod.client;

import com.touhou_world.touhou_world_mod.*;
import com.touhou_world.touhou_world_mod.client.HUD.HUDOverlay;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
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

        if (!notification && Touhou_World.getNotification()) {
            Component text = Component.translatable("messeage.touhou_world.notification");
            NetworkHandler.sendToServer(new SendPrivateMessage(text.getString()));
            notification = true;
        }

        if (!initialized) {
            HUDOverlay.setBulletRGB();
            initialized = true;
        }
    }

    public static void checkStatus(Player player) {
        if (statusB) return;

        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {

            // 現在のステータス
            int xp = cap.getStatus(0);
            int xpNeedAdd = cap.getStatus(1);
            int xpNeed = cap.getStatus(2);
            int statusPoint = cap.getStatus(3);
            int maxHP = cap.getStatus(4);
            int lightPower = cap.getStatus(5);
            int darkPower = cap.getStatus(6);
            int maxMana = cap.getStatus(7);

            // 正しい値を計算
            int correctStatusPoint = 0;
            int correctXpNeedAdd = 100;
            int correctXpNeed = 100;

            // レベルアップ処理と同じ計算式
            while (xp >= correctXpNeed && correctStatusPoint < 100) {

                correctXpNeed += correctXpNeedAdd;
                correctXpNeedAdd += 50;

                correctStatusPoint++;
            }

            // 最大100ポイント
            correctStatusPoint = Math.min(100, correctStatusPoint);

            // 使用済みステータスポイント
            int usedStatusPoint = 0;

            usedStatusPoint += Math.max(0, (maxHP - 20) / 4);
            usedStatusPoint += Math.max(0, lightPower);
            usedStatusPoint += Math.max(0, darkPower);
            usedStatusPoint += Math.max(0, (maxMana - 100) / 50);

            // 現在の合計ポイント
            int allStatusPoint = statusPoint + usedStatusPoint;

            // 本来持っているはずの未使用ポイント
            int correctRemainingPoint = Math.max(
                    0,
                    correctStatusPoint - usedStatusPoint
            );

            // デバッグ表示
            System.out.println("========== Status Check ==========");
            System.out.println("XP: " + xp);
            System.out.println("CorrectStatusPoint: " + correctStatusPoint);
            System.out.println("UsedStatusPoint: " + usedStatusPoint);
            System.out.println("CurrentStatusPoint: " + statusPoint);
            System.out.println("AllStatusPoint: " + allStatusPoint);
            System.out.println("CorrectRemainingPoint: " + correctRemainingPoint);
            System.out.println("CorrectXpNeedAdd: " + correctXpNeedAdd);
            System.out.println("CorrectXpNeed: " + correctXpNeed);
            System.out.println("==================================");

            // 必要経験値の増加量を修正
            if (xpNeedAdd != correctXpNeedAdd) {

                NetworkHandler.sendToServer(
                        new SendPrivateMessage(
                                "IncreaseNecessaryXp: "
                                        + xpNeedAdd
                                        + " => "
                                        + correctXpNeedAdd
                        )
                );

                NetworkHandler.INSTANCE.sendToServer(
                        new SyncPlayerStatusPacket(1, correctXpNeedAdd)
                );
            }

            // 次の必要経験値を修正
            if (xpNeed != correctXpNeed) {

                NetworkHandler.sendToServer(
                        new SendPrivateMessage(
                                "NecessaryXp: "
                                        + xpNeed
                                        + " => "
                                        + correctXpNeed
                        )
                );

                NetworkHandler.INSTANCE.sendToServer(
                        new SyncPlayerStatusPacket(2, correctXpNeed)
                );
            }

            // ステータスポイントが不足している場合のみ補充
            if (allStatusPoint < correctStatusPoint) {

                int missingPoint = correctStatusPoint - allStatusPoint;
                int newStatusPoint = statusPoint + missingPoint;

                NetworkHandler.sendToServer(
                        new SendPrivateMessage(
                                "StatusPoint: "
                                        + statusPoint
                                        + " => "
                                        + newStatusPoint
                        )
                );

                NetworkHandler.INSTANCE.sendToServer(
                        new SyncPlayerStatusPacket(3, newStatusPoint)
                );
            }

            // ポイントが多い場合は超過分だけ減らす
            else if (allStatusPoint > correctStatusPoint) {

                int excessPoint = allStatusPoint - correctStatusPoint;

                int newStatusPoint = statusPoint;
                int newMaxHP = maxHP;
                int newLightPower = lightPower;
                int newDarkPower = darkPower;
                int newMaxMana = maxMana;

                // 1. 未使用ポイントから減らす
                int removePoint = Math.min(
                        excessPoint,
                        Math.max(0, newStatusPoint)
                );

                newStatusPoint -= removePoint;
                excessPoint -= removePoint;

                // 2. まだ超過している場合は強化値から減らす
                while (excessPoint > 0) {

                    int hpPoint = Math.max(0, (newMaxHP - 20) / 4);
                    int lightPoint = Math.max(0, newLightPower);
                    int darkPoint = Math.max(0, newDarkPower);
                    int manaPoint = Math.max(0, (newMaxMana - 100) / 50);

                    // 最も多く振り分けられているステータスから減らす
                    if (hpPoint > 0 &&
                            hpPoint >= lightPoint &&
                            hpPoint >= darkPoint &&
                            hpPoint >= manaPoint) {

                        newMaxHP -= 4;

                    } else if (lightPoint > 0 &&
                            lightPoint >= darkPoint &&
                            lightPoint >= manaPoint) {

                        newLightPower--;

                    } else if (darkPoint > 0 &&
                            darkPoint >= manaPoint) {

                        newDarkPower--;

                    } else if (manaPoint > 0) {

                        newMaxMana -= 50;

                    } else {
                        // これ以上減らせない場合
                        break;
                    }

                    excessPoint--;
                }

                // 変更された値だけ同期
                if (statusPoint != newStatusPoint) {
                    NetworkHandler.INSTANCE.sendToServer(
                            new SyncPlayerStatusPacket(3, newStatusPoint)
                    );
                }

                if (maxHP != newMaxHP) {
                    NetworkHandler.INSTANCE.sendToServer(
                            new SyncPlayerStatusPacket(4, newMaxHP)
                    );
                }

                if (lightPower != newLightPower) {
                    NetworkHandler.INSTANCE.sendToServer(
                            new SyncPlayerStatusPacket(5, newLightPower)
                    );
                }

                if (darkPower != newDarkPower) {
                    NetworkHandler.INSTANCE.sendToServer(
                            new SyncPlayerStatusPacket(6, newDarkPower)
                    );
                }

                if (maxMana != newMaxMana) {
                    NetworkHandler.INSTANCE.sendToServer(
                            new SyncPlayerStatusPacket(7, newMaxMana)
                    );
                }

                NetworkHandler.sendToServer(
                        new SendPrivateMessage(
                                "Status corrected: "
                                        + allStatusPoint
                                        + " => "
                                        + correctStatusPoint
                        )
                );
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





