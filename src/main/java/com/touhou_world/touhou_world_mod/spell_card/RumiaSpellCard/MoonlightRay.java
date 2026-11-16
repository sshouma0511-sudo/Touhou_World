package com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalLaser;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class MoonlightRay {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> cooldownL = new HashMap<>();

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").temperament;
    private static final String power_cyan_bullet = SpellcardData.MOONLIGHT_RAY.bullet("cyan_bullet").power;

    private static final int color_cyan_laser = Integer.parseInt(SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").color, 16);
    private static final String temperament_cyan_laser = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").temperament;
    private static final String power_cyan_laser = SpellcardData.MOONLIGHT_RAY.bullet("cyan_laser").power;

    public static void moonlightRay(LivingEntity user) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        cooldownL.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);
        if (cd != null && cd > 0) return;

        user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
            int lightPower = statusCaps.getStatus(5);
            int darkPower = statusCaps.getStatus(6);
            // --- 弾幕発射 ---
            int n = 64;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            for (int i = 0; i < n; i++) {
                double y = 1 - (i / (double) (n - 1)) * 2;
                double radius = Math.sqrt(1 - y * y);
                double theta = goldenAngle * i;

                double x = Math.cos(theta) * radius;
                double z = Math.sin(theta) * radius;

                Vec3 dir = new Vec3(x, y, z);

                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                SmallBullet bullet = new SmallBullet(
                        Touhou_World_Entities.SMALL_BULLET.get(),
                        world
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.5));
                bullet.setColor(color_cyan_bullet);
                bullet.setTemperament(temperament_cyan_bullet);
                bullet.powerType(power_cyan_bullet);
                bullet.bulletType("Rumia");
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);

                world.addFreshEntity(bullet);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        });
        cooldown.put(id, 20); // 1秒に1回

        shootLasers(user);
    }
    private static void shootLasers(LivingEntity user) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        Integer cdL = cooldownL.get(id);
        if (cdL != null && cdL > 0) return;

        float baseYaw = user.getYRot();
        float pitch = user.getXRot();

        user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
            int lightPower = statusCaps.getStatus(5);
            int darkPower = statusCaps.getStatus(6);
            // 左レーザー
            NormalLaser leftLaser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), world);
            leftLaser.setOwner(user);
            leftLaser.moveTo(user.getX(), user.getEyeY(), user.getZ(), baseYaw - 30.0F, pitch);
            leftLaser.setRotation(-20.0F, 60);
            leftLaser.setColor(color_cyan_laser);
            leftLaser.setTemperament(temperament_cyan_laser);
            leftLaser.powerType(power_cyan_laser);
            leftLaser.userStatus(lightPower, darkPower);
            world.addFreshEntity(leftLaser);

            // 右レーザー
            NormalLaser rightLaser = new NormalLaser(Touhou_World_Entities.NORMAL_LASER.get(), world);
            rightLaser.setOwner(user);
            rightLaser.moveTo(user.getX(), user.getEyeY(), user.getZ(), baseYaw + 30.0F, pitch);
            rightLaser.setRotation(20.0F, 60);
            rightLaser.setColor(color_cyan_laser);
            rightLaser.setTemperament(temperament_cyan_laser);
            rightLaser.powerType(power_cyan_laser);
            rightLaser.userStatus(lightPower, darkPower);
            world.addFreshEntity(rightLaser);
        });

        cooldownL.put(id, 80); // 4秒
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown.replaceAll((uuid, value) -> Math.max(0, value - 1));
        cooldownL.replaceAll((uuid, value) -> Math.max(0, value - 1));
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown.remove(id);
        cooldownL.remove(id);
    }
}
