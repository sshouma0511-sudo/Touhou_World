package com.touhou_world.touhou_world_mod.effect;

import net.minecraft.world.entity.player.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class DarkSideManager {
    private static final Set<UUID> invisiblePlayers = new HashSet<>();

    public static void setInvisible(Player player, boolean invisible) {
        if (invisible) {
            invisiblePlayers.add(player.getUUID());
        } else {
            invisiblePlayers.remove(player.getUUID());
        }
    }

    public static boolean isInvisible(UUID uuid) {
        return invisiblePlayers.contains(uuid);
    }

    public static Set<UUID> getAll() {
        return invisiblePlayers;
    }
}
