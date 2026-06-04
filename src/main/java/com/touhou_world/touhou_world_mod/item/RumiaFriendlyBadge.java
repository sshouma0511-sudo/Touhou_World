package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.entity.RumiaFriendly;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.maid.MaidDelivery;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RumiaFriendlyBadge extends Item {

    public RumiaFriendlyBadge(Item.Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            RumiaFriendly maid = Touhou_World_Entities.RUMIA_FRIENDLY.get().create(level);

            if (maid != null) {
                // プレイヤーの目の前に召喚
                maid.moveTo(
                        player.getX(),
                        player.getY(),
                        player.getZ(),
                        player.getYRot(),
                        0
                );

                level.addFreshEntity(maid);

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
