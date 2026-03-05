package com.academy.player.util;


import javafx.scene.paint.Color;

public class ColorUtil {
    //javafx.scene.paint.Color -> String kojeg ćemo snimit u bazi
    public static String colorToString(Color color) {
        if (color == null) return null;
        int red = (int) Math.round(color.getRed() * 255); // 100 -> 1.0
        int green = (int) Math.round(color.getGreen() * 255);
        int blue = (int) Math.round(color.getBlue() * 255);
        return "#%02X%02X%02X".formatted(red, green, blue);
    }


    // String "#00CED1"  -> javafx.scene.paint.Color
    public static Color stringToColor(String color) {
        if (color == null || color.isBlank()) return null;
        return Color.web(color);
    }
}
