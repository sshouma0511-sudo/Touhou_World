package com.touhou_world.touhou_world_mod.item;

import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.SpellPoint.SpellPointCapability;
import com.touhou_world.touhou_world_mod.network.SyncSoulPacket;
import com.touhou_world.touhou_world_mod.network.SyncSpellSlotPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;

import java.util.List;

import static com.touhou_world.touhou_world_mod.item.Touhou_World_Items.SoulExe;

public class Soul extends Item {
    public Soul(Item.Properties properties) {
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
                cap.setSoul("Null");
                NetworkHandler.INSTANCE.send(
                        PacketDistributor.PLAYER.with(() -> (ServerPlayer) player),
                        new SyncSoulPacket("Null")
                );
            });
        }
        if (level.isClientSide) {
            NetworkHandler.sendToServer(new SyncSpellSlotPacket(0));
        }

        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }
}
