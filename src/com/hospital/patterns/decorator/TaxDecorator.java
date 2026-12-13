package com.hospital.patterns.decorator;

public class TaxDecorator extends BillDecorator {
    private static final double TAX_RATE = 0.15;
    public TaxDecorator(BillComponent wrapped) { super(wrapped); }
    @Override public double getTotal() { return wrapped.getTotal() * (1 + TAX_RATE); }
    @Override public String getDescription() { return wrapped.getDescription() + " + 15% tax"; }
}