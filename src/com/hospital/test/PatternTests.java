package com.hospital.test;

import com.hospital.domain.*;
import com.hospital.patterns.adapter.*;
import com.hospital.patterns.command.*;
import com.hospital.patterns.decorator.*;
import com.hospital.patterns.observer.*;
import com.hospital.patterns.singleton.HospitalConfig;
import com.hospital.patterns.strategy.*;
import com.hospital.repository.AppointmentRepository;

public class PatternTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testStrategy();
        testDecorator();
        testObserver();
        testCommand();
        testAdapter();
        testSingleton();
        System.out.println();
        System.out.println("RESULTS: " + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }

    private static void testStrategy() {
        BillingContext ctx = new BillingContext(new StandardPricing());
        assertEquals("Strategy: standard", 100.0, ctx.computeTotal(100.0));
        ctx.setStrategy(new StudentDiscount());
        assertEquals("Strategy: student", 85.0, ctx.computeTotal(100.0));
        ctx.setStrategy(new InsurancePricing(70));
        assertEquals("Strategy: insurance", 30.0, ctx.computeTotal(100.0));
    }

    private static void testDecorator() {
        BillComponent b = new BaseBill("X", 100.0);
        b = new TaxDecorator(b);
        assertEquals("Decorator: tax", 115.0, round2(b.getTotal()));
        b = new InsuranceCoverageDecorator(b, 70);
        assertEquals("Decorator: stacked", 34.5, round2(b.getTotal()));
    }

    private static void testObserver() {
        Patient p = new Patient(1, "p", 30, "M");
        Doctor d = new Doctor(2, "d", "pw", "Gen");
        Appointment a = new Appointment(p, d);
        AppointmentServiceNotifier n = new AppointmentServiceNotifier(a);
        final int[] count = {0};
        n.registerObserver(new AppointmentObserver() {
            public void onAppointmentChanged(AppointmentEvent e) { count[0]++; }
            public String getObserverName() { return "counting"; }
        });
        n.changeStatus(Appointment.Status.IN_PROGRESS);
        assertEquals("Observer: notified", 1, count[0]);
        n.changeStatus(Appointment.Status.IN_PROGRESS);
        assertEquals("Observer: no duplicate", 1, count[0]);
    }

    private static void testCommand() {
        AppointmentRepository repo = new AppointmentRepository();
        Patient p = new Patient(1, "p", 30, "M");
        Doctor d = new Doctor(2, "d", "pw", "Gen");
        Appointment a = new Appointment(p, d);
        CommandInvoker inv = new CommandInvoker();
        inv.execute(new BookAppointmentCommand(a, repo));
        assertEquals("Command: booked", 1, repo.findAll().size());
        inv.undoLast();
        assertEquals("Command: undo book", 0, repo.findAll().size());
    }

    private static void testAdapter() {
        PaymentProcessor pp = new LegacyPaymentAdapter(new LegacyPaymentGateway());
        assertEquals("Adapter: payment", true, pp.processPayment(1, 10.0));
    }

    private static void testSingleton() {
        HospitalConfig a = HospitalConfig.getInstance();
        HospitalConfig b = HospitalConfig.getInstance();
        assertEquals("Singleton: same instance", true, a == b);
    }

    private static double round2(double v) { return Math.round(v * 100.0) / 100.0; }

    private static void assertEquals(String name, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name + " expected=" + expected + " actual=" + actual);
            failed++;
        }
    }

    private static void assertEquals(String name, double expected, double actual) {
        if (Math.abs(expected - actual) < 0.01) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name + " expected=" + expected + " actual=" + actual);
            failed++;
        }
    }
}