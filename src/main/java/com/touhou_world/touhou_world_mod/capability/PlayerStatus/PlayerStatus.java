package com.touhou_world.touhou_world_mod.capability.PlayerStatus;

public class PlayerStatus implements IPlayerStatus {
    // 経験値 必要経験値増加量　必要経験値 残高ステータス値 最大体力 陽攻 陰攻 最大魔力
    private final int[] status = new int[] {
            0, 100, 100, 0, 20, 0, 0, 100
    };

    @Override
    public int getStatus(int slot) {
        return status[slot];
    }

    @Override
    public void setStatus(int slot, int value) {
        status[slot] = value;
    }

    @Override
    public int[] getAll() {
        return status;
    }

    private float compatibilityRumia = 0.0F;
    @Override
    public float getCompatibilityRumia() { return compatibilityRumia; }
    @Override
    public void setCompatibilityRumia(float value) { compatibilityRumia = value;}

    private float compatibilityCirno = 0.0F;
    @Override
    public float getCompatibilityCirno() { return compatibilityCirno; }
    @Override
    public void setCompatibilityCirno(float value) { compatibilityCirno = value;}
}
