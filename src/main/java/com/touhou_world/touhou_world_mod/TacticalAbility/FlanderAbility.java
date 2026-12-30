package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown1;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown2;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown3;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown4;

public class FlanderAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            if (type == 1 && cooldown1.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 5*20, 1, true, false));
                cooldown1.put(id, 20*20);
            }
            if (type == 2 && cooldown2.get(id) <= 0) {
                for (int i = 0; i < 10; i++) {
                    Bat bat = new Bat(EntityType.BAT, level);
                    bat.moveTo(user.getX(), user.getEyeY() - 1.0, user.getZ(), user.getYRot(), user.getXRot());
                    bat.setResting(false);
                    level.addFreshEntity(bat);
                }
                user.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 10*20, 3, true, false));
                user.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 10*20, 3, true, false));
                cooldown2.put(id, 20*20);
            }
            if (type == 3 && cooldown3.get(id) <= 0) {
                Vec3 start = user.getEyePosition();
                Vec3 look = user.getLookAngle();
                Vec3 end = start.add(look.scale(100));
                BlockHitResult hit = level.clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, user));
                if (hit.getType() == HitResult.Type.BLOCK) {
                    Vec3 pos = hit.getLocation();
                    // 爆発を発生させる
                    level.explode(user, pos.x, pos.y, pos.z, 5.0F, Level.ExplosionInteraction.BLOCK);
                    cooldown3.put(id, 20*20);
                }
            }
            if (type == 4 && cooldown4.get(id) <= 0) {
                Vec3 eyePos = user.getEyePosition();
                Vec3 look = user.getLookAngle().normalize();
                double range = 64.0;
                // 視野角（左右約45度、合計90度）
                double fov = Math.cos(Math.toRadians(45));
                // 周囲64ブロック以内のMobを取得
                List<Entity> mobs = level.getEntitiesOfClass(Entity.class, user.getBoundingBox().inflate(range), mob -> mob != user && mob.isAlive());
                for (Entity mob : mobs) {
                    // Mobの中心座標
                    Vec3 mobPos = mob.position().add(0, mob.getBbHeight() * 0.5, 0);
                    Vec3 direction = mobPos.subtract(eyePos);
                    double distance = direction.length();
                    if (distance > range || distance < 0.01) continue;
                    // 視野角の判定
                    Vec3 normalizedDir = direction.normalize();
                    double dot = look.dot(normalizedDir);
                    if (dot < fov) continue;
                    // 壁越しに見えているMobは除外
                    BlockHitResult hit = level.clip(new ClipContext(eyePos, mobPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, user));
                    if (hit.getType() == HitResult.Type.BLOCK) continue;
                    Vec3 explosionPos = mob.position().add(0, mob.getBbHeight() * 0.5, 0);
                    // Mobを削除
                    mob.discard();
                    // 削除したMobの位置で爆発
                    level.explode(user, explosionPos.x, explosionPos.y, explosionPos.z, 3.0F, Level.ExplosionInteraction.NONE);
                    cooldown4.put(id, 120 * 20);
                }
            }
        });
    }
}
