package com.touhou_world.touhou_world_mod.entity;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.Compatibility.*;
import com.touhou_world.touhou_world_mod.network.SyncMagicalPowerPacket;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusToClientPacket;
import com.touhou_world.touhou_world_mod.network.SyncPointPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;

public class PPointEntity extends Entity {

    private int age = 0;

    public final float upCom = 0.1F;

    public PPointEntity(EntityType<? extends PPointEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();

        age++;

        // --- 空気抵抗（XPOrb と同じ） ---
        this.setDeltaMovement(this.getDeltaMovement().scale(0.98));

        // --- プレイヤー吸引処理（XPOrb と同じ） ---
        Player nearest = level().getNearestPlayer(this, 15);
        if (nearest != null) {
            double dx = nearest.getX() - this.getX();
            double dy = nearest.getY() + nearest.getEyeHeight() * 0.5 - this.getY();
            double dz = nearest.getZ() - this.getZ();

            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);

            if (distance < 6) {
                double strength = 2.5 - (distance / 6.0); // 近いほど強い
                strength = strength * strength;           // XPOrb と同じ二乗補正

                this.setDeltaMovement(this.getDeltaMovement().add(
                        dx / distance * strength * 0.1,
                        dy / distance * strength * 0.1,
                        dz / distance * strength * 0.1
                ));
            }
        }

        // --- ★ これが無いと絶対に動かない（最重要） ---
        this.move(MoverType.SELF, this.getDeltaMovement());

        // --- プレイヤーに触れたら取得 ---
        for (Player player : level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(0.3))) {
            onPickup(player);
            discard();
            break;
        }

        if (age >= 20 * 60) this.discard();
    }


    private void onPickup(Player player) {
        player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
            cap.setPoint(cap.getPoint() + 1);

            // クライアントへ同期
            if (player instanceof ServerPlayer serverPlayer) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncPointPacket(cap.getPoint())
                );
            }
        });
        player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
            cap.setMagicalPower(cap.getMagicalPower() + 5);

            // クライアントへ同期
            if (player instanceof ServerPlayer serverPlayer) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncMagicalPowerPacket(cap.getMagicalPower())
                );
            }
        });
        player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
            cap.setStatus(0, cap.getStatus(0) + 1);
            // クライアントへ同期
            if (player instanceof ServerPlayer serverPlayer) {
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new SyncPlayerStatusToClientPacket(0, cap.getStatus(0))
                );
            }
            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                String soul = capS.getSoul();
                // クライアントへ同期
                if (player instanceof ServerPlayer serverPlayer) {
                    if ("Reimu".equals(soul)) {
                        cap.setCompatibilityReimu(cap.getCompatibilityReimu() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityReimuToClientPacket(cap.getCompatibilityReimu() + upCom));
                    }
                    if ("Marisa".equals(soul)) {
                        cap.setCompatibilityMarisa(cap.getCompatibilityMarisa() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityMarisaToClientPacket(cap.getCompatibilityMarisa() + upCom));
                    }
                    if ("Rumia".equals(soul)) {
                        cap.setCompatibilityRumia(cap.getCompatibilityRumia() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityRumiaToClientPacket(cap.getCompatibilityRumia() + upCom));
                    }
                    if ("Cirno".equals(soul)) {
                        cap.setCompatibilityCirno(cap.getCompatibilityCirno() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityCirnoToClientPacket(cap.getCompatibilityCirno() + upCom));
                    }
                    if ("Meirin".equals(soul)) {
                        cap.setCompatibilityMeirin(cap.getCompatibilityMeirin() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityMeirinToClientPacket(cap.getCompatibilityMeirin() + upCom));
                    }
                    if ("Patchouli".equals(soul)) {
                        cap.setCompatibilityPatchouli(cap.getCompatibilityPatchouli() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityPatchouliToClientPacket(cap.getCompatibilityPatchouli() + upCom));
                    }
                    if ("Sakuya".equals(soul)) {
                        cap.setCompatibilitySakuya(cap.getCompatibilitySakuya() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilitySakuyaToClientPacket(cap.getCompatibilitySakuya() + upCom));
                    }
                    if ("Remilia".equals(soul)) {
                        cap.setCompatibilityRemilia(cap.getCompatibilityRemilia() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityRemiliaToClientPacket(cap.getCompatibilityRemilia() + upCom));
                    }
                    if ("Flandre".equals(soul)) {
                        cap.setCompatibilityFlandre(cap.getCompatibilityFlandre() + upCom);
                        NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                new SyncCompatibilityFlandreToClientPacket(cap.getCompatibilityFlandre() + upCom));
                    }
                }
            });
        });

        //player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1f, 1f);
    }


    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}
}
