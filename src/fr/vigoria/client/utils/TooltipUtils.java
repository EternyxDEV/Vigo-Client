package fr.vigoria.client.utils;

import java.awt.*;
import java.util.HashMap;

/**
 * @author DreaMzy
 * @create 15/05/2024
 */
public class TooltipUtils {

    public static HashMap<String, Integer> ATTACHED_COLORS = new HashMap<String, Integer>(){
        {
            put("4", Colors.RED.getLightValue());
            put("c", Colors.RED.getLightValue());
            put("6", Colors.ORANGE.getLightValue());
            put("e", Colors.ORANGE.getLightValue());
            put("2", getColor(46, 204, 113));
            put("a", getColor(39, 174, 96));
            put("b", Colors.BLUE.getLightValue());
            put("3", Colors.BLUE.getDarkValue());
            put("1", getColor(72, 52, 212));
            put("9", getColor(104, 109, 224));
            put("d", Colors.LIGHT_GRAY.getLightValue());
            put("5", Colors.LIGHT_GRAY.getDarkValue());
            put("7", Colors.LIGHT_GRAY.getDarkValue());
            put("8", Colors.LIGHT_GRAY.getLightValue());
        }
    };

    public static int getColorFromLore(String foundedChatColor) {
        String finalColor = foundedChatColor.replaceAll("&", "").replaceAll("§", "");
        return ATTACHED_COLORS.containsKey(finalColor) ? ATTACHED_COLORS.get(finalColor) : Colors.WHITE.getLightValue();
    }

    public static int getColor(int red, int green, int blue) {
        return getColor(red, green, blue, 255);
    }

    public static int getColor(int red, int green, int blue, int alpha) {
        return alpha * 65536 * 256 + red * 65536 + green * 256 + blue;
    }
}
