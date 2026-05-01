package com.touhou_world.touhou_world_mod.capability.Temperament;

public interface ITemperament {
    int getTemperament(int slot);
    void setTemperament(int slot, int value);
    int[] getAllTemperament();

    int getEffectTemperamentPlus(int slot);
    void setEffectTemperamentPlus(int slot, int value);
    int[] getAllEffectTemperamentPlus();

    int getEffectTemperamentMinus(int slot);
    void setEffectTemperamentMinus(int slot, int value);
    int[] getAllEffectTemperamentMinus();
}