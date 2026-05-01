package com.touhou_world.touhou_world_mod.capability.Temperament;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class TemperamentProvider implements ICapabilitySerializable<CompoundTag> {

    private final Temperament instance = new Temperament();
    private final LazyOptional<ITemperament> optional = LazyOptional.of(() -> instance);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return cap == TemperamentCapability.INSTANCE ? optional.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        int[] temperament = instance.getAllTemperament();
        int[] effectTemperamentPlus = instance.getAllEffectTemperamentPlus();
        int[] effectTemperamentMinus = instance.getAllEffectTemperamentMinus();

        for (int i = 0; i < temperament.length; i++) {
            tag.putInt("temperament" + i, temperament[i]);
        }
        for (int i = 0; i < effectTemperamentPlus.length; i++) {
            tag.putInt("effectTemperamentPlus" + i, effectTemperamentPlus[i]);
        }
        for (int i = 0; i < effectTemperamentMinus.length; i++) {
            tag.putInt("effectTemperamentMinus" + i, effectTemperamentMinus[i]);
        }

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        for (int i = 0; i < 7; i++) {
            instance.setTemperament(i, tag.getInt("temperament" + i));
            instance.setEffectTemperamentPlus(i, tag.getInt("effectTemperamentPlus" + i));
            instance.setEffectTemperamentMinus(i, tag.getInt("effectTemperamentMinus" + i));
        }
    }
}