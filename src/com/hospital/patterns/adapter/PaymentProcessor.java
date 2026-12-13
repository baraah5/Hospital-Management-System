package com.hospital.patterns.adapter;

public interface PaymentProcessor {
    boolean processPayment(int patientId, double amount);
    String getProviderName();
}