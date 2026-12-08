package com.ashish.lld.adapter;

public class ModernPaymentSystem implements PaymentGateway {
    @Override
    public void payWithCard(Double amount) {
        System.out.println("Paying with card: " + amount);
    }

    @Override
    public void payWithUPI(Double amount) {
        System.out.println("Paying with UPI: " + amount);
    }
}
