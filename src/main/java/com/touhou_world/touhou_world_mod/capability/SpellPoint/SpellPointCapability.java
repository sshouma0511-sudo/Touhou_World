package com.touhou_world.touhou_world_mod.capability.SpellPoint;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class SpellPointCapability {
    // Capability インスタンスを取得
    public static final Capability<ISpellPoint> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
