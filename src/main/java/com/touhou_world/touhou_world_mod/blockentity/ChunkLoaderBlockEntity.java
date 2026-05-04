package com.touhou_world.touhou_world_mod.blockentity;


import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.client.TouhouWorldClientData;
import com.touhou_world.touhou_world_mod.network.ChunkBorderPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.network.PacketDistributor;

public class ChunkLoaderBlockEntity extends BlockEntity {

    private boolean loaded = false;

    public ChunkLoaderBlockEntity(BlockPos pos, BlockState state) {
        super(Touhou_World_BlockEntities.CHUNK_LOADER.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, ChunkLoaderBlockEntity be) {
        if (level.isClientSide) return;

        ServerLevel server = (ServerLevel) level;
        ChunkPos chunkPos = new ChunkPos(pos);
        //System.out.println("ChunkLoader active at " + pos);

        //    TouhouWorldClientData.addChunkToRender(chunkPos);


        if (!be.loaded) {
            server.getChunkSource().addRegionTicket(
                    ModTickets.CHUNK_LOADER_TICKET,
                    chunkPos,
                    1,
                    pos
            );
            be.loaded = true;
        }
        /*
        NetworkHandler.INSTANCE.send(
                PacketDistributor.ALL.noArg(),
                new ChunkBorderPacket(chunkPos)
        );
        */
    }

    @Override
    public void setRemoved() {
        if (level instanceof ServerLevel server) {
            ChunkPos chunkPos = new ChunkPos(worldPosition);
            server.getChunkSource().removeRegionTicket(
                    ModTickets.CHUNK_LOADER_TICKET,
                    chunkPos,
                    1,
                    worldPosition
            );
        }
        super.setRemoved();
    }

    public static void showChunkBorder(ServerLevel level, ChunkPos chunk) {
        int x1 = chunk.getMinBlockX();
        int z1 = chunk.getMinBlockZ();
        int x2 = chunk.getMaxBlockX();
        int z2 = chunk.getMaxBlockZ();

        // ★ ブロックの高さに合わせる（見える）
        int y = level.getHeight(Heightmap.Types.WORLD_SURFACE, x1, z1) + 1;

        level.sendParticles(ParticleTypes.END_ROD, x1 + 0.5, y, z1 + 0.5, 20, 0.2, 0.2, 0.2, 0.01);
        level.sendParticles(ParticleTypes.END_ROD, x2 + 0.5, y, z1 + 0.5, 20, 0.2, 0.2, 0.2, 0.01);
        level.sendParticles(ParticleTypes.END_ROD, x1 + 0.5, y, z2 + 0.5, 20, 0.2, 0.2, 0.2, 0.01);
        level.sendParticles(ParticleTypes.END_ROD, x2 + 0.5, y, z2 + 0.5, 20, 0.2, 0.2, 0.2, 0.01);
    }

}

