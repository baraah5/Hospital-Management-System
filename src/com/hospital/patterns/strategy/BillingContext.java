package com.hospital.patterns.strategy;

public class BillingContext {
    private PricingStrategy strategy;
    public BillingContext(PricingStrategy s) { this.strategy = s; }
    public void setStrategy(PricingStrategy s) { this.strategy = s; }
    public PricingStrategy getStrategy() { return strategy; }
    public double computeTotal(double baseAmount) { return strategy.calculate(baseAmount); }
}