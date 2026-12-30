package com.touhou_world.touhou_world_mod.entity.goal.SpellCard.Flandre;

import com.touhou_world.touhou_world_mod.entity.IFlandreSpellCardUsed;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class SpellCardGoal_StarBowBreak extends Goal {
    private final IFlandreSpellCardUsed user;
    private final PathfinderMob mob;
    private final boolean takePlayer;
    private int cooldown = 0;
    private int count = 0;
    private int partCount = 1;

    private final Random RAND = new Random();

    public SpellCardGoal_StarBowBreak(IFlandreSpellCardUsed user, PathfinderMob mob, boolean takePlayer) {
        this.user = user;
        this.mob = mob;
        this.takePlayer = takePlayer;
    }

    @Override
    public boolean canContinueToUse() {
        // ターゲットが生きている間は継続可能
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && user.isStarBowBreakUsed();
    }

    @Override
    public boolean canUse() {
        LivingEntity tgt = mob.getTarget();
        return tgt != null && mob.distanceTo(tgt) > 2.0D && user.isStarBowBreakUsed();
    }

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
            Vec3 targetPos = target.position();
            if (partCount == 1) {
                for (int i = 0; i < 19; i++) {
                    Vec3 spawnPosR = targetPos.add(-9 + i, 9, count);
                    setBullet(spawnPosR, 0xFF0000, "Ka");
                    Vec3 spawnPosP = targetPos.add(-9 + i, 9, -count);
                    setBullet(spawnPosP, 0xFF00FF, "Mu");
                    Vec3 spawnPosY = targetPos.add(count, 10, -9 + i);
                    setBullet(spawnPosY, 0xFFFF00, "Kin");
                    Vec3 spawnPosC = targetPos.add(-count, 10, -9 + i);
                    setBullet(spawnPosC, 0x00FFFF, "Sui");
                }
                if (count <= 9) {
                    count++;
                }else {
                    count = 0;
                    cooldown = 20;
                    partCount = 2;
                }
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
                for (int i = 0; i < 19; i++) {
                    Vec3 spawnPosP = targetPos.add(-9 + i, 8, -9+count);
                    setBullet(spawnPosP, 0xFF00FF, "Mu");
                    Vec3 spawnPosB = targetPos.add(-9 + i, 8.5, -9+count);
                    setBullet(spawnPosB, 0x0000FF, "Getu");
                    Vec3 spawnPosC = targetPos.add(-9 + i, 9, -9+count);
                    setBullet(spawnPosC, 0x00FFFF, "Sui");
                    Vec3 spawnPosG = targetPos.add(-9 + i, 9.5, -9+count);
                    setBullet(spawnPosG, 0x00FF00, "Moku");
                    Vec3 spawnPosY = targetPos.add(-9 + i, 10, -9+count);
                    setBullet(spawnPosY, 0xFFFF00, "Kin");
                    Vec3 spawnPosR = targetPos.add(-9 + i, 10.5, -9+count);
                    setBullet(spawnPosR, 0xFF0000, "Ka");
                }
                if (count <= 19) {
                    count++;
                }else {
                    count = 0;
                    cooldown = 20;
                    partCount = 3;
                }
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
            if (partCount == 3) {
                for (int i = 0; i < 19; i++) {
                    Vec3 spawnPosP = targetPos.add(-9 + i, 8, 9-count);
                    setBullet(spawnPosP, 0xFF00FF, "Mu");
                    Vec3 spawnPosB = targetPos.add(-9 + i, 8.5, 9-count);
                    setBullet(spawnPosB, 0x0000FF, "Getu");
                    Vec3 spawnPosC = targetPos.add(-9 + i, 9, 9-count);
                    setBullet(spawnPosC, 0x00FFFF, "Sui");
                    Vec3 spawnPosG = targetPos.add(-9 + i, 9.5, 9-count);
                    setBullet(spawnPosG, 0x00FF00, "Moku");
                    Vec3 spawnPosY = targetPos.add(-9 + i, 10, 9-count);
                    setBullet(spawnPosY, 0xFFFF00, "Kin");
                    Vec3 spawnPosR = targetPos.add(-9 + i, 10.5, 9-count);
                    setBullet(spawnPosR, 0xFF0000, "Ka");
                }
                if (count <= 19) {
                    count++;
                }else {
                    count = 0;
                    cooldown = 20;
                    partCount = 1;
                }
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

    private void setBullet(Vec3 spawnPos, int color, String temperament) {
        Vec3 dir = new Vec3(0, RAND.nextFloat(4)*0.3 + 0.05, 0);

        SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), mob.level());
        bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, mob.getYRot(), mob.getXRot());
        bullet.setDeltaMovement(dir);
        bullet.useGravity(true);
        bullet.setColor(color);
        bullet.setTemperament(temperament);
        bullet.takeDamageTouhou(!takePlayer);
        bullet.takeDamagePlayer(takePlayer);
        bullet.setOwner(mob);
        mob.level().addFreshEntity(bullet);
    }
}