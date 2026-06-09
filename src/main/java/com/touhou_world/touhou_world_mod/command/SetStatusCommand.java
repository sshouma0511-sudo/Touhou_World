package com.touhou_world.touhou_world_mod.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.touhou_world.touhou_world_mod.NetworkHandler;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import com.touhou_world.touhou_world_mod.network.SyncPlayerStatusToClientPacket;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;

public class SetStatusCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("setstatus")
                .requires(source -> source.hasPermission(2)) // OPのみ
                .then(Commands.argument("target", EntityArgument.player())
                    .then(Commands.argument("index", IntegerArgumentType.integer(0, 7))
                        .then(Commands.argument("value", IntegerArgumentType.integer())
                            .executes(ctx -> {

                                ServerPlayer target = EntityArgument.getPlayer(ctx, "target");
                                int index = IntegerArgumentType.getInteger(ctx, "index");
                                int value = IntegerArgumentType.getInteger(ctx, "value");

                                target.getCapability(PlayerStatusCapability.INSTANCE).ifPresent(cap -> {
                                    cap.setStatus(index, value);
                                    NetworkHandler.INSTANCE.send(
                                            PacketDistributor.PLAYER.with(() -> (ServerPlayer) target),
                                            new SyncPlayerStatusToClientPacket(index, cap.getStatus(index))
                                    );
                                });

                                ctx.getSource().sendSuccess(
                                        () -> net.minecraft.network.chat.Component.literal(
                                                target.getName().getString() +
                                                        " の status" + index + " を " + value + " に変更しました。"
                                        ),
                                        true
                                );

                                return 1;
                            })
                        )
                    )
                )
        );
    }
}
