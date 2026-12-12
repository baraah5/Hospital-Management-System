package com.hospital.domain;

public enum Role {
    ADMIN, DOCTOR, RECEPTIONIST, PHARMACIST, FINANCIAL_STAFF, PATIENT;

    public static Role fromString(String s) {
        return Role.valueOf(s.trim().toUpperCase().replace(" ", "_"));
    }
}