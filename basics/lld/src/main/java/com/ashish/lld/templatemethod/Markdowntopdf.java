package com.ashish.lld.templatemethod;

public class Markdowntopdf extends FormatConverter {

    public Markdowntopdf(String destinationPath) {
        super(destinationPath);
    }

    @Override
    public void convert(String filePath) {
        System.out.println("Converting Markdown to PDF: " + filePath);
    }
}
