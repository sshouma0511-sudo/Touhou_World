package com.touhou_world.touhou_world_mod.capability.BulletColor;

public interface IBulletColor {
    String getColor(int slot);
    void setColor(int slot, String hex);
    String[] getAll();

    // ★ 追加
    int getSelectedBulletType();
    void setSelectedBulletType(int type);
}
