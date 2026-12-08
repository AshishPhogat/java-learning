package com.ashish.lld.bridge;

public class PatchInstaller implements ObjectInstaller {
    
    private final PlatformDownloader platformDownloader;

    public PatchInstaller(PlatformDownloader platformDownloader) {
        this.platformDownloader = platformDownloader;
    }

    @Override
    public void install(String packageName) {
        String filePath = packageName + ".patch";
        platformDownloader.download(packageName);
        platformDownloader.install(filePath);
    }
}
