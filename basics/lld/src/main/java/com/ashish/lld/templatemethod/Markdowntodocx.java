package com.ashish.lld.templatemethod;

public class Markdowntodocx extends FormatConverter {

    public Markdowntodocx(String destinationPath) {
        super(destinationPath);
    }

    @Override
    public void convert(String filePath) {
        System.out.println("Converting Markdown to DOCX: " + filePath);
    }
    
}
