package com.touhou_world.touhou_world_mod.capability.BulletColor;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class BulletColorCapability {
    public static final Capability<IBulletColor> INSTANCE =
            CapabilityManager.get(new CapabilityToken<>() {});

}
