package com.touhou_world.touhou_world_mod.entity.goal.SpellCard;

import com.touhou_world.touhou_world_mod.entity.PeerlessSealBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class SpellCard_PeerlessSeal extends Goal {
    private final PathfinderMob mob;
    private int cooldown = 0;

    public SpellCard_PeerlessSeal(PathfinderMob mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 5.0D;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive();
    }

    private int bulletCount = 0;
    private int count = 0;

    private static final int color_magenta_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").color, 16);
    private static final String temperament_magenta_bullet = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").temperament;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").temperament;

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").temperament;

    @Override
    public void tick() {
        if (cooldown > 0) {
            cooldown--;
            count = 0;
            return;
        }

        LivingEntity tgt = mob.getTarget();
        if (tgt == null || !tgt.isAlive()) return;

        mob.getLookControl().setLookAt(tgt, 30, 30);

        double dist = mob.distanceTo(tgt);
        if (dist > 32.0D) {
            mob.getNavigation().moveTo(tgt, 1.2D);
        }

        mob.getLookControl().setLookAt(tgt, 30.0F, 30.0F);
        if (!mob.hasLineOfSight(tgt)) {
            return; // 射線が通っていないなら撃たない
        }
        if (!mob.level().isClientSide) {
            Vec3 look = new Vec3(
                    tgt.getX() - mob.getX(),
                    tgt.getEyeY() - mob.getEyeY(),
                    tgt.getZ() - mob.getZ()
            ).normalize();
            bulletCount ++;
            double offset = -2.0F;
            if (bulletCount == 1) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX() + look.x * offset, mob.getEyeY() -1.0F, mob.getZ() + look.z * offset, mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setColor(color_magenta_bullet);
                bullet.setOwner(mob);
                bullet.setTemperament(temperament_magenta_bullet);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (bulletCount == 3) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX() + look.x * offset, mob.getEyeY() -1.0F, mob.getZ() + look.z * offset, mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setColor(color_yellow_bullet);
                bullet.setOwner(mob);
                bullet.setTemperament(temperament_yellow_bullet);
                mob.level().addFreshEntity(bullet);
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (bulletCount == 5) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), mob.level());
                bullet.moveTo(mob.getX() + look.x * offset, mob.getEyeY() -1.0F, mob.getZ() + look.z * offset, mob.getYRot(), mob.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setColor(color_cyan_bullet);
                bullet.setOwner(mob);
                bullet.setTemperament(temperament_cyan_bullet);
                mob.level().addFreshEntity(bullet);
                bulletCount = 0;
                count++;
                mob.level().playSound(
                        null,
                        mob.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (count >= 5) cooldown = 60;
        }
    }
}
