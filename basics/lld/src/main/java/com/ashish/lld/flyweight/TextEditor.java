package com.ashish.lld.flyweight;
import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    private List<RenderChar> document = new ArrayList<>();
    private CharFlyWeightFactory factory = new CharFlyWeightFactory();

    public void addChar(char symbol, String font, int size, String color, int x, int y) {
        CharFlyWeight charFlyWeight = factory.getCharFlyWeight(symbol, font, size, color);
        RenderChar renderChar = new RenderChar(charFlyWeight, x, y);
        document.add(renderChar);
    }

    public void renderDocument() {
        for (RenderChar renderChar : document) {
            renderChar.render();
        }
    }

    private class RenderChar {
        private CharFlyWeight charFlyWeight;
        private int x;
        private int y;

        public RenderChar(CharFlyWeight charFlyWeight, int x, int y) {
            this.charFlyWeight = charFlyWeight;
            this.x = x;
            this.y = y;
        }

        public void render() {
            charFlyWeight.draw(x, y);
        }
    }
}
