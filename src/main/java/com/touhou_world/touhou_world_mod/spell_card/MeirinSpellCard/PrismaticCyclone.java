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
import java.util.Random;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = Touhou_World.MOD_ID)
public class PrismaticCyclone {
    private static final Random RAND = new Random();

    private static final int color_blue_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("blue_bullet").color, 16);

    private static final int color_green_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("green_bullet").color, 16);

    private static final int color_yellow_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("yellow_bullet").color, 16);

    private static final int color_cyan_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("cyan_bullet").color, 16);

    private static final int color_orange_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("orange_bullet").color, 16);

    private static final int color_purple_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("purple_bullet").color, 16);

    private static final int color_pink_bullet = Integer.parseInt(SpellcardData.PRISMATIC_CYCLONE.bullet("pink_bullet").color, 16);
    
    public static void prismaticCyclone(LivingEntity user, int lightPower, int darkPower) {
        Level world = user.level();
        if (world.isClientSide) return;
        
        int n = 10;
        double goldenAngle = Math.PI * (3 - Math.sqrt(5));
        for (int i = 0; i < n; i++) {
            double y = 1 - (i / (double) (n - 1)) * 2;
            double radius = Math.sqrt(1 - y * y);
            double theta = goldenAngle * i;

            double x = Math.cos(theta + Math.PI / 18*RAND.nextFloat(18)) * radius;
            double z = Math.sin(theta + Math.PI / 18*RAND.nextFloat(18)) * radius;

            Vec3 dir = new Vec3(x, y, z);

            Vec3 rotatedDir = dir
                    .yRot((float) Math.toRadians(-user.getYRot()))
                    .xRot((float) Math.toRadians(-user.getXRot()));

            CrystalBullet bullet = new CrystalBullet(
                    Touhou_World_Entities.CRYSTAL_BULLET.get(),
                    user.level()
            );

            int num = RAND.nextInt(7);
            int color = 0xFF0000;
            if (num == 0) color = color_blue_bullet;
            if (num == 1) color = color_green_bullet;
            if (num == 2) color = color_yellow_bullet;
            if (num == 3) color = color_cyan_bullet;
            if (num == 4) color = color_orange_bullet;
            if (num == 5) color = color_purple_bullet;
            if (num == 6) color = color_pink_bullet;

            float speed = 0.5F + 0.1F * RAND.nextFloat(5);
            bullet.moveTo(user.getX(), user.getEyeY(), user.getZ(), user.getYRot(), user.getXRot());
            bullet.setDeltaMovement(rotatedDir.scale(speed));
            bullet.setColor(color);
            bullet.setTemperament("Ka");
            bullet.powerType("陽気");
            bullet.setOwner(user);
            bullet.userStatus(lightPower, darkPower);
            user.level().addFreshEntity(bullet);
        }
        user.level().playSound(
                null,
                user.blockPosition(),
                Touhou_World_Sounds.SHOTBULLET.get(),
                SoundSource.PLAYERS,
                1.0F,
                1.0F
        );
    }
}
