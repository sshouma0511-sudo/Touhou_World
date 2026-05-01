package com.touhou_world.touhou_world_mod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.TicketType;

import java.util.Comparator;

public class ModTickets {

    public static final TicketType<BlockPos> CHUNK_LOADER_TICKET =
            TicketType.create("chunk_loader", Comparator.comparingLong(BlockPos::asLong), 300);

}