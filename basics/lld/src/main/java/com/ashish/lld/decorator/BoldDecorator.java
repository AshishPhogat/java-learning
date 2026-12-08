package com.ashish.lld.decorator;

public class BoldDecorator extends TextDecorator {
    public BoldDecorator(TextView textView) {
        super(textView);
    }

    @Override
    public void render() {
        System.out.println("Rendering bold text view");
        this.textView.render();
    }

    
}
