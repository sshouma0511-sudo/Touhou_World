package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.Touhou_World;
import com.touhou_world.touhou_world_mod.block.hakugyokurō.*;
import com.touhou_world.touhou_world_mod.block.scarlet_devil_mansion.*;
import com.touhou_world.touhou_world_mod.block.scarlet_devil_mansion.ScarletDevilMansionWhiteWoolStairBlock;
import com.touhou_world.touhou_world_mod.block.scarlet_devil_mansion.wool.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Touhou_World_Blocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Touhou_World.MOD_ID);

    public static final RegistryObject<Block> GENSOKYO_PORTAL_BLOCK =
            BLOCKS.register("gensokyo_portal_block",
                    () -> new GensokyoPortalBlock(
                            BlockBehaviour.Properties.of()
                                    .noOcclusion()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );

    public static final RegistryObject<Block> GENSOKYO_PORTAL_FRAME_BLOCK =
            BLOCKS.register("gensokyo_portal_frame_block",
                    () -> new GensokyoPortalFrameBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(50.0F, 1200.0F)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.STONE)
                    )
            );
    public static final RegistryObject<Block> GENSOKYO_FIRE_BLOCK =
            BLOCKS.register("gensokyo_fire_block",
                    () -> new GensokyoFireBlock(BlockBehaviour.Properties.of().noCollission().instabreak().lightLevel(s -> 15).randomTicks()));


    public static final RegistryObject<Block> BANKNOTE_FAIRY_BLOCK =
            BLOCKS.register("banknote_fairy_block",
                    () -> new BanknoteFairyBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(0.1F)
                                    .noOcclusion()
                                    .lightLevel(state -> 5)
                    )
            );

    public static final RegistryObject<Block> CHUNK_LOADER =
            BLOCKS.register("chunk_loader_block",
                    () -> new ChunkLoaderBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(0.1F)
                                    .lightLevel(state -> 16)
                    )
            );

    public static final RegistryObject<Block> VOID_SPACE_BLOCK =
            BLOCKS.register("void_space_block",
                    () -> new VoidSpaceBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 15)
                    )
            );

    public static final RegistryObject<Block> DARKNESS_BLOCK =
            BLOCKS.register("darkness_block",
                    () -> new DarknessBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(0.1F)
                                    .noOcclusion()
                                    .lightLevel(state -> 0)
                    )
            );

    // [Scarlet Devil Mansion]
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_BRICK_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_brick_block",
                    () -> new ScarletDevilMansionBrickBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );

    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_BRICK_STAIR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_brick_stair_block",
                    () -> new ScarletDevilMansionBrickStairBlock(
                            SCARLET_DEVIL_MANSION_BRICK_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_BRICK_BOARD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_brick_board_block",
                    () -> new ScarletDevilMansionBrickBoardBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_BRICK_SLAB_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_brick_slab_block",
                    () -> new ScarletDevilMansionBrickSlabBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WINDOW_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_window_block",
                    () -> new ScarletDevilMansionWindowBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                                    .noOcclusion()
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_CONCRETE_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_concrete_block",
                    () -> new ScarletDevilMansionConcreteBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_purple_concrete_block",
                    () -> new ScarletDevilMansionPurpleConcreteBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_PURPLE_CONCRETE_PILLAR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_purple_concrete_pillar_block",
                    () -> new ScarletDevilMansionPurpleConcretePillarBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WOOD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_wood_block",
                    () -> new ScarletDevilMansionWoodBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_DARK_WOOD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_dark_wood_block",
                    () -> new ScarletDevilMansionDarkWoodBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WOOD_BOARD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_wood_board_block",
                    () -> new ScarletDevilMansionWoodBoardBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_DARK_WOOD_BOARD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_dark_wood_board_block",
                    () -> new ScarletDevilMansionDarkWoodBoardBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WHITE_WOOD_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_white_wood_block",
                    () -> new ScarletDevilMansionWhiteWoodBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WHITE_WOOD_STAIR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_white_wood_stair_block",
                    () -> new ScarletDevilMansionWhiteWoolStairBlock(
                            SCARLET_DEVIL_MANSION_WHITE_WOOD_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOD)
                    )
            );
    // Wool
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WHITE_WOOL_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_white_wool_block",
                    () -> new ScarletDevilMansionWhiteWoolBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_WHITE_WOOL_STAIR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_white_wool_stair_block",
                    () -> new ScarletDevilMansionWhiteWoolStairBlock(
                            SCARLET_DEVIL_MANSION_WHITE_WOOL_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_RED_WOOL_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_red_wool_block",
                    () -> new ScarletDevilMansionRedWoolBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_RED_WOOL_STAIR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_red_wool_stair_block",
                    () -> new ScarletDevilMansionRedWoolStairBlock(
                            SCARLET_DEVIL_MANSION_RED_WOOL_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of().strength(100.0F).noOcclusion().sound(SoundType.WOOL)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_yellow_line_wool_block",
                    () -> new ScarletDevilMansionYellowLineWoolBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_STAIR_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_yellow_line_wool_stair_block",
                    () -> new ScarletDevilMansionYellowLineWoolStairBlock(
                            SCARLET_DEVIL_MANSION_YELLOW_LINE_WOOL_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of().strength(100.0F).noOcclusion().sound(SoundType.WOOL)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_YELLOW_LINE_CORNER_WOOL_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_yellow_line_corner_wool_block",
                    () -> new ScarletDevilMansionYellowLineCornerWoolBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                                    .lightLevel(state -> 0)
                    )
            );
    public static final RegistryObject<Block> SCARLET_DEVIL_MANSION_YELLOW_LINE_THREE_WOOL_BLOCK =
            BLOCKS.register("scarlet_devil_mansion_yellow_line_three_wool_block",
                    () -> new ScarletDevilMansionYellowLineThreeWoolBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(100.0F)
                                    .sound(SoundType.WOOL)
                                    .lightLevel(state -> 0)
                    )
            );

    //  [Hakugyokuro]
    public static final RegistryObject<Block> SHIRAKAWA_GRAVEL =
            BLOCKS.register("shirakawa_gravel",
                    () -> new ShirakawaGravelBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(0.5F)
                                    .sound(SoundType.GRAVEL)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_BLOCK =
            BLOCKS.register("roof_block",
                    () -> new RoofBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_BLOCK2 =
            BLOCKS.register("roof_block2",
                    () -> new RoofBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_BLOCK3 =
            BLOCKS.register("roof_block3",
                    () -> new RoofBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_BLOCK4 =
            BLOCKS.register("roof_block4",
                    () -> new RoofBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_STAIR_BLOCK =
            BLOCKS.register("roof_stair_block",
                    () -> new RoofStairBlock(
                            ROOF_BLOCK.get().defaultBlockState(),
                            BlockBehaviour.Properties.of().strength(1.0F).noOcclusion().requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_SLAB_BLOCK =
            BLOCKS.register("roof_slab_block",
                    () -> new RoofSlabBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_SLAB_BLOCK2 =
            BLOCKS.register("roof_slab_block2",
                    () -> new RoofSlabBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_SLAB_BLOCK3 =
            BLOCKS.register("roof_slab_block3",
                    () -> new RoofSlabBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> ROOF_SLAB_BLOCK4 =
            BLOCKS.register("roof_slab_block4",
                    () -> new RoofSlabBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );
    public static final RegistryObject<Block> TATAMI =
            BLOCKS.register("tatami",
                    () -> new Tatami(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                                    .sound(SoundType.MOSS)
                    )
            );

    public static final RegistryObject<Block> RECORD_PLAYER =
            BLOCKS.register("record_player",
                    () -> new RecordPlayer(
                            BlockBehaviour.Properties.of()
                                    .strength(1.0F)
                                    .lightLevel(state -> 0)
                                    .requiresCorrectToolForDrops()
                    )
            );

}