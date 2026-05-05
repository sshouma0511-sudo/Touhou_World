package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.armorItem.CirnoSClothesArmorItem;
import com.touhou_world.touhou_world_mod.armorItem.RumiaSClothesArmorItem;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPoint;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncTemperamentToClientPacket;
import com.touhou_world.touhou_world_mod.world.Touhou_World_Dimensions;
import com.touhou_world.touhou_world_mod.world.Touhou_World_Teleporters;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class ServerTickHandler {

    private static final Map<UUID, String> soulS = new HashMap<>();

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide()) return;
        ServerTickHandler handler = new ServerTickHandler();
        handler.onArmorTick(ItemStack.EMPTY, event.player.level(), event.player);
        //Portal
        ServerPlayer playerS = (ServerPlayer) event.player;
        var data = event.player.getPersistentData();
        boolean inPortal = data.getBoolean("inGensokyoPortal");

        if (inPortal) {
            int time = data.getInt("portalTime") + 1;
            data.putInt("portalTime", time);

            if (time > 40) {
                if (playerS.level().dimension() == Level.OVERWORLD) {
                    // オーバーワールド → 幻想郷
                    Touhou_World_Teleporters.teleportToMyDimension(playerS);
                    data.putInt("portalTime", 0);

                } else if (playerS.level().dimension() == Touhou_World_Dimensions.GENSOKYO_DIMENSION_KEY) {
                    // 幻想郷 → オーバーワールド
                    Touhou_World_Teleporters.teleportToOverworld(playerS);
                    data.putInt("portalTime", 0);
                }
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
        soulS.putIfAbsent(id, "Null");
        String soulSTH = soulS.get(id);
        if (event.player instanceof ServerPlayer sp) {
            if (sp.gameMode.getGameModeForPlayer() == GameType.CREATIVE) {
                sp.getAbilities().mayfly = true;
                sp.onUpdateAbilities();
            }
        }
        if (soulSTH == null) return;
        event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capSP -> {
            String soul = capSP.getSoul();
            if (soul.equals(soulSTH)) return;
            int[] temperament;
            if ("Null".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Null");
                temperament = new int[] {0, 0, 0, 0, 0, 0, 0};
                int[] finalTemperament = temperament;
                event.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
                for (int i = 0; i < 7; i ++) {
                    int index = i;
                    int value = finalTemperament[i];

                        capT.setTemperament(index, value);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncTemperamentToClientPacket(index, value));
                    }
                });
            }
            if ("Rumia".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Rumia");
                temperament = new int[] {-1, 1, 0, 0, 0, -1, 1};
                int[] finalTemperament = temperament;
                event.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
                    for (int i = 0; i < 7; i ++) {
                        int index = i;
                        int value = finalTemperament[i];

                        capT.setTemperament(index, value);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncTemperamentToClientPacket(index, value));
                    }
                });

            }
            if ("Cirno".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Cirno");
                temperament = new int[] {1, -1, 0, 0, 0, -1, 1};
                int[] finalTemperament = temperament;
                event.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
                    for (int i = 0; i < 7; i ++) {
                        int index = i;
                        int value = finalTemperament[i];

                        capT.setTemperament(index, value);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncTemperamentToClientPacket(index, value));
                    }
                });
            }
            if ("Reimu".equals(soul)) {
                soulS.replaceAll((uuid, value) -> "Reimu");
                temperament = new int[] {0, 1, 0, -1, 0, 1, 0};
                int[] finalTemperament = temperament;
                event.player.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
                    for (int i = 0; i < 7; i ++) {
                        int index = i;
                        int value = finalTemperament[i];

                        capT.setTemperament(index, value);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.player),
                                new SyncTemperamentToClientPacket(index, value));
                    }
                });

            }
            // Can Fly
            event.player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capP -> {
                event.player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                    if (event.player instanceof ServerPlayer sp) {
                        if (("Rumia".equals(capS.getSoul()) && capP.getCompatibilityRumia() >= 100.0F) ||
                            ("Cirno".equals(capS.getSoul()) && capP.getCompatibilityCirno() >= 100.0F) ||
                            ("Reimu".equals(capS.getSoul())) ||
                            sp.gameMode.getGameModeForPlayer() == GameType.CREATIVE
                        ) {
                            sp.getAbilities().mayfly = true;
                            sp.onUpdateAbilities();
                        }else {
                            sp.getAbilities().mayfly = false;
                            sp.onUpdateAbilities();
                        }
                    }
                });
            });
        });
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
    public static int exe = 0;

    public static void onArmorTick(ItemStack stack, Level level, Player player) {
        if (level.isClientSide()) return;

        if (exe == 0) {
            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                if ("Rumia".equals(soul)) {
                    if (hasFullSetRumia(player)) {
                        player.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_UP_MONDAY.get(), 100, 0, true, false));
                    }
                }
                if ("Cirno".equals(soul)) {
                    if (hasFullSetCirno(player)) {
                        player.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_UP_TUESDAY.get(), 100, 0, true, false));
                    }
                }
            });
            exe = 20;
        } else {
            exe--;
        }
    }

}
