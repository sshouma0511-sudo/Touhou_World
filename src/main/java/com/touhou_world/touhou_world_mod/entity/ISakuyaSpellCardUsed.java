package com.touhou_world.touhou_world_mod.entity;

public interface ISakuyaSpellCardUsed {

    // Straight（最初のスペルカード）
    boolean isStraightUsed();
    void setStraightUsed(boolean v);

    // Misdirection（2つ目のスペルカード）
    boolean isMisdirectionUsed();
    void setMisdirectionUsed(boolean v);

    // Fifth（今回の count1 → count2 の複合スペル）
    boolean isFifthUsed();
    void setFifthUsed(boolean v);
}
