package com.ashish.lld.bridge;

public class WindowsDownloader implements PlatformDownloader {

    @Override
    public void download(String packageName) {
        System.out.println("Downloading " + packageName + " on Windows");
    }

    @Override
    public void install(String filePath) {
        System.out.println("Installing " + filePath + " on Windows");
    }
    
}
