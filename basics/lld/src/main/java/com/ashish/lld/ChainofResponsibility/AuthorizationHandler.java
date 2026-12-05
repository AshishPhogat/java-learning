package com.ashish.lld.ChainofResponsibility;

public class AuthorizationHandler extends BaseHandler {
    @Override 
    public void handle(Request request) {
        if (!request.isAuthorized()) {
            System.out.println("Authorization failed. User is not authorized to perform this action.");
            return;
        }

        forward(request);
    }
    
}
