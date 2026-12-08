package com.ashish.lld.adapter;

public interface PaymentGateway {
    void payWithCard(Double amount);

    void payWithUPI(Double amount);
}
