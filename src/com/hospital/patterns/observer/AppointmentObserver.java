package com.hospital.patterns.observer;

public interface AppointmentObserver {
    void onAppointmentChanged(AppointmentEvent event);
    String getObserverName();
}