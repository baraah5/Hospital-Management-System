package com.hospital.patterns.adapter;

public class LegacyPaymentAdapter implements PaymentProcessor {
    private final LegacyPaymentGateway legacy;
    public LegacyPaymentAdapter(LegacyPaymentGateway legacy) { this.legacy = legacy; }
    @Override public boolean processPayment(int patientId, double amount) {
        long cents = Math.round(amount * 100);
        return legacy.makePayment("PATIENT-" + patientId, cents);
    }
    @Override public String getProviderName() { return "LegacyPaymentAdapter (" + legacy.getGatewayVersion() + ")"; }
}