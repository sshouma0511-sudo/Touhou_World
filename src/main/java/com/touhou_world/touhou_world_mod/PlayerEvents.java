package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting.TouhouWorldSettingCapability;
import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.boss.*;
import com.touhou_world.touhou_world_mod.network.*;
import com.touhou_world.touhou_world_mod.network.AllPacket.*;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityCirnoToClientPacket;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityRumiaToClientPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(
        modid = "touhou_world",
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class PlayerEvents {
    @SubscribeEvent
    public static void onPlayerAboutToDie(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        float hp = player.getHealth();
        float dmg = event.getAmount();

        // ★ ダメージ後に死ぬかどうか判定
        if (hp - dmg <= 0) {
            // 死ぬ直前にボスバーを消す（これが最も確実）
            removeBossBar(player, player.level());
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();

        removeBossBar(event.getOriginal(), event.getOriginal().level());

        // MagicalPower コピー
        event.getOriginal().getCapability(MagicalPowerCapability.INSTANCE).ifPresent(oldStore -> {
            event.getEntity().getCapability(MagicalPowerCapability.INSTANCE).ifPresent(newStore -> {
                newStore.setMagicalPower(oldStore.getMagicalPower());
                newStore.setCoolDown(oldStore.getCoolDown());
            });
        });

        event.getOriginal().getCapability(SpellPointCapability.INSTANCE).ifPresent(oldStore -> {
            event.getEntity().getCapability(SpellPointCapability.INSTANCE).ifPresent(newStore -> {
                newStore.setSpellGauge(oldStore.getSpellGauge());
                newStore.setSpellPoint(oldStore.getSpellPoint());
                newStore.setSoul(oldStore.getSoul());
                newStore.setSpellSlot(oldStore.getSpellSlot());
            });
        });

        // BulletColor コピー
        event.getOriginal().getCapability(BulletColorCapability.INSTANCE).ifPresent(oldCap -> {
            event.getEntity().getCapability(BulletColorCapability.INSTANCE).ifPresent(newCap -> {
                for (int i = 0; i < 4; i++) {
                    newCap.setColor(i, oldCap.getColor(i));
                }
                newCap.setSelectedBulletType(oldCap.getSelectedBulletType());
            });
        });

        // PlayerStatus コピー
        event.getOriginal().getCapability(PlayerStatusCapability.INSTANCE).ifPresent(oldCap -> {
            event.getEntity().getCapability(PlayerStatusCapability.INSTANCE).ifPresent(newCap -> {
                for (int i = 0; i < 8; i++) {
                    newCap.setStatus(i, oldCap.getStatus(i));
                }
                newCap.setCompatibilityRumia(oldCap.getCompatibilityRumia());
                newCap.setCompatibilityCirno(oldCap.getCompatibilityCirno());
            });
        });

        // BulletPowerType コピー
        event.getOriginal().getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(oldCap -> {
            event.getEntity().getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(newCap -> {
                for (int i = 0; i < 4; i++) {
                    newCap.setBulletPowerType(i, oldCap.getBulletPowerType(i));
                }
            });
        });

        // SelectedBulletType コピー
        event.getOriginal().getCapability(BulletColorCapability.INSTANCE).ifPresent(oldStore -> {
            event.getEntity().getCapability(BulletColorCapability.INSTANCE).ifPresent(newStore -> {
                newStore.setSelectedBulletType(oldStore.getSelectedBulletType());
            });
        });

        // Temperament コピー
        event.getOriginal().getCapability(TemperamentCapability.INSTANCE).ifPresent(oldCap -> {
            event.getEntity().getCapability(TemperamentCapability.INSTANCE).ifPresent(newCap -> {
                for (int i = 0; i < 7; i++) {
                    newCap.setTemperament(i, oldCap.getTemperament(i));
                    newCap.setEffectTemperamentPlus(i, oldCap.getEffectTemperamentPlus(i));
                    newCap.setEffectTemperamentMinus(i, oldCap.getEffectTemperamentMinus(i));
                }
            });
        });

        // TouhouWorldSetting コピー
        event.getOriginal().getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(oldStore -> {
            event.getEntity().getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(newStore -> {
                newStore.setNotification(oldStore.getNotification());
                newStore.setCompactUI(oldStore.getCompactUI());
                newStore.setOffhandItem(oldStore.getOffhandItem());
            });
        });

        // TacticalAbilityType コピー
        event.getOriginal().getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(oldStore -> {
            event.getEntity().getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(newStore -> {
                newStore.setType(oldStore.getType());
            });
        });


        event.getOriginal().invalidateCaps();

        // ✅ 死亡後にクライアントへ同期（これが重要）
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            //BulletColor
            serverPlayer.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                String[] color = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    color[slot] = cap.getColor(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletColorAllPacket(color, cap.getSelectedBulletType()));
            });
            //PlayerStatus
            serverPlayer.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                int[] status = new int[8];
                for (int slot = 0; slot < 8; slot++) {
                    status[slot] = cap.getStatus(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncPlayerStatusAllPacket(status));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia()));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno()));
            });
            //BulletPowerType
            serverPlayer.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
                String[] power = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    power[slot] = cap.getBulletPowerType(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletPowerAllPacket(power));
            });
            //Temperament
            serverPlayer.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                int[] t = new int[7];
                int[] eP = new int[7];
                int[] eM = new int[7];
                for (int i = 0; i < 7; i++) {
                    t[i] = cap.getTemperament(i);
                    eP[i] = cap.getEffectTemperamentPlus(i);
                    eM[i] = cap.getEffectTemperamentMinus(i);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTemperamentAllPacket(t, eP, eM));
            });
            //SpellPoint
            serverPlayer.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                int gauge = cap.getSpellGauge();
                int spellPoint = cap.getSpellPoint();
                int point = cap.getPoint();
                int spellSlot = cap.getSpellSlot();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncSpellPointAllPacket(soul, gauge, spellPoint, point, spellSlot));
            });
            //TouhouWorldSetting
            serverPlayer.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
                boolean notification = cap.getNotification();
                boolean compactUI = cap.getCompactUI();
                boolean offhandItem = cap.getOffhandItem();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTouhouWorldSettingToClientPacket(notification, compactUI, offhandItem));
            });
            //TacticalAbilityType
            serverPlayer.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                int type = cap.getType();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTacticalAbilityTypeToClientPacket(type));
            });
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {

        removeBossBar(event.getEntity(), event.getEntity().level());

        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            //BulletColor
            serverPlayer.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                String[] color = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    color[slot] = cap.getColor(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletColorAllPacket(color, cap.getSelectedBulletType()));
            });
            //PlayerStatus
            serverPlayer.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                int[] status = new int[8];
                for (int slot = 0; slot < 8; slot++) {
                    status[slot] = cap.getStatus(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncPlayerStatusAllPacket(status));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia()));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno()));
            });
            //BulletPowerType
            serverPlayer.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
                String[] power = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    power[slot] = cap.getBulletPowerType(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletPowerAllPacket(power));
            });
            //Temperament
            serverPlayer.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                int[] t = new int[7];
                int[] eP = new int[7];
                int[] eM = new int[7];
                for (int i = 0; i < 7; i++) {
                    t[i] = cap.getTemperament(i);
                    eP[i] = cap.getEffectTemperamentPlus(i);
                    eM[i] = cap.getEffectTemperamentMinus(i);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTemperamentAllPacket(t, eP, eM));
            });
            //SpellPoint
            serverPlayer.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                int gauge = cap.getSpellGauge();
                int spellPoint = cap.getSpellPoint();
                int point = cap.getPoint();
                int spellSlot = cap.getSpellSlot();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncSpellPointAllPacket(soul, gauge, spellPoint, point, spellSlot));
            });
            //TouhouWorldSetting
            serverPlayer.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
                boolean notification = cap.getNotification();
                boolean compactUI = cap.getCompactUI();
                boolean offhandItem = cap.getOffhandItem();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTouhouWorldSettingToClientPacket(notification, compactUI, offhandItem));
            });
            //TacticalAbilityType
            serverPlayer.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                int type = cap.getType();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTacticalAbilityTypeToClientPacket(type));
            });
        }
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        //HP設定
        serverPlayer.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int statusHP = cap.getStatus(4);
            AttributeInstance maxHealth = serverPlayer.getAttribute(Attributes.MAX_HEALTH);
            if (maxHealth != null) {
                maxHealth.setBaseValue(statusHP);
            }
            // 現在体力も最大に合わせて回復
            serverPlayer.setHealth(serverPlayer.getMaxHealth());
        });
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        ServerPlayer player = (ServerPlayer) event.getEntity();
        // ★ 移動前のディメンション
        Level fromLevel = player.server.getLevel(event.getFrom());
        if (fromLevel != null) {
            removeBossBar(player, fromLevel);
        }
        // ★ 移動後のディメンション（安全策）
        removeBossBar(player, player.level());

        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            //BulletColor
            serverPlayer.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
                String[] color = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    color[slot] = cap.getColor(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletColorAllPacket(color, cap.getSelectedBulletType()));
            });
            //PlayerStatus
            serverPlayer.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                int[] status = new int[8];
                for (int slot = 0; slot < 8; slot++) {
                    status[slot] = cap.getStatus(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncPlayerStatusAllPacket(status));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia()));
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno()));
            });
            //BulletPowerType
            serverPlayer.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
                String[] power = new String[4];
                for (int slot = 0; slot < 4; slot++) {
                    power[slot] = cap.getBulletPowerType(slot);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncBulletPowerAllPacket(power));
            });
            //Temperament
            serverPlayer.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
                int[] t = new int[7];
                int[] eP = new int[7];
                int[] eM = new int[7];
                for (int i = 0; i < 7; i++) {
                    t[i] = cap.getTemperament(i);
                    eP[i] = cap.getEffectTemperamentPlus(i);
                    eM[i] = cap.getEffectTemperamentMinus(i);
                }
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTemperamentAllPacket(t, eP, eM));
            });
            //SpellPoint
            serverPlayer.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                String soul = cap.getSoul();
                int gauge = cap.getSpellGauge();
                int spellPoint = cap.getSpellPoint();
                int point = cap.getPoint();
                int spellSlot = cap.getSpellSlot();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncSpellPointAllPacket(soul, gauge, spellPoint, point, spellSlot));
            });
            //TouhouWorldSetting
            serverPlayer.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
                boolean notification = cap.getNotification();
                boolean compactUI = cap.getCompactUI();
                boolean offhandItem = cap.getOffhandItem();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTouhouWorldSettingToClientPacket(notification, compactUI, offhandItem));
            });
            //TacticalAbilityType
            serverPlayer.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
                int type = cap.getType();
                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncTacticalAbilityTypeToClientPacket(type));
            });
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;

        //BulletColor
        serverPlayer.getCapability(BulletColorCapability.INSTANCE).ifPresent(cap -> {
            String[] color = new String[4];
            for (int slot = 0; slot < 4; slot++) {
                color[slot] = cap.getColor(slot);
            }
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncBulletColorAllPacket(color, cap.getSelectedBulletType()));
        });

        //PlayerStatus
        serverPlayer.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            int[] status = new int[8];
            for (int slot = 0; slot < 8; slot++) {
                status[slot] = cap.getStatus(slot);
            }
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncPlayerStatusAllPacket(status));
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia()));
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno()));
        });

        //BulletPowerType
        serverPlayer.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(cap -> {
            String[] power = new String[4];
            for (int slot = 0; slot < 4; slot++) {
                power[slot] = cap.getBulletPowerType(slot);
            }
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncBulletPowerAllPacket(power));
        });

        //Temperament
        serverPlayer.getCapability(TemperamentCapability.INSTANCE).ifPresent(cap -> {
            int[] t = new int[7];
            int[] eP = new int[7];
            int[] eM = new int[7];
            for (int i = 0; i < 7; i++) {
                t[i] = cap.getTemperament(i);
                eP[i] = cap.getEffectTemperamentPlus(i);
                eM[i] = cap.getEffectTemperamentMinus(i);
            }
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncTemperamentAllPacket(t, eP, eM));
        });

        //SpellPoint
        serverPlayer.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            String soul = cap.getSoul();
            int gauge = cap.getSpellGauge();
            int spellPoint = cap.getSpellPoint();
            int point = cap.getPoint();
            int spellSlot = cap.getSpellSlot();
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncSpellPointAllPacket(soul, gauge, spellPoint, point, spellSlot));
        });

        //TouhouWorldSetting
        serverPlayer.getCapability(TouhouWorldSettingCapability.INSTANCE).ifPresent(cap -> {
            boolean notification = cap.getNotification();
            boolean compactUI = cap.getCompactUI();
            boolean offhandItem = cap.getOffhandItem();
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncTouhouWorldSettingToClientPacket(notification, compactUI, offhandItem));
        });

        //TacticalAbilityType
        serverPlayer.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                    new SyncTacticalAbilityTypeToClientPacket(type));
        });
    }

    @SubscribeEvent
    public static void onKill(LivingDeathEvent event) {
        // 倒したのがプレイヤーか？
        if (!(event.getSource().getEntity() instanceof Player player)) return;

        String entityName;
        if ((event.getEntity() instanceof Rumia)) entityName = "Rumia";
        else if ((event.getEntity() instanceof Cirno)) entityName = "Cirno";
        else if ((event.getEntity() instanceof Reimu)) entityName = "Reimu";
        else {
            entityName = "";
        }

        // Capability をチェック
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            if ("Reimu".equals(cap.getSoul()) && "Reimu".equals(entityName)) {
                if (player instanceof ServerPlayer sp) {
                    sp.getAdvancements().award(
                            sp.server.getAdvancements().getAdvancement(
                                    new ResourceLocation("touhou_world", "killed_reimu_by_reimu")
                            ),
                            "triggered"
                    );
                }
            }
            if ("Rumia".equals(cap.getSoul()) && "Rumia".equals(entityName)) {
                if (player instanceof ServerPlayer sp) {
                    sp.getAdvancements().award(
                            sp.server.getAdvancements().getAdvancement(
                                    new ResourceLocation("touhou_world", "killed_rumia_by_rumia")
                            ),
                            "triggered"
                    );
                }
            }
            if ("Cirno".equals(cap.getSoul()) && "Cirno".equals(entityName)) {
                if (player instanceof ServerPlayer sp) {
                    sp.getAdvancements().award(
                            sp.server.getAdvancements().getAdvancement(
                                    new ResourceLocation("touhou_world", "killed_cirno_by_cirno")
                            ),
                            "triggered"
                    );
                }
            }
        });
    }

    private static void removeBossBar(Player player, Level level) {
        if (!(player instanceof ServerPlayer oldPlayer)) return;

        WorldBorder border = level.getWorldBorder();

        double centerX = border.getCenterX();
        double centerZ = border.getCenterZ();
        double size = border.getSize() / 2.0;

        AABB borderBox = new AABB(
                centerX - size, level.getMinBuildHeight(), centerZ - size,
                centerX + size, level.getMaxBuildHeight(), centerZ + size
        );

        for (Reimu reimu : level.getEntitiesOfClass(Reimu.class, borderBox)) {
            reimu.bossEvent.removePlayer(oldPlayer);
        }
        for (Marisa marisa : level.getEntitiesOfClass(Marisa.class, borderBox)) {
            marisa.bossEvent.removePlayer(oldPlayer);
        }
        for (Rumia rumia : level.getEntitiesOfClass(Rumia.class, borderBox)) {
            rumia.bossEvent.removePlayer(oldPlayer);
        }
        for (RumiaFriendly rumiaFriendly : level.getEntitiesOfClass(RumiaFriendly.class, borderBox)) {
            rumiaFriendly.bossEvent.removePlayer(oldPlayer);
        }
        for (Cirno cirno : level.getEntitiesOfClass(Cirno.class, borderBox)) {
            cirno.bossEvent.removePlayer(oldPlayer);
        }
        for (Meirin meirin : level.getEntitiesOfClass(Meirin.class, borderBox)) {
            meirin.bossEvent.removePlayer(oldPlayer);
        }
        for (Patchouli patchouli : level.getEntitiesOfClass(Patchouli.class, borderBox)) {
            patchouli.bossEvent.removePlayer(oldPlayer);
        }
        for (Sakuya sakuya : level.getEntitiesOfClass(Sakuya.class, borderBox)) {
            sakuya.bossEvent.removePlayer(oldPlayer);
        }
        for (Remilia remilia : level.getEntitiesOfClass(Remilia.class, borderBox)) {
            remilia.bossEvent.removePlayer(oldPlayer);
        }
        for (Flandre flandre : level.getEntitiesOfClass(Flandre.class, borderBox)) {
            flandre.bossEvent.removePlayer(oldPlayer);
        }
    }
}