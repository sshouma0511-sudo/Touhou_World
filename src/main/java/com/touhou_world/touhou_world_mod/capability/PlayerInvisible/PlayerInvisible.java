package com.touhou_world.touhou_world_mod.capability.PlayerInvisible;

import net.minecraft.nbt.CompoundTag;

public class PlayerInvisible implements IPlayerInvisible {
    private boolean invisible = false;

    public CompoundTag saveNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("Invisible", invisible);
        return tag;
    }

    public void loadNBT(CompoundTag tag) {
        invisible = tag.getBoolean("Invisible");
    }

    public void copyFrom(PlayerInvisible other) {
        this.invisible = other.invisible;
    }


    @Override
    public boolean getInvisible() {
        return invisible;
    }

    @Override
    public void setInvisible(boolean value) {
        this.invisible = value;
    }
}
