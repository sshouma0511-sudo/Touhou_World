package com.touhou_world.touhou_world_mod.blockentity;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.block.BanknoteFairyBlock;
import com.touhou_world.touhou_world_mod.block.Touhou_World_Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_BlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Touhou_World.MOD_ID);

    public static final RegistryObject<BlockEntityType<BanknoteFairyBlockEntity>> BANKNOTE_FAIRY =
            BLOCK_ENTITIES.register("banknote_fairy",
                    () -> BlockEntityType.Builder.of(
                            BanknoteFairyBlockEntity::new,
                            Touhou_World_Blocks.BANKNOTE_FAIRY_BLOCK.get()
                    ).build(null)
            );

    public static final RegistryObject<BlockEntityType<ChunkLoaderBlockEntity>> CHUNK_LOADER =
            BLOCK_ENTITIES.register("chunk_loader",
                    () -> BlockEntityType.Builder.of(
                            ChunkLoaderBlockEntity::new,
                            Touhou_World_Blocks.CHUNK_LOADER.get()
                    ).build(null)
            );

    public static final RegistryObject<BlockEntityType<DarknessBlockEntity>> DARKNESS_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("darkness_block",
                    () -> BlockEntityType.Builder.of(
                            DarknessBlockEntity::new,
                            Touhou_World_Blocks.DARKNESS_BLOCK.get()
                    ).build(null)
            );


    public static final RegistryObject<BlockEntityType<RecordPlayerEntity>> RECORD_PLAYER_ENTITY =
            BLOCK_ENTITIES.register("record_player",
                    () -> BlockEntityType.Builder.of(
                            RecordPlayerEntity::new,
                            Touhou_World_Blocks.RECORD_PLAYER.get()
                    ).build(null)
            );
}
