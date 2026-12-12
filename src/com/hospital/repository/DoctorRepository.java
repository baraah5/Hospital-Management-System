package com.hospital.repository;

import com.hospital.domain.Doctor;
import java.util.*;

public class DoctorRepository {
    private final Map<Integer, Doctor> doctors = new HashMap<>();
    public void add(Doctor d) { doctors.put(d.getId(), d); }
    public Optional<Doctor> findById(int id) { return Optional.ofNullable(doctors.get(id)); }
    public List<Doctor> findAll() { return new ArrayList<>(doctors.values()); }
}