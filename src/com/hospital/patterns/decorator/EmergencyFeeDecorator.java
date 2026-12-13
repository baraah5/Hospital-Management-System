package com.hospital.patterns.decorator;

public class EmergencyFeeDecorator extends BillDecorator {
    private static final double EMERGENCY_FEE = 50.0;
    public EmergencyFeeDecorator(BillComponent wrapped) { super(wrapped); }
    @Override public double getTotal() { return wrapped.getTotal() + EMERGENCY_FEE; }
    @Override public String getDescription() { return wrapped.getDescription() + " + emergency fee ($" + EMERGENCY_FEE + ")"; }
}