package com.hospital.patterns.facade;

import com.hospital.domain.*;
import com.hospital.patterns.adapter.PaymentProcessor;
import com.hospital.patterns.command.*;
import com.hospital.patterns.decorator.*;
import com.hospital.patterns.observer.*;
import com.hospital.repository.AppointmentRepository;

/**
 * Facade - one entry point that coordinates:
 * booking, notifying, billing, and payment.
 */
public class AdmissionFacade {
    private final AppointmentRepository apptRepo;
    private final CommandInvoker invoker;
    private final PaymentProcessor payment;

    public AdmissionFacade(AppointmentRepository apptRepo, PaymentProcessor payment) {
        this.apptRepo = apptRepo;
        this.invoker = new CommandInvoker();
        this.payment = payment;
    }

    public Appointment admit(Patient patient, Doctor doctor, String service, double baseCost) {
        // 1. book
        Appointment appt = new Appointment(patient, doctor);
        invoker.execute(new BookAppointmentCommand(appt, apptRepo));

        // 2. notify
        AppointmentServiceNotifier notifier = new AppointmentServiceNotifier(appt);
        notifier.registerObserver(new PatientNotifier());
        notifier.registerObserver(new DoctorNotifier());
        notifier.registerObserver(new BillingNotifier());
        notifier.changeStatus(Appointment.Status.IN_PROGRESS);

        // 3. build bill via decorator chain
        BillComponent bill = new BaseBill(service, baseCost);
        bill = new TaxDecorator(bill);
        if (patientHasInsurance(patient)) bill = new InsuranceCoverageDecorator(bill, 70);
        System.out.println("[BILL] " + bill.getDescription());
        System.out.printf("[BILL] total: %.2f%n", bill.getTotal());

        // 4. pay
        payment.processPayment(patient.getId(), bill.getTotal());

        // 5. complete
        invoker.execute(new CompleteAppointmentCommand(appt));
        return appt;
    }

    public void undoLastAction() { invoker.undoLast(); }
    private boolean patientHasInsurance(Patient p) { return p.getAge() < 65; }
}