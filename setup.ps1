# ============================================================
# setup.ps1 — ينشئ كل ملفات المرحلة 0 (domain + repository + Main)
# شغّله من root المشروع: powershell -ExecutionPolicy Bypass -File .\setup.ps1
# ============================================================

$ErrorActionPreference = "Stop"

function New-JavaFile($path, $content) {
    $dir = Split-Path $path -Parent
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }
    # استخدم UTF8 بدون BOM (مهم لـ javac)
    $utf8NoBom = New-Object System.Text.UTF8Encoding $false
    [System.IO.File]::WriteAllText((Resolve-Path $dir).Path + "\" + (Split-Path $path -Leaf), $content, $utf8NoBom)
    Write-Host "  created: $path"
}

Write-Host "Creating domain classes..."

# ---------- Role.java ----------
New-JavaFile "src\com\hospital\domain\Role.java" @'
package com.hospital.domain;

public enum Role {
    ADMIN, DOCTOR, RECEPTIONIST, PHARMACIST, FINANCIAL_STAFF, PATIENT;

    public static Role fromString(String s) {
        return Role.valueOf(s.trim().toUpperCase().replace(" ", "_"));
    }
}
'@

# ---------- User.java ----------
New-JavaFile "src\com\hospital\domain\User.java" @'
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
'@

# ---------- Admin.java ----------
New-JavaFile "src\com\hospital\domain\Admin.java" @'
package com.hospital.domain;

public class Admin extends User {
    public Admin(int id, String name, String password) {
        super(id, name, password, Role.ADMIN);
    }
    @Override public String getDashboardTitle() { return "Admin Dashboard"; }
}
'@

# ---------- Doctor.java ----------
New-JavaFile "src\com\hospital\domain\Doctor.java" @'
package com.hospital.domain;

import java.util.ArrayList;
import java.util.List;

public class Doctor extends User {
    private String specialty;
    private boolean available = true;
    private final List<Patient> patients = new ArrayList<>();

    public Doctor(int id, String name, String password, String specialty) {
        super(id, name, password, Role.DOCTOR);
        this.specialty = specialty;
    }

    @Override public String getDashboardTitle() { return "Doctor Dashboard - " + specialty; }

    public void addPatient(Patient p) { if (!patients.contains(p)) patients.add(p); }
    public void removePatient(Patient p) { patients.remove(p); }
    public List<Patient> getPatients() { return patients; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean v) { this.available = v; }
    public String getSpecialty() { return specialty; }
}
'@

# ---------- Patient.java ----------
New-JavaFile "src\com\hospital\domain\Patient.java" @'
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
'@

# ---------- Receptionist.java ----------
New-JavaFile "src\com\hospital\domain\Receptionist.java" @'
package com.hospital.domain;

public class Receptionist extends User {
    public Receptionist(int id, String name, String password) {
        super(id, name, password, Role.RECEPTIONIST);
    }
    @Override public String getDashboardTitle() { return "Receptionist Dashboard"; }
}
'@

# ---------- Pharmacist.java ----------
New-JavaFile "src\com\hospital\domain\Pharmacist.java" @'
package com.hospital.domain;

public class Pharmacist extends User {
    public Pharmacist(int id, String name, String password) {
        super(id, name, password, Role.PHARMACIST);
    }
    @Override public String getDashboardTitle() { return "Pharmacist Dashboard"; }
}
'@

# ---------- FinancialStaff.java ----------
New-JavaFile "src\com\hospital\domain\FinancialStaff.java" @'
package com.hospital.domain;

public class FinancialStaff extends User {
    public FinancialStaff(int id, String name, String password) {
        super(id, name, password, Role.FINANCIAL_STAFF);
    }
    @Override public String getDashboardTitle() { return "Financial Dashboard"; }
}
'@

# ---------- Department.java ----------
New-JavaFile "src\com\hospital\domain\Department.java" @'
package com.hospital.domain;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private final int id;
    private final String name;
    private final List<Doctor> doctors = new ArrayList<>();

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addDoctor(Doctor d) { if (!doctors.contains(d)) doctors.add(d); }
    public void removeDoctor(Doctor d) { doctors.remove(d); }
    public List<Doctor> getDoctors() { return doctors; }
    public Doctor findAvailableDoctor() {
        return doctors.stream().filter(Doctor::isAvailable).findFirst().orElse(null);
    }
    public int getId() { return id; }
    public String getName() { return name; }

    @Override public String toString() {
        return "Department [" + id + ", " + name + ", doctors=" + doctors.size() + "]";
    }
}
'@

# ---------- Room.java ----------
New-JavaFile "src\com\hospital\domain\Room.java" @'
package com.hospital.domain;

public class Room {
    private final int id;
    private boolean available = true;
    private Department department;
    private Patient currentPatient;

    public Room(int id) { this.id = id; }
    public void assign(Patient p) { this.currentPatient = p; this.available = false; }
    public void release() { this.currentPatient = null; this.available = true; }
    public boolean isAvailable() { return available; }
    public Patient getCurrentPatient() { return currentPatient; }
    public void setDepartment(Department d) { this.department = d; }
    public Department getDepartment() { return department; }
    public int getId() { return id; }
}
'@

