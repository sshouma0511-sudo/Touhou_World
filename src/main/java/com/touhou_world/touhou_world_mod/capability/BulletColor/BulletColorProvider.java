package com.touhou_world.touhou_world_mod.capability.BulletColor;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class BulletColorProvider implements ICapabilitySerializable<CompoundTag> {

    private final BulletColor instance = new BulletColor();
    private final LazyOptional<IBulletColor> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == BulletColorCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        String[] colors = instance.getAll();

        for (int i = 0; i < colors.length; i++) {
            tag.putString("color" + i, colors[i]);
        }

        // ★ 正しい書き方
        tag.putInt("SelectedBulletType", instance.getSelectedBulletType());

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        for (int i = 0; i < 4; i++) {
            instance.setColor(i, tag.getString("color" + i));
        }

        // ★ 読み込みを忘れない
        if (tag.contains("SelectedBulletType")) {
            instance.setSelectedBulletType(tag.getInt("SelectedBulletType"));
        }
    }
}
