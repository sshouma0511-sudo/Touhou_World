package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

import com.touhou_world.touhou_world_mod.capability.MagicalPower.IMagicalPower;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class PlayerStatusCapability {
    // Capability インスタンスを取得
    public static final Capability<IPlayerStatus> INSTANCE = CapabilityManager.get(new CapabilityToken<>(){});
}
