package com.hospital.repository;

import com.hospital.domain.Appointment;
import java.util.*;

public class AppointmentRepository {
    private final Map<Integer, Appointment> appts = new HashMap<>();
    public void add(Appointment a) { appts.put(a.getId(), a); }
    public void remove(int id) { appts.remove(id); }
    public Optional<Appointment> findById(int id) { return Optional.ofNullable(appts.get(id)); }
    public List<Appointment> findAll() { return new ArrayList<>(appts.values()); }
}