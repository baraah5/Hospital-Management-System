package com.hospital.domain;

public class Patient extends User {
    private int age;
    private String gender;

    public Patient(int id, String name, int age, String gender) {
        super(id, name, "", Role.PATIENT);
        this.age = age;
        this.gender = gender.toUpperCase();
    }

    @Override public String getDashboardTitle() { return "Patient Dashboard"; }

    public int getAge() { return age; }
    public String getGender() { return gender; }
    public void setAge(int age) { this.age = age; }

    @Override public String toString() {
        return "Patient [ID=" + id + ", Name=" + getUsername() + ", Age=" + age + ", Gender=" + gender + "]";
    }
}