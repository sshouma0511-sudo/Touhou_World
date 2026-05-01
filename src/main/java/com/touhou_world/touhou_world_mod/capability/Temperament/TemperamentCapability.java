package com.touhou_world.touhou_world_mod.capability.Temperament;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.IPlayerStatus;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class TemperamentCapability {
    // Capability インスタンスを取得
    public static final Capability<ITemperament> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
