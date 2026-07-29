package com.touhou_world.touhou_world_mod.spell_card;

import java.util.Map;

public class SpellCard {

    public final Map<String, Bullet> bullets;

    public SpellCard(Map<String, Bullet> bullets) {
        this.bullets = bullets;
    }

    public Bullet bullet(String bulletName) {
        return bullets.get(bulletName);
    }


}
