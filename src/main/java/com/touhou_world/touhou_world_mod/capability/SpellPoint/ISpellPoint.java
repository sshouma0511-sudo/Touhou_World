package com.touhou_world.touhou_world_mod.capability.SpellPoint;

public interface ISpellPoint {
    String getSoul();
    void setSoul(String value);

    int getSpellPoint();
    void setSpellPoint(int value);

    int getSpellGauge();
    void setSpellGauge(int value);

    int getPoint();
    void setPoint(int value);

    int getSpellSlot();
    void setSpellSlot(int value);
}
