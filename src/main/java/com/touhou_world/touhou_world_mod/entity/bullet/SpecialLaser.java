package com.touhou_world.touhou_world_mod.entity.bullet;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class SpecialLaser extends Entity {
    private static final Logger LOGGER = LoggerFactory.getLogger("TouhouLaser");

    private static final EntityDataAccessor<Float> SIZE =
            SynchedEntityData.defineId(SpecialLaser.class, EntityDataSerializers.FLOAT);

    private int lifeTicks = 0;

    public SpecialLaser(EntityType<? extends SpecialLaser> type, Level level) {
        super(type, level);
    }

    private Entity owner;

    private UUID ownerUUID;

    public void setOwner(Entity owner) {
        this.owner = owner;
        this.ownerUUID = owner.getUUID();
    }


    public Entity getOwner() {
        return this.owner;
    }

    private float rotation = 0F;
    private int rotationTime = 0;
    private int rotationTimeMax = 0;
    public void setRotation(float rotation, int rotationTime) {
        this.rotation = rotation;
        this.rotationTime = rotationTime;
        rotationTimeMax = rotationTime;
    }
    private float rotationNew = 0F;
    private int rotationTimeNew = 0;
    private boolean newRotationEnabled = false;
    public void setNewRotation(float rotation, int rotationTime) {
        this.rotationNew = rotation;
        this.rotationTimeNew = rotationTime;
        this.newRotationEnabled = true;
    }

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

    private static final EntityDataAccessor<Float> ROT_Y =
            SynchedEntityData.defineId(SpecialLaser.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> ROT_X =
            SynchedEntityData.defineId(SpecialLaser.class, EntityDataSerializers.FLOAT);

    private int focusTime = 0;
    public float size = 2.0F;
    public void focusLaser(int focusTime) {
        this.focusTime = focusTime;
    }


    private int liveTime = 60;
    public void setLiveTime(int liveTime) {
        this.liveTime = liveTime;
    }

    @Override
    public void tick() {
        super.tick();

        // まず現在の進行方向
        Vec3 dir = this.getDeltaMovement();
        if (dir.lengthSqr() == 0) {
            // 速度がゼロなら、今の見た目の向きからベクトルを作る
            dir = Vec3.directionFromRotation(this.getXRot(), this.getYRot());
        }
        dir = dir.normalize();

        // 回転処理（両側でやってOK）
        if (rotationTime > 0) {
            float angle = (float) Math.toRadians(rotation) / rotationTimeMax;

            Vec3 newDir = dir.yRot(angle);
            this.setDeltaMovement(newDir);

            float yaw = (float) Math.toDegrees(Math.atan2(-newDir.x, newDir.z));
            float pitch = (float) Math.toDegrees(-Math.asin(newDir.y));

            this.setYRot(yaw);
            this.setXRot(pitch);
            this.yRotO = yaw;
            this.xRotO = pitch;

            rotationTime--;
        }
        if (newRotationEnabled && rotationNew != 0F && rotationTimeNew > 0) {
            float angle = (float) Math.toRadians(rotationNew) / rotationTimeNew;

            Vec3 newDir = dir.yRot(angle);
            this.setDeltaMovement(newDir);

            float yaw = (float) Math.toDegrees(Math.atan2(-newDir.x, newDir.z));
            float pitch = (float) Math.toDegrees(-Math.asin(newDir.y));

            this.setYRot(yaw);
            this.setXRot(pitch);
            this.yRotO = yaw;
            this.xRotO = pitch;
        }

        // ★クライアント側ではダメージ処理をしない
        if (this.level().isClientSide) {
            return;
        }

        // owner 復元
        if (owner == null && ownerUUID != null) {
            Entity e = ((ServerLevel)level()).getEntity(ownerUUID);
            if (e != null) owner = e;
        }

        if (focusTime <= 0) {
            setSize(1.0F);
            lifeTicks++;
            if (lifeTicks >= liveTime) {
                this.discard();
                return;
            }

            Vec3 start = this.position();
            Vec3 end = start.add(dir.scale(LENGTH.getId()));
            double maxDistance = SIZE.getId(); // レーザーの太さ（半径）

            // 範囲内のエンティティを取得（AABBは広めでOK）
            AABB searchBox = new AABB(start, end).inflate(1.0);

            for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, searchBox)) {

                if (target == owner) continue;
                if (!takeDamageTouhou && Touhou_World_Entities.isTouhouEntity(target)) continue;
                if (!takeDamagePlayer) {
                    if (target instanceof Player) continue;
                    if (Touhou_World_Entities.isFriendly(target)) continue;
                }

                // エンティティの中心
                Vec3 p = target.getBoundingBox().getCenter();

                // 線分と点の最短距離を計算
                double distance = p.subtract(start)
                        .cross(end.subtract(start))
                        .length() / end.subtract(start).length();

                if (distance <= maxDistance) {
                    float damage = 10.0F;
                    if (powerType != null) {
                        if ("陽気".equals(powerType)) damage += lightPower;
                        if ("陰気".equals(powerType)) damage += darkPower;
                    }
                    final float[] powerDamage = {damage};
                    if (!"Mu".equals(temperament)) {
                        target.getCapability(TemperamentCapability.INSTANCE).ifPresent(capT -> {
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
                        target.hurt(this.damageSources().playerAttack(player), powerDamage[0]);
                    } else if (owner instanceof LivingEntity mob) {
                        target.hurt(this.damageSources().mobAttack(mob), powerDamage[0]);
                    } else {
                        target.hurt(this.damageSources().indirectMagic(this, null), powerDamage[0]);
                    }
                    if ("Rumia".equals(bulletType))
                        target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 0));
                }
            }
        }else {
            setSize(0.1F);
            focusTime --;
        }
    }



    private static final EntityDataAccessor<Integer> COLOR =
            SynchedEntityData.defineId(SpecialLaser.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> LENGTH =
            SynchedEntityData.defineId(SpecialLaser.class, EntityDataSerializers.FLOAT);

    public void setColor(int rgb) {
        this.entityData.set(COLOR, rgb);
    }

    public int getColor() {
        return this.entityData.get(COLOR);
    }

    public void setSize(float s) {
        this.entityData.set(SIZE, s);
    }

    public float getSize() {
        return this.entityData.get(SIZE);
    }

    public void setLength(float length) {
        this.entityData.set(LENGTH, length);
    }

    public float getLength() {
        return this.entityData.get(LENGTH);
    }


    @Override
    protected void defineSynchedData() {
        this.entityData.define(COLOR, 0xFFFFFF); // 初期値は白
        this.entityData.define(ROT_Y, 0f);
        this.entityData.define(ROT_X, 0f);
        this.entityData.define(SIZE, 1.0F);
        this.entityData.define(LENGTH, 10.0F);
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
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (ownerUUID != null) {
            tag.putUUID("OwnerUUID", ownerUUID);
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.hasUUID("OwnerUUID")) {
            ownerUUID = tag.getUUID("OwnerUUID");
        }
    }


    @Override
    public boolean isPushedByFluid() {
        return false; // 水流などで押されない
    }
    @Override
    public boolean isOnFire() {
        return false; // 常に燃えていない扱い
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return distance < Touhou_World.getBulletRenderRange() * Touhou_World.getBulletRenderRange();
    }

}