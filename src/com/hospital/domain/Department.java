package com.hospital.domain;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private final int id;
    private final String name;
    private final List<Doctor> doctors = new ArrayList<>();

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addDoctor(Doctor d) { if (!doctors.contains(d)) doctors.add(d); }
    public void removeDoctor(Doctor d) { doctors.remove(d); }
    public List<Doctor> getDoctors() { return doctors; }
    public Doctor findAvailableDoctor() {
        return doctors.stream().filter(Doctor::isAvailable).findFirst().orElse(null);
    }
    public int getId() { return id; }
    public String getName() { return name; }

    @Override public String toString() {
        return "Department [" + id + ", " + name + ", doctors=" + doctors.size() + "]";
    }
}