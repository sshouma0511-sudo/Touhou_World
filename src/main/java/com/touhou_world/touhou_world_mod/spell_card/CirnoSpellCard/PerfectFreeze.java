package com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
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
public class PerfectFreeze {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> cooldown2 = new HashMap<>();
    private static final Map<UUID, Integer> bulletCount = new HashMap<>();

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").temperament;
    private static final String power_blue_bullet = SpellcardData.PERFECT_FREEZE.bullet("blue_bullet").power;

    private static final int color_red_bullet = Integer.parseInt(SpellcardData.PERFECT_FREEZE.bullet("red_bullet").color, 16);
    private static final String temperament_red_bullet = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").temperament;
    private static final String power_red_bullet = SpellcardData.PERFECT_FREEZE.bullet("red_bullet").power;

    private static final int color_green_bullet = Integer.parseInt(SpellcardData.PERFECT_FREEZE.bullet("green_bullet").color, 16);
    private static final String temperament_green_bullet = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").temperament;
    private static final String power_green_bullet = SpellcardData.PERFECT_FREEZE.bullet("green_bullet").power;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.PERFECT_FREEZE.bullet("yellow_bullet").power;

    private static final int color_orange_bullet = Integer.parseInt(SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").color, 16);
    private static final String temperament_orange_bullet = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").temperament;
    private static final String power_orange_bullet = SpellcardData.PERFECT_FREEZE.bullet("orange_bullet").power;

    public static void perfectFreeze(LivingEntity user) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        bulletCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer cd2 = cooldown2.get(id);
        Integer bc = bulletCount.get(id);
        if (cd2 != null && cd2 > 0) return;

        if (cd <= 0 && bc < 30) {
            float ramRotX = (float)(Math.random() * 45.0);
            float ramRotY = (float)(Math.random() * 45.0);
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
                        .yRot((float) Math.toRadians(-user.getYRot() + ramRotX))
                        .xRot((float) Math.toRadians(-user.getXRot() + ramRotY));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
                    int lightPower = statusCaps.getStatus(5);
                    int darkPower = statusCaps.getStatus(6);
                    bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(1.0));
                    int color;
                    color = color_blue_bullet; //Blue
                    bullet.powerType(power_blue_bullet);
                    bullet.setTemperament(temperament_blue_bullet);
                    if (bc % 2 == 0) {
                        color = color_red_bullet; //Red
                        bullet.powerType(power_red_bullet);
                        bullet.setTemperament(temperament_red_bullet);
                    }
                    if (bc % 3 == 0) {
                        color = color_green_bullet; //Green
                        bullet.powerType(power_green_bullet);
                        bullet.setTemperament(temperament_green_bullet);
                    }
                    if (bc % 4 == 0) {
                        color = color_yellow_bullet; //Yellow
                        bullet.powerType(power_yellow_bullet);
                        bullet.setTemperament(temperament_yellow_bullet);
                    }
                    if (bc % 5 == 0) {
                        color = color_orange_bullet; //Orange
                        bullet.powerType(power_orange_bullet);
                        bullet.setTemperament(temperament_orange_bullet);
                    }
                    bullet.setColor(color);
                    //bullet.takeDamagePlayer(false);
                    bullet.userStatus(lightPower, darkPower);
                    bullet.setOwner(user);
                    float ramRotM2 = (float) (Math.random() * 360.0);
                    bullet.moveStopMove((35 - bc) * 2, 20, 0xDBDEE0, 100, 0.5F, ramRotM2);
                    user.level().addFreshEntity(bullet);
                });
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );

            cooldown.replaceAll((uuid, value) -> 2);
            bulletCount.replaceAll((uuid, value) -> bc + 1);;
        }
        if (bc >= 30) {
            cooldown2.replaceAll((uuid, value) -> 100);
            bulletCount.replaceAll((uuid, value) -> 1);;
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown.replaceAll((uuid, value) -> Math.max(0, value - 1));
        cooldown2.replaceAll((uuid, value) -> Math.max(0, value - 1));
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown.remove(id);
        cooldown2.remove(id);
        bulletCount.remove(id);
    }
}
