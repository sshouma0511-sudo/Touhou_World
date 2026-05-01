package com.touhou_world.touhou_world_mod.capability.SpellPoint;

import com.touhou_world.touhou_world_mod.capability.MagicalPower.IMagicalPower;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPower;
import com.touhou_world.touhou_world_mod.capability.MagicalPower.MagicalPowerCapability;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class SpellPointProvider implements ICapabilitySerializable<CompoundTag>  {
    private final SpellPoint backend = new SpellPoint();
    private final LazyOptional<SpellPoint> optional = LazyOptional.of(() -> backend);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == SpellPointCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    public void invalidate() {
        optional.invalidate();
    }

    @Override
    public CompoundTag serializeNBT() {
        return backend.saveNBT();
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        backend.loadNBT(nbt);
    }
}
