package com.ashish.lld.ChainofResponsibility;

public interface RequestHandler {
    void setNext(RequestHandler nextHandler);
    void handle(Request request);
}
