package com.hospital.patterns.singleton;

/**
 * Singleton - one shared configuration for the whole system.
 * Thread-safe via double-checked locking + volatile.
 */
public class HospitalConfig {
    private static volatile HospitalConfig instance;

    private String hospitalName = "Al-Azhar Hospital";
    private String currency = "USD";
    private double defaultTaxRate = 0.15;

    private HospitalConfig() {}

    public static HospitalConfig getInstance() {
        if (instance == null) {
            synchronized (HospitalConfig.class) {
                if (instance == null) {
                    instance = new HospitalConfig();
                }
            }
        }
        return instance;
    }

    public String getHospitalName() { return hospitalName; }
    public String getCurrency() { return currency; }
    public double getDefaultTaxRate() { return defaultTaxRate; }
    public void setHospitalName(String n) { this.hospitalName = n; }
    public void setCurrency(String c) { this.currency = c; }
    public void setDefaultTaxRate(double r) { this.defaultTaxRate = r; }
}