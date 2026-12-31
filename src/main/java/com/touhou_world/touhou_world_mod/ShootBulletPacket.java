package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.*;
import com.touhou_world.touhou_world_mod.item.character.Rumia.Maroon;
import com.touhou_world.touhou_world_mod.network.Compatibility.*;
import com.touhou_world.touhou_world_mod.network.SyncMagicalPowerPacket;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class ShootBulletPacket {
    public static int mpCost1 = 5;
    public static int mpCost2 = 10;
    public static int mpCost3 = 13;
    public static int mpCost4 = 8;

    public static boolean shoot = false;

    public int select = 1;

    public int color1 = 0;
    public int color2 = 0;
    public int color3 = 0;
    public int color4 = 0;

    public String power1 = "";
    public String power2 = "";
    public String power3 = "";
    public String power4 = "";

    private static String tem = "";
    // 空のコンストラクタ必須
    public ShootBulletPacket(int select, int color1, int color2, int color3, int color4, String power1, String power2, String power3, String power4, String tem) {
        this.select = select;

        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;

        this.power1 = power1;
        this.power2 = power2;
        this.power3 = power3;
        this.power4 = power4;

        this.tem = tem;
    }

    public static void encode(ShootBulletPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.select);
        buf.writeInt(msg.color1);
        buf.writeInt(msg.color2);
        buf.writeInt(msg.color3);
        buf.writeInt(msg.color4);
        buf.writeUtf(msg.power1);
        buf.writeUtf(msg.power2);
        buf.writeUtf(msg.power3);
        buf.writeUtf(msg.power4);
        buf.writeUtf(msg.tem);
    }

    public static ShootBulletPacket decode(FriendlyByteBuf buf) {
        return new ShootBulletPacket(
                buf.readInt(),
                buf.readInt(),
                buf.readInt(),
                buf.readInt(),
                buf.readInt(),
                buf.readUtf(),
                buf.readUtf(),
                buf.readUtf(),
                buf.readUtf(),
                buf.readUtf()
        );
    }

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

            player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {

                int lightPower = statusCaps.getStatus(5);
                int darkPower = statusCaps.getStatus(6);

                player.getCapability(MagicalPowerCapability.INSTANCE).ifPresent(cap -> {
                    int mp = cap.getMagicalPower();
                    if (msg.select == 1 && mp >= mpCost1) {
                        smallBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.25F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                        smallBullet.setDeltaMovement(look.scale(2.0));
                        smallBullet.setColor(msg.color1);
                        smallBullet.setOwner(player);
                        smallBullet.powerType(msg.power1);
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

                    if (msg.select == 2 && mp >= mpCost2) {
                        normalBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.5F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                        normalBullet.setDeltaMovement(look.scale(1.5));
                        normalBullet.setColor(msg.color2);
                        normalBullet.setOwner(player);
                        normalBullet.powerType(msg.power2);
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

                    if (msg.select == 3 && mp >= mpCost3) {
                        bigBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 1.0F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                        bigBullet.setDeltaMovement(look.scale(1.5));
                        bigBullet.setColor(msg.color3);
                        bigBullet.setOwner(player);
                        bigBullet.powerType(msg.power3);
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

                    if (msg.select == 4 && mp >= mpCost4) {
                        auraBullet.moveTo(player.getX() + look.x * offset, player.getEyeY() - 0.5F, player.getZ() + look.z * offset, player.getYRot(), player.getXRot());
                        auraBullet.setDeltaMovement(look.scale(2.0));
                        auraBullet.setColor(msg.color4);
                        auraBullet.setOwner(player);
                        auraBullet.powerType(msg.power4);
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

                    if (msg.select == 5) {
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

            if (shoot) {
                float upCom = 0.15F;
                player.getCapability(SpellPointCapability.INSTANCE).ifPresent(capS -> {
                    String soul = capS.getSoul();
                    player.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(capP -> {
                        if ("Reimu".equals(soul)) {
                            capP.setCompatibilityReimu(capP.getCompatibilityReimu() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityReimuToClientPacket(capP.getCompatibilityReimu() + upCom));
                        }
                        if ("Marisa".equals(soul)) {
                            capP.setCompatibilityMarisa(capP.getCompatibilityMarisa() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityMarisaToClientPacket(capP.getCompatibilityMarisa() + upCom));
                        }
                        if ("Rumia".equals(soul)) {
                            capP.setCompatibilityRumia(capP.getCompatibilityRumia() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityRumiaToClientPacket(capP.getCompatibilityRumia() + upCom));
                        }
                        if ("Cirno".equals(soul)) {
                            capP.setCompatibilityCirno(capP.getCompatibilityCirno() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityCirnoToClientPacket(capP.getCompatibilityCirno() + upCom));
                        }
                        if ("Meirin".equals(soul)) {
                            capP.setCompatibilityMeirin(capP.getCompatibilityMeirin() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityMeirinToClientPacket(capP.getCompatibilityMeirin() + upCom));
                        }
                        if ("Patchouli".equals(soul)) {
                            capP.setCompatibilityPatchouli(capP.getCompatibilityPatchouli() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityPatchouliToClientPacket(capP.getCompatibilityPatchouli() + upCom));
                        }
                        if ("Sakuya".equals(soul)) {
                            capP.setCompatibilitySakuya(capP.getCompatibilitySakuya() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilitySakuyaToClientPacket(capP.getCompatibilitySakuya() + upCom));
                        }
                        if ("Remilia".equals(soul)) {
                            capP.setCompatibilityRemilia(capP.getCompatibilityRemilia() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityRemiliaToClientPacket(capP.getCompatibilityRemilia() + upCom));
                        }
                        if ("Flandre".equals(soul)) {
                            capP.setCompatibilityFlandre(capP.getCompatibilityFlandre() + upCom);
                            NetworkHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> player),
                                    new SyncCompatibilityFlandreToClientPacket(capP.getCompatibilityFlandre() + upCom));
                        }
                    });
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
