package com.ashish.lld.adapter;

public class LegacyPaymentAdapter implements PaymentGateway {
    private final LegarcyPaymentSystem legacyPaymentSystem;
    private final String cardNumber;
    private final String expiryDate;

    public LegacyPaymentAdapter(LegarcyPaymentSystem legacyPaymentSystem,
            String cardNumber,
            String expiryDate) {
        this.legacyPaymentSystem = legacyPaymentSystem;
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    @Override
    public void payWithCard(Double amount) {
        legacyPaymentSystem.makePayment(cardNumber, expiryDate, amount);
    }

    @Override
    public void payWithUPI(Double amount) {
        throw new UnsupportedOperationException("UPI is not supported by the legacy payment system");
    }
}
