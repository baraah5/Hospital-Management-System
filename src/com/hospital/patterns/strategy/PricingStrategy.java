package com.hospital.patterns.strategy;

public interface PricingStrategy {
    double calculate(double baseAmount);
    String getName();
}