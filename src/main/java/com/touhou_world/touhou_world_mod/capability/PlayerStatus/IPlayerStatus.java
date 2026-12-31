package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

public interface IPlayerStatus {
    int getStatus(int slot);
    void setStatus(int slot, int value);
    int[] getAll();

    float getCompatibilityReimu();
    void setCompatibilityReimu(float value);

    float getCompatibilityMarisa();
    void setCompatibilityMarisa(float value);

    float getCompatibilityRumia();
    void setCompatibilityRumia(float value);

    float getCompatibilityCirno();
    void setCompatibilityCirno(float value);

    float getCompatibilityMeirin();
    void setCompatibilityMeirin(float value);

    float getCompatibilityPatchouli();
    void setCompatibilityPatchouli(float value);

    float getCompatibilitySakuya();
    void setCompatibilitySakuya(float value);

    float getCompatibilityRemilia();
    void setCompatibilityRemilia(float value);

    float getCompatibilityFlandre();
    void setCompatibilityFlandre(float value);
}