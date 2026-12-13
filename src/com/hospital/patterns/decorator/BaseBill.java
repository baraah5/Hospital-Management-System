package com.hospital.patterns.decorator;

public class BaseBill implements BillComponent {
    private final String serviceName;
    private final double baseCost;
    public BaseBill(String serviceName, double baseCost) {
        this.serviceName = serviceName;
        this.baseCost = baseCost;
    }
    @Override public double getTotal() { return baseCost; }
    @Override public String getDescription() { return serviceName + " ($" + baseCost + ")"; }
}