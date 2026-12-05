package com.ashish.lld.ChainofResponsibility;
import java.util.Map;

public class Request {
    public String requestType;
    public String sourceUrl;
    public Map<String,String> headers;
    public Map<String,Object> body;
    public Map<String,String> queryParams;
    public String method;

    public Request(String requestType, String sourceUrl, Map<String,String> headers, Map<String,Object> body, Map<String,String> queryParams, String method) {
        this.requestType = requestType;
        this.sourceUrl = sourceUrl;
        this.headers = headers;
        this.body = body;
        this.queryParams = queryParams;
        this.method = method;
    }

    public String getAuthToken() {
        if (headers != null && headers instanceof java.util.Map) {
            java.util.Map<String, String> headerMap =  headers;
            return headerMap.get("Authorization");
        }
        return null;
    }

    public boolean isAuthorized() {
        // Implement your authorization logic here
        // For example, check if the user has the required role or permission
        // Return true if authorized, false otherwise
        return true; // Placeholder implementation
    }

}
