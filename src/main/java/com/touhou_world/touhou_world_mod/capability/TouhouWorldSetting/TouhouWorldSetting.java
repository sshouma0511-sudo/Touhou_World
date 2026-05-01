package com.touhou_world.touhou_world_mod.capability.TouhouWorldSetting;

public class TouhouWorldSetting  implements ITouhouWorldSetting {
    private boolean notification = true;
    private boolean compactUI = false;
    private boolean offhandItem = true;

    @Override
    public boolean getNotification() {
        return notification;
    }

    @Override
    public void setNotification(boolean bool) {
        notification = bool;
    }


    @Override
    public boolean getCompactUI() {
        return compactUI;
    }

    @Override
    public void setCompactUI(boolean bool) {
        compactUI = bool;
    }

    @Override
    public boolean getOffhandItem() {
        return offhandItem;
    }

    @Override
    public void setOffhandItem(boolean bool) {
        offhandItem = bool;
    }
}
