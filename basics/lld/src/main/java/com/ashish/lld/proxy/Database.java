package com.ashish.lld.proxy;

public interface Database {
    void connect();
    void executeQuery(String query);
}
