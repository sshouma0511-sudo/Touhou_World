package com.touhou_world.touhou_world_mod.entity;

import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Freeze extends ThrowableItemProjectile {
    // 登録用コンストラクタ（必須）
    public Freeze(EntityType<? extends Freeze> type, Level world) {
        super(type, world);
    }

    @Override
    public boolean isNoGravity() {
        return true; // 常に重力なし
    }
    @Override
    public boolean isInWater() {
        return false; // 常に「水中ではない」と扱う
    }
    @Override
    public boolean isPushedByFluid() {
        return false; // 水流などで押されない
    }
    @Override
    public boolean isOnFire() {
        return false; // 常に燃えていない扱い
    }

    public int tickCount;
    @Override
    public void tick() {
        super.tick();

        double radius = 3.0;
        var list = this.level().getEntitiesOfClass(
                LivingEntity.class,
                this.getBoundingBox().inflate(radius),
                e -> e != this.getOwner() // 自分（発射者）には当てない
        );

        // ★ 効果付与
        for (LivingEntity target : list) {
            target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 10, 0, true, false));
            target.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_WATER.get(), 5*20, 0, true, true));
        }

        tickCount++;
        if (tickCount > 5*20) {
            this.discard();
        }
    }

    @Override
    protected Item getDefaultItem() {
        return Items.AIR; // アイテム描画を無効化
    }
}
