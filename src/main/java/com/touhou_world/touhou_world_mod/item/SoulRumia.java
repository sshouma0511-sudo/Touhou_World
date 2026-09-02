package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.entity.Touhou_World_Entities;
import com.touhou_world.touhou_world_mod.network.SyncSoulPacket;
import com.touhou_world.touhou_world_mod.network.SyncSpellSlotPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.PacketDistributor;

import static com.touhou_world.touhou_world_mod.item.Touhou_World_Items.SoulExe;

public class SoulRumia extends Item {
    public SoulRumia(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            player.getCapability(SpellPointCapability.INSTANCE).ifPresent(cap -> {
                ItemStack stack = player.getItemInHand(hand);
                ItemStack newItem = stack;
                newItem = SoulExe(cap.getSoul());
                player.setItemInHand(hand, newItem);
                cap.setSoul("Rumia");
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> (ServerPlayer) player),
                        new SyncSoulPacket("Rumia")
                );

                if (player instanceof ServerPlayer sp) {
                    sp.getAdvancements().award(
                            sp.server.getAdvancements().getAdvancement(
                                    new ResourceLocation("touhou_world", "soul_rumia")
                            ),
                            "triggered"
                    );
                }
            });
        }
        if (level.isClientSide) {
            NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
        }


        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }
}