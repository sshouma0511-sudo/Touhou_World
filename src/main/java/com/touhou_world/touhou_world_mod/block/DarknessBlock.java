package com.touhou_world.touhou_world_mod.block;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.blockentity.ChunkLoaderBlockEntity;
import com.touhou_world.touhou_world_mod.blockentity.DarknessBlockEntity;
import com.touhou_world.touhou_world_mod.blockentity.Touhou_World_BlockEntities;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.capability.Temperament.TemperamentCapability;
import com.touhou_world.touhou_world_mod.effect.Touhou_World_Effects;
import com.touhou_world.touhou_world_mod.entity.Rumia;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.network.Temperament.SyncEffectTemperamentPlusToClientPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.network.PacketDistributor;

import javax.annotation.Nullable;

public class DarknessBlock extends Block implements EntityBlock {

    public DarknessBlock(Properties props) {
        super(props);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DarknessBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState state,
            BlockEntityType<T> type
    ) {
        if (level.isClientSide) return null;

        return type == Touhou_World_BlockEntities.DARKNESS_BLOCK_ENTITY.get()
                ? (lvl, pos, st, be) -> DarknessBlockEntity.tick(lvl, pos, st, (DarknessBlockEntity) be)
                : null;
    }


    // 以下はあなたのコードそのまま
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.block();
    }

    @Override
    public boolean canHarvestBlock(BlockState state, BlockGetter level, BlockPos pos, Player player) {
        return false;
    }

    @Override
    public float getDestroyProgress(BlockState state, Player player, BlockGetter level, BlockPos pos) {
        return 0.0F;
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide && entity instanceof LivingEntity living) {
            if (living.tickCount % 20 == 0) {

                living.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 0, true, true));
                living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false));
                living.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                    if ("Rumia".equals(cap.getSoul()) || living.getType() == Touhou_World_Entities.RUMIA.get()) {
                        living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_UP_SUNDAY.get(), 40, 0, true, true));
                    } else {
                        living.addEffect(new MobEffectInstance(Touhou_World_Effects.TEMPERAMENT_DOWN_MONDAY.get(), 40, 0, true, true));
                        living.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, true, false));
                    }
                });
            }
        }
        super.entityInside(state, level, pos, entity);
    }
}