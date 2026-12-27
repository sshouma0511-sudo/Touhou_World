package com.touhou_world.touhou_world_mod.spell_card.RemiliaSpellCard;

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
public class StarOfDavid {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.STAR_OF_DAVID.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.STAR_OF_DAVID.bullet("small_bullet").temperament;
    private static final String power_small_bullet = SpellcardData.STAR_OF_DAVID.bullet("small_bullet").power;

    private static final int color_special_laser = Integer.parseInt(SpellcardData.STAR_OF_DAVID.bullet("special_laser").color, 16);
    private static final String temperament_special_laser = SpellcardData.STAR_OF_DAVID.bullet("special_laser").temperament;
    private static final String power_special_laser = SpellcardData.STAR_OF_DAVID.bullet("special_laser").power;

    public static void starOfDavid(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);

        if (cd > 0) return;
        
        double goldenAngle = Math.PI * (3 - Math.sqrt(5));

        for (int i = 0; i < 256; i++) {
            double y = 1 - (i / (double)(256 - 1)) * 2;
            double radius = Math.sqrt(1 - y * y);
            double theta = goldenAngle * i;

            double x = Math.cos(theta) * radius;
            double z = Math.sin(theta) * radius;

            Vec3 dir = new Vec3(x, y, z);

            Vec3 rotatedDir = dir
                    .yRot((float)Math.toRadians(-user.getYRot()))
                    .xRot((float)Math.toRadians(-user.getXRot()));

            SmallBullet bullet = new SmallBullet(
                    Touhou_World_Entities.SMALL_BULLET.get(),
                    user.level()
            );

            bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(1.0));
            bullet.setColor(color_small_bullet);
            bullet.setTemperament(temperament_small_bullet);
            bullet.powerType(power_small_bullet);
            bullet.userStatus(lightPower, darkPower);
            bullet.setOwner(user);
            user.level().addFreshEntity(bullet);
        }
        for (int n = 0; n < 16; n++) {
            float baseYaw = user.getYRot() + (float) 180 /8*n;

            SpecialLaser laser1 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser1.setOwner(user);
            laser1.moveTo(user.getX(), user.getEyeY(), user.getZ(), baseYaw, 30);
            laser1.setLength(10);
            laser1.setColor(color_special_laser);
            laser1.setTemperament(temperament_special_laser);
            laser1.powerType(power_special_laser);
            laser1.userStatus(lightPower, darkPower);
            user.level().addFreshEntity(laser1);

            SpecialLaser laser2 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
            laser2.setOwner(user);
            laser2.moveTo(user.getX(), user.getEyeY(), user.getZ(), baseYaw, -30);
            laser2.setLength(10);
            laser2.setColor(color_special_laser);
            laser2.setTemperament(temperament_special_laser);
            laser2.powerType(power_special_laser);
            laser2.userStatus(lightPower, darkPower);
            user.level().addFreshEntity(laser2);

            if (n%2 == 0) {
                SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser3.setOwner(user);
                laser3.moveTo(user.getX() + 5*Math.cos(n), user.getEyeY() + 5*Math.sin(30) , user.getZ() + 5*Math.sin(n), baseYaw+30, 30);
                laser3.setLength(5);
                laser3.setColor(color_special_laser);
                laser3.setTemperament(temperament_special_laser);
                laser3.powerType(power_special_laser);
                laser3.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser3);
                SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser4.setOwner(user);
                laser4.moveTo(user.getX() + 5*Math.cos(n), user.getEyeY() - 5*Math.sin(30) , user.getZ() + 5*Math.sin(n), baseYaw+30, -30);
                laser4.setLength(5);
                laser4.setColor(color_special_laser);
                laser4.setTemperament(temperament_special_laser);
                laser4.powerType(power_special_laser);
                laser4.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser4);
            }else {
                SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser3.setOwner(user);
                laser3.moveTo(user.getX() + 5*Math.cos(n), user.getEyeY() + 5*Math.sin(30) , user.getZ() + 5*Math.sin(n), baseYaw-30, 30);
                laser3.setLength(5);
                laser3.setColor(color_special_laser);
                laser3.setTemperament(temperament_special_laser);
                laser3.powerType(power_special_laser);
                laser3.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser3);
                SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser4.setOwner(user);
                laser4.moveTo(user.getX() + 5*Math.cos(n), user.getEyeY() - 5*Math.sin(30) , user.getZ() + 5*Math.sin(n), baseYaw-30, -30);
                laser4.setLength(5);
                laser4.setColor(color_special_laser);
                laser4.setTemperament(temperament_special_laser);
                laser4.powerType(power_special_laser);
                laser4.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser4);
            }
            if (n%2 == 0) {
                SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser3.setOwner(user);
                laser3.moveTo(user.getX() + 10*Math.cos(n), user.getEyeY() + 10*Math.sin(30) , user.getZ() + 10*Math.sin(n), baseYaw+30, 30);
                laser3.setLength(20);
                laser3.setColor(color_special_laser);
                laser3.setTemperament(temperament_special_laser);
                laser3.powerType(power_special_laser);
                laser3.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser3);
                SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser4.setOwner(user);
                laser4.moveTo(user.getX() + 10*Math.cos(n), user.getEyeY() - 10*Math.sin(30) , user.getZ() + 10*Math.sin(n), baseYaw+30, -30);
                laser4.setLength(20);
                laser4.setColor(color_special_laser);
                laser4.setTemperament(temperament_special_laser);
                laser4.powerType(power_special_laser);
                laser4.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser4);
            }else {
                SpecialLaser laser3 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser3.setOwner(user);
                laser3.moveTo(user.getX() + 10*Math.cos(n), user.getEyeY() + 5*Math.sin(30) , user.getZ() + 5*Math.sin(n), baseYaw-30, 30);
                laser3.setLength(20);
                laser3.setColor(color_special_laser);
                laser3.setTemperament(temperament_special_laser);
                laser3.powerType(power_special_laser);
                laser3.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser3);
                SpecialLaser laser4 = new SpecialLaser(Touhou_World_Entities.SPECIAL_LASER.get(), user.level());
                laser4.setOwner(user);
                laser4.moveTo(user.getX() + 10*Math.cos(n), user.getEyeY() - 10*Math.sin(30) , user.getZ() + 10*Math.sin(n), baseYaw-30, -30);
                laser4.setLength(20);
                laser4.setColor(color_special_laser);
                laser4.setTemperament(temperament_special_laser);
                laser4.powerType(power_special_laser);
                laser4.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(laser4);
            }
        }
        user.level().playSound(
                null,
                user.blockPosition(),
                Touhou_World_Sounds.SHOTBULLET.get(),
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );
        cooldown.put(id, 60);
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
    }
}
