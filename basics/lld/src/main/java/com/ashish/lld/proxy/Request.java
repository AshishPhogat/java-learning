package com.ashish.lld.proxy;

public class Request {
    private String query;

    public Request(String query) {
        this.query = query;
    }

    public boolean isAuthorized(){
        return true;
    }

    public String getQuery() {
        return query;
    }
    
}
