package com.touhou_world.touhou_world_mod;

public class SeasonManager {

    public static int currentMonth = 0;

    public static void setMonth(int month) {
        currentMonth = month;
    }

    public static int getMonth() {
        return currentMonth;
    }

    public static boolean isWinter() {
        return currentMonth == 12 || currentMonth <= 2;
    }

    public static boolean isSummer() {
        return currentMonth >= 7 && currentMonth <= 9;
    }
}
