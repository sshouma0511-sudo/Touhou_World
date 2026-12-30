package com.touhou_world.touhou_world_mod.spell_card.FlandreSpellCard;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.bullet.SmallBullet;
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
import java.util.Random;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class StarBowBreak {
    private static final Random RAND = new Random();
    
    private static final Map<UUID, Integer> cooldown = new HashMap<>();
    private static final Map<UUID, Integer> count = new HashMap<>();
    private static final Map<UUID, Integer> partCount = new HashMap<>();

    private static final int color_purple_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").color, 16);
    private static final String temperament_purple_bullet = SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").temperament;
    private static final String power_purple_bullet = SpellcardData.STAR_BOW_BREAK.bullet("purple_bullet").power;
    
    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").color, 16);
    private static final String temperament_blue_bullet = SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").temperament;
    private static final String power_blue_bullet = SpellcardData.STAR_BOW_BREAK.bullet("blue_bullet").power;

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").color, 16);
    private static final String temperament_cyan_bullet = SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").temperament;
    private static final String power_cyan_bullet = SpellcardData.STAR_BOW_BREAK.bullet("cyan_bullet").power;

    private static final int color_green_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").color, 16);
    private static final String temperament_green_bullet = SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").temperament;
    private static final String power_green_bullet = SpellcardData.STAR_BOW_BREAK.bullet("green_bullet").power;

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").color, 16);
    private static final String temperament_yellow_bullet = SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").temperament;
    private static final String power_yellow_bullet = SpellcardData.STAR_BOW_BREAK.bullet("yellow_bullet").power;

    private static final int color_red_bullet = Integer.parseInt(SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").color, 16);
    private static final String temperament_red_bullet = SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").temperament;
    private static final String power_red_bullet = SpellcardData.STAR_BOW_BREAK.bullet("red_bullet").power;
    
    public static void starBowBreak(LivingEntity user, int lightPower, int darkPower) {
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

        Vec3 targetPos = user.position();
        if (pc == 1) {
            for (int i = 0; i < 19; i++) {
                Vec3 spawnPosR = targetPos.add(-9 + i, 9, co);
                setBullet(user, spawnPosR, color_red_bullet, temperament_red_bullet);
                Vec3 spawnPosP = targetPos.add(-9 + i, 9, -co);
                setBullet(user, spawnPosP, color_purple_bullet, temperament_purple_bullet);
                Vec3 spawnPosY = targetPos.add(co, 10, -9 + i);
                setBullet(user, spawnPosY, color_yellow_bullet, temperament_yellow_bullet);
                Vec3 spawnPosC = targetPos.add(-co, 10, -9 + i);
                setBullet(user, spawnPosC, color_cyan_bullet, temperament_cyan_bullet);
            }
            if (co <= 9) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                cooldown.put(id, 20);
                partCount.put(id, 2);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            return;
        }
        if (pc == 2) {
            for (int i = 0; i < 19; i++) {
                Vec3 spawnPosP = targetPos.add(-9 + i, 8, -9+co);
                setBullet(user, spawnPosP, color_purple_bullet, temperament_purple_bullet);
                Vec3 spawnPosB = targetPos.add(-9 + i, 8.5, -9+co);
                setBullet(user, spawnPosB, color_blue_bullet, temperament_blue_bullet);
                Vec3 spawnPosC = targetPos.add(-9 + i, 9, -9+co);
                setBullet(user, spawnPosC, color_cyan_bullet, temperament_cyan_bullet);
                Vec3 spawnPosG = targetPos.add(-9 + i, 9.5, -9+co);
                setBullet(user, spawnPosG, color_green_bullet, temperament_green_bullet);
                Vec3 spawnPosY = targetPos.add(-9 + i, 10, -9+co);
                setBullet(user, spawnPosY, color_yellow_bullet, temperament_yellow_bullet);
                Vec3 spawnPosR = targetPos.add(-9 + i, 10.5, -9+co);
                setBullet(user, spawnPosR, color_red_bullet, temperament_red_bullet);
            }
            if (co <= 19) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                cooldown.put(id, 20);
                partCount.put(id, 3);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            return;
        }
        if (pc == 3) {
            for (int i = 0; i < 19; i++) {
                Vec3 spawnPosP = targetPos.add(-9 + i, 8, 9-co);
                setBullet(user, spawnPosP, color_purple_bullet, temperament_purple_bullet);
                Vec3 spawnPosB = targetPos.add(-9 + i, 8.5, 9-co);
                setBullet(user, spawnPosB, color_blue_bullet, temperament_blue_bullet);
                Vec3 spawnPosC = targetPos.add(-9 + i, 9, 9-co);
                setBullet(user, spawnPosC, color_cyan_bullet, temperament_cyan_bullet);
                Vec3 spawnPosG = targetPos.add(-9 + i, 9.5, 9-co);
                setBullet(user, spawnPosG, color_green_bullet, temperament_green_bullet);
                Vec3 spawnPosY = targetPos.add(-9 + i, 10, 9-co);
                setBullet(user, spawnPosY, color_yellow_bullet, temperament_yellow_bullet);
                Vec3 spawnPosR = targetPos.add(-9 + i, 10.5, 9-co);
                setBullet(user, spawnPosR, color_red_bullet, temperament_red_bullet);
            }
            if (co <= 19) {
                count.put(id, co+1);
            }else {
                count.put(id, 0);
                cooldown.put(id, 20);
                partCount.put(id, 1);
            }
            user.level().playSound(
                    null,
                    user.blockPosition(),
                    Touhou_World_Sounds.SHOTBULLET.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
            return;
        }
    }

    private static void setBullet(LivingEntity user, Vec3 spawnPos, int color, String temperament) {
        Vec3 dir = new Vec3(0, RAND.nextFloat(4)*0.3 + 0.05, 0);

        SmallBullet bullet = new SmallBullet(Touhou_World_Entities.SMALL_BULLET.get(), user.level());
        bullet.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, user.getYRot(), user.getXRot());
        bullet.setDeltaMovement(dir);
        bullet.useGravity(true);
        bullet.setColor(color);
        bullet.setTemperament(temperament);
        bullet.powerType("陰気");
        bullet.setOwner(user);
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
