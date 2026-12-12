package com.hospital.domain;

import java.util.ArrayList;
import java.util.List;

public class Doctor extends User {
    private String specialty;
    private boolean available = true;
    private final List<Patient> patients = new ArrayList<>();

    public Doctor(int id, String name, String password, String specialty) {
        super(id, name, password, Role.DOCTOR);
        this.specialty = specialty;
    }

    @Override public String getDashboardTitle() { return "Doctor Dashboard - " + specialty; }

    public void addPatient(Patient p) { if (!patients.contains(p)) patients.add(p); }
    public void removePatient(Patient p) { patients.remove(p); }
    public List<Patient> getPatients() { return patients; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean v) { this.available = v; }
    public String getSpecialty() { return specialty; }
}