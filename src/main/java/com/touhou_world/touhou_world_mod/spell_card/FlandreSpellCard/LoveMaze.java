package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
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
public class LoveMaze {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final Map<UUID, Integer> clear = new HashMap<>();

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.LOVE_MAZE.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.LOVE_MAZE.bullet("cyan_bullet").temperament;
    private static final String power_cyan_bullet = SpellcardData.LOVE_MAZE.bullet("cyan_bullet").power;

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.LOVE_MAZE.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.LOVE_MAZE.bullet("blue_bullet").temperament;
    private static final String power_blue_bullet = SpellcardData.LOVE_MAZE.bullet("blue_bullet").power;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.LOVE_MAZE.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.LOVE_MAZE.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.LOVE_MAZE.bullet("yellow_bullet").power;

    private static final int color_red_bullet = Integer.parseInt(SpellcardData.LOVE_MAZE.bullet("red_bullet").color, 16);
    private static final String temperament_red_bullet = SpellcardData.LOVE_MAZE.bullet("red_bullet").temperament;
    private static final String power_red_bullet = SpellcardData.LOVE_MAZE.bullet("red_bullet").power;

    public static void loveMaze(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        clear.putIfAbsent(id, 9);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        Integer cr = clear.get(id);

        if (cd > 0) return;
        
        if (pc == 1) {
            if (cr != co) {
                for (int m = 0; m <  8; m++) {
                    for (int i = 0; i < 3; i++) {
                        double y = -0.2 + i*0.2;
                        double x = Math.cos(Math.PI/20*(co*8+m));
                        double z = Math.sin(Math.PI/20*(co*8+m));

                        Vec3 dir = new Vec3(x, y, z);
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-user.getYRot()))
                                .xRot((float) Math.toRadians(-user.getXRot()));

                        RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());
                        bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.3-m*0.01));
                        bullet.setColor(color_cyan_bullet);
                        bullet.setTemperament(temperament_cyan_bullet);
                        bullet.powerType(power_cyan_bullet);
                        bullet.userStatus(lightPower, darkPower);
                        bullet.setOwner(user);
                        user.level().addFreshEntity(bullet);
                    }
                    for (int i = 0; i < 4; i++) {
                        double y;
                        if (i == 0 || i == 1) {
                            y = -0.5 + i*0.1;
                        }else {
                            y = 0.5 - i*0.1;
                        }
                        double xB = Math.cos(Math.PI/20*(co*8+m));
                        double zB = Math.sin(Math.PI/20*(co*8+m));

                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-user.getYRot()))
                                .xRot((float) Math.toRadians(-user.getXRot()));

                        SmallBullet bulletB = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                        bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.4-m*0.01));
                        bulletB.setColor(color_blue_bullet);
                        bulletB.setTemperament(temperament_blue_bullet);
                        bulletB.powerType(power_blue_bullet);
                        bulletB.userStatus(lightPower, darkPower);
                        bulletB.setOwner(user);
                        user.level().addFreshEntity(bulletB);
                    }
                }
            }
            if (cr <= 0) {
                count.put(id, 0);
                clear.put(id, 0);
                partCount.put(id, 2);
                cooldown.put(id, 20);
            }
            if (co <= 10) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                clear.put(id, cr-1);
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
            if (cr != co) {
                for (int m = 0; m <  8; m++) {
                    for (int i = 0; i < 3; i++) {
                        double y = -0.2 + i*0.2;
                        double x = Math.cos(-Math.PI/20*(co*8+m));
                        double z = Math.sin(-Math.PI/20*(co*8+m));

                        Vec3 dir = new Vec3(x, y, z);
                        Vec3 rotatedDir = dir
                                .yRot((float) Math.toRadians(-user.getYRot()))
                                .xRot((float) Math.toRadians(-user.getXRot()));

                        RiceBullet bullet = new RiceBullet(Touhou_World_Entities.RICE_BULLET.get(), user.level());
                        bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                        bullet.setDeltaMovement(rotatedDir.scale(0.3-m*0.01));
                        bullet.setColor(color_yellow_bullet);
                        bullet.setTemperament(temperament_yellow_bullet);
                        bullet.powerType(power_yellow_bullet);
                        bullet.userStatus(lightPower, darkPower);
                        bullet.setOwner(user);
                        user.level().addFreshEntity(bullet);
                    }
                    for (int i = 0; i < 4; i++) {
                        double y;
                        if (i == 0 || i == 1) {
                            y = -0.5 + i*0.1;
                        }else {
                            y = 0.5 - i*0.1;
                        }
                        double xB = Math.cos(-Math.PI/20*(co*8+m));
                        double zB = Math.sin(-Math.PI/20*(co*8+m));

                        Vec3 dirB = new Vec3(xB, y, zB);
                        Vec3 rotatedDirB = dirB
                                .yRot((float) Math.toRadians(-user.getYRot()))
                                .xRot((float) Math.toRadians(-user.getXRot()));

                        SmallBullet bulletB = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                        bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                        bulletB.setDeltaMovement(rotatedDirB.scale(0.4-m*0.01));
                        bulletB.setColor(color_red_bullet);
                        bulletB.setTemperament(temperament_red_bullet);
                        bulletB.powerType(power_red_bullet);
                        bulletB.userStatus(lightPower, darkPower);
                        bulletB.setOwner(user);
                        user.level().addFreshEntity(bulletB);
                    }
                }
            }
            if (cr >= 9) {
                count.put(id, 0);
                clear.put(id, 9);
                partCount.put(id, 1);
                cooldown.put(id, 20);
            }
            if (co < 10) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                clear.put(id, cr+1);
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
        clear.remove(id);
    }
}
