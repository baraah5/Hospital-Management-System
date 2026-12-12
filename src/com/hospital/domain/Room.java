package com.hospital.domain;

public class Room {
    private final int id;
    private boolean available = true;
    private Department department;
    private Patient currentPatient;

    public Room(int id) { this.id = id; }
    public void assign(Patient p) { this.currentPatient = p; this.available = false; }
    public void release() { this.currentPatient = null; this.available = true; }
    public boolean isAvailable() { return available; }
    public Patient getCurrentPatient() { return currentPatient; }
    public void setDepartment(Department d) { this.department = d; }
    public Department getDepartment() { return department; }
    public int getId() { return id; }
}