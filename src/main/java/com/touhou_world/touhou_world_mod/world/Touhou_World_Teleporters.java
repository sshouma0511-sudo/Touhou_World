package com.touhou_world.touhou_world_mod.world;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.ITeleporter;

import java.util.function.Function;

public class Touhou_World_Teleporters {

    public static void teleportToMyDimension(ServerPlayer player) {
        ServerLevel target = player.server.getLevel(Touhou_World_Dimensions.GENSOKYO_DIMENSION_KEY);
        if (target == null) return;

        player.changeDimension(target, new ITeleporter() {
            @Override
            public Entity placeEntity(Entity entity, ServerLevel current, ServerLevel dest, float yaw, Function<Boolean, Entity> reposition) {
                return reposition.apply(false);
            }
        });
    }

    public static void teleportToOverworld(ServerPlayer player) {
        ServerLevel target = player.server.getLevel(Level.OVERWORLD);
        if (target == null) return;

        player.changeDimension(target, new ITeleporter() {
            @Override
            public Entity placeEntity(Entity entity, ServerLevel current, ServerLevel dest, float yaw, Function<Boolean, Entity> reposition) {
                return reposition.apply(false);
            }
        });
    }

}
