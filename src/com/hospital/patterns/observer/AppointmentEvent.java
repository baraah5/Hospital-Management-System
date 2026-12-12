package com.hospital.patterns.observer;

import com.hospital.domain.Appointment;

public class AppointmentEvent {
    private final Appointment appointment;
    private final Appointment.Status oldStatus;
    private final Appointment.Status newStatus;
    public AppointmentEvent(Appointment a, Appointment.Status oldS, Appointment.Status newS) {
        this.appointment = a; this.oldStatus = oldS; this.newStatus = newS;
    }
    public Appointment getAppointment() { return appointment; }
    public Appointment.Status getOldStatus() { return oldStatus; }
    public Appointment.Status getNewStatus() { return newStatus; }
}