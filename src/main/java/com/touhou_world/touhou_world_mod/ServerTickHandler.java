package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.armorItem.CirnoSClothesArmorItem;
import com.touhou_world.touhou_world_mod.armorItem.RumiaSClothesArmorItem;
import com.touhou_world.touhou_world_mod.block.GensokyoPortalBlock;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.item.Magatama.HealMagatama;
import com.touhou_world.touhou_world_mod.item.Magatama.RecoveryMagicalMagatama;
import com.touhou_world.touhou_world_mod.item.Magatama.SpeedMagatama;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentToClientPacket;
import com.touhou_world.touhou_world_mod.world.Touhou_World_Dimensions;
import com.touhou_world.touhou_world_mod.world.Touhou_World_Teleporters;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class ServerTickHandler {

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {

            LocalDateTime now = LocalDateTime.now();
            int month = now.getMonthValue();

            SeasonManager.setMonth(month);

            // 全クライアントへ同期（方向指定が必須）
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.ALL.noArg(),
                    new SyncSeasonPacket(month)
            );
        }

    }



    private static final Map<UUID, String> soulS = new HashMap<>();
    private static final Map<UUID, Integer> flyingTime = new HashMap<>();
    private static int tickStatusCheck = 0;

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide()) return;
        ServerTickHandler handler = new ServerTickHandler();
        handler.onArmorTick(ItemStack.EMPTY, event.player.level(), event.player);
        handler.onMagatamaTick(event.player.level(), event.player);
        //Portal
        ServerPlayer playerS = (ServerPlayer) event.player;
        var data = playerS.getPersistentData();
        boolean inPortal = data.getBoolean("inGensokyoPortal");

        if (inPortal) {
            int time = data.getInt("portalTime") + 1;
            data.putInt("portalTime", time);

            if (time > 100 && time < 140) {

                boolean fromOverworld = playerS.level().dimension() == Level.OVERWORLD;
                boolean fromGensokyo = playerS.level().dimension() == Touhou_World_Dimensions.GENSOKYO_DIMENSION_KEY;

                // ★ ワープ
                if (fromOverworld) {
                    Touhou_World_Teleporters.teleportToMyDimension(playerS);
                } else if (fromGensokyo) {
                    Touhou_World_Teleporters.teleportToOverworld(playerS);
                }

                // ★ ワープ後の位置
                BlockPos newPos = playerS.blockPosition();
                Direction facing = playerS.getDirection();

                // ★ 半径20ブロック以内に既存ポータルがあるか探す
                BlockPos existingPortal = findNearbyPortal(playerS.level(), newPos, 20);

                if (existingPortal != null) {

                    // ★ 既存ポータルへワープ（中心へ移動）
                    playerS.teleportTo(
                            existingPortal.getX() + 0.5,
                            existingPortal.getY() + 1,
                            existingPortal.getZ() + 0.5
                    );

                } else {

                    // ★ 既存ポータルがない → 新規生成
                    BlockPos portalBase = newPos.below(1);
                    createPortalAt(playerS.level(), portalBase, facing);
                }

                data.putInt("portalTime", 200);
            }

            // 次の tick のために false に戻す
            data.putBoolean("inGensokyoPortal", false);

        } else {
            // ポータルにいない → リセット
            data.putInt("portalTime", 0);
        }

        event.player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
            event.player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capPS -> {
                int cd = cap.getCoolDown();
                int mpMax = capPS.getStatus(7);
                if (cd >= 10) {
                    int mp = cap.getMagicalPower();
                    cap.setMagicalPower(Math.min(mp + 1, mpMax));
                    cap.setCoolDown(0);

                    NetworkHandler.INSTANCE.send(
                            PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                            new SyncMagicalPowerPacket(cap.getMagicalPower())
                    );
                } else {
                    cap.setCoolDown(cd + 1);
                }
            });
        });
        //StatusCheck
        /*
        if (tickStatusCheck >= 20) {
            event.player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                // 経験値 必要経験値増加量　必要経験値 残高ステータス値 最大体力 陽攻 陰攻 最大魔力
                int ex = cap.getStatus(0);
                int a = 100;
                int b = 100;
                int statusP = 0;
                for (int i = 0; a <= ex; i++) {
                    statusP++;
                    a += b;
                    b += 50;
                }
                if (statusP < cap.getStatus(3) + (cap.getStatus(4) - 20) / 4 + cap.getStatus(5) + cap.getStatus(6) + (cap.getStatus(7) - 100) / 50) {
                    int overStatusP = cap.getStatus(3) + (cap.getStatus(4) - 20) / 4 + cap.getStatus(5) + cap.getStatus(6) + (cap.getStatus(7) - 100) / 50 - statusP;
                    if (cap.getStatus(3) >= (cap.getStatus(4) - 20) / 4 &&
                            cap.getStatus(3) >= cap.getStatus(5) &&
                            cap.getStatus(3) >= cap.getStatus(6) &&
                            cap.getStatus(3) >= (cap.getStatus(7) - 100) / 50) {
                        cap.setStatus(3, cap.getStatus(3) - overStatusP);
                        NetworkHandler.INSTANCE.send(
                                PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncPlayerStatusToClientPacket(3, cap.getStatus(3))
                        );
                    }
                    if ((cap.getStatus(4) - 20) / 4 >= cap.getStatus(3) &&
                            (cap.getStatus(4) - 20) / 4 >= cap.getStatus(5) &&
                            (cap.getStatus(4) - 20) / 4 >= cap.getStatus(6) &&
                            (cap.getStatus(4) - 20) / 4 >= (cap.getStatus(7) - 100) / 50) {
                        cap.setStatus(4, cap.getStatus(4) - overStatusP * 4);
                        NetworkHandler.INSTANCE.send(
                                PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncPlayerStatusToClientPacket(4, cap.getStatus(4))
                        );
                    }
                    if (cap.getStatus(5) >= cap.getStatus(3) &&
                            cap.getStatus(5) >= (cap.getStatus(4) - 20) / 4 &&
                            cap.getStatus(5) >= cap.getStatus(6) &&
                            cap.getStatus(5) >= (cap.getStatus(7) - 100) / 50) {
                        cap.setStatus(5, cap.getStatus(5) - overStatusP);
                        NetworkHandler.INSTANCE.send(
                                PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncPlayerStatusToClientPacket(5, cap.getStatus(5))
                        );
                    }
                    if (cap.getStatus(6) >= cap.getStatus(3) &&
                            cap.getStatus(6) >= (cap.getStatus(4) - 20) / 4 &&
                            cap.getStatus(6) >= cap.getStatus(5) &&
                            cap.getStatus(6) >= (cap.getStatus(7) - 100) / 50) {
                        cap.setStatus(6, cap.getStatus(6) - overStatusP);
                        NetworkHandler.INSTANCE.send(
                                PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncPlayerStatusToClientPacket(6, cap.getStatus(6))
                        );
                    }
                    if ((cap.getStatus(7) - 100) / 50 >= cap.getStatus(3) &&
                            (cap.getStatus(7) - 100) / 50 >= (cap.getStatus(4) - 20) / 4 &&
                            (cap.getStatus(7) - 100) / 50 >= cap.getStatus(5) &&
                            (cap.getStatus(7) - 100) / 50 >= cap.getStatus(6)) {
                        cap.setStatus(7, cap.getStatus(7) - overStatusP * 50);
                        NetworkHandler.INSTANCE.send(
                                PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncPlayerStatusToClientPacket(7, cap.getStatus(7))
                        );
                    }
                }
            });
            tickStatusCheck = 0;
        }else {
            tickStatusCheck ++;
        }
        */
        //Spell
        event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            int sg = cap.getSpellGauge();
            cap.setSpellGauge(Math.max(0, sg - 1));
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                    new SyncSpellGaugePacket(cap.getSpellGauge())
            );
        });
        event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            int p = cap.getPoint();
            int sp = cap.getSpellPoint();
            //if (sp < 8) cap.setPoint(Math.min(100, p + 1));
            if (p >= 100) {
                cap.setSpellPoint(Math.min(8, sp + 1));
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                        new SyncSpellPointPacket(cap.getSpellPoint())
                );
                cap.setPoint(0);
            }
            //System.out.println("add" + p);
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                    new SyncPointPacket(cap.getPoint())
            );
            NetworkHandler.INSTANCE.send(
                    PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                    new SyncSoulPacket(cap.getSoul())
            );
        });

        UUID id = event.player.getUUID();
        flyingTime.putIfAbsent(id, 0);
        soulS.putIfAbsent(id, "Null");
        if (event.player instanceof ServerPlayer sp) {
            if (sp.gameMode.getGameModeForPlayer() == GameType.CREATIVE) {
                sp.getAbilities().mayfly = true;
                sp.onUpdateAbilities();
            }
        }
        playerSoul(event);
    }


    private static boolean hasFullSetRumia(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof RumiaSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof RumiaSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof RumiaSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RumiaSClothesArmorItem;
    }
    private static boolean hasFullSetCirno(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof CirnoSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof CirnoSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof CirnoSClothesArmorItem &&
                player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof CirnoSClothesArmorItem;
    }

    public static void onArmorTick(ItemStack stack, Level level, Player player) {
        if (level.isClientSide()) return;

        // 20tickごとに実行
        if (player.tickCount % 20 != 0) return;

        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();

            if ("Rumia".equals(soul)) {
                if (hasFullSetRumia(player)) {
                    player.addEffect(new MobEffectInstance(
                            Touhou_World_Effects.TEMPERAMENT_UP_MOON.get(),
                            100, 0, true, false
                    ));
                }
            }

            if ("Cirno".equals(soul)) {
                if (hasFullSetCirno(player)) {
                    player.addEffect(new MobEffectInstance(
                            Touhou_World_Effects.TEMPERAMENT_UP_FIRE.get(),
                            100, 0, true, false
                    ));
                }
            }
        });
    }

    public static void onMagatamaTick(Level level, Player player) {
        if (level.isClientSide()) return;

        // 10tickごとに実行
        if (player.tickCount % 10 != 0) return;

        int speed_magatama = 0;
        int heal_magatama = 0;
        int recovery_magical_magatama = 0;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = player.getInventory().items.get(i);

            if (stack.getItem() instanceof SpeedMagatama) {
                speed_magatama++;
            }

            if (stack.getItem() instanceof HealMagatama) {
                heal_magatama++;
            }

            if (stack.getItem() instanceof RecoveryMagicalMagatama) {
                recovery_magical_magatama++;
            }
        }

        if (recovery_magical_magatama > 0) {
            player.addEffect(new MobEffectInstance(
                    Touhou_World_Effects.RECOVERYMAGICALPOWER.get(),
                    1,
                    recovery_magical_magatama - 1,
                    true,
                    false
            ));
        }

        if (player.tickCount % 50 != 0) return;
        if (speed_magatama > 0) {
            player.addEffect(new MobEffectInstance(
                    MobEffects.MOVEMENT_SPEED,
                    60,
                    speed_magatama - 1,
                    true,
                    false
            ));
        }

        if (heal_magatama > 0) {
            player.addEffect(new MobEffectInstance(
                    MobEffects.REGENERATION,
                    60,
                    heal_magatama - 1,
                    true,
                    false
            ));
        }
    }


    private static void createPortalAt(Level level, BlockPos basePos, Direction facing) {

        int dx = 0;
        int dz = 0;

        // ★ ポータルの横幅方向を facing から決める
        if (facing == Direction.NORTH || facing == Direction.SOUTH) {
            dx = 1;  // X方向に4ブロック
            dz = 0;
        } else {
            dx = 0;
            dz = 1;  // Z方向に4ブロック
        }

        // ★ 4×5 のポータル生成
        for (int y = 0; y < 5; y++) {
            for (int w = 0; w < 4; w++) {

                // ★ 向きに応じて X/Z を切り替える
                BlockPos pos = basePos.offset(w * dx, y, w * dz);

                boolean isFrame =
                        y == 0 || y == 4 ||
                                w == 0 || w == 3;

                if (isFrame) {
                    level.setBlock(pos,
                            Touhou_World_Blocks.GENSOKYO_PORTAL_FRAME_BLOCK.get().defaultBlockState(),
                            3);
                } else {
                    level.setBlock(pos,
                            Touhou_World_Blocks.GENSOKYO_PORTAL_BLOCK.get().defaultBlockState()
                                    .setValue(GensokyoPortalBlock.FACING, facing),
                            3);
                }
            }
        }
    }

    private static BlockPos findNearbyPortal(Level level, BlockPos center, int radius) {

        int r = radius;

        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {

                    BlockPos pos = center.offset(x, y, z);

                    // ★ ポータルブロックを発見したらその位置を返す
                    if (level.getBlockState(pos).is(Touhou_World_Blocks.GENSOKYO_PORTAL_BLOCK.get())) {
                        return pos;
                    }
                }
            }
        }

        return null; // 見つからなかった
    }


    private static void playerSoul(TickEvent.PlayerTickEvent event) {
        event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capSP -> {
            String soul = capSP.getSoul();
            if ("Null".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Null");
                setPlayerTemperament(event, 0, 0, 0, 0, 0, 0, 0);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Reimu".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Reimu");
                setPlayerTemperament(event, 0, 1, 0, -1, 0, 1, 0);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Marisa".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Marisa");
                setPlayerTemperament(event, 1, 0, 0, 0, 1, 0, -1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Rumia".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Rumia");
                setPlayerTemperament(event, -1, 1, 0, 0, 0, -1, 1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Cirno".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Cirno");
                setPlayerTemperament(event, 1, -1, -1, 0, 0, -1, 1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Meirin".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Meirin");
                setPlayerTemperament(event, -1, 1, 0, 1, 0, -1, 0);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Patchouli".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Patchouli");
                setPlayerTemperament(event, 0, 0, 1, 1, 1, 1, 1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Sakuya".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Sakuya");
                setPlayerTemperament(event, 1, 0, -1, 0, 0, 0, 1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Remilia".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Remilia");
                setPlayerTemperament(event, -1, 1, -1, 0, 0, -1, 1);//日, 月, 火, 水, 木, 金, 土
            }
            if ("Flandre".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Flandre");
                setPlayerTemperament(event, -1, 1, 0, -1, -1, 1, 0);//日, 月, 火, 水, 木, 金, 土
            }
            if (event.phase != TickEvent.Phase.END) return;
            // Can Fly
            playerFly(event);
        });
    }
    private static void playerFly(TickEvent.PlayerTickEvent event) {
        UUID id = event.player.getUUID();
        event.player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capP -> {
            event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                if (event.player instanceof ServerPlayer sp) {
                    if (sp.gameMode.getGameModeForPlayer() == GameType.CREATIVE || sp.gameMode.getGameModeForPlayer() == GameType.SPECTATOR ||
                            "Reimu".equals(capS.getSoul()) ||
                            ("Marisa".equals(capS.getSoul()) && capP.getCompatibilityMarisa() >= 100.0F) ||
                            ("Rumia".equals(capS.getSoul()) && capP.getCompatibilityRumia() >= 100.0F) ||
                            ("Cirno".equals(capS.getSoul()) && capP.getCompatibilityCirno() >= 100.0F) ||
                            ("Meirin".equals(capS.getSoul()) && capP.getCompatibilityMeirin() >= 100.0F) ||
                            ("Patchouli".equals(capS.getSoul()) && capP.getCompatibilityPatchouli() >= 100.0F) ||
                            ("Sakuya".equals(capS.getSoul()) && capP.getCompatibilitySakuya() >= 100.0F) ||
                            ("Remilia".equals(capS.getSoul()) && capP.getCompatibilityRemilia() >= 100.0F) ||
                            ("Flandre".equals(capS.getSoul()) && capP.getCompatibilityFlandre() >= 100.0F)
                    ) {
                        if (sp.gameMode.getGameModeForPlayer() == GameType.CREATIVE || sp.gameMode.getGameModeForPlayer() == GameType.SPECTATOR ||
                            "Reimu".equals(capS.getSoul())
                        ) {
                            sp.getAbilities().mayfly = true;
                        }
                        event.player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(capM -> {
                            if ((
                                    sp.gameMode.getGameModeForPlayer() != GameType.CREATIVE && sp.gameMode.getGameModeForPlayer() != GameType.SPECTATOR) && (
                                    ("Marisa".equals(capS.getSoul()) && capP.getCompatibilityMarisa() >= 100.0F) ||
                                    ("Rumia".equals(capS.getSoul()) && capP.getCompatibilityRumia() >= 100.0F) ||
                                    ("Cirno".equals(capS.getSoul()) && capP.getCompatibilityCirno() >= 100.0F) ||
                                    ("Meirin".equals(capS.getSoul()) && capP.getCompatibilityMeirin() >= 100.0F) ||
                                    ("Patchouli".equals(capS.getSoul()) && capP.getCompatibilityPatchouli() >= 100.0F) ||
                                    ("Sakuya".equals(capS.getSoul()) && capP.getCompatibilitySakuya() >= 100.0F) ||
                                    ("Remilia".equals(capS.getSoul()) && capP.getCompatibilityRemilia() >= 100.0F) ||
                                    ("Flandre".equals(capS.getSoul()) && capP.getCompatibilityFlandre() >= 100.0F)
                            )) {
                                if (capM.getMagicalPower() < 10) {
                                    sp.getAbilities().mayfly = false;
                                    if (capM.getMagicalPower() <= 0) {
                                        sp.getAbilities().flying = false;
                                    }
                                }else {
                                    sp.getAbilities().mayfly = true;
                                }
                                if (sp.getAbilities().flying) {
                                    flyingTime.replaceAll((uuid, value) -> flyingTime.get(id) + 1);
                                    if (flyingTime.get(id) >= 4) {
                                        capM.setMagicalPower(capM.getMagicalPower() - 1);
                                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                                new SyncMagicalPowerPacket(capM.getMagicalPower()));
                                        flyingTime.replaceAll((uuid, value) -> 0);
                                    }
                                }
                            }
                        });
                    }else {
                        sp.getAbilities().mayfly = false;
                        sp.getAbilities().flying = false;
                    }
                    sp.onUpdateAbilities();
                }
            });
        });
    }
    private static void setPlayerTemperament(TickEvent.PlayerTickEvent event, int sun, int moon, int fire, int water, int wood, int gold, int ground) {
        int[] temperament = new int[7];
        temperament[0] = sun; temperament[1] = moon; temperament[2] = fire; temperament[3] = water; temperament[4] = wood; temperament[5] = gold; temperament[6] = ground;
        int[] finalTemperament = temperament;
        event.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
            for (int i = 0; i < 7; i++) {
                int index = i;
                int value = finalTemperament[i];

                capT.setTemperament(index, value);
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                        new SyncTemperamentToClientPacket(index, value));

            }
        });
    }

}
