package com.hospital.patterns.strategy;

public class InsurancePricing implements PricingStrategy {
    private final double coveragePercent;
    public InsurancePricing(double coveragePercent) {
        if (coveragePercent < 0 || coveragePercent > 100)
            throw new IllegalArgumentException("coverage must be 0..100");
        this.coveragePercent = coveragePercent;
    }
    @Override public double calculate(double b) {
        return b * (1 - coveragePercent / 100.0);
    }
    @Override public String getName() {
        return "Insurance (" + (int)coveragePercent + "% covered)";
    }
}