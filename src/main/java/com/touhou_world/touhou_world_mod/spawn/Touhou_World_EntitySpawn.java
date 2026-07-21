package com.touhou_world.touhou_world_mod.spawn;

import com.touhou_world.touhou_world_mod.entity.Rumia;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;

public class Touhou_World_EntitySpawn {
    public static void registerSpawnPlacements() {
        SpawnPlacements.register(Touhou_World_Entities.VENGEFULSPIRIT.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::vengefulSpiritDaytimeRule);

        SpawnPlacements.register(Touhou_World_Entities.FAIRY_BLUE.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::fairyDaytimeRule);
        SpawnPlacements.register(Touhou_World_Entities.FAIRY_GREEN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::fairyDaytimeRule);
        SpawnPlacements.register(Touhou_World_Entities.FAIRY_RED.get(),   SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::fairyDaytimeRule);
        SpawnPlacements.register(Touhou_World_Entities.FAIRY_PURPLE.get(),SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::fairyDaytimeRule);
        SpawnPlacements.register(Touhou_World_Entities.FAIRY_YELLOW.get(),SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::fairyDaytimeRule);

        SpawnPlacements.register(Touhou_World_Entities.RUMIA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::rumiaDaytimeRule);
        SpawnPlacements.register(Touhou_World_Entities.CIRNO.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TouhouSpawnRules::cirnoDaytimeRule);
    }
}