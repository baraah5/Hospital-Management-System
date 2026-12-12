package com.hospital;

import com.hospital.domain.*;
import com.hospital.patterns.observer.*;
import com.hospital.patterns.strategy.*;
import com.hospital.repository.*;

public class Main {
    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        users.add(new Admin(1, "admin", "1234"));
        users.add(new Doctor(2, "drali", "1234", "Cardiology"));
        users.findByCredentials(2, "drali", "1234", Role.DOCTOR)
             .ifPresent(u -> System.out.println("Login OK: " + u));

        System.out.println();
        System.out.println("=== Strategy (Pricing) ===");
        double base = 200.0;
        BillingContext ctx = new BillingContext(new StandardPricing());
        System.out.printf("Standard: %.2f%n", ctx.computeTotal(base));
        ctx.setStrategy(new StudentDiscount());
        System.out.printf("Student:  %.2f%n", ctx.computeTotal(base));
        ctx.setStrategy(new InsurancePricing(70));
        System.out.printf("Insurance:%.2f%n", ctx.computeTotal(base));

        System.out.println();
        System.out.println("=== Observer (Appointment) ===");
        Patient patient = new Patient(100, "khaled", 30, "Male");
        Doctor doctor = (Doctor) users.findById(2);
        Appointment appt = new Appointment(patient, doctor);
        AppointmentServiceNotifier notifier = new AppointmentServiceNotifier(appt);
        notifier.registerObserver(new PatientNotifier());
        notifier.registerObserver(new DoctorNotifier());
        notifier.registerObserver(new BillingNotifier());
        notifier.changeStatus(Appointment.Status.IN_PROGRESS);
        notifier.changeStatus(Appointment.Status.COMPLETED);
    }
}