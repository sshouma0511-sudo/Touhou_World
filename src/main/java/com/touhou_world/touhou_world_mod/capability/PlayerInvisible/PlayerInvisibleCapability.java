package com.touhou_world.touhou_world_mod.capability.PlayerInvisible;

import com.touhou_world.touhou_world_mod.capability.MagicalPower.IMagicalPower;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class PlayerInvisibleCapability {
    public static final Capability<IPlayerInvisible> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
