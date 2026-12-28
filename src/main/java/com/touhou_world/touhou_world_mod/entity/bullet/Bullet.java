package com.touhou_world.touhou_world_mod.entity.bullet;

import com.touhou_world.touhou_world_mod.Touhou_World;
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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class Bullet extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Integer> COLOR =
            SynchedEntityData.defineId(Bullet.class, EntityDataSerializers.INT);

    // 登録用コンストラクタ（必須）
    public Bullet(EntityType<? extends Bullet> type, Level world) {
        super(type, world);
    }

    // 座標付きコンストラクタ（便利用）
    public Bullet(EntityType<? extends Bullet> type, Level world, double x, double y, double z) {
        super(type, world);
        this.setPos(x, y, z);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.AIR; // アイテム描画を無効化
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(COLOR, 0xFFFFFF);
    }

    public void setColor(int rgb) {
        this.entityData.set(COLOR, rgb);
    }

    private boolean rotating = false;
    private float rotatingRotation = 0.0F;
    private float rotatingSpeed = 0.0F;
    private int rotatingTime = 0;
    public void rotating(float rotatingRotation, float rotatingSpeed, int rotatingTime) {
        rotating = true;
        this.rotatingRotation = rotatingRotation;
        this.rotatingSpeed = rotatingSpeed;
        this.rotatingTime = rotatingTime;
    }

    private boolean moveStopMove = false;
    private int moveTime1 = 0;
    private int stopTime = 0;
    private int color = 0;
    private int moveTime2 = 0;
    private float speed = 0.0F;
    private float rotation = 0.0F;
    public void moveStopMove(int moveTime1, int stopTime,int color, int moveTime2, float speed, float rotation) {
        moveStopMove = true;
        this.moveTime1 = moveTime1;
        this.stopTime = stopTime;
        this.color = color;
        this.moveTime2 = moveTime2;
        this.speed = speed;
        this.rotation = rotation;
    }

    private boolean moveStopMoveNew = false;
    public void moveStopMoveNew(int moveTime1, int stopTime, int moveTime2, float speed, float rotation) {
        moveStopMoveNew = true;
        this.moveTime1 = moveTime1;
        this.stopTime = stopTime;
        this.moveTime2 = moveTime2;
        this.speed = speed;
        this.rotation = rotation;
    }

    public static final TagKey<EntityType<?>> TOUHOU_TAG = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("touhou_world", "touhou"));
    private boolean takeDamageTouhou = true;
    public void takeDamageTouhou(boolean take) {
        this.takeDamageTouhou = take;
    }
    private boolean takeDamagePlayer = true;
    public void takeDamagePlayer(boolean take) {
        this.takeDamagePlayer = take;
    }
    private String powerType = null;
    public void powerType(String powerType) {
        this.powerType = powerType;
    }
    private int lightPower = 0;
    private int darkPower = 0;
    public void userStatus(int lightPower, int darkPower) {
        this.lightPower = lightPower;
        this.darkPower = darkPower;
    }
    private String temperament = "Mu";
    public void setTemperament(String temperament) {
        this.temperament = temperament;
    }

    private String bulletType = "Undifind";
    public void bulletType(String bulletType) {
        this.bulletType = bulletType;
    }

    public int getColor() {
        return this.entityData.get(COLOR);
    }
    public float damage = 0;

    private int liveTime = 0;
    public void setLiveTime(int liveTime) {
        this.liveTime = liveTime;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);

        Entity target = result.getEntity();
        Entity owner = this.getOwner();

        if (target == owner) {
            return; // 自分自身には当たらない
        }
        if (!takeDamageTouhou && Touhou_World_Entities.isTouhouEntity(target)) return;
        if (!takeDamagePlayer && target instanceof Player) return;

        if (target instanceof LivingEntity living) {
            if (powerType != null) {
                final float lp = lightPower;
                final float dp = darkPower;
                if ("陽気".equals(powerType)) damage += lp * (1 - (int)((lp-1)/10)*0.1F);
                if ("陰気".equals(powerType)) damage += dp * (1 - (int)((dp-1)/10)*0.1F);
            }
            final float[] powerDamage = {damage};
            if (!"Mu".equals(temperament)) {
                living.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
                    int slot = 0;
                    if ("Getu".equals(temperament)) slot = 1;
                    if ("Ka".equals(temperament)) slot = 2;
                    if ("Sui".equals(temperament)) slot = 3;
                    if ("Moku".equals(temperament)) slot = 4;
                    if ("Kin".equals(temperament)) slot = 5;
                    if ("Do".equals(temperament)) slot = 6;
                    if (!"None".equals(temperament)) {
                        int t = capT.getTemperament(slot);
                        int eP = capT.getEffectTemperamentPlus(slot);
                        int eM = capT.getEffectTemperamentMinus(slot);
                        int damegeT = t + eP + eM;
                        if (damegeT <= -2) powerDamage[0] *= 2;
                        if (damegeT == -1) powerDamage[0] *= 1.5F;
                        if (damegeT == 1) powerDamage[0] *= 0.5F;
                        if (damegeT >= 2) powerDamage[0] = 0;
                    }
                });
            }
            if (owner instanceof Player player) {
                living.hurt(this.damageSources().playerAttack(player), powerDamage[0]);
            } else if (owner instanceof LivingEntity mob) {
                living.hurt(this.damageSources().mobAttack(mob), powerDamage[0]);
            } else {
                living.hurt(this.damageSources().indirectMagic(this, null), powerDamage[0]);
            }
            if ("Rumia".equals(bulletType)) {
                living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 0));
                living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_MOON.get(), 35, 0));
            }
            if ("Patchouli_Fire".equals(bulletType)) {
                living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_FIRE.get(), 35, 0));
            }
            if ("Patchouli_Wood".equals(bulletType)) {
                living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_TREE.get(), 35, 0));
            }
            if ("Patchouli_Water".equals(bulletType)) {
                living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_WATER.get(), 35, 0));
            }
            if ("Patchouli_Gold".equals(bulletType)) {
                living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_GOLD.get(), 35, 0));
            }
        }
        this.discard();
    }
    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    private boolean gravity = true;
    public void useGravity(boolean gravity) {
        this.gravity = !gravity;
    }
    @Override
    public boolean isNoGravity() {
        return gravity; // 常に重力なし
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
    private Vec3 savedDirection = null;
    @Override
    public void tick() {
        super.tick();
        tickCount++;
        if (this.getDeltaMovement().length() <= 0.01 * 0.01) {
            // 弾の当たり判定を少し拡張
            AABB hitbox = this.getBoundingBox().inflate(0.2);
            List<LivingEntity> targets = this.level().getEntitiesOfClass(
                    LivingEntity.class,
                    hitbox,
                    entity -> entity.isAlive()
                            && entity != this.getOwner()
                            && !entity.isSpectator()
            );
            for (LivingEntity target : targets) {
                // 実際に当たり判定が発生したときの処理
                EntityHitResult hitResult = new EntityHitResult(target);
                this.onHitEntity(hitResult);
                // 1回当たったら終了
                break;
            }
        }
        if (rotating && rotatingTime > 0) {
            savedDirection = this.getDeltaMovement().normalize();
            Vec3 dir = savedDirection;
            dir = dir.yRot((float) Math.toRadians(rotatingRotation));
            this.setDeltaMovement(dir.scale(rotatingSpeed));
            rotatingTime --;
        }
        if (moveStopMoveNew) {
            // ① 停止前に元の方向を保存
            if (tickCount == moveTime1 - 1) {
                savedDirection = this.getDeltaMovement().normalize();
            }
            // ② 停止フェーズ
            if (tickCount >= moveTime1 && tickCount < moveTime1 + stopTime) {
                this.setDeltaMovement(Vec3.ZERO);
                return;
            }
            // ③ 停止後に savedDirection を使って再加速
            if (tickCount == moveTime1 + stopTime) {
                if (savedDirection == null) {
                    savedDirection = new Vec3(0, 0, 1); // 念のための保険
                }
                Vec3 dir = savedDirection;
                dir = dir.yRot((float) Math.toRadians(rotation));
                this.setDeltaMovement(dir.scale(speed));
            }
            // ④ moveTime2 終了後に消す
            if (tickCount > moveTime1 + stopTime + moveTime2) {
                this.discard();
            }
        }
        if (moveStopMove) {
            // ① 停止前に元の方向を保存
            if (tickCount == moveTime1 - 1) {
                savedDirection = this.getDeltaMovement().normalize();
            }
            // ② 停止フェーズ
            if (tickCount >= moveTime1 && tickCount < moveTime1 + stopTime) {
                this.setDeltaMovement(Vec3.ZERO);
                this.entityData.set(COLOR, color);
                return;
            }
            // ③ 停止後に savedDirection を使って再加速
            if (tickCount == moveTime1 + stopTime) {
                if (savedDirection == null) {
                    savedDirection = new Vec3(0, 0, 1); // 念のための保険
                }
                Vec3 dir = savedDirection;
                dir = dir.yRot((float) Math.toRadians(rotation));
                this.setDeltaMovement(dir.scale(speed));
            }
            // ④ moveTime2 終了後に消す
            if (tickCount > moveTime1 + stopTime + moveTime2) {
                this.discard();
            }
        }
        else {
            if (liveTime == 0 ? (tickCount > Touhou_World_Entities.bulletTimeMax()) : (tickCount > liveTime)) {
                this.discard();
            }
        }
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return distance < Touhou_World.getBulletRenderRange() * Touhou_World.getBulletRenderRange();
    }
}
