package com.hospital.domain;

public class Bill {
    private final int patientId;
    private final String patientName;
    private final String description;
    private final double total;

    public Bill(int patientId, String patientName, String description, double total) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.description = description;
        this.total = total;
    }

    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getDescription() { return description; }
    public double getTotal() { return total; }

    @Override public String toString() {
        return "Bill [" + patientName + " | " + description + " | $" + total + "]";
    }
}