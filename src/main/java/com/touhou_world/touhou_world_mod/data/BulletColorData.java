package com.touhou_world.touhou_world_mod.data;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.minecraft.world.entity.player.Player;

public class BulletColorData {
    private static final String KEY = "touhou_bullet_color";
    private static final Gson GSON = new Gson();

    public static JsonObject get(Player player) {
        String json = player.getPersistentData().getString(KEY);
        if (json.isEmpty()) {
            JsonObject obj = new JsonObject();
            obj.addProperty("bullet1_type", "Small_Bullet");
            obj.addProperty("bullet1_color", "#FF0000");
            obj.addProperty("bullet2_type", "Normal_Bullet");
            obj.addProperty("bullet2_color", "#FF0000");
            obj.addProperty("bullet3_type", "Big_Bullet");
            obj.addProperty("bullet3_color", "#FF0000");
            obj.addProperty("bullet4_type", "Aura_Bullet");
            obj.addProperty("bullet4_color", "#FF0000");
            return obj;
        }
        return GSON.fromJson(json, JsonObject.class);
    }

    public static void save(Player player, JsonObject obj) {
        String json = GSON.toJson(obj);
        player.getPersistentData().putString(KEY, json);
    }
}
