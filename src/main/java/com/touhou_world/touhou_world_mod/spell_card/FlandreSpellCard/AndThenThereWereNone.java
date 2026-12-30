package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.boss.FlandreClone;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import com.touhou_world.touhou_world_mod.entity.friendly.FlandreFriendlyClone;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import com.touhou_world.touhou_world_mod.spell_card.SpellcardData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class AndThenThereWereNone {
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_small_bullet = Integer.parseInt(SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").color, 16);
    private static final String temperament_small_bullet = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").temperament;
    private static final String power_small_bullet = SpellcardData.AND_THEN_THERE_WERE_NONE.bullet("small_bullet").power;

    public static void andThenThereWereNone(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();
        
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);
        
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        count.put(id, co+1);
        
        if (pc == 1) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(color_small_bullet);
                bullet.setTemperament(temperament_small_bullet);
                bullet.powerType(power_small_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                user.level().playSound(
                        null,
                        user.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (co >= 20 * 15) {
                partCount.put(id, 2);
            }
            return;
        }
        if (pc == 2) {
            FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), user.level());
            flandre.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            flandre.setCloneID(4);
            flandre.setLiveTime(20 * 15);
            user.level().addFreshEntity(flandre);
            partCount.put(id, 3);
            return;
        }
        if (pc == 3) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(color_small_bullet);
                bullet.setTemperament(temperament_small_bullet);
                bullet.powerType(power_small_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                user.level().playSound(
                        null,
                        user.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (co >= 20 * 16) {
                partCount.put(id, 4);
            }
            return;
        }
        if (pc == 4) {
            FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), user.level());
            flandre.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            flandre.setCloneID(4);
            flandre.setLiveTime(20 * 14);
            user.level().addFreshEntity(flandre);
            partCount.put(id, 5);
            return;
        }
        if (pc == 5) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(color_small_bullet);
                bullet.setTemperament(temperament_small_bullet);
                bullet.powerType(power_small_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                user.level().playSound(
                        null,
                        user.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (co >= 20 * 17) {
                partCount.put(id, 6);
            }
            return;
        }
        if (pc == 6) {
            FlandreFriendlyClone flandre = new FlandreFriendlyClone(Touhou_World_Entities.FLANDRE_FRIENDLY_CLONE.get(), user.level());
            flandre.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            flandre.setCloneID(4);
            flandre.setLiveTime(20 * 13);
            user.level().addFreshEntity(flandre);
            partCount.put(id, 7);
            return;
        }
        if (pc == 7) {
            Vec3[] dirs = {
                    new Vec3(1, 0, 0),
                    new Vec3(-1, 0, 0),
                    new Vec3(0, 1, 0),
                    new Vec3(0, -1, 0)
            };
            for (Vec3 dir : dirs) {
                Vec3 rotatedDir = dir
                        .yRot((float) Math.toRadians(-user.getYRot()))
                        .xRot((float) Math.toRadians(-user.getXRot()));
                SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
                bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(rotatedDir.scale(0.1));
                bullet.setLiveTime(300);
                bullet.setColor(color_small_bullet);
                bullet.setTemperament(temperament_small_bullet);
                bullet.powerType(power_small_bullet);
                bullet.userStatus(lightPower, darkPower);
                bullet.setOwner(user);
                user.level().addFreshEntity(bullet);
                user.level().playSound(
                        null,
                        user.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
            if (co >= 20*30) {
                partCount.put(id, 1);
            }
            return;
        }
    }
        
    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        count.remove(id);
        partCount.remove(id);
    }
}
