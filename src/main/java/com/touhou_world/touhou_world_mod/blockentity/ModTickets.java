package com.touhou_world.touhou_world_mod.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.TicketType;

public class ModTickets {
    public static final TicketType<BlockPos> CHUNK_LOADER_TICKET =
            TicketType.create("chunk_loader", BlockPos::compareTo);
}
