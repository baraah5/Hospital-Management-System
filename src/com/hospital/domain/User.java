package com.hospital.domain;

public abstract class User {
    protected int id;
    protected String username;
    protected String password;
    protected Role role;

    protected User(int id, String username, String password, Role role) {
        this.id = id;
        this.username = username.toLowerCase();
        this.password = password;
        this.role = role;
    }

    public abstract String getDashboardTitle();

    public boolean authenticate(int inputId, String inputUsername, String inputPassword, Role inputRole) {
        return this.id == inputId
                && this.username.equalsIgnoreCase(inputUsername)
                && this.password.equals(inputPassword)
                && this.role == inputRole;
    }

    public int getId() { return id; }
    public String getUsername() { return username.toUpperCase(); }
    public Role getRole() { return role; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return role + " [ID=" + id + ", Name=" + getUsername() + "]";
    }
}