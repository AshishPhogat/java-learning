package com.ashish.lld.templatemethod;

public abstract class FormatConverter {

    private String destinationPath;

    public FormatConverter(String destinationPath) {
        this.destinationPath = destinationPath;
    }

    public final void processFile(String filePath){
        checkExists(filePath);
        convert(filePath);
        publish(filePath);
    }
    
    
    protected abstract void convert(String filePath);

    protected void checkExists(String filePath){
        System.out.println("Checking if file exists: " + filePath);
    }

    protected void publish(String filePath){
        System.out.println("Publishing file: " + filePath + " to destination: " + destinationPath);
    }
}
