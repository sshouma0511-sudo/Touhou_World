package com.touhou_world.touhou_world_mod.capability.BulletPowerType;

import com.touhou_world.touhou_world_mod.capability.PlayerStatus.IPlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatus;
import com.touhou_world.touhou_world_mod.capability.PlayerStatus.PlayerStatusCapability;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class BulletPowerTypeProvider implements ICapabilitySerializable<CompoundTag> {

    private final BulletPowerType instance = new BulletPowerType();
    private final LazyOptional<IBulletPowerType> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == BulletPowerTypeCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        String[] bulletPowerTypes = instance.getAll();

        for (int i = 0; i < bulletPowerTypes.length; i++) {
            tag.putString("bulletPowerTypes" + i, bulletPowerTypes[i]);
        }

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        for (int i = 0; i < 4; i++) {
            instance.setBulletPowerType(i, tag.getString("bulletPowerTypes" + i));
        }
    }
}