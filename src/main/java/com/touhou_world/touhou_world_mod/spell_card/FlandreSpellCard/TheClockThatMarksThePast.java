package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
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
public class TheClockThatMarksThePast {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_special_laser = Integer.parseInt(SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").color, 16);
    private static final String temperament_special_laser = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").temperament;
    private static final String power_special_laser = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("special_laser").power;

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").temperament;
    private static final String power_small_bullet = SpellcardData.THE_CLOCK_THAT_MARKS_THE_PAST.bullet("small_bullet").power;

    public static void theClockThatMarksThePast(LivingEntity user, int lightPower, int darkPower) {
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
            double x = 10;
            double y = 0;
            double z = 10;

            Vec3 offset = new Vec3(x, y, z)
                    .yRot((float) Math.toRadians(-user.getYRot()));
            Vec3 origin = user.position()
                    .add(0, 0.5, 0)
                    .add(offset);
            Vec3 rotatedDir = new Vec3(x, y, z)
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();

            double dx = rotatedDir.x;
            double dy = rotatedDir.y;
            double dz = rotatedDir.z;

            float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float pitch = (float) Math.toDegrees(
                    -Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))
            );

            for (int i = 0; i < 4; i++) {
                float newYaw = yaw + (90.0F * i);
                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser.moveTo(origin.x, origin.y, origin.z, newYaw, pitch);
                laser.setNewRotation(-90.0F, 20);
                laser.setLiveTime(100);
                laser.setColor(color_special_laser);
                laser.setTemperament(temperament_special_laser);
                laser.powerType(power_special_laser);
                laser.userStatus(lightPower, darkPower);
                laser.setOwner(user);
                user.level().addFreshEntity(laser);
            }
            x = -10;
            y = 0;
            z = 10;

            offset = new Vec3(x, y, z)
                    .yRot((float) Math.toRadians(-user.getYRot()));
            origin = user.position()
                    .add(0, 0.5, 0)
                    .add(offset);
            rotatedDir = new Vec3(x, y, z)
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()))
                    .normalize();

            dx = rotatedDir.x;
            dy = rotatedDir.y;
            dz = rotatedDir.z;

            yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            pitch = (float) Math.toDegrees(
                    -Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))
            );

            for (int i = 0; i < 4; i++) {
                float newYaw = yaw + (90.0F * i);
                SpecialLaser laser = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser.moveTo(origin.x, origin.y, origin.z, newYaw, pitch);
                laser.setNewRotation(90.0F, 20);
                laser.setLiveTime(100);
                laser.setColor(color_special_laser);
                laser.setTemperament(temperament_special_laser);
                laser.powerType(power_special_laser);
                laser.userStatus(lightPower, darkPower);
                laser.setOwner(user);
                user.level().addFreshEntity(laser);
            }
            partCount.put(id, 2);
        }
        if (pc == 2) {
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

                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.3));
                bullet.setColor(color_small_bullet);
                bullet.setTemperament(temperament_small_bullet);
                bullet.powerType(power_small_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
            }
            cooldown.put(id, 5);
            if (co <= 10) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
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
