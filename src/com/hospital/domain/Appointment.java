package com.hospital.domain;

public class Appointment {
    public enum Status { BOOKED, IN_PROGRESS, COMPLETED, CANCELLED }

    private static int seq = 1;
    private final int id;
    private final Patient patient;
    private final Doctor doctor;
    private Status status = Status.BOOKED;

    public Appointment(Patient patient, Doctor doctor) {
        this.id = seq++;
        this.patient = patient;
        this.doctor = doctor;
    }

    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public Status getStatus() { return status; }
    public void setStatus(Status s) { this.status = s; }

    @Override public String toString() {
        return "Appointment#" + id + " [" + patient.getUsername() + " -> " +
               doctor.getUsername() + " | " + status + "]";
    }
}