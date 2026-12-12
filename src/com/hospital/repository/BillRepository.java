package com.hospital.repository;

import com.hospital.domain.Bill;
import java.util.*;

public class BillRepository {
    private final List<Bill> bills = new ArrayList<>();
    public void add(Bill b) { bills.add(b); }
    public List<Bill> findByPatient(int patientId) {
        return bills.stream().filter(b -> b.getPatientId() == patientId).toList();
    }
    public List<Bill> findAll() { return bills; }
}