$ErrorActionPreference = "Stop"

function WriteJ($path, $lines) {
    $dir = Split-Path $path -Parent
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }
    $utf8NoBom = New-Object System.Text.UTF8Encoding $false
    $content = $lines -join "`n"
    [System.IO.File]::WriteAllText((Resolve-Path $dir).Path + "\" + (Split-Path $path -Leaf), $content, $utf8NoBom)
    Write-Host "  created: $path"
}

# ============ STRATEGY ============
WriteJ "src\com\hospital\patterns\strategy\PricingStrategy.java" @(
    "package com.hospital.patterns.strategy;",
    "",
    "public interface PricingStrategy {",
    "    double calculate(double baseAmount);",
    "    String getName();",
    "}"
)

WriteJ "src\com\hospital\patterns\strategy\StandardPricing.java" @(
    "package com.hospital.patterns.strategy;",
    "",
    "public class StandardPricing implements PricingStrategy {",
    "    @Override public double calculate(double b) { return b; }",
    "    @Override public String getName() { return ""Standard (no discount)""; }",
    "}"
)

WriteJ "src\com\hospital\patterns\strategy\InsurancePricing.java" @(
    "package com.hospital.patterns.strategy;",
    "",
    "public class InsurancePricing implements PricingStrategy {",
    "    private final double coveragePercent;",
    "    public InsurancePricing(double coveragePercent) {",
    "        if (coveragePercent < 0 || coveragePercent > 100)",
    "            throw new IllegalArgumentException(""coverage must be 0..100"");",
    "        this.coveragePercent = coveragePercent;",
    "    }",
    "    @Override public double calculate(double b) {",
    "        return b * (1 - coveragePercent / 100.0);",
    "    }",
    "    @Override public String getName() {",
    "        return ""Insurance ("" + (int)coveragePercent + ""% covered)"";",
    "    }",
    "}"
)

WriteJ "src\com\hospital\patterns\strategy\StudentDiscount.java" @(
    "package com.hospital.patterns.strategy;",
    "",
    "public class StudentDiscount implements PricingStrategy {",
    "    private static final double DISCOUNT = 0.15;",
    "    @Override public double calculate(double b) {",
    "        return b * (1 - DISCOUNT);",
    "    }",
    "    @Override public String getName() { return ""Student (15% off)""; }",
    "}"
)

WriteJ "src\com\hospital\patterns\strategy\BillingContext.java" @(
    "package com.hospital.patterns.strategy;",
    "",
    "public class BillingContext {",
    "    private PricingStrategy strategy;",
    "    public BillingContext(PricingStrategy s) { this.strategy = s; }",
    "    public void setStrategy(PricingStrategy s) { this.strategy = s; }",
    "    public PricingStrategy getStrategy() { return strategy; }",
    "    public double computeTotal(double baseAmount) { return strategy.calculate(baseAmount); }",
    "}"
)

# ============ OBSERVER ============
WriteJ "src\com\hospital\patterns\observer\AppointmentEvent.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "import com.hospital.domain.Appointment;",
    "",
    "public class AppointmentEvent {",
    "    private final Appointment appointment;",
    "    private final Appointment.Status oldStatus;",
    "    private final Appointment.Status newStatus;",
    "    public AppointmentEvent(Appointment a, Appointment.Status oldS, Appointment.Status newS) {",
    "        this.appointment = a; this.oldStatus = oldS; this.newStatus = newS;",
    "    }",
    "    public Appointment getAppointment() { return appointment; }",
    "    public Appointment.Status getOldStatus() { return oldStatus; }",
    "    public Appointment.Status getNewStatus() { return newStatus; }",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\AppointmentObserver.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "public interface AppointmentObserver {",
    "    void onAppointmentChanged(AppointmentEvent event);",
    "    String getObserverName();",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\AppointmentSubject.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "public interface AppointmentSubject {",
    "    void registerObserver(AppointmentObserver o);",
    "    void unregisterObserver(AppointmentObserver o);",
    "    void notifyObservers(AppointmentEvent event);",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\AppointmentServiceNotifier.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "import com.hospital.domain.Appointment;",
    "import java.util.ArrayList;",
    "import java.util.List;",
    "",
    "public class AppointmentServiceNotifier implements AppointmentSubject {",
    "    private final Appointment appointment;",
    "    private final List<AppointmentObserver> observers = new ArrayList<>();",
    "    public AppointmentServiceNotifier(Appointment a) { this.appointment = a; }",
    "    @Override public void registerObserver(AppointmentObserver o) { observers.add(o); }",
    "    @Override public void unregisterObserver(AppointmentObserver o) { observers.remove(o); }",
    "    @Override public void notifyObservers(AppointmentEvent e) {",
    "        for (AppointmentObserver o : observers) o.onAppointmentChanged(e);",
    "    }",
    "    public void changeStatus(Appointment.Status newStatus) {",
    "        Appointment.Status old = appointment.getStatus();",
    "        if (old == newStatus) return;",
    "        appointment.setStatus(newStatus);",
    "        notifyObservers(new AppointmentEvent(appointment, old, newStatus));",
    "    }",
    "    public Appointment getAppointment() { return appointment; }",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\PatientNotifier.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "public class PatientNotifier implements AppointmentObserver {",
    "    @Override public void onAppointmentChanged(AppointmentEvent e) {",
    "        System.out.println(""[PATIENT] "" + e.getAppointment().getPatient().getUsername() + "": your appointment is now "" + e.getNewStatus());",
    "    }",
    "    @Override public String getObserverName() { return ""PatientNotifier""; }",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\DoctorNotifier.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "public class DoctorNotifier implements AppointmentObserver {",
    "    @Override public void onAppointmentChanged(AppointmentEvent e) {",
    "        System.out.println(""[DOCTOR] "" + e.getAppointment().getDoctor().getUsername() + "": appointment #"" + e.getAppointment().getId() + "" -> "" + e.getNewStatus());",
    "    }",
    "    @Override public String getObserverName() { return ""DoctorNotifier""; }",
    "}"
)

