package com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class TouhouWorldSettingCapability {
    public static final Capability<ITouhouWorldSetting> INSTANCE =
            CapabilityManager.get(new CapabilityToken<>() {});
}