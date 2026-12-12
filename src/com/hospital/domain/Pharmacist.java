package com.hospital.domain;

public class Pharmacist extends User {
    public Pharmacist(int id, String name, String password) {
        super(id, name, password, Role.PHARMACIST);
    }
    @Override public String getDashboardTitle() { return "Pharmacist Dashboard"; }
}