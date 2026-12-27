package com.touhou_world.touhou_world_mod.spell_card.CirnoSpellCard;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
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

@Mod.EventBusSubscriber(modid = "touhou_world")
public class IcicleFall {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();

    private static final int color_crystal_bullet = Integer.parseInt(SpellcardData.ICICLE_FALL.bullet("crystal_bullet").color, 16);
    private static final String temperament_crystal_bullet = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").temperament;
    private static final String power_crystal_bullet = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").power;

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.ICICLE_FALL.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.ICICLE_FALL.bullet("small_bullet").temperament;
    private static final String power_small_bullet = SpellcardData.ICICLE_FALL.bullet("small_bullet").power;

    public static void icicleFall(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);
        count.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);
        Integer pc = partCount.get(id);
        Integer co = count.get(id);
        if (cd != null && cd > 0) return;

        if (pc == 1) {
            for (int i = 0; i < 4; i++) {
                double y = 0;

                double x = Math.cos(Math.PI / 25 * (co) - Math.PI / 25 * (2));
                double z = Math.sin(Math.PI / 25 * (co) - Math.PI / 25 * (2));

                Vec3 dir = new Vec3(x, y, z);

                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                CrystalBullet bullet = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1*i));
                bullet.setOwner(user);
                bullet.setColor(color_crystal_bullet);
                bullet.setTemperament(temperament_crystal_bullet);
                bullet.powerType(power_crystal_bullet);
                bullet.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet);

                double y2 = 0;

                double x2 = Math.cos(Math.PI / 25 * (27) - Math.PI / 25 * (co));
                double z2 = Math.sin(Math.PI / 25 * (27) - Math.PI / 25 * (co));

                Vec3 dir2 = new Vec3(x2, y2, z2);

                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                CrystalBullet bullet2 = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5 + 0.1*i));
                bullet2.setOwner(user);
                bullet2.setColor(color_crystal_bullet);
                bullet2.setTemperament(temperament_crystal_bullet);
                bullet2.powerType(power_crystal_bullet);
                bullet2.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet2);
            }

            count.replaceAll((uuid, value) -> co + 1);
            partCount.replaceAll((uuid, value) -> 2);
            if (co >= 12) {
                count.replaceAll((uuid, value) -> 0);
                count.replaceAll((uuid, value) -> 1);
            }
            cooldown.replaceAll((uuid, value) -> 5);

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
            for (int i = 0; i < 4; i++) {
                double y = 0;

                double x = Math.cos(Math.PI / 25 * (co) - Math.PI / 25 * (2));
                double z = Math.sin(Math.PI / 25 * (co) - Math.PI / 25 * (2));

                Vec3 dir = new Vec3(x, y, z);

                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                CrystalBullet bullet = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1 * i));
                bullet.setOwner(user);
                bullet.setColor(color_crystal_bullet);
                bullet.setTemperament(temperament_crystal_bullet);
                bullet.powerType(power_crystal_bullet);
                bullet.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet);

                double y2 = 0;

                double x2 = Math.cos(Math.PI / 25 * (27) - Math.PI / 25 * (co));
                double z2 = Math.sin(Math.PI / 25 * (27) - Math.PI / 25 * (co));

                Vec3 dir2 = new Vec3(x2, y2, z2);

                Vec3 rotatedDir2 = dir2
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                CrystalBullet bullet2 = new CrystalBullet(
                        Touhou_World_Entities.CRYSTAL_BULLET.get(),
                        user.level()
                );

                bullet2.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet2.setDeltaMovement(rotatedDir2.scale(0.5 + 0.1 * i));
                bullet2.setOwner(user);
                bullet2.setColor(color_crystal_bullet);
                bullet2.setTemperament(temperament_crystal_bullet);
                bullet2.powerType(power_crystal_bullet);
                bullet2.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet2);
            }

            for (int i = 0; i < 5; i++) {
                double y3 = 0;

                double x3 = Math.cos(Math.PI / 11 * (i*2 + 1));
                double z3 = Math.sin(Math.PI / 11 * (i*2 + 1));

                Vec3 dir3 = new Vec3(x3, y3, z3);

                Vec3 rotatedDir3 = dir3
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));

                SmallBullet bullet3 = new SmallBullet(
                        Touhou_World_Entities.SMALL_BULLET.get(),
                        user.level()
                );

                bullet3.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet3.setDeltaMovement(rotatedDir3.scale(0.7));
                bullet3.setOwner(user);
                bullet3.setColor(color_small_bullet);
                bullet3.setTemperament(temperament_small_bullet);
                bullet3.powerType(power_small_bullet);
                bullet3.userStatus(lightPower, darkPower);
                user.level().addFreshEntity(bullet3);
            }

            count.replaceAll((uuid, value) -> co + 1);
            partCount.replaceAll((uuid, value) -> 1);
            if (co >= 12) {
                count.replaceAll((uuid, value) -> 0);
                partCount.replaceAll((uuid, value) -> 1);
            }
            cooldown.replaceAll((uuid, value) -> 5);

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
        partCount.remove(id);
        count.remove(id);
    }
}
