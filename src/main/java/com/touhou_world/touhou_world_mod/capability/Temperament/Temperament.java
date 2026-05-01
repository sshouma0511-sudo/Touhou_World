package com.touhou_world.touhou_world_mod.capability.Temperament;

public class Temperament implements ITemperament {
    // 日月火水木金土
    private final int[] temperament = new int[] {
            0, 0, 0, 0, 0, 0, 0
    };

    private final int[] effectTemperamentPlus = new int[] {
            0, 0, 0, 0, 0, 0, 0
    };

    private final int[] effectTemperamentMinus = new int[] {
            0, 0, 0, 0, 0, 0, 0
    };

    @Override
    public int getTemperament(int slot) {
        return temperament[slot];
    }
    @Override
    public void setTemperament(int slot, int value) {
        temperament[slot] = value;
    }
    @Override
    public int[] getAllTemperament() {
        return temperament;
    }

    @Override
    public int getEffectTemperamentPlus(int slot) {
        return effectTemperamentPlus[slot];
    }
    @Override
    public void setEffectTemperamentPlus(int slot, int value) {
        effectTemperamentPlus[slot] = value;
    }
    @Override
    public int[] getAllEffectTemperamentPlus() {
        return effectTemperamentPlus;
    }

    @Override
    public int getEffectTemperamentMinus(int slot) {
        return effectTemperamentMinus[slot];
    }
    @Override
    public void setEffectTemperamentMinus(int slot, int value) {
        effectTemperamentMinus[slot] = value;
    }
    @Override
    public int[] getAllEffectTemperamentMinus() {
        return effectTemperamentMinus;
    }
}
