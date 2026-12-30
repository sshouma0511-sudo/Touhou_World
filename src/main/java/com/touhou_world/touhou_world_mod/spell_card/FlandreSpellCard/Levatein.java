package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SpecialLaser;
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
public class Levatein {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_special_laser = Integer.parseInt(SpellcardData.LEVATEIN.bullet("special_laser").color, 16);
    private static final String temperament_special_laser = SpellcardData.LEVATEIN.bullet("special_laser").temperament;
    private static final String power_special_laser = SpellcardData.LEVATEIN.bullet("special_laser").power;

    private static final int color_rice_bullet = Integer.parseInt(SpellcardData.LEVATEIN.bullet("rice_bullet").color, 16);
    private static final String temperament_rice_bullet = SpellcardData.LEVATEIN.bullet("rice_bullet").temperament;
    private static final String power_rice_bullet = SpellcardData.LEVATEIN.bullet("rice_bullet").power;

    public static void levatein(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        if (cd > 0) return;
        
        if (pc == 1) {
            double y = 0;
            double x = Math.cos(Math.PI / 20 * (co + 20));
            double z = Math.sin(Math.PI / 20 * (co + 20));

            Vec3 dir = new Vec3(x, y, z);
            Vec3 rotatedDir = dir
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();
            Vec3 origin = new Vec3(user.getX(), user.getY() + 0.5, user.getZ());

            for (int m = 1; m <= 5; m++) {
                Vec3 moveDir = rotatedDir
                        .yRot((float) Math.toRadians(-90));
                Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());

                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(moveDir.scale(0.3));
                bullet.setColor(color_rice_bullet);
                bullet.setTemperament(temperament_rice_bullet);
                bullet.powerType(power_rice_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);

                user.level().addFreshEntity(bullet);
            }

            double dx = rotatedDir.x;
            double dy = rotatedDir.y;
            double dz = rotatedDir.z;

            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

            SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
            laser.setLiveTime(5);
            laser.setLength(20F);
            laser.setColor(color_special_laser);
            laser.setTemperament(temperament_special_laser);
            laser.powerType(power_special_laser);
            laser.userStatus(lightPower, darkPower);
            laser.setOwner(user);
            user.level().addFreshEntity(laser);
            if (co < 30) {
                count.put(id, co+1);
            } else {
                count.put(id, 0);
                cooldown.put(id, 20);
                partCount.put(id, 2);
            }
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
            double y = 0;
            double x = Math.cos(Math.PI / 2);
            double z = Math.sin(Math.PI / 2);

            Vec3 dir = new Vec3(x, y, z);
            Vec3 rotatedDir = dir
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();
            Vec3 origin = new Vec3(user.getX(), user.getY() + 0.5, user.getZ());
            if (co >= 19) {
                for (int m = 1; m <= 5; m++) {
                    Vec3 moveDir = rotatedDir
                            .yRot((float) Math.toRadians(90));
                    Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                    RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());

                    bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(moveDir.scale(0.3));
                    bullet.setColor(color_rice_bullet);
                    bullet.setTemperament(temperament_rice_bullet);
                    bullet.powerType(power_rice_bullet);
                    bullet.userStatus(lightPower, darkPower);
                    bullet.setOwner(user);

                    user.level().addFreshEntity(bullet);
                }
            }

            double dx = rotatedDir.x;
            double dy = rotatedDir.y;
            double dz = rotatedDir.z;

            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

            SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
            laser.setLiveTime(5);
            laser.setLength(20F);
            laser.setColor(color_special_laser);
            laser.setTemperament(temperament_special_laser);
            laser.powerType(power_special_laser);
            laser.userStatus(lightPower, darkPower);
            laser.setOwner(user);
            user.level().addFreshEntity(laser);
            if (co < 40) {
                count.put(id, co+1);
            } else {
                count.put(id, 0);
                cooldown.put(id, 10);
                partCount.put(id, 3);
            }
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
        if (pc == 3) {
            double y = 0;
            double x = Math.cos(Math.PI / 2);
            double z = Math.sin(Math.PI / 2);

            Vec3 dir = new Vec3(x, y, z);
            Vec3 rotatedDir = dir
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();
            Vec3 origin = new Vec3(user.getX(), user.getY() + 0.5, user.getZ());
            if (co >= 19) {
                for (int m = 1; m <= 5; m++) {
                    Vec3 moveDir = rotatedDir
                            .yRot((float) Math.toRadians(-90));
                    Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                    RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());

                    bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
                    bullet.setDeltaMovement(moveDir.scale(0.3));
                    bullet.setColor(color_rice_bullet);
                    bullet.setTemperament(temperament_rice_bullet);
                    bullet.powerType(power_rice_bullet);
                    bullet.userStatus(lightPower, darkPower);
                    bullet.setOwner(user);

                    user.level().addFreshEntity(bullet);
                }
            }

            double dx = rotatedDir.x;
            double dy = rotatedDir.y;
            double dz = rotatedDir.z;

            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

            SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
            laser.setLiveTime(5);
            laser.setLength(20F);
            laser.setColor(color_special_laser);
            laser.setTemperament(temperament_special_laser);
            laser.powerType(power_special_laser);
            laser.userStatus(lightPower, darkPower);
            laser.setOwner(user);
            user.level().addFreshEntity(laser);
            if (co < 40) {
                count.put(id, co+1);
            } else {
                count.put(id, 0);
                cooldown.put(id, 5);
                partCount.put(id, 4);
            }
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
        if (pc == 4) {
            double y = 0;
            double x = Math.cos(Math.PI / 20 * (-co));
            double z = Math.sin(Math.PI / 20 * (-co));

            Vec3 dir = new Vec3(x, y, z);
            Vec3 rotatedDir = dir
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();
            Vec3 origin = new Vec3(user.getX(), user.getY() + 0.5, user.getZ());

            for (int m = 1; m <= 5; m++) {
                Vec3 moveDir = rotatedDir
                        .yRot((float) Math.toRadians(90));
                Vec3 spawnPos = origin.add(rotatedDir.scale(2 * m));
                RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());

                bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(moveDir.scale(0.3));
                bullet.setColor(color_rice_bullet);
                bullet.setTemperament(temperament_rice_bullet);
                bullet.powerType(power_rice_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);

                user.level().addFreshEntity(bullet);
            }

            double dx = rotatedDir.x;
            double dy = rotatedDir.y;
            double dz = rotatedDir.z;

            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float pitch = (float) Math.toDegrees(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

            SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser.moveTo(origin.x, origin.y, origin.z, yaw, pitch);
            laser.setLiveTime(5);
            laser.setLength(20F);
            laser.setColor(color_special_laser);
            laser.setTemperament(temperament_special_laser);
            laser.powerType(power_special_laser);
            laser.userStatus(lightPower, darkPower);
            laser.setOwner(user);
            user.level().addFreshEntity(laser);
            if (co < 30) {
                count.put(id, co+1);
            } else {
                count.put(id, 0);
                cooldown.put(id, 20);
                partCount.put(id, 1);
            }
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
