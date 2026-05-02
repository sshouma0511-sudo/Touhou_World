package com.touhou_world.touhou_world_mod.world;

import com.touhou_world.touhou_world_mod.Touhou_World;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public class Touhou_World_Dimensions {
    public static final ResourceKey<Level> GENSOKYO_DIMENSION_KEY =
            ResourceKey.create(Registries.DIMENSION, new ResourceLocation(Touhou_World.MOD_ID, "gensokyo_dimension"));
}
