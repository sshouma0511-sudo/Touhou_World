package com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting;

public interface ITouhouWorldSetting {
    boolean getNotification();
    void setNotification(boolean bool);

    boolean getCompactUI();
    void setCompactUI(boolean bool);

    boolean getOffhandItem();
    void setOffhandItem(boolean bool);
}
