package com.hospital.domain;

public class FinancialStaff extends User {
    public FinancialStaff(int id, String name, String password) {
        super(id, name, password, Role.FINANCIAL_STAFF);
    }
    @Override public String getDashboardTitle() { return "Financial Dashboard"; }
}