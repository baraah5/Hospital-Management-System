package com.hospital.domain;

public class Admin extends User {
    public Admin(int id, String name, String password) {
        super(id, name, password, Role.ADMIN);
    }
    @Override public String getDashboardTitle() { return "Admin Dashboard"; }
}