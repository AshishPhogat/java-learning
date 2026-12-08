package com.ashish.lld.adapter;

public class AdapterMain {
    public static void main(String[] args) {
        PaymentGateway modernGateway = new ModernPaymentSystem();
        modernGateway.payWithCard(2500.0);
        modernGateway.payWithUPI(500.0);

        PaymentGateway legacyGateway = new LegacyPaymentAdapter(
                new LegarcyPaymentSystem(),
                "1234-5678-9012-3456",
                "12/30");
        legacyGateway.payWithCard(1200.0);
    }
}
