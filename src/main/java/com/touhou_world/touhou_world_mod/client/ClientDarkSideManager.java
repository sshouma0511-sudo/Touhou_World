package com.touhou_world.touhou_world_mod.client;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class ClientDarkSideManager {
    private static final Set<UUID> invisiblePlayers = new HashSet<>();

    public static void add(UUID id) {
        invisiblePlayers.add(id);
    }

    public static void remove(UUID id) {
        invisiblePlayers.remove(id);
    }

    public static boolean isInvisible(UUID id) {
        return invisiblePlayers.contains(id);
    }
}
