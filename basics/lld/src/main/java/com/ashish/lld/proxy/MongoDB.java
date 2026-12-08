package com.ashish.lld.proxy;

public class MongoDB implements Database {
    private String connectionUrl;
    private boolean isConnected;

    public MongoDB(String connectionUrl) {
        this.connectionUrl = connectionUrl;
    }

    @Override
    public void connect() {
        System.out.println("Connecting to MongoDB");
        isConnected = true;
    }

    @Override
    public void executeQuery(String query) {
        if(!isConnected) {
            System.out.println("Not connected to MongoDB. Please connect first.");
            connect();
            return;
        }
        System.out.println("Executing query in MongoDB: " + query);
    }
}
