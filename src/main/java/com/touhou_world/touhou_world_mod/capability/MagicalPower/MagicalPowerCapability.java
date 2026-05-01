package com.touhou_world.touhou_world_mod.capability.MagicalPower;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class MagicalPowerCapability {
    // Capability インスタンスを取得
    public static final Capability<IMagicalPower> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
