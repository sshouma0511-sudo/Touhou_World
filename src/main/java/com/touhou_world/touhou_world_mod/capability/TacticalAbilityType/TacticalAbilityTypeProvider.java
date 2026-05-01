package com.touhou_world.touhou_world_mod.capability.TacticalAbilityType;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.IPlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class TacticalAbilityTypeProvider  implements ICapabilitySerializable<CompoundTag> {

    private final TacticalAbilityType instance = new TacticalAbilityType();
    private final LazyOptional<ITacticalAbilityType> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == TacticalAbilityTypeCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        int type = instance.getType();

        tag.putInt("type", type);

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        instance.setType(tag.getInt("type"));
    }
}
