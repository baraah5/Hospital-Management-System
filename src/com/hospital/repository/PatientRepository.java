package com.hospital.repository;

import com.hospital.domain.Patient;
import java.util.*;

public class PatientRepository {
    private final Map<Integer, Patient> patients = new HashMap<>();
    public void add(Patient p) { patients.put(p.getId(), p); }
    public Optional<Patient> findById(int id) { return Optional.ofNullable(patients.get(id)); }
    public List<Patient> findAll() { return new ArrayList<>(patients.values()); }
}