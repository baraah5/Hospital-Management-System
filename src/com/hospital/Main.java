package com.hospital;

import com.hospital.domain.*;
import com.hospital.repository.*;

public class Main {
    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        users.add(new Admin(1, "admin", "1234"));
        users.add(new Doctor(2, "drali", "1234", "Cardiology"));

        var u = users.findByCredentials(2, "drali", "1234", Role.DOCTOR);
        System.out.println(u.isPresent() ? "Login OK: " + u.get() : "Login FAILED");
    }
}