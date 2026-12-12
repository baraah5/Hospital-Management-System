package com.hospital.patterns.observer;

import com.hospital.domain.Appointment;

public class BillingNotifier implements AppointmentObserver {
    @Override public void onAppointmentChanged(AppointmentEvent e) {
        if (e.getNewStatus() == Appointment.Status.COMPLETED) {
            System.out.println("[BILLING] Generating bill for appointment #" + e.getAppointment().getId() + " (patient " + e.getAppointment().getPatient().getUsername() + ")");
        }
    }
    @Override public String getObserverName() { return "BillingNotifier"; }
}