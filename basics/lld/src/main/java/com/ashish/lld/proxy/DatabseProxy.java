package com.ashish.lld.proxy;
import java.util.HashMap;

public class DatabseProxy {
    private final Database database;
    private HashMap<String, String> cache = new HashMap<>();

    public DatabseProxy(Database database) {
        this.database = null;
    }

    public void cached(){

    }

    public void executeQuery(Request request) {
        if (request.isAuthorized()) {
            String query = request.getQuery();
            if (cache.containsKey(query)) {
                System.out.println("Returning cached result for query: " + query);
                System.out.println("Cached result: " + cache.get(query));
            } else {
                database.executeQuery(query);
                // Simulate caching (in a real scenario, you would store the result)
                cache.put(query, "Result for " + query);
            }
        } else {
            System.out.println("Unauthorized request.");
        }
    }    
}
