package com.hospital.patterns.strategy;

public class StandardPricing implements PricingStrategy {
    @Override public double calculate(double b) { return b; }
    @Override public String getName() { return "Standard (no discount)"; }
}