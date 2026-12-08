package com.ashish.lld.decorator;

public abstract class TextDecorator implements TextView {
    protected final TextView textView;

    public TextDecorator(TextView textView) {
        this.textView = textView;
    }


}
