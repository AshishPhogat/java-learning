package com.ashish.lld.flyweight;

public class CharFlyWeightGlyph implements CharFlyWeight {
    private char symbol;
    private String font;
    private int fontSize;
    private String color;

    public CharFlyWeightGlyph(char symbol, String font, int fontSize, String color) {
        this.symbol = symbol;
        this.font = font;
        this.fontSize = fontSize;
        this.color = color;
    }

    @Override
    public void draw(int x, int y) {
        System.out.println("Drawing character '" + symbol + "' at (" + x + ", " + y + ") with font: " + font + ", size: " + fontSize + ", color: " + color);
    }
}
