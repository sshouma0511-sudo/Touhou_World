package com.touhou_world.touhou_world_mod.entity.goal;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;

public class ShadowSeekGoal extends RandomStrollGoal {
    public ShadowSeekGoal(PathfinderMob mob, double speed) {
        super(mob, speed);
    }

    @Override
    protected Vec3 getPosition() {
        RandomSource random = this.mob.getRandom();
        BlockPos mobPos = this.mob.blockPosition();

        for (int i = 0; i < 10; i++) { // 10回試行して暗い場所を探す
            int dx = random.nextInt(15) - 7;
            int dy = random.nextInt(7) - 3;
            int dz = random.nextInt(15) - 7;
            BlockPos targetPos = mobPos.offset(dx, dy, dz);

            // mob経由でLevelと座標を取得
            int blockLight = this.mob.level().getBrightness(LightLayer.BLOCK, targetPos);
            int skyLight   = this.mob.level().getBrightness(LightLayer.SKY, targetPos);

            int totalLight = Math.max(blockLight, skyLight); // どちらか明るい方を採用
            if (totalLight <= 7) {
                return Vec3.atBottomCenterOf(targetPos);
            }
        }

        // 見つからなければ通常のランダム移動
        return super.getPosition();
    }
}
