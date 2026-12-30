package com.touhou_world.touhou_world_mod.TacticalAbility;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.capability.TacticalAbilityType.TacticalAbilityTypeCapability;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.FlameBullet;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.*;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown1;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown2;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown3;
import static com.touhou_world.touhou_world_mod.TacticalAbility.TacticalAbility.cooldown4;

public class PatchouliAbility {
    public static void TacticalAbility(LivingEntity user, Level level, UUID id) {
        cooldown1.putIfAbsent(id, 0);
        cooldown2.putIfAbsent(id, 0);
        cooldown3.putIfAbsent(id, 0);
        cooldown4.putIfAbsent(id, 0);
        user.getCapability(TacticalAbilityTypeCapability.INSTANCE).ifPresent(cap -> {
            int type = cap.getType();
            Block block = Touhou_World_Blocks.DARKNESS_BLOCK.get();
            BlockPos center = user.blockPosition();
            Vec3 look = user.getLookAngle();
            double offset = 0.5;
            user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
                int lightPower = statusCaps.getStatus(5);
                int darkPower = statusCaps.getStatus(6);
                //
                if (type == 1 && cooldown1.get(id) <= 0) {
                    FlameBullet smallBullet = new FlameBullet(Touhou_World_Entities.FLAME_BULLET.get(), level);
                    smallBullet.moveTo(user.getX() + look.x * offset, user.getEyeY() - 0.25F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                    smallBullet.setDeltaMovement(look.scale(2.0));
                    smallBullet.setColor(0xFF0000);
                    smallBullet.setOwner(user);
                    smallBullet.powerType("陽気");
                    smallBullet.userStatus(lightPower, darkPower);
                    smallBullet.setTemperament("Ka");
                    smallBullet.bulletType("Patchouli_Fire");
                    level.addFreshEntity(smallBullet);
                    Touhou_World.patchouliTem = "Ka";
                    cooldown1.put(id, 5*20);
                }
                //
                if (type == 2 && cooldown2.get(id) <= 0) {
                    FlameBullet smallBullet = new FlameBullet(Touhou_World_Entities.FLAME_BULLET.get(), level);
                    smallBullet.moveTo(user.getX() + look.x * offset, user.getEyeY() - 0.25F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                    smallBullet.setDeltaMovement(look.scale(2.0));
                    smallBullet.setColor(0x00FF00);
                    smallBullet.setOwner(user);
                    smallBullet.powerType("陽気");
                    smallBullet.userStatus(lightPower, darkPower);
                    smallBullet.setTemperament("Moku");
                    smallBullet.bulletType("Patchouli_Wood");
                    level.addFreshEntity(smallBullet);
                    Touhou_World.patchouliTem = "Moku";
                    cooldown2.put(id, 5*20);
                }
                //
                if (type == 3 && cooldown3.get(id) <= 0) {
                    FlameBullet smallBullet = new FlameBullet(Touhou_World_Entities.FLAME_BULLET.get(), level);
                    smallBullet.moveTo(user.getX() + look.x * offset, user.getEyeY() - 0.25F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                    smallBullet.setDeltaMovement(look.scale(2.0));
                    smallBullet.setColor(0x0000FF);
                    smallBullet.setOwner(user);
                    smallBullet.powerType("陽気");
                    smallBullet.userStatus(lightPower, darkPower);
                    smallBullet.setTemperament("Sui");
                    smallBullet.bulletType("Patchouli_Water");
                    level.addFreshEntity(smallBullet);
                    Touhou_World.patchouliTem = "Sui";
                    cooldown3.put(id, 5*20);
                }
                //
                if (type == 4 && cooldown4.get(id) <= 0) {
                    FlameBullet smallBullet = new FlameBullet(Touhou_World_Entities.FLAME_BULLET.get(), level);
                    smallBullet.moveTo(user.getX() + look.x * offset, user.getEyeY() - 0.25F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                    smallBullet.setDeltaMovement(look.scale(2.0));
                    smallBullet.setColor(0xFFFF00);
                    smallBullet.setOwner(user);
                    smallBullet.powerType("陽気");
                    smallBullet.userStatus(lightPower, darkPower);
                    smallBullet.setTemperament("Kin");
                    smallBullet.bulletType("Patchouli_Gold");
                    level.addFreshEntity(smallBullet);
                    Touhou_World.patchouliTem = "Kin";
                    cooldown4.put(id, 5*20);
                }

            });
        });
    }
}
