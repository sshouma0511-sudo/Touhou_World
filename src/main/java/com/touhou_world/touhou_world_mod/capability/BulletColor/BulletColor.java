package com.touhou_world.touhou_world_mod.capability.BulletColor;

public class BulletColor implements IBulletColor {

    private final String[] colors = new String[] {
            "#FF0000", "#FF0000", "#FF0000", "#FF0000"
    };

    private int selectedBulletType = 1; // ★ 追加

    @Override
    public String getColor(int slot) {
        return colors[slot];
    }

    @Override
    public void setColor(int slot, String color) {
        colors[slot] = color;
    }

    @Override
    public String[] getAll() {
        return colors;
    }

    // ★ 追加：選択中の弾タイプ
    @Override
    public int getSelectedBulletType() {
        return selectedBulletType;
    }

    @Override
    public void setSelectedBulletType(int type) {
        this.selectedBulletType = type;
    }
}
