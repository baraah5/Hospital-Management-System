package com.hospital.patterns.decorator;

public abstract class BillDecorator implements BillComponent {
    protected final BillComponent wrapped;
    protected BillDecorator(BillComponent wrapped) { this.wrapped = wrapped; }
    @Override public double getTotal() { return wrapped.getTotal(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
}