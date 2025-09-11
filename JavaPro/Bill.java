
public class Bill {

    private int patientId;
    private String patientName;
    private String medicineName;
    private int quantity;
    private float total;

    public Bill(int patientId, String patientName, String medicineName, int quantity, float total) {
        this.patientId = patientId;
        this.patientName = patientName.toLowerCase();
        this.medicineName = medicineName.toLowerCase();
        this.quantity = quantity;
        this.total = total;
    }

    public String viewBillInfo() {
        return "Bill : Patient: " + patientName.toUpperCase() + " | Medicine: " + medicineName.toUpperCase()
                + " | Quantity: " + quantity + " | Total: $" + total;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName.toUpperCase();
    }

    public String getMedicineName() {
        return medicineName.toUpperCase();
    }

    public int getQuantity() {
        return quantity;
    }

    public float getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Bill [Patient: " + patientName.toUpperCase() + " | Medicine: " + medicineName.toUpperCase()
                + " | Quantity: " + quantity + " | Total: $" + total + "]";
    }

}
