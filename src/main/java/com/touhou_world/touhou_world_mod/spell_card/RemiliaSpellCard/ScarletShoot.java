package com.touhou_world.touhou_world_mod.spell_card.RemiliaSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class ScarletShoot {
    private static final Random RAND = new Random();
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_big_bullet = Integer.parseInt(SpellcardData.SCARLET_SHOOT.bullet("big_bullet").color, 16);
    private static final String temperament_big_bullet = SpellcardData.SCARLET_SHOOT.bullet("big_bullet").temperament;
    private static final String power_big_bullet = SpellcardData.SCARLET_SHOOT.bullet("big_bullet").power;

    private static final int color_normal_bullet = Integer.parseInt(SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").color, 16);
    private static final String temperament_normal_bullet = SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").temperament;
    private static final String power_normal_bullet = SpellcardData.SCARLET_SHOOT.bullet("normal_bullet").power;

    private static final int color_aura_bullet = Integer.parseInt(SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").color, 16);
    private static final String temperament_aura_bullet = SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").temperament;
    private static final String power_aura_bullet = SpellcardData.SCARLET_SHOOT.bullet("aura_bullet").power;

    public static void scarletShoot(LivingEntity user, int lightPower, int darkPower) {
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
            for (int m = 0; m < 5; m++) {
                double y = 0;
                double x = Math.cos(Math.PI / 4 * m);
                double z = Math.sin(Math.PI / 4 * m);

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );
                bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(user);
                bulletB.setColor(color_big_bullet);
                bulletB.setTemperament(temperament_big_bullet);
                bulletB.powerType(power_big_bullet);
                bulletB.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            user.level()
                    );
                    bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(user);
                    bulletN.setColor(color_normal_bullet);
                    bulletN.setTemperament(temperament_normal_bullet);
                    bulletN.powerType(power_normal_bullet);
                    bulletN.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );
                    bulletA.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(user);
                    bulletA.setColor(color_aura_bullet);
                    bulletA.setTemperament(temperament_aura_bullet);
                    bulletA.powerType(power_aura_bullet);
                    bulletA.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletA);
                }
            }

            if (co >= 1) {
                partCount.put(id, 2);
                count.put(id, 0);
                cooldown.put(id, 20);
            }else {
                count.put(id, co + 1);
                cooldown.put(id, 10);
            }
            return;
        }
        if (pc == 2) {
            for (int m = 0; m < 3; m++) {
                double y = 0;
                double x = Math.cos(Math.PI / 10 * (m+4));
                double z = Math.sin(Math.PI / 10 * (m+4));

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );
                bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(user);
                bulletB.setColor(color_big_bullet);
                bulletB.setTemperament(temperament_big_bullet);
                bulletB.powerType(power_big_bullet);
                bulletB.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            user.level()
                    );
                    bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(user);
                    bulletN.setColor(color_normal_bullet);
                    bulletN.setTemperament(temperament_normal_bullet);
                    bulletN.powerType(power_normal_bullet);
                    bulletN.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );
                    bulletA.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(user);
                    bulletA.setColor(color_aura_bullet);
                    bulletA.setTemperament(temperament_aura_bullet);
                    bulletA.powerType(power_aura_bullet);
                    bulletA.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletA);
                }
            }

            partCount.put(id, 3);
            count.put(id, 0);
            cooldown.put(id, 20);
            return;
        }
        if (pc == 3) {
            for (int m = 0; m < 5; m++) {
                double y = 0;
                double x = Math.cos(Math.PI / 4 * m);
                double z = Math.sin(Math.PI / 4 * m);

                Vec3 dirB = new Vec3(x, y, z);

                // BigBullet
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                BigBullet bulletB = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );
                bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setOwner(user);
                bulletB.setColor(color_big_bullet);
                bulletB.setTemperament(temperament_big_bullet);
                bulletB.powerType(power_big_bullet);
                bulletB.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bulletB);

                // NormalBullet
                for (int i = 0; i < 8; i++) {
                    double xn = x + RAND.nextDouble(1) - 0.5D;
                    double yn = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirN = new Vec3(xn, yn, z);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    NormalBullet bulletN = new NormalBullet(
                            Touhou_World_Entities.NORMAL_BULLET.get(),
                            user.level()
                    );
                    bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.6));
                    bulletN.setOwner(user);
                    bulletN.setColor(color_normal_bullet);
                    bulletN.setTemperament(temperament_normal_bullet);
                    bulletN.powerType(power_normal_bullet);
                    bulletN.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletN);
                }

                // AuraBullet
                for (int i = 0; i < 10; i++) {
                    double xa = x + RAND.nextDouble(1) - 0.5D;
                    double ya = x + RAND.nextDouble(1) - 0.5D;
                    Vec3 dirA = new Vec3(xa, ya, z);
                    Vec3 rotatedDirA = dirA
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    AuraBullet bulletA = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            user.level()
                    );
                    bulletA.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletA.setDeltaMovement(rotatedDirA.scale(0.8));
                    bulletA.setOwner(user);
                    bulletA.setColor(color_aura_bullet);
                    bulletA.setTemperament(temperament_aura_bullet);
                    bulletA.powerType(power_aura_bullet);
                    bulletA.userStatus(lightPower, darkPower);
                    user.level().addFreshEntity(bulletA);
                }
            }

            if (co >= 1) {
                partCount.put(id, 1);
                count.put(id, 0);
                cooldown.put(id, 20);
            }else {
                count.put(id, co + 1);
                cooldown.put(id, 5);
            }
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
