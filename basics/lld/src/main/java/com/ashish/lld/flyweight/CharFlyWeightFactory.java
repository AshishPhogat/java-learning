package com.ashish.lld.flyweight;
import java.util.*;


public class CharFlyWeightFactory {
    HashMap<String, CharFlyWeight> charFlyWeightCache = new HashMap<>();

    public CharFlyWeight getCharFlyWeight(char symbol, String font, int size, String color) {
        String key = String.format("%s-%s-%s-%s", symbol, font, size, color);
        if (!charFlyWeightCache.containsKey(key)) {
            charFlyWeightCache.put(key, new CharFlyWeightGlyph(symbol, font, size, color));
        }
        return charFlyWeightCache.get(key);
    }

    public int getCacheSize() {
        return charFlyWeightCache.size();
    }

}
