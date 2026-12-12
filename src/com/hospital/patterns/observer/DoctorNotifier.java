package com.hospital.patterns.observer;

public class DoctorNotifier implements AppointmentObserver {
    @Override public void onAppointmentChanged(AppointmentEvent e) {
        System.out.println("[DOCTOR] " + e.getAppointment().getDoctor().getUsername() + ": appointment #" + e.getAppointment().getId() + " -> " + e.getNewStatus());
    }
    @Override public String getObserverName() { return "DoctorNotifier"; }
}