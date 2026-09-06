package com.touhou_world.touhou_world_mod.entity;

public interface ISakuyaSpellCardUsed {

    boolean isStraightUsed();
    void setStraightUsed(boolean v);

    boolean isMisdirectionUsed();
    void setMisdirectionUsed(boolean v);

    boolean isFifthUsed();
    void setFifthUsed(boolean v);

    boolean isClockCorpseUsed();
    void setClockCorpseUsed(boolean v);

    boolean isManipulatingDollUsed();
    void setManipulatingDollUsed(boolean v);
}
