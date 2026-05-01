package com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class TouhouWorldSettingProvider implements ICapabilitySerializable<CompoundTag>  {
    private final TouhouWorldSetting instance = new TouhouWorldSetting();
    private final LazyOptional<ITouhouWorldSetting> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == TouhouWorldSettingCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();

        tag.putBoolean("Notification", instance.getNotification());
        tag.putBoolean("CompactUI", instance.getCompactUI());
        tag.putBoolean("OffhandItem", instance.getOffhandItem());

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        if (tag.contains("Notification")) {
            instance.setNotification(tag.getBoolean("Notification"));
        }
        if (tag.contains("CompactUI")) {
            instance.setCompactUI(tag.getBoolean("CompactUI"));
        }
        if (tag.contains("OffhandItem")) {
            instance.setOffhandItem(tag.getBoolean("OffhandItem"));
        }
    }
}
