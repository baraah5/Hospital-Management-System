package com.hospital.repository;

import com.hospital.domain.Role;
import com.hospital.domain.User;
import java.util.*;

public class UserRepository {
    private final Map<Integer, User> users = new HashMap<>();
    public void add(User u) { users.put(u.getId(), u); }
    public void remove(int id) { users.remove(id); }
    public User findById(int id) { return users.get(id); }
    public Optional<User> findByCredentials(int id, String username, String password, Role role) {
        User u = users.get(id);
        if (u != null && u.authenticate(id, username, password, role)) return Optional.of(u);
        return Optional.empty();
    }
    public List<User> findAll() { return new ArrayList<>(users.values()); }
}