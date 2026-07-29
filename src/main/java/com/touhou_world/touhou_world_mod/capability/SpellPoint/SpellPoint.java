package com.touhou_world.touhou_world_mod.capability.SpellPoint;

import net.minecraft.nbt.CompoundTag;

public class SpellPoint implements ISpellPoint{
    private String soul = "Null";
    private int spellPoint = 0;
    private int spellGauge = 0;
    private int point = 0;
    private int spellSlot = 0;

    public CompoundTag saveNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putString("Soul", soul);
        tag.putInt("SpellPoint", spellPoint);
        tag.putInt("SpellGauge", spellGauge);
        tag.putInt("Point", point);
        tag.putInt("SpellSlot", spellSlot);
        return tag;
    }

    public void loadNBT(CompoundTag tag) {
        soul = tag.getString("Soul");
        spellPoint = tag.getInt("SpellPoint");
        spellGauge = tag.getInt("SpellGauge");
        point = tag.getInt("Point");
        spellSlot = tag.getInt("SpellSlot");
    }

    public void copyFrom(SpellPoint other) {
        this.soul = other.soul;
        this.spellPoint = other.spellPoint;
        this.spellGauge = other.spellGauge;
        this.point = other.point;
        this.spellSlot = other.spellSlot;
    }

    @Override
    public String getSoul() {
        return soul;
    }

    @Override
    public void setSoul(String value) {
        this.soul = value;
    }

    @Override
    public int getSpellPoint() {
        return spellPoint;
    }

    @Override
    public void setSpellPoint(int value) {
        this.spellPoint = value;
    }

    @Override
    public int getSpellGauge() {
        return spellGauge;
    }

    @Override
    public void setSpellGauge(int value) {
        this.spellGauge = value;
    }

    @Override
    public int getPoint() {
        return point;
    }

    @Override
    public void setPoint(int value) {
        this.point = value;
    }

    @Override
    public int getSpellSlot() {
        return spellSlot;
    }

    @Override
    public void setSpellSlot(int value) {
        this.spellSlot = value;
    }
}
