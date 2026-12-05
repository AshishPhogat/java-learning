package com.ashish.lld.ChainofResponsibility;

public abstract class BaseHandler implements RequestHandler {
    private RequestHandler nextHandler;

    @Override
    public void setNext(RequestHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void forward(Request request) {
        if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}