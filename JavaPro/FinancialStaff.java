import java.util.ArrayList;
import java.util.List;

public class FinancialStaff extends User {

    public static List<Bill> accountingRecord = new ArrayList<>();

    public FinancialStaff(int id, String name) {
        super(id, name);
    }

    public void check(int patientId, int medicineId, int amount) {

        Patient patient = null;
        Medicine medicine = null;

        for (Patient pat : Patient.patientList) {
            if (pat.getId() == patientId) {
                patient = pat;
                break;

            }
        }

        for (Medicine me : Medicine.medicinesList) {
            if (me.getId() == medicineId) {
                medicine = me;
                break;
            }
        }

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        if (medicine == null) {
            System.out.println("Medicine not found.");
            return;
        }
        if (medicine.getQuantity() < amount) {
            System.out.println("Not enough quantity available.");
            return;
        }

        float total = medicine.getPrice() * amount;
        medicine.setQuantity(medicine.getQuantity() - amount);

        Bill bill = new Bill(patientId, patient.getName(), medicine.getName(), amount, total);
        accountingRecord.add(bill);
        System.out.println("Bill generated successfully: " + bill);

    }

    public void viewAccountingRecord() {
        if (accountingRecord.isEmpty()) {
            System.out.println("No financial records.");
            return;
        }

        for (Bill bill : accountingRecord) {
            System.out.println(bill);
        }
    }

    public void viewPatientBill(int id) {
        boolean bol = true;
        for (Bill bill : accountingRecord) {
            if (bill.getPatientId() == id) {
                System.out.println(bill);
                bol = false;
            }
        }

        if (bol) {
            System.out.println("No bills found for this patient.");
        }
    }

    public void viewPatientBill(String name) {
        boolean bol = true;
        for (Bill bill : accountingRecord) {
            if (bill.getPatientName().equals(name.toLowerCase())) {
                System.out.println(bill);
                bol = false;
            }
        }

        if (bol) {
            System.out.println("No bills found for this patient.");
        }
    }

    public void clearList() {
        accountingRecord.clear();
        System.out.println("Accounting records cleared.");
    }

    public void setID(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.username = name.toLowerCase();
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return username.toUpperCase();
    }

    @Override
    public String toString() {
        return "FinancialStaff [ID=" + id + ", Name=" + username.toUpperCase() + ", Role=" + role.toUpperCase() + "]";
    }

}
