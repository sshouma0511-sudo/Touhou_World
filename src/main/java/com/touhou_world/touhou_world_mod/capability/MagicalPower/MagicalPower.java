package com.touhou_world.touhou_world_mod.capability.MagicalPower;

import net.minecraft.nbt.CompoundTag;

public class MagicalPower implements IMagicalPower {
    private int magicalPower = 0;
    private int coolDown = 0;

    public CompoundTag saveNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("MagicalPower", magicalPower);
        tag.putInt("CoolDown", coolDown);
        return tag;
    }

    public void loadNBT(CompoundTag tag) {
        magicalPower = tag.getInt("MagicalPower");
        coolDown = tag.getInt("CoolDown");
    }

    public void copyFrom(MagicalPower other) {
        this.magicalPower = other.magicalPower;
        this.coolDown = other.coolDown;
    }


    @Override
    public int getMagicalPower() {
        return magicalPower;
    }

    @Override
    public void setMagicalPower(int value) {
        this.magicalPower = value;
    }

    @Override
    public int getCoolDown() {
        return coolDown;
    }

    @Override
    public void setCoolDown(int value) {
        this.coolDown = value;
    }
}
