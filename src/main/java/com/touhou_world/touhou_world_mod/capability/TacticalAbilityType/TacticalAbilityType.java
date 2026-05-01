package com.touhou_world.touhou_world_mod.capability.TacticalAbilityType;

import com.touhou_world.touhou_world_mod.capability.SpellPoint.ISpellPoint;

public class TacticalAbilityType implements ITacticalAbilityType {
    private int tacticalAbilityType = 1;

    @Override
    public int getType() {
        return tacticalAbilityType;
    }

    @Override
    public void setType(int type) {
        tacticalAbilityType = type;
    }
}
