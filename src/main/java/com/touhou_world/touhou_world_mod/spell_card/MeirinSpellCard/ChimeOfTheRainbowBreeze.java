package com.touhou_world.touhou_world_mod.spell_card.MeirinSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.CrystalBullet;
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
public class ChimeOfTheRainbowBreeze {
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_purple_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("purple_bullet").color, 16);

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("blue_bullet").color, 16);

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("cyan_bullet").color, 16);

    private static final int color_lemon_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("lemon_bullet").color, 16);

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("yellow_bullet").color, 16);

    private static final int color_orange_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("orange_bullet").color, 16);

    private static final int color_red_bullet = Integer.parseInt(SpellcardData.CHIME_OF_THE_RAINBOW_BREEZE.bullet("red_bullet").color, 16);
    
    public static void chimeOfTheRainbowBreeze(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;

        UUID id = user.getUUID();

        cooldown.putIfAbsent(id, 0);
        count.putIfAbsent(id, 0);
        partCount.putIfAbsent(id, 1);

        Integer cd = cooldown.get(id);
        Integer co = count.get(id);
        Integer pc = partCount.get(id);

        if (cd > 0) return;
        
        int groups = 60;
        for (int i = 0; i < 4; i++) {
            for (int l = 0; l < 7; l++) {
                double theta = 0;
                if (pc == 1) theta = (Math.PI * 2 / groups * (co-l)) + (Math.PI / 2 * i);
                if (pc == 2) theta = (Math.PI * 2 / groups * (-co-l-1)) + (Math.PI / 2 * i);

                double x = Math.cos(theta);
                double z = Math.sin(theta);

                for (int m = -1; m < 2; m++) {
                    double y = Math.sin(Math.PI * 2 / groups * co * m);

                    Vec3 dir1 = new Vec3(x, y, z);

                    Vec3 rotatedDir1 = dir1
                            .yRot((float) Math.toRadians(-user.getYRot()))
                            .xRot((float) Math.toRadians(-user.getXRot()));

                    if (l == 0) ShootBullet(user, rotatedDir1, color_purple_bullet, lightPower, darkPower);
                    if (l == 1) ShootBullet(user, rotatedDir1, color_blue_bullet, lightPower, darkPower);
                    if (l == 2) ShootBullet(user, rotatedDir1, color_cyan_bullet, lightPower, darkPower);
                    if (l == 3) ShootBullet(user, rotatedDir1, color_lemon_bullet, lightPower, darkPower);
                    if (l == 4) ShootBullet(user, rotatedDir1, color_yellow_bullet, lightPower, darkPower);
                    if (l == 5) ShootBullet(user, rotatedDir1, color_orange_bullet, lightPower, darkPower);
                    if (l == 6) ShootBullet(user, rotatedDir1, color_red_bullet, lightPower, darkPower);
                }
            }
        }
        user.level().playSound(
                null,
                user.blockPosition(),
                Touhou_World_Sounds.SHOTBULLET.get(),
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );
        count.put(id, co+1);
        cooldown.put(id, cd+1);
        if (co >= 60) {
            if (pc == 1) {
                partCount.put(id, 2);
            }else {
                partCount.put(id, 1);
            }
            count.put(id, 0);
        }
    }

    private static void ShootBullet(LivingEntity user, Vec3 rotatedDir1, int color, int lightPower, int darkPower) {
        CrystalBullet bullet = new CrystalBullet(
                Touhou_World_Entities.CRYSTAL_BULLET.get(),
                user.level()
        );
        bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
        bullet.setDeltaMovement(rotatedDir1.scale(1.0F));
        bullet.setColor(color);
        bullet.setTemperament("Mu");
        bullet.powerType("陽気");
        bullet.setOwner(user);
        bullet.userStatus(lightPower, darkPower);
        user.level().addFreshEntity(bullet);
    }
    
    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        cooldown.replaceAll((uuid, value) -> Math.max(0, value - 1));
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID id = event.getEntity().getUUID();
        cooldown.remove(id);
        count.remove(id);
        partCount.remove(id);
    }
}
