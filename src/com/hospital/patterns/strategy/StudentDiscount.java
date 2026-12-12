package com.hospital.patterns.strategy;

public class StudentDiscount implements PricingStrategy {
    private static final double DISCOUNT = 0.15;
    @Override public double calculate(double b) {
        return b * (1 - DISCOUNT);
    }
    @Override public String getName() { return "Student (15% off)"; }
}