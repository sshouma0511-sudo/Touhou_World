package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.BigBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalBullet;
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
import java.util.Random;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class Catadioptric {
    private static final Random RAND = new Random();

    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_big_bullet = Integer.parseInt(SpellcardData.CATADIOPTRIC.bullet("big_bullet").color, 16);
    private static final String temperament_big_bullet = SpellcardData.CATADIOPTRIC.bullet("big_bullet").temperament;
    private static final String power_big_bullet = SpellcardData.CATADIOPTRIC.bullet("big_bullet").power;

    private static final int color_normal_bullet = Integer.parseInt(SpellcardData.CATADIOPTRIC.bullet("normal_bullet").color, 16);
    private static final String temperament_normal_bullet = SpellcardData.CATADIOPTRIC.bullet("normal_bullet").temperament;
    private static final String power_normal_bullet = SpellcardData.CATADIOPTRIC.bullet("normal_bullet").power;

    private static final int color_aura_bullet = Integer.parseInt(SpellcardData.CATADIOPTRIC.bullet("aura_bullet").color, 16);
    private static final String temperament_aura_bullet = SpellcardData.CATADIOPTRIC.bullet("aura_bullet").temperament;
    private static final String power_aura_bullet = SpellcardData.CATADIOPTRIC.bullet("aura_bullet").power;

    public static void catadioptric(LivingEntity user, int lightPower, int darkPower) {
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
            for (int i = 0; i < 5; i++) {
                double y = 0;
                double x = Math.cos(Math.PI/5*i);
                double z = Math.sin(Math.PI/5*i);
                Vec3 dirB = new Vec3(x, y, z);
                Vec3 rotatedDirB = dirB
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), user.level());
                bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
                bulletB.setColor(color_big_bullet);
                bulletB.setTemperament(temperament_big_bullet);
                bulletB.powerType(power_big_bullet);
                bulletB.userStatus(lightPower, darkPower);
                bulletB.setOwner(user);
                user.level().addFreshEntity(bulletB);
                for (int n = 0; n < 10; n++) {
                    double xn = Math.cos(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zn = Math.sin(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirN = new Vec3(xn, y, zn);
                    Vec3 rotatedDirN = dirN
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), user.level());
                    bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                    bulletN.setColor(color_normal_bullet);
                    bulletN.setTemperament(temperament_normal_bullet);
                    bulletN.powerType(power_normal_bullet);
                    bulletN.userStatus(lightPower, darkPower);
                    bulletN.setOwner(user);
                    user.level().addFreshEntity(bulletN);
                }
                for (int n = 0; n < 10; n++) {
                    double xs = Math.cos(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                    double zs = Math.sin(Math.PI/5*i + Math.PI/20*(2-RAND.nextFloat(5)));
                    Vec3 dirS = new Vec3(xs, y, zs);
                    Vec3 rotatedDirS = dirS
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));
                    AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), user.level());
                    bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                    bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                    bulletS.setColor(color_aura_bullet);
                    bulletS.setTemperament(temperament_aura_bullet);
                    bulletS.powerType(power_aura_bullet);
                    bulletS.userStatus(lightPower, darkPower);
                    bulletS.setOwner(user);
                    user.level().addFreshEntity(bulletS);
                }
            }
            if (co <= 3) {
                cooldown.put(id, 20);
                count.put(id, co+1);
            }else {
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
            double x = Math.cos(Math.PI/2);
            double z = Math.sin(Math.PI/2);
            Vec3 dirB = new Vec3(x, y, z);
            Vec3 rotatedDirB = dirB
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()));
            BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), user.level());
            bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
            bulletB.setColor(color_big_bullet);
            bulletB.setTemperament(temperament_big_bullet);
            bulletB.powerType(power_big_bullet);
            bulletB.userStatus(lightPower, darkPower);
            bulletB.setOwner(user);
            user.level().addFreshEntity(bulletB);
            for (int n = 0; n < 10; n++) {
                double xn = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                double zn = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                Vec3 dirN = new Vec3(xn, y, zn);
                Vec3 rotatedDirN = dirN
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), user.level());
                bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                bulletN.setColor(color_normal_bullet);
                bulletN.setTemperament(temperament_normal_bullet);
                bulletN.powerType(power_normal_bullet);
                bulletN.userStatus(lightPower, darkPower);
                bulletN.setOwner(user);
                user.level().addFreshEntity(bulletN);
            }
            for (int n = 0; n < 10; n++) {
                double xs = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                double zs = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                Vec3 dirS = new Vec3(xs, y, zs);
                Vec3 rotatedDirS = dirS
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), user.level());
                bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                bulletS.setColor(color_aura_bullet);
                bulletS.setTemperament(temperament_aura_bullet);
                bulletS.powerType(power_aura_bullet);
                bulletS.userStatus(lightPower, darkPower);
                bulletS.setOwner(user);
                user.level().addFreshEntity(bulletS);
            }
            if (co <= 5) {
                cooldown.put(id, 5);
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                cooldown.put(id, 20);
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
            double x = Math.cos(Math.PI/2);
            double z = Math.sin(Math.PI/2);
            Vec3 dirB = new Vec3(x, y, z);
            Vec3 rotatedDirB = dirB
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()));
            BigBullet bulletB = new BigBullet(Touhou_World_Entities.BIG_BULLET.get(), user.level());
            bulletB.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bulletB.setDeltaMovement(rotatedDirB.scale(0.5));
            bulletB.setColor(color_big_bullet);
            bulletB.setTemperament(temperament_big_bullet);
            bulletB.powerType(power_big_bullet);
            bulletB.userStatus(lightPower, darkPower);
            bulletB.setOwner(user);
            user.level().addFreshEntity(bulletB);
            for (int n = 0; n < 10; n++) {
                double xn = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                double zn = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                Vec3 dirN = new Vec3(xn, y, zn);
                Vec3 rotatedDirN = dirN
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                NormalBullet bulletN = new NormalBullet(Touhou_World_Entities.NORMAL_BULLET.get(), user.level());
                bulletN.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletN.setDeltaMovement(rotatedDirN.scale(0.4));
                bulletN.setColor(color_normal_bullet);
                bulletN.setTemperament(temperament_normal_bullet);
                bulletN.powerType(power_normal_bullet);
                bulletN.userStatus(lightPower, darkPower);
                bulletN.setOwner(user);
                user.level().addFreshEntity(bulletN);
            }
            for (int n = 0; n < 10; n++) {
                double xs = Math.cos(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                double zs = Math.sin(Math.PI/2 + Math.PI/20*(2-RAND.nextFloat(5)));
                Vec3 dirS = new Vec3(xs, y, zs);
                Vec3 rotatedDirS = dirS
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                AuraBullet bulletS = new AuraBullet(Touhou_World_Entities.AURA_BULLET.get(), user.level());
                bulletS.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bulletS.setDeltaMovement(rotatedDirS.scale(0.3));
                bulletS.setColor(color_aura_bullet);
                bulletS.setTemperament(temperament_aura_bullet);
                bulletS.powerType(power_aura_bullet);
                bulletS.userStatus(lightPower, darkPower);
                bulletS.setOwner(user);
                user.level().addFreshEntity(bulletS);
            }
            if (co <= 5) {
                cooldown.put(id, 5);
                count.put(id, co+1);
            }else {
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
