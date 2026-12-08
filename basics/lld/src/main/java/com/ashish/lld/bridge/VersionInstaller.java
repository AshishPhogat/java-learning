package com.ashish.lld.bridge;

public class VersionInstaller implements ObjectInstaller {
    private final PlatformDownloader platformDownloader;

    public VersionInstaller(PlatformDownloader platformDownloader) {
        this.platformDownloader = platformDownloader;
    }

    @Override
    public void install(String packageName) {
        platformDownloader.download(packageName);
        platformDownloader.install(packageName);
    }
}
