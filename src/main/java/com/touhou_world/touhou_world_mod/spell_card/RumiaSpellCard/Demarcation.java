package com.touhou_world.touhou_world_mod.spell_card.RumiaSpellCard;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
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
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class Demarcation {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_rice_cyan_bullet = Integer.parseInt(SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").color, 16);
    private static final String temperament_rice_cyan_bullet = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").temperament;
    private static final String power_rice_cyan_bullet = SpellcardData.DEMARCATION.bullet("rice_cyan_bullet").power;

    private static final int color_rice_green_bullet = Integer.parseInt(SpellcardData.DEMARCATION.bullet("rice_green_bullet").color, 16);
    private static final String temperament_rice_green_bullet = SpellcardData.DEMARCATION.bullet("rice_green_bullet").temperament;
    private static final String power_rice_green_bullet = SpellcardData.DEMARCATION.bullet("rice_green_bullet").power;

    private static final int color_aura_blue_bullet = Integer.parseInt(SpellcardData.DEMARCATION.bullet("aura_blue_bullet").color, 16);
    private static final String temperament_aura_blue_bullet = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").temperament;
    private static final String power_aura_blue_bullet = SpellcardData.DEMARCATION.bullet("aura_blue_bullet").power;

    public static void demarcation(LivingEntity user, int lightPower, int darkPower) {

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

        if (co == 1) {
            int n = 64;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            for (int i = 0; i < n; i++) {
                double y = 1 - (i / (double) (n - 1)) * 2;
                double radius = Math.sqrt(1 - y * y);
                double theta = goldenAngle * i;

                double x = Math.cos(theta) * radius;
                double z = Math.sin(theta) * radius;

                Vec3 dir = new Vec3(x, y, z);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                RiceBullet bullet = new RiceBullet(
                        Touhou_World_Entities.RICE_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.moveStopMoveNew(20, 1, 100, 0.5F, i % 2 == 0 ? 80 : -80);
                bullet.setColor(color_rice_cyan_bullet);
                bullet.setTemperament(temperament_rice_cyan_bullet);
                bullet.powerType(power_rice_cyan_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 10);
            return;
        }
        if (co == 2) {
            int n = 64;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            for (int i = 0; i < n; i++) {
                double y = 1 - (i / (double) (n - 1)) * 2;
                double radius = Math.sqrt(1 - y * y);
                double theta = goldenAngle * i;

                double x = Math.cos(theta) * radius;
                double z = Math.sin(theta) * radius;

                Vec3 dir = new Vec3(x, y, z);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                RiceBullet bullet = new RiceBullet(
                        Touhou_World_Entities.RICE_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.moveStopMoveNew(20, 1, 100, 0.5F, n % 2 == 0 ? 80 : -80);
                bullet.setColor(color_rice_green_bullet);
                bullet.setTemperament(temperament_rice_green_bullet);
                bullet.powerType(power_rice_green_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 10);
            return;
        }
        if (co == 3) {
            int n = 64;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            for (int i = 0; i < n; i++) {
                double y = 1 - (i / (double) (n - 1)) * 2;
                double radius = Math.sqrt(1 - y * y);
                double theta = goldenAngle * i;

                double x = Math.cos(theta) * radius;
                double z = Math.sin(theta) * radius;

                Vec3 dir = new Vec3(x, y, z);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                RiceBullet bullet = new RiceBullet(
                        Touhou_World_Entities.RICE_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.moveStopMoveNew(20, 1, 100, 0.5F, n % 2 == 0 ? 80 : -80);
                bullet.setColor(color_rice_green_bullet);
                bullet.setTemperament(temperament_rice_green_bullet);
                bullet.powerType(power_rice_green_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
            }
            count.put(id, co + 1);
            cooldown.put(id, 10);
            partCount.put(id, 0);
            return;
        }
        if (co >= 4 && co <= 9) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 10 * pc + Math.PI / 3);
                double z = Math.sin(Math.PI / 10 * pc + Math.PI / 3);
                double x2 = Math.cos(Math.PI / 10 * (pc + 1) + Math.PI / 3);
                double z2 = Math.sin(Math.PI / 10 * (pc + 1) + Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_blue_bullet);
                bullet.setTemperament(temperament_aura_blue_bullet);
                bullet.powerType(power_aura_blue_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(color_aura_blue_bullet);
                bullet2.setTemperament(temperament_aura_blue_bullet);
                bullet2.powerType(power_aura_blue_bullet);
                bullet2.userStatus(lightPower, darkPower);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(user);
                user.level().addFreshEntity(bullet2);
            }
            count.put(id, co + 1);
            partCount.put(id, pc + 1);
            return;
        }
        if (co == 10) partCount.put(id, 0);
        if (co >= 10 && co <= 14) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 10 * pc + Math.PI / 3);
                double z = Math.sin(Math.PI / 10 * pc + Math.PI / 3);
                double x2 = Math.cos(Math.PI / 10 * (pc + 1) + Math.PI / 3);
                double z2 = Math.sin(Math.PI / 10 * (pc + 1) + Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_blue_bullet);
                bullet.setTemperament(temperament_aura_blue_bullet);
                bullet.powerType(power_aura_blue_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(color_aura_blue_bullet);
                bullet2.setTemperament(temperament_aura_blue_bullet);
                bullet2.powerType(power_aura_blue_bullet);
                bullet2.userStatus(lightPower, darkPower);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(user);
                user.level().addFreshEntity(bullet2);
            }
            count.put(id, co + 1);
            partCount.put(id, pc + 1);
            return;
        }
        if (co == 15) partCount.put(id, 0);
        if (co >= 15 && co <= 19) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(-Math.PI / 10 * pc - Math.PI / 3);
                double z = Math.sin(-Math.PI / 10 * pc - Math.PI / 3);
                double x2 = Math.cos(-Math.PI / 10 * (pc + 1) - Math.PI / 3);
                double z2 = Math.sin(-Math.PI / 10 * (pc + 1) - Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_blue_bullet);
                bullet.setTemperament(temperament_aura_blue_bullet);
                bullet.powerType(power_aura_blue_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(color_aura_blue_bullet);
                bullet2.setTemperament(temperament_aura_blue_bullet);
                bullet2.powerType(power_aura_blue_bullet);
                bullet2.userStatus(lightPower, darkPower);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(user);
                user.level().addFreshEntity(bullet2);
            }
            count.put(id, co + 1);
            partCount.put(id, pc + 1);
            return;
        }
        if (co == 20) partCount.put(id, 0);
        if (co >= 20 && co <= 24) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(Math.PI / 10 * pc + Math.PI / 3);
                double z = Math.sin(Math.PI / 10 * pc + Math.PI / 3);
                double x2 = Math.cos(Math.PI / 10 * (pc + 1) + Math.PI / 3);
                double z2 = Math.sin(Math.PI / 10 * (pc + 1) + Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_blue_bullet);
                bullet.setTemperament(temperament_aura_blue_bullet);
                bullet.powerType(power_aura_blue_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(color_aura_blue_bullet);
                bullet2.setTemperament(temperament_aura_blue_bullet);
                bullet2.powerType(power_aura_blue_bullet);
                bullet2.userStatus(lightPower, darkPower);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(user);
                user.level().addFreshEntity(bullet2);
            }
            count.put(id, co + 1);
            partCount.put(id, pc + 1);
            return;
        }
        if (co == 25) partCount.put(id, 0);
        if (co >= 25 && co <= 29) {
            for (int i = 0; i < 5; i++) {
                double y = (double) i / 2 - 1;

                double x = Math.cos(-Math.PI / 10 * pc - Math.PI / 3);
                double z = Math.sin(-Math.PI / 10 * pc - Math.PI / 3);
                double x2 = Math.cos(-Math.PI / 10 * (pc + 1) - Math.PI / 3);
                double z2 = Math.sin(-Math.PI / 10 * (pc + 1) - Math.PI / 3);

                Vec3 dir = new Vec3(x, y, z);
                Vec3 dir2 = new Vec3(x2, y, z2);

                // Rumiaの向きに合わせて回転
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                AuraBullet bullet = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );
                AuraBullet bullet2 = new AuraBullet(
                        Touhou_World_Entities.AURA_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5));
                bullet.setColor(color_aura_blue_bullet);
                bullet.setTemperament(temperament_aura_blue_bullet);
                bullet.powerType(power_aura_blue_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.bulletType("Rumia");
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                bullet2.setColor(color_aura_blue_bullet);
                bullet2.setTemperament(temperament_aura_blue_bullet);
                bullet2.powerType(power_aura_blue_bullet);
                bullet2.userStatus(lightPower, darkPower);
                bullet2.bulletType("Rumia");
                bullet2.setOwner(user);
                user.level().addFreshEntity(bullet2);
            }
            count.put(id, co + 1);
            partCount.put(id, pc + 1);
        }
        if (co == 30) {
            count.put(id, 1);
            cooldown.put(id, 20);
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