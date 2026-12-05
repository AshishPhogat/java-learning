package com.ashish.lld.ChainofResponsibility;

public class AuthHandler extends BaseHandler {
    private RequestHandler nextHandler;

    @Override
    public void setNext(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void handle(Request request) {
        if (request.getAuthToken() == null || request.getAuthToken().isEmpty()) {
            System.out.println("Authentication failed. No auth token provided.");
            return;
        }

        forward(request);
    }
    
}
