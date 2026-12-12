package com.hospital.repository;

import com.hospital.domain.Medicine;
import java.util.*;

public class MedicineRepository {
    private final Map<Integer, Medicine> meds = new HashMap<>();
    public void add(Medicine m) { meds.put(m.getId(), m); }
    public Optional<Medicine> findById(int id) { return Optional.ofNullable(meds.get(id)); }
    public List<Medicine> findAll() { return new ArrayList<>(meds.values()); }
}