WriteJ "src\com\hospital\patterns\observer\BillingNotifier.java" @(
    "package com.hospital.patterns.observer;",
    "",
    "import com.hospital.domain.Appointment;",
    "",
    "public class BillingNotifier implements AppointmentObserver {",
    "    @Override public void onAppointmentChanged(AppointmentEvent e) {",
    "        if (e.getNewStatus() == Appointment.Status.COMPLETED) {",
    "            System.out.println(""[BILLING] Generating bill for appointment #"" + e.getAppointment().getId() + "" (patient "" + e.getAppointment().getPatient().getUsername() + "")"");",
    "        }",
    "    }",
    "    @Override public String getObserverName() { return ""BillingNotifier""; }",
    "}"
)

# ============ MAIN ============
WriteJ "src\com\hospital\Main.java" @(
    "package com.hospital;",
    "",
    "import com.hospital.domain.*;",
    "import com.hospital.patterns.observer.*;",
    "import com.hospital.patterns.strategy.*;",
    "import com.hospital.repository.*;",
    "",
    "public class Main {",
    "    public static void main(String[] args) {",
    "        UserRepository users = new UserRepository();",
    "        users.add(new Admin(1, ""admin"", ""1234""));",
    "        users.add(new Doctor(2, ""drali"", ""1234"", ""Cardiology""));",
    "        users.findByCredentials(2, ""drali"", ""1234"", Role.DOCTOR)",
    "             .ifPresent(u -> System.out.println(""Login OK: "" + u));",
    "",
    "        System.out.println(""\n=== Strategy (Pricing) ===\"");",
    "        double base = 200.0;",
    "        BillingContext ctx = new BillingContext(new StandardPricing());",
    "        System.out.printf(""Standard: %.2f%n"", ctx.computeTotal(base));",
    "        ctx.setStrategy(new StudentDiscount());",
    "        System.out.printf(""Student:  %.2f%n"", ctx.computeTotal(base));",
    "        ctx.setStrategy(new InsurancePricing(70));",
    "        System.out.printf(""Insurance:%.2f%n"", ctx.computeTotal(base));",
    "",
    "        System.out.println(""\n=== Observer (Appointment) ===\"");",
    "        Patient patient = new Patient(100, ""khaled"", 30, ""Male"");",
    "        Doctor doctor = (Doctor) users.findById(2);",
    "        Appointment appt = new Appointment(patient, doctor);",
    "        AppointmentServiceNotifier notifier = new AppointmentServiceNotifier(appt);",
    "        notifier.registerObserver(new PatientNotifier());",
    "        notifier.registerObserver(new DoctorNotifier());",
    "        notifier.registerObserver(new BillingNotifier());",
    "        notifier.changeStatus(Appointment.Status.IN_PROGRESS);",
    "        notifier.changeStatus(Appointment.Status.COMPLETED);",
    "    }",
    "}"
)

Write-Host ""
Write-Host "DONE."
