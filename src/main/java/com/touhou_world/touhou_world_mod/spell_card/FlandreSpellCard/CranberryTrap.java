package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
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

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class CranberryTrap {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static int lightPowerS;
    private static int darkPowerS;

    private static final int color_purple_bullet = Integer.parseInt(SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").color, 16);
    private static final String temperament_purple_bullet = SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").temperament;
    private static final String power_purple_bullet = SpellcardData.CRANBERRY_TRAP.bullet("purple_bullet").power;

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").temperament;
    private static final String power_blue_bullet = SpellcardData.CRANBERRY_TRAP.bullet("blue_bullet").power;
    
    public static void cranberryTrap(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;
        lightPowerS = lightPower;
        darkPowerS = darkPower;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        if (cd > 0) return;
        
        if (pc == 1) {
            Vec3 targetPos = new Vec3(user.getX(), user.getEyeY(), user.getZ());
            //1
            double x1 = 5;
            double y1 = 5;
            double z1 = 5 - co;

            Vec3 offset1 = new Vec3(x1, y1, z1);
            Vec3 rotatedOffset1 = offset1
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos1 = new Vec3(user.getX() + rotatedOffset1.x, user.getEyeY() + rotatedOffset1.y, user.getZ() + rotatedOffset1.z);
            Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

            setBullet(spawnPos1, direction1, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //2
            double x2 = -5;
            double y2 = -5;
            double z2 = -5 + co;

            Vec3 offset2 = new Vec3(x2, y2, z2);
            Vec3 rotatedOffset2 = offset2
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos2 = new Vec3(user.getX() + rotatedOffset2.x, user.getEyeY() + rotatedOffset2.y, user.getZ() + rotatedOffset2.z);
            Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

            setBullet(spawnPos2, direction2, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);

            if (co < 11) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                partCount.put(id, 2);
            }
            cooldown.put(id, 2);
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            return;
        }
        if (pc == 2) {
            Vec3 targetPos = new Vec3(user.getX(), user.getEyeY(), user.getZ());
            //1
            double x1 = 5 - co;
            double y1 = 5;
            double z1 = -5;

            Vec3 offset1 = new Vec3(x1, y1, z1);
            Vec3 rotatedOffset1 = offset1
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos1 = new Vec3(user.getX() + rotatedOffset1.x, user.getEyeY() + rotatedOffset1.y, user.getZ() + rotatedOffset1.z);
            Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

            setBullet(spawnPos1, direction1, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //2
            double x2 = -5 + co;
            double y2 = -5;
            double z2 = 5;

            Vec3 offset2 = new Vec3(x2, y2, z2);
            Vec3 rotatedOffset2 = offset2
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos2 = new Vec3(user.getX() + rotatedOffset2.x, user.getEyeY() + rotatedOffset2.y, user.getZ() + rotatedOffset2.z);
            Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

            setBullet(spawnPos2, direction2, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);

            if (co < 11) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                partCount.put(id, 3);
            }
            cooldown.put(id, 2);
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
        if (pc == 3) {
            Vec3 targetPos = new Vec3(user.getX(), user.getEyeY(), user.getZ());
            //1
            double x1 = -5;
            double y1 = 5;
            double z1 = -5 + co;

            Vec3 offset1 = new Vec3(x1, y1, z1);
            Vec3 rotatedOffset1 = offset1
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos1 = new Vec3(user.getX() + rotatedOffset1.x, user.getEyeY() + rotatedOffset1.y, user.getZ() + rotatedOffset1.z);
            Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

            setBullet(spawnPos1, direction1, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //2
            double x2 = 5;
            double y2 = -5;
            double z2 = 5 - co;

            Vec3 offset2 = new Vec3(x2, y2, z2);
            Vec3 rotatedOffset2 = offset2
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos2 = new Vec3(user.getX() + rotatedOffset2.x, user.getEyeY() + rotatedOffset2.y, user.getZ() + rotatedOffset2.z);
            Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

            setBullet(spawnPos2, direction2, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //3
            double x3 = 5;
            double y3 = -5;
            double z3 = -5 + co;

            Vec3 offset3 = new Vec3(x3, y3, z3);
            Vec3 rotatedOffset3 = offset3
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos3 = new Vec3(user.getX() + rotatedOffset3.x, user.getEyeY() + rotatedOffset3.y, user.getZ() + rotatedOffset3.z);
            Vec3 direction3 = targetPos.subtract(spawnPos3).normalize();

            setBullet(spawnPos3, direction3, color_blue_bullet, temperament_blue_bullet, power_blue_bullet, 0.2, user);
            //4
            double x4 = -5;
            double y4 = 5;
            double z4 = 5 - co;

            Vec3 offset4 = new Vec3(x4, y4, z4);
            Vec3 rotatedOffset4 = offset4
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos4 = new Vec3(user.getX() + rotatedOffset4.x, user.getEyeY() + rotatedOffset4.y, user.getZ() + rotatedOffset4.z);
            Vec3 direction4 = targetPos.subtract(spawnPos4).normalize();

            setBullet(spawnPos4, direction4, color_blue_bullet, temperament_blue_bullet, power_blue_bullet, 0.2, user);

            if (co < 11) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                partCount.put(id, 4);
            }
            cooldown.put(id, 2);
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
        if (pc == 4) {
            Vec3 targetPos = new Vec3(user.getX(), user.getEyeY(), user.getZ());
            //1
            double x1 = -5 + co;
            double y1 = 5;
            double z1 = 5;

            Vec3 offset1 = new Vec3(x1, y1, z1);
            Vec3 rotatedOffset1 = offset1
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos1 = new Vec3(user.getX() + rotatedOffset1.x, user.getEyeY() + rotatedOffset1.y, user.getZ() + rotatedOffset1.z);
            Vec3 direction1 = targetPos.subtract(spawnPos1).normalize();

            setBullet(spawnPos1, direction1, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //2
            double x2 = 5 - co;
            double y2 = -5;
            double z2 = -5;

            Vec3 offset2 = new Vec3(x2, y2, z2);
            Vec3 rotatedOffset2 = offset2
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos2 = new Vec3(user.getX() + rotatedOffset2.x, user.getEyeY() + rotatedOffset2.y, user.getZ() + rotatedOffset2.z);
            Vec3 direction2 = targetPos.subtract(spawnPos2).normalize();

            setBullet(spawnPos2, direction2, color_purple_bullet, temperament_purple_bullet, power_purple_bullet, 0.1, user);
            //3
            double x3 = 5 - co;
            double y3 = -5;
            double z3 = 5;

            Vec3 offset3 = new Vec3(x3, y3, z3);
            Vec3 rotatedOffset3 = offset3
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos3 = new Vec3(user.getX() + rotatedOffset3.x, user.getEyeY() + rotatedOffset3.y, user.getZ() + rotatedOffset3.z);
            Vec3 direction3 = targetPos.subtract(spawnPos3).normalize();

            setBullet(spawnPos3, direction3, color_blue_bullet, temperament_blue_bullet, power_blue_bullet, 0.2, user);
            //4
            double x4 = -5 + co;
            double y4 = 5;
            double z4 = -5;

            Vec3 offset4 = new Vec3(x4, y4, z4);
            Vec3 rotatedOffset4 = offset4
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 spawnPos4 = new Vec3(user.getX() + rotatedOffset4.x, user.getEyeY() + rotatedOffset4.y, user.getZ() + rotatedOffset4.z);
            Vec3 direction4 = targetPos.subtract(spawnPos4).normalize();

            setBullet(spawnPos4, direction4, color_blue_bullet, temperament_blue_bullet, power_blue_bullet, 0.2, user);

            if (co < 11) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                partCount.put(id, 1);
            }
            cooldown.put(id, 2);
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
    }
    private static void setBullet(Vec3 spawnPos, Vec3 direction, int color, String temperament, String powerType, double speed, LivingEntity user) {
        AuraBullet bullet2 = new AuraBullet(
                Touhou_World_Entities.AURA_BULLET.get(),
                user.level()
        );
        bullet2.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
        bullet2.setDeltaMovement(direction.scale(speed));
        bullet2.setColor(color);
        bullet2.setTemperament(temperament);
        bullet2.powerType(powerType);
        bullet2.userStatus(lightPowerS, darkPowerS);
        bullet2.setOwner(user);
        user.level().addFreshEntity(bullet2);
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown.replaceAll((uuid, value) -> Math.max(0, value - 1));
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown.remove(id);
        count.remove(id);
        partCount.remove(id);
    }
}
