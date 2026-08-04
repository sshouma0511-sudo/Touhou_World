package com.touhou_world.touhou_world_mod.spell_card;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.entity.PeerlessSealBullet;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.sound.Touhou_World_Sounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class ReimuSpellCard {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> bulletCount = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();

    private static final int color_magenta_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").color, 16);
    private static final String temperament_magenta_bullet = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").temperament;
    private static final String power_magenta_bullet = SpellcardData.PEERLESS_SEAL.bullet("magenta_bullet").power;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.PEERLESS_SEAL.bullet("yellow_bullet").power;

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").temperament;
    private static final String power_cyan_bullet = SpellcardData.PEERLESS_SEAL.bullet("cyan_bullet").power;

    public static void peerlessSeal(LivingEntity user) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        bulletCount.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);

        Integer cd = cooldown.get(id);
        Integer bc = bulletCount.get(id);
        Integer c = count.get(id);
        
        if (cd > 0) {
            cooldown.replaceAll((uuid, value) -> cd - 1);
            count.replaceAll((uuid, value) -> 0);
            return;
        }

        Vec3 look = user.getLookAngle();

        bulletCount.replaceAll((uuid, value) -> bc + 1);
        double offset = -2.0F;
        user.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(statusCaps -> {
            int lightPower = statusCaps.getStatus(5);
            int darkPower = statusCaps.getStatus(6);
            if (bc == 1) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), user.level());
                bullet.moveTo(user.getX() + look.x * offset, user.getEyeY() -0.5F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setOwner(user);
                bullet.setColor(color_magenta_bullet);
                bullet.setTemperament(temperament_magenta_bullet);
                bullet.powerType(power_magenta_bullet);
                bullet.userStatus(lightPower, darkPower);
                //bullet.takeDamagePlayer(false);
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
            if (bc == 3) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), user.level());
                bullet.moveTo(user.getX() + look.x * offset, user.getEyeY() -0.5F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setColor(color_yellow_bullet);
                bullet.setTemperament(temperament_yellow_bullet);
                bullet.powerType(power_yellow_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                //bullet.takeDamagePlayer(false);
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
            if (bc == 5) {
                PeerlessSealBullet bullet = new PeerlessSealBullet(Touhou_World_Entities.PEERLESS_SEAL_BULLET.get(), user.level());
                bullet.moveTo(user.getX() + look.x * offset, user.getEyeY() -0.5F, user.getZ() + look.z * offset, user.getYRot(), user.getXRot());
                bullet.setDeltaMovement(look.scale(3.0));
                bullet.setColor(color_cyan_bullet);
                bullet.setTemperament(temperament_cyan_bullet);
                bullet.powerType(power_cyan_bullet);
                bullet.setOwner(user);
                bullet.userStatus(lightPower, darkPower);
                //bullet.takeDamagePlayer(false);
                user.level().addFreshEntity(bullet);
                bulletCount.replaceAll((uuid, value) -> 0);
                count.replaceAll((uuid, value) -> c + 1);
                user.level().playSound(
                        null,
                        user.blockPosition(),
                        Touhou_World_Sounds.SHOTBULLET.get(),
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
        });
        if (c >= 5) cooldown.replaceAll((uuid, value) -> 60);;
        
    }
}
