package com.ashish.lld.adapter;

public class LegarcyPaymentSystem {
    private String trax_id;
    private Boolean status;

    public String gettrxid(){
        return trax_id;
    }

    public Boolean getStatus(){
        return status;
    }

    public void makePayment(String cardNumber, String expiryDate, double amount) {
        status = true;
        System.out.println("Processing payment of " + amount + " using card: " + cardNumber + " with expiry date: " + expiryDate);
    }
}
