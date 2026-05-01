package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SpawnMaidFarmerItem extends Item {

    public SpawnMaidFarmerItem(Item.Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            MaidFarmer maid = Touhou_World_Entities.MAID_FARMER.get().create(level);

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

            if (player instanceof ServerPlayer sp) {
                sp.getAdvancements().award(
                        sp.server.getAdvancements().getAdvancement(
                                new ResourceLocation("touhou_world", "verb_fairy_farmer")
                        ),
                        "triggered"
                );
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
