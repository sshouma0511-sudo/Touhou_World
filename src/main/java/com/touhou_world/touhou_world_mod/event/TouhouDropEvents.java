package com.touhou_world.touhou_world_mod.event;

import com.touhou_world.touhou_world_mod.entity.PPointEntity;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.item.Touhou_World_Items;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "touhou_world")
public class TouhouDropEvents {
    @SubscribeEvent
    public static void onMobDrops(LivingDropsEvent event) {
        LivingEntity mob = event.getEntity();
        if (mob.level().isClientSide) return;

        // プレイヤーが倒した時だけ
        if (!(event.getSource().getEntity() instanceof Player player)) {
            return;
        }
        if (!Touhou_World_Entities.isTouhouEntity(mob)) return;

        ServerLevel level = (ServerLevel) mob.level();

        double dropChance = 0.05;

        if (level.random.nextDouble() < dropChance || Touhou_World_Entities.isTouhouBoss(mob)) {
            ItemEntity drop = new ItemEntity(
                    level,
                    mob.getX(), mob.getY(), mob.getZ(),
                    new ItemStack(Touhou_World_Items.TICKETOFGACHA.get())
            );
            event.getDrops().add(drop);
        }
    }
}
