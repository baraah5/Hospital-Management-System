package com.hospital.patterns.decorator;

public class InsuranceCoverageDecorator extends BillDecorator {
    private final double coveragePercent;
    public InsuranceCoverageDecorator(BillComponent wrapped, double coveragePercent) {
        super(wrapped);
        this.coveragePercent = coveragePercent;
    }
    @Override public double getTotal() { return wrapped.getTotal() * (1 - coveragePercent / 100.0); }
    @Override public String getDescription() {
        return wrapped.getDescription() + " - insurance (" + (int)coveragePercent + "%)";
    }
}