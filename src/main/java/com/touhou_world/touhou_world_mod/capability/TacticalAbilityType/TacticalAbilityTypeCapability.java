package com.touhou_world.touhou_world_mod.capability.TacticalAbilityType;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class TacticalAbilityTypeCapability {
    public static final Capability<ITacticalAbilityType> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
