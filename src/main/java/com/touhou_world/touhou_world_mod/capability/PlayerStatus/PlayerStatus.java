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

    //Reimu
    private float compatibilityReimu = 0.0F;
    @Override
    public float getCompatibilityReimu() { return compatibilityReimu; }
    @Override
    public void setCompatibilityReimu(float value) { compatibilityReimu = value;}
    //Marisa
    private float compatibilityMarisa = 0.0F;
    @Override
    public float getCompatibilityMarisa() { return compatibilityMarisa; }
    @Override
    public void setCompatibilityMarisa(float value) { compatibilityMarisa = value;}
    //Rumia
    private float compatibilityRumia = 0.0F;
    @Override
    public float getCompatibilityRumia() { return compatibilityRumia; }
    @Override
    public void setCompatibilityRumia(float value) { compatibilityRumia = value;}
    //Cirno
    private float compatibilityCirno = 0.0F;
    @Override
    public float getCompatibilityCirno() { return compatibilityCirno; }
    @Override
    public void setCompatibilityCirno(float value) { compatibilityCirno = value;}
    //Meirin
    private float compatibilityMeirin = 0.0F;
    @Override
    public float getCompatibilityMeirin() { return compatibilityMeirin; }
    @Override
    public void setCompatibilityMeirin(float value) { compatibilityMeirin = value;}
    //Patchouli
    private float compatibilityPatchouli = 0.0F;
    @Override
    public float getCompatibilityPatchouli() { return compatibilityPatchouli; }
    @Override
    public void setCompatibilityPatchouli(float value) { compatibilityPatchouli = value;}
    //Sakuya
    private float compatibilitySakuya = 0.0F;
    @Override
    public float getCompatibilitySakuya() { return compatibilitySakuya; }
    @Override
    public void setCompatibilitySakuya(float value) { compatibilitySakuya = value;}
    //Remilia
    private float compatibilityRemilia = 0.0F;
    @Override
    public float getCompatibilityRemilia() { return compatibilityRemilia; }
    @Override
    public void setCompatibilityRemilia(float value) { compatibilityRemilia = value;}
    //Flandre
    private float compatibilityFlandre = 0.0F;
    @Override
    public float getCompatibilityFlandre() { return compatibilityFlandre; }
    @Override
    public void setCompatibilityFlandre(float value) { compatibilityFlandre = value;}
}
