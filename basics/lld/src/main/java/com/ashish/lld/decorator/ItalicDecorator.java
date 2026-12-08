package com.ashish.lld.decorator;

public class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(TextView textView) {
        super(textView);
    }

    @Override
    public void render() {
        System.out.println("Rendering italic text view");
        super.textView.render();
    }
}
