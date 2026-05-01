package com.touhou_world.touhou_world_mod;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.spawn.Touhou_World_EntitySpawn;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber(modid = "touhou_world", bus = Mod.EventBusSubscriber.Bus.MOD)
public class Touhou_World_EventHandler {
    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Touhou_World_EntitySpawn::registerSpawnPlacements);
    }
}
