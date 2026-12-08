package com.ashish.lld.bridge;

public class LinuxDownloader implements PlatformDownloader {
    
    @Override
    public void download(String packageName) {
        System.out.println("Downloading " + packageName + " on Linux");
    }

    @Override
    public void install(String filePath) {
        System.out.println("Installing " + filePath + " on Linux");
    }
}
