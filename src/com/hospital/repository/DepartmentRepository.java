package com.hospital.repository;

import com.hospital.domain.Department;
import java.util.*;

public class DepartmentRepository {
    private final Map<Integer, Department> deps = new HashMap<>();
    public void add(Department d) { deps.put(d.getId(), d); }
    public Optional<Department> findByName(String name) {
        return deps.values().stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .findFirst();
    }
    public List<Department> findAll() { return new ArrayList<>(deps.values()); }
}