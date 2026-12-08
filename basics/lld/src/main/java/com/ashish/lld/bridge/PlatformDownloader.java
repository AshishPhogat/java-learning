package com.ashish.lld.bridge;

public interface PlatformDownloader {
    
    public void download(String packageName);
    public void install(String filePath);
}
