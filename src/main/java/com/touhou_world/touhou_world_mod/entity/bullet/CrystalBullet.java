package com.touhou_world.touhou_world_mod.entity.bullet;

import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class CrystalBullet extends Bullet {
    // 登録用コンストラクタ（必須）
    public CrystalBullet(EntityType<? extends CrystalBullet> type, Level world) {
        super(type, world);
        this.damage = 6.0F;
    }

    // 座標付きコンストラクタ（便利用）
    public CrystalBullet(EntityType<? extends CrystalBullet> type, Level world, double x, double y, double z) {
        super(type, world);
        this.setPos(x, y, z);
        this.damage = 6.0F;
    }
}