package com.hospital.patterns.adapter;

/** Simulated third-party with incompatible API. */
public class LegacyPaymentGateway {
    public boolean makePayment(String accountRef, double amountInCents) {
        System.out.println("[LEGACY] charging " + amountInCents + " cents to account " + accountRef);
        return true;
    }
    public String getGatewayVersion() { return "v1.2.3"; }
}