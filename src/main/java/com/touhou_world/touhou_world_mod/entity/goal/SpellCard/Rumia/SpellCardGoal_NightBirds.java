package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Rumia;

import com.touhou_world.touhou_world_mod.entity.*;
import com.touhou_world.touhou_world_mod.entity.bullet.AuraBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCardGoal_NightBirds extends Goal {
    private final IRumiaSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    public SpellCardGoal_NightBirds(IRumiaSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isNightBirdsUsed();
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isNightBirdsUsed();
    }

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.NIGHT_BIRDS.bullet("blue_bullet").temperament;

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.NIGHT_BIRDS.bullet("cyan_bullet").temperament;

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
            count = 0;
            partCount = 1;
            return;
        }
        if (target != null && target.isAlive()) {
            int n = 16;
            double goldenAngle = Math.PI * (3 - Math.sqrt(5));

            if (partCount == 1 || partCount == 3 || partCount == 5 || partCount == 7) {
                for (int i = 0; i < 5; i++) {
                    double y = (double) i / 2 - 1;

                    double x = Math.cos(Math.PI / n * count + Math.PI / 6);
                    double z = Math.sin(Math.PI / n * count + Math.PI / 6);
                    double x2 = Math.cos(Math.PI / n * (count+1) + Math.PI / 6);
                    double z2 = Math.sin(Math.PI / n * (count+1) + Math.PI / 6);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(color_blue_bullet);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament(temperament_blue_bullet);
                    mob.level().addFreshEntity(bullet);

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                    bullet2.setColor(color_blue_bullet);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(mob);
                    bullet2.setTemperament(temperament_blue_bullet);
                    mob.level().addFreshEntity(bullet2);
                }
            }
            if (partCount == 2 || partCount == 4 || partCount == 6 || partCount == 8) {
                for (int i = 0; i < 7; i++) {
                    double y = (double) i / 3 - 1;

                    double x = Math.cos(-Math.PI / n * count + Math.PI / 6*5);
                    double z = Math.sin(-Math.PI / n * count + Math.PI / 6*5);
                    double x2 = Math.cos(-Math.PI / n * (count+1) + Math.PI / 6*5);
                    double z2 = Math.sin(-Math.PI / n * (count+1) + Math.PI / 6*5);

                    Vec3 dir = new Vec3(x, y, z);
                    Vec3 dir2 = new Vec3(x2, y, z2);

                    // Rumiaの向きに合わせて回転
                    Vec3 rotatedDir = dir
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));
                    Vec3 rotatedDir2 = dir2
                            .yRot((float) Math.toRadians(-mob.getYRot()))
                            .xRot((float) Math.toRadians(-mob.getXRot()));

                    AuraBullet bullet = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );
                    AuraBullet bullet2 = new AuraBullet(
                            Touhou_World_Entities.AURA_BULLET.get(),
                            mob.level()
                    );

                    bullet.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet.setDeltaMovement(rotatedDir.scale(0.5));
                    bullet.setColor(color_cyan_bullet);
                    bullet.takeDamageTouhou(!takePlayer);
                    bullet.takeDamagePlayer(takePlayer);
                    bullet.bulletType("Rumia");
                    bullet.setOwner(mob);
                    bullet.setTemperament(temperament_cyan_bullet);
                    mob.level().addFreshEntity(bullet);

                    bullet2.moveTo(mob.getX(), mob.getEyeY(), mob.getZ(), mob.getYRot(), mob.getXRot());
                    bullet2.setDeltaMovement(rotatedDir2.scale(0.5));
                    bullet2.setColor(color_cyan_bullet);
                    bullet2.takeDamageTouhou(!takePlayer);
                    bullet2.takeDamagePlayer(takePlayer);
                    bullet2.bulletType("Rumia");
                    bullet2.setOwner(mob);
                    bullet2.setTemperament(temperament_cyan_bullet);
                    mob.level().addFreshEntity(bullet2);
                }
            }

            if (count >= 15) {
                partCount ++;
                count = 0;
            }else {
                count +=2;
            }
            if (partCount >= 9) cooldown = 40;
            mob.level().playSound(
                    null,
                    mob.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
    }
}
