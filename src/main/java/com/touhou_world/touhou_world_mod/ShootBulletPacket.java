package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.capability.BulletColor.BulletColorCapability;
import com.touhou_world.touhou_world_mod.capability.BulletPowerType.BulletPowerTypeCapability;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.item.Maroon.Maroon;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityCirnoToClientPacket;
import com.touhou_world.touhou_world_mod.network.Compatibility.SyncCompatibilityRumiaToClientPacket;
import com.touhou_world.touhou_world_mod.network.SyncMagicalPowerPacket;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

public class ShootBulletPacket {
    public static int mpCost1 = 5;
    public static int mpCost2 = 10;
    public static int mpCost3 = 13;
    public static int mpCost4 = 8;

    public static String tem = "Mu";

    public static boolean shoot = false;

    // 空のコンストラクタ必須
    public ShootBulletPacket() {}

    public static void handle(ShootBulletPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            Level world = player.level();

            boolean darkness = false;
            for (int i = 0; i < 9; i++) { // ホットバーは0〜8
                ItemStack stack = player.getInventory().items.get(i);
                if (stack.getItem() instanceof Maroon) { darkness = true; }
            }

            // 弾生成（座標付きコンストラクタ）
            Vec3 look = player.getLookAngle();
            double offset = 0.5; // プレイヤーの目の前にずらす距離

            SmallBullet smallBullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), world);
            NormalBullet normalBullet = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), world);
            BigBullet bigBullet = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), world);
            AuraBullet auraBullet = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), world);

            shoot = false;

            boolean finalDarkness = darkness;

            player.getCapability(BulletColorCapability.INSTANCE).ifPresent(colorCaps -> {
                int type = colorCaps.getSelectedBulletType();

                player.getCapability(BulletPowerTypeCapability.INSTANCE).ifPresent(powerCaps -> {
                    String powerType = powerCaps.getBulletPowerType(type - 1);

                    player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {

                        int lightPower = statusCaps.getStatus(5);
                        int darkPower = statusCaps.getStatus(6);

                        player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
                            int mp = cap.getMagicalPower();
                            if (type == 1 && mp >= mpCost1) {
                                smallBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.25F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                                smallBullet.setDeltaMovement(look.scale(2.0));
                                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(colorCap -> {
                                    String hex = colorCap.getColor(0);
                                    int color = Integer.parseInt(hex.substring(1), 16);
                                    smallBullet.setColor(color);
                                });
                                smallBullet.setOwner(player);
                                smallBullet.powerType(powerType);
                                smallBullet.userStatus(lightPower, darkPower);
                                smallBullet.setTemperament(tem);
                                if (finalDarkness) smallBullet.bulletType("Rumia");
                                world.addFreshEntity(smallBullet);

                                player.level().playSound(null, player.blockPosition(), Touhou_World_Sounds.SHOTBULLET.get(), SoundSource.PLAYERS, 0.5F, 1.0F);
                                cap.setMagicalPower(mp - mpCost1);
                                ServerPlayer serverPlayer = ctx.get().getSender();
                                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new SyncMagicalPowerPacket(cap.getMagicalPower()));
                                shoot = true;
                            }

                            if (type == 2 && mp >= mpCost2) {
                                normalBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.5F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                                normalBullet.setDeltaMovement(look.scale(1.5));
                                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(colorCap -> {
                                    String hex = colorCap.getColor(1);
                                    int color = Integer.parseInt(hex.substring(1), 16);
                                    normalBullet.setColor(color);
                                });
                                normalBullet.setOwner(player);
                                normalBullet.powerType(powerType);
                                normalBullet.userStatus(lightPower, darkPower);
                                normalBullet.setTemperament(tem);
                                if (finalDarkness) normalBullet.bulletType("Rumia");
                                world.addFreshEntity(normalBullet);

                                player.level().playSound(null, player.blockPosition(), Touhou_World_Sounds.SHOTBULLET.get(), SoundSource.PLAYERS, 0.5F, 1.0F);
                                cap.setMagicalPower(mp - mpCost2);
                                ServerPlayer serverPlayer = ctx.get().getSender();
                                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new SyncMagicalPowerPacket(cap.getMagicalPower()));
                                shoot = true;
                            }

                            if (type == 3 && mp >= mpCost3) {
                                bigBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 1.0F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                                bigBullet.setDeltaMovement(look.scale(1.5));
                                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(colorCap -> {
                                    String hex = colorCap.getColor(2);
                                    int color = Integer.parseInt(hex.substring(1), 16);
                                    bigBullet.setColor(color);
                                });
                                bigBullet.setOwner(player);
                                bigBullet.powerType(powerType);
                                bigBullet.userStatus(lightPower, darkPower);
                                bigBullet.setTemperament(tem);
                                if (finalDarkness) bigBullet.bulletType("Rumia");
                                world.addFreshEntity(bigBullet);

                                player.level().playSound(null, player.blockPosition(), Touhou_World_Sounds.SHOTBULLET.get(), SoundSource.PLAYERS, 0.5F, 1.0F);
                                cap.setMagicalPower(mp - mpCost3);
                                ServerPlayer serverPlayer = ctx.get().getSender();
                                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new SyncMagicalPowerPacket(cap.getMagicalPower()));
                                shoot = true;
                            }

                            if (type == 4 && mp >= mpCost4) {
                                auraBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.5F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                                auraBullet.setDeltaMovement(look.scale(2.0));
                                player.getCapability(BulletColorCapability.INSTANCE).ifPresent(colorCap -> {
                                    String hex = colorCap.getColor(3);
                                    int color = Integer.parseInt(hex.substring(1), 16);
                                    auraBullet.setColor(color);
                                });
                                auraBullet.setOwner(player);
                                auraBullet.powerType(powerType);
                                auraBullet.userStatus(lightPower, darkPower);
                                auraBullet.setTemperament(tem);
                                if (finalDarkness) auraBullet.bulletType("Rumia");
                                world.addFreshEntity(auraBullet);

                                player.level().playSound(null, player.blockPosition(), Touhou_World_Sounds.SHOTBULLET.get(), SoundSource.PLAYERS, 0.5F, 1.0F);
                                cap.setMagicalPower(mp - mpCost4);
                                ServerPlayer serverPlayer = ctx.get().getSender();
                                NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new SyncMagicalPowerPacket(cap.getMagicalPower()));
                                shoot = true;
                            }

                            if (type == 5) {
                                NormalLaser laser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), world);
                                laser.setOwner(player);
                                laser.moveTo(
                                        player.getX() + look.x * offset,
                                        player.getEyeY(),
                                        player.getZ() + look.z * offset,
                                        player.getYRot(), // ← ここで反転
                                        player.getXRot()
                                );
                                //laser.setFixedDirection(look); // ★ここで固定
                                laser.setDeltaMovement(Vec3.ZERO);
                                laser.setColor(0x00FFFF);
                                world.addFreshEntity(laser);

                                // レーザーは直線的に進むので速度を設定
                                laser.setDeltaMovement(look.scale(0.1)); // レーザーは固定位置から伸びるなら速度0でもOK
                                laser.setColor(0x00FFFF); // シアン色のレーザー

                                world.addFreshEntity(laser);

                                player.level().playSound(
                                        null,
                                        player.blockPosition(),
                                        Touhou_World_Sounds.SHOTBULLET.get(),
                                        SoundSource.PLAYERS,
                                        0.5F,
                                        1.0F
                                );
                            }
                        });
                    });
                });
            });

            if (shoot) {
                player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                    String soul = capS.getSoul();
                    if ("None".equals(soul)) tem = "Mu";
                    if ("Rumia".equals(soul)) tem = "Getu";
                    if ("Cirno".equals(soul)) tem = "Sui";
                    if ("Reimu".equals(soul)) tem = "Niti";
                    player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capP -> {
                        if ("Rumia".equals(soul)) {
                            capP.setCompatibilityRumia(capP.getCompatibilityRumia() + 0.15F);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) player),
                                    new SyncCompatibilityRumiaToClientPacket(capP.getCompatibilityRumia() + 0.15F));
                        }
                        if ("Cirno".equals(soul)) {
                            capP.setCompatibilityCirno(capP.getCompatibilityCirno() + 0.15F);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) player),
                                    new SyncCompatibilityCirnoToClientPacket(capP.getCompatibilityCirno() + 0.15F));
                        }
                    });
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
