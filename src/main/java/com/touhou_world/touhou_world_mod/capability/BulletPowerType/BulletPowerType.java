package com.touhou_world.touhou_world_mod.capability.BulletPowerType;

public class BulletPowerType implements IBulletPowerType {

    private final String[] bulletPowerTypes = new String[] {
            "陽気", "陽気", "陽気", "陽気"
    };

    @Override
    public String getBulletPowerType(int slot) {
        return bulletPowerTypes[slot];
    }

    @Override
    public void setBulletPowerType(int slot, String type) {
        bulletPowerTypes[slot] = type;
    }

    @Override
    public String[] getAll() {
        return bulletPowerTypes;
    }
}
