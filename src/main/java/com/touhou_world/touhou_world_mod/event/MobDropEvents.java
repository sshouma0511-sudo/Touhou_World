package com.touhou_world.touhou_world_mod.event;

import com.touhou_world.touhou_world_mod.entity.PPointEntity;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class MobDropEvents {

    @SubscribeEvent
    public static void onMobDrops(LivingDropsEvent event) {
        LivingEntity mob = event.getEntity();
        if (mob.level().isClientSide) return;

        // プレイヤーが倒した時だけ落とす（任意）
        if (!(event.getSource().getEntity() instanceof Player player)) {
            return;
        }

        ServerLevel level = (ServerLevel) mob.level();

        // 落とす P 点の数（調整可能）
        int amount = 3;

        for (int i = 0; i < amount; i++) {
            PPointEntity p = new PPointEntity(Touhou_World_Entities.P_POINT.get(), level);

            // モブの位置にスポーン
            p.setPos(mob.getX(), mob.getY() + 0.5, mob.getZ());

            level.addFreshEntity(p);
        }
    }
}
