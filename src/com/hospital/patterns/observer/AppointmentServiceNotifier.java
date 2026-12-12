package com.hospital.patterns.observer;

import com.hospital.domain.Appointment;
import java.util.ArrayList;
import java.util.List;

public class AppointmentServiceNotifier implements AppointmentSubject {
    private final Appointment appointment;
    private final List<AppointmentObserver> observers = new ArrayList<>();
    public AppointmentServiceNotifier(Appointment a) { this.appointment = a; }
    @Override public void registerObserver(AppointmentObserver o) { observers.add(o); }
    @Override public void unregisterObserver(AppointmentObserver o) { observers.remove(o); }
    @Override public void notifyObservers(AppointmentEvent e) {
        for (AppointmentObserver o : observers) o.onAppointmentChanged(e);
    }
    public void changeStatus(Appointment.Status newStatus) {
        Appointment.Status old = appointment.getStatus();
        if (old == newStatus) return;
        appointment.setStatus(newStatus);
        notifyObservers(new AppointmentEvent(appointment, old, newStatus));
    }
    public Appointment getAppointment() { return appointment; }
}