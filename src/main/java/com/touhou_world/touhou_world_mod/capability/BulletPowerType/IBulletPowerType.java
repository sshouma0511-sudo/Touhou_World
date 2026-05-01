package com.touhou_world.touhou_world_mod.capability.BulletPowerType;

public interface IBulletPowerType {
    String getBulletPowerType(int slot);
    void setBulletPowerType(int slot, String hex);
    String[] getAll();
}