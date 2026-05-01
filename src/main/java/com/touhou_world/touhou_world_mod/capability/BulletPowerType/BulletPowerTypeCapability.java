package com.touhou_world.touhou_world_mod.capability.BulletPowerType;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class BulletPowerTypeCapability {
    // Capability インスタンスを取得
    public static final Capability<IBulletPowerType> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
