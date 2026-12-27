package com.touhou_world.touhou_world_mod.spell_card.RemiliaSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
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
public class RedMagic {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_big_bullet = Integer.parseInt(SpellcardData.RED_MAGIC.bullet("big_bullet").color, 16);
    private static final String temperament_big_bullet = SpellcardData.RED_MAGIC.bullet("big_bullet").temperament;
    private static final String power_big_bullet = SpellcardData.RED_MAGIC.bullet("big_bullet").power;

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.RED_MAGIC.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.RED_MAGIC.bullet("small_bullet").temperament;
    private static final String power_small_bullet = SpellcardData.RED_MAGIC.bullet("small_bullet").power;

    public static void redMagic(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer pc = partCount.get(id);

        if (cd > 0) return;

        if (pc == 1) {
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
                BigBullet bullet = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                bullet.rotating(3F, 1.0F, 20);
                bullet.setColor(color_big_bullet);
                bullet.setTemperament(temperament_big_bullet);
                bullet.powerType(power_big_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                for (int m = 0; m < 8; m++) {
                    SmallBullet bulletS = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            user.level()
                    );

                    bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                    bulletS.rotating(1F + 0.2F*m, 0.2F + 0.1F*m, 20);
                    bulletS.setColor(color_small_bullet);
                    bulletS.setTemperament(temperament_small_bullet);
                    bulletS.powerType(power_small_bullet);
                    bulletS.userStatus(lightPower, darkPower);
                    bulletS.setOwner(user);
                    user.level().addFreshEntity(bulletS);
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
            partCount.put(id, 2);
            cooldown.put(id, 40);
            return;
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
                BigBullet bullet = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                bullet.rotating(6F, 1.0F, 20);
                bullet.setColor(color_big_bullet);
                bullet.setTemperament(temperament_big_bullet);
                bullet.powerType(power_big_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                for (int m = 0; m < 8; m++) {
                    SmallBullet bulletS = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            user.level()
                    );

                    bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                    bulletS.rotating(2F + 0.5F*m, 0.2F + 0.1F*m, 20);
                    bulletS.setColor(color_small_bullet);
                    bulletS.setTemperament(temperament_small_bullet);
                    bulletS.powerType(power_small_bullet);
                    bulletS.userStatus(lightPower, darkPower);
                    bulletS.setOwner(user);
                    user.level().addFreshEntity(bulletS);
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
            partCount.put(id, 3);
            cooldown.put(id, 40);
            return;
        }
        if (pc == 3) {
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
                BigBullet bullet = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                bullet.rotating(-6F, 1.0F, 20);
                bullet.setColor(color_big_bullet);
                bullet.setTemperament(temperament_big_bullet);
                bullet.powerType(power_big_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                for (int m = 0; m < 8; m++) {
                    SmallBullet bulletS = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            user.level()
                    );

                    bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                    bulletS.rotating(-2F - 0.5F*m, 0.2F + 0.1F*m, 20);
                    bulletS.setColor(color_small_bullet);
                    bulletS.setTemperament(temperament_small_bullet);
                    bulletS.powerType(power_small_bullet);
                    bulletS.userStatus(lightPower, darkPower);
                    bulletS.setOwner(user);
                    user.level().addFreshEntity(bulletS);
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
            partCount.put(id, 4);
            cooldown.put(id, 40);
            return;
        }
        if (pc == 4) {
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
                BigBullet bullet = new BigBullet(
                        Touhou_World_Entities.BIG_BULLET.get(),
                        user.level()
                );

                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(1.0F));
                bullet.rotating(-3F, 1.0F, 20);
                bullet.setColor(color_big_bullet);
                bullet.setTemperament(temperament_big_bullet);
                bullet.powerType(power_big_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                for (int m = 0; m < 8; m++) {
                    SmallBullet bulletS = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            user.level()
                    );

                    bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletS.setDeltaMovement(rotatedDir.scale(0.2F + 0.1F*m));
                    bulletS.rotating(-2F - 0.2F*m, 0.2F + 0.1F*m, 20);
                    bulletS.setColor(color_small_bullet);
                    bulletS.setTemperament(temperament_small_bullet);
                    bulletS.powerType(power_small_bullet);
                    bulletS.userStatus(lightPower, darkPower);
                    bulletS.setOwner(user);
                    user.level().addFreshEntity(bulletS);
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
            partCount.put(id, 1);
            cooldown.put(id, 40);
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
    }
}
