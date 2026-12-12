package com.hospital.patterns.observer;

public class PatientNotifier implements AppointmentObserver {
    @Override public void onAppointmentChanged(AppointmentEvent e) {
        System.out.println("[PATIENT] " + e.getAppointment().getPatient().getUsername() + ": your appointment is now " + e.getNewStatus());
    }
    @Override public String getObserverName() { return "PatientNotifier"; }
}