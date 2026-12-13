package com.hospital;

import com.hospital.domain.*;
import com.hospital.patterns.adapter.*;
import com.hospital.patterns.command.*;
import com.hospital.patterns.decorator.*;
import com.hospital.patterns.facade.*;
import com.hospital.patterns.observer.*;
import com.hospital.patterns.strategy.*;
import com.hospital.repository.*;

public class Main {
    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        users.add(new Admin(1, "admin", "1234"));
        users.add(new Doctor(2, "drali", "1234", "Cardiology"));

        // --- STRATEGY ---
        System.out.println("=== Strategy (Pricing) ===");
        double base = 200.0;
        BillingContext ctx = new BillingContext(new StandardPricing());
        System.out.printf("Standard: %.2f%n", ctx.computeTotal(base));
        ctx.setStrategy(new StudentDiscount());
        System.out.printf("Student:  %.2f%n", ctx.computeTotal(base));
        ctx.setStrategy(new InsurancePricing(70));
        System.out.printf("Insurance:%.2f%n", ctx.computeTotal(base));

        // --- DECORATOR ---
        System.out.println();
        System.out.println("=== Decorator (Bill) ===");
        BillComponent b1 = new BaseBill("Checkup", 100.0);
        System.out.println(b1.getDescription() + " -> " + b1.getTotal());
        BillComponent b2 = new TaxDecorator(b1);
        System.out.println(b2.getDescription() + " -> " + b2.getTotal());
        BillComponent b3 = new InsuranceCoverageDecorator(b2, 70);
        System.out.println(b3.getDescription() + " -> " + b3.getTotal());

        // --- COMMAND ---
        System.out.println();
        System.out.println("=== Command (Appointment) ===");
        AppointmentRepository apptRepo = new AppointmentRepository();
        Patient patient = new Patient(100, "khaled", 30, "Male");
        Doctor doctor = (Doctor) users.findById(2);
        Appointment appt = new Appointment(patient, doctor);
        CommandInvoker invoker = new CommandInvoker();
        invoker.execute(new BookAppointmentCommand(appt, apptRepo));
        invoker.execute(new CompleteAppointmentCommand(appt));
        System.out.println("Status: " + appt.getStatus());
        invoker.undoLast();
        System.out.println("After undo: " + appt.getStatus());

        // --- ADAPTER ---
        System.out.println();
        System.out.println("=== Adapter (Payment) ===");
        PaymentProcessor pay = new LegacyPaymentAdapter(new LegacyPaymentGateway());
        System.out.println("Provider: " + pay.getProviderName());
        pay.processPayment(patient.getId(), 350.0);

        // --- FACADE ---
        System.out.println();
        System.out.println("=== Facade (Admission) ===");
        AdmissionFacade facade = new AdmissionFacade(apptRepo, pay);
        facade.admit(patient, doctor, "Emergency Admission", 500.0);
    }
}