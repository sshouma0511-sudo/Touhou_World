package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Cirno;

import com.touhou_world.touhou_world_mod.entity.ICirnoSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.RiceBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_IcicleFall extends Goal {
    private final ICirnoSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_IcicleFall(ICirnoSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isIcicleFallUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isIcicleFallUsed();
    }

    private static final int color_crystal_bullet = Integer.parseInt(SpellcardData.ICICLE_FALL.bullet("crystal_bullet").color, 16);
    private static final String temperament_crystal_bullet = SpellcardData.ICICLE_FALL.bullet("crystal_bullet").temperament;

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.ICICLE_FALL.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.ICICLE_FALL.bullet("small_bullet").temperament;

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        if (target != null && target.isAlive()) {
            mob.getLookControl().setLookAt(target, 30, 30);
            // ② 距離が遠いなら近寄る
            double dist = mob.distanceTo(target);
            if (dist > 32.0D) { // 好きな距離に調整
                mob.getNavigation().moveTo(target, 1.2D); // ← 近寄る
            }
        }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (target != null && target.isAlive()) {
            if (partCount == 1) {
                for (int i = 0; i < 4; i++) {
                    double y = 0;

                    double x = Math.cos(Math.PI / 25 * (count) - Math.PI / 25 * (2));
                    double z = Math.sin(Math.PI / 25 * (count) - Math.PI / 25 * (2));

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    CrystalBullet bullet = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1*i));
                    bullet.setOwner(mob);
                    bullet.setColor(color_crystal_bullet);
                    bullet.setTemperament(temperament_crystal_bullet);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bullet);

                    double y2 = 0;

                    double x2 = Math.cos(Math.PI / 25 * (27) - Math.PI / 25 * (count));
                    double z2 = Math.sin(Math.PI / 25 * (27) - Math.PI / 25 * (count));

                    Vec3 dir2 = new Vec3(x2, y2, z2);

                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    CrystalBullet bullet2 = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5 + 0.1*i));
                    bullet2.setOwner(mob);
                    bullet2.setColor(color_crystal_bullet);
                    bullet2.setTemperament(temperament_crystal_bullet);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bullet2);
                }

                count++;
                partCount = 2;
                if (count >= 12) {
                    count = 0;
                    partCount = 1;
                }
                cooldown = 5;

                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
            if (partCount == 2) {
                for (int i = 0; i < 4; i++) {
                    double y = 0;

                    double x = Math.cos(Math.PI / 25 * (count) - Math.PI / 25 * (2));
                    double z = Math.sin(Math.PI / 25 * (count) - Math.PI / 25 * (2));

                    Vec3 dir = new Vec3(x, y, z);

                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    CrystalBullet bullet = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5 + 0.1 * i));
                    bullet.setOwner(mob);
                    bullet.setColor(color_crystal_bullet);
                    bullet.setTemperament(temperament_crystal_bullet);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bullet);

                    double y2 = 0;

                    double x2 = Math.cos(Math.PI / 25 * (27) - Math.PI / 25 * (count));
                    double z2 = Math.sin(Math.PI / 25 * (27) - Math.PI / 25 * (count));

                    Vec3 dir2 = new Vec3(x2, y2, z2);

                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    CrystalBullet bullet2 = new CrystalBullet(
                            Touhou_World_Entities.CRYSTAL_BULLET.get(),
                            mob.level()
                    );

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5 + 0.1 * i));
                    bullet2.setOwner(mob);
                    bullet2.setColor(color_crystal_bullet);
                    bullet2.setTemperament(temperament_crystal_bullet);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bullet2);
                }

                for (int i = 0; i < 5; i++) {
                    double y3 = 0;

                    double x3 = Math.cos(Math.PI / 11 * (i*2 + 1));
                    double z3 = Math.sin(Math.PI / 11 * (i*2 + 1));

                    Vec3 dir3 = new Vec3(x3, y3, z3);

                    Vec3 rotatedDir3 = dir3
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    SmallBullet bullet3 = new SmallBullet(
                            Touhou_World_Entities.SMALL_BULLET.get(),
                            mob.level()
                    );

                    bullet3.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet3.setDeltaMovement(rotatedDir3.scale(0.7));
                    bullet3.setOwner(mob);
                    bullet3.setColor(color_small_bullet);
                    bullet3.setTemperament(temperament_small_bullet);
                    bullet3.takeDamageTouhou(!takePlayer);
                    bullet3.takeDamagePlayer(takePlayer);
                    mob.level().addFreshEntity(bullet3);
                }

                count++;
                partCount = 1;
                if (count >= 12) {
                    count = 0;
                    partCount = 1;
                }
                cooldown = 5;

                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
                return;
            }
        }
    }
}
