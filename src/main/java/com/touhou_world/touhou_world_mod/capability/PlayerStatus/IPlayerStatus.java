package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

public interface IPlayerStatus {
    int getStatus(int slot);
    void setStatus(int slot, int value);
    int[] getAll();

    float getCompatibilityRumia();
    void setCompatibilityRumia(float value);

    float getCompatibilityCirno();
    void setCompatibilityCirno(float value);
}