# ---------- Medicine.java ----------
New-JavaFile "src\com\hospital\domain\Medicine.java" @'
package com.hospital.domain;

public class Medicine {
    private final int id;
    private String name;
    private float price;
    private int quantity;

    public Medicine(int id, String name, float price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public boolean reduce(int amount) {
        if (quantity < amount) return false;
        quantity -= amount;
        return true;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public float getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setPrice(float p) { this.price = p; }
    public void setQuantity(int q) { this.quantity = q; }

    @Override public String toString() {
        return "Medicine [" + id + ", " + name + ", $" + price + ", qty=" + quantity + "]";
    }
}
'@

# ---------- Bill.java ----------
New-JavaFile "src\com\hospital\domain\Bill.java" @'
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
'@

# ---------- Appointment.java ----------
New-JavaFile "src\com\hospital\domain\Appointment.java" @'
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
'@

Write-Host "Creating repositories..."

# ---------- UserRepository.java ----------
New-JavaFile "src\com\hospital\repository\UserRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Role;
import com.hospital.domain.User;
import java.util.*;

public class UserRepository {
    private final Map<Integer, User> users = new HashMap<>();
    public void add(User u) { users.put(u.getId(), u); }
    public void remove(int id) { users.remove(id); }
    public User findById(int id) { return users.get(id); }
    public Optional<User> findByCredentials(int id, String username, String password, Role role) {
        User u = users.get(id);
        if (u != null && u.authenticate(id, username, password, role)) return Optional.of(u);
        return Optional.empty();
    }
    public List<User> findAll() { return new ArrayList<>(users.values()); }
}
'@

# ---------- PatientRepository.java ----------
New-JavaFile "src\com\hospital\repository\PatientRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Patient;
import java.util.*;

public class PatientRepository {
    private final Map<Integer, Patient> patients = new HashMap<>();
    public void add(Patient p) { patients.put(p.getId(), p); }
    public Optional<Patient> findById(int id) { return Optional.ofNullable(patients.get(id)); }
    public List<Patient> findAll() { return new ArrayList<>(patients.values()); }
}
'@

# ---------- DoctorRepository.java ----------
New-JavaFile "src\com\hospital\repository\DoctorRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Doctor;
import java.util.*;

public class DoctorRepository {
    private final Map<Integer, Doctor> doctors = new HashMap<>();
    public void add(Doctor d) { doctors.put(d.getId(), d); }
    public Optional<Doctor> findById(int id) { return Optional.ofNullable(doctors.get(id)); }
    public List<Doctor> findAll() { return new ArrayList<>(doctors.values()); }
}
'@

# ---------- DepartmentRepository.java ----------
New-JavaFile "src\com\hospital\repository\DepartmentRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Department;
import java.util.*;

public class DepartmentRepository {
    private final Map<Integer, Department> deps = new HashMap<>();
    public void add(Department d) { deps.put(d.getId(), d); }
    public Optional<Department> findByName(String name) {
        return deps.values().stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .findFirst();
    }
    public List<Department> findAll() { return new ArrayList<>(deps.values()); }
}
'@

# ---------- MedicineRepository.java ----------
New-JavaFile "src\com\hospital\repository\MedicineRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Medicine;
import java.util.*;

public class MedicineRepository {
    private final Map<Integer, Medicine> meds = new HashMap<>();
    public void add(Medicine m) { meds.put(m.getId(), m); }
    public Optional<Medicine> findById(int id) { return Optional.ofNullable(meds.get(id)); }
    public List<Medicine> findAll() { return new ArrayList<>(meds.values()); }
}
'@

# ---------- BillRepository.java ----------
New-JavaFile "src\com\hospital\repository\BillRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Bill;
import java.util.*;

public class BillRepository {
    private final List<Bill> bills = new ArrayList<>();
    public void add(Bill b) { bills.add(b); }
    public List<Bill> findByPatient(int patientId) {
        return bills.stream().filter(b -> b.getPatientId() == patientId).toList();
    }
    public List<Bill> findAll() { return bills; }
}
'@

# ---------- AppointmentRepository.java ----------
New-JavaFile "src\com\hospital\repository\AppointmentRepository.java" @'
package com.hospital.repository;

import com.hospital.domain.Appointment;
import java.util.*;

public class AppointmentRepository {
    private final Map<Integer, Appointment> appts = new HashMap<>();
    public void add(Appointment a) { appts.put(a.getId(), a); }
    public void remove(int id) { appts.remove(id); }
    public Optional<Appointment> findById(int id) { return Optional.ofNullable(appts.get(id)); }
    public List<Appointment> findAll() { return new ArrayList<>(appts.values()); }
}
'@

# ---------- Main.java ----------
New-JavaFile "src\com\hospital\Main.java" @'
package com.hospital;

import com.hospital.domain.*;
import com.hospital.repository.*;

public class Main {
    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        users.add(new Admin(1, "admin", "1234"));
        users.add(new Doctor(2, "drali", "1234", "Cardiology"));

        var u = users.findByCredentials(2, "drali", "1234", Role.DOCTOR);
        System.out.println(u.isPresent() ? "Login OK: " + u.get() : "Login FAILED");
    }
}
'@

Write-Host ""
Write-Host "DONE. Files created. Now run:"
Write-Host "  .\compile.bat"
Write-Host "  .\run.bat"