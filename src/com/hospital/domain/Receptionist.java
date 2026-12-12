package com.hospital.domain;

public class Receptionist extends User {
    public Receptionist(int id, String name, String password) {
        super(id, name, password, Role.RECEPTIONIST);
    }
    @Override public String getDashboardTitle() { return "Receptionist Dashboard"; }
}