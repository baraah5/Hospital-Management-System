package com.hospital.patterns.observer;

public interface AppointmentSubject {
    void registerObserver(AppointmentObserver o);
    void unregisterObserver(AppointmentObserver o);
    void notifyObservers(AppointmentEvent event);
}