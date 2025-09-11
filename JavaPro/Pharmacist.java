//import java.util.ArrayList;
//import java.util.List;

public class Pharmacist extends User {

    public Pharmacist(int id, String name) {
        super(id, name);
    }

    public void addMedicine(Medicine medicine) {
        if (!Medicine.medicinesList.contains(medicine)) {
            Medicine.medicinesList.add(medicine);
            System.out.println("Added..\n");
        } else {
            System.out.println("The medication already exists\n");
        }
    }

    public Medicine searchMed(int id) {
        for (Medicine med : Medicine.medicinesList) {
            if (med.getId() == id) {
                return med;
            }
        }
        return null;

    }

    public Medicine searchMed(String name) {
        for (Medicine med : Medicine.medicinesList) {
            if (med.getName().equals(name)) {
                return med;
            }
        }
        return null;

    }

    public void updateMedicine(int id, float newPrice, int newQuantity) {
        Medicine med = searchMed(id);
        if (med != null) {
            med.setPrice(newPrice);
            med.setQuantity(newQuantity);
            System.out.println("Medicine updated successfully.");
        } else {
            System.out.println("Medicine not found.\n");
        }

    }

    public void viewMedicines() {
        if (Medicine.medicinesList.isEmpty()) {
            System.out.println("No medicines in stock.\n");
            return;
        }
        for (Medicine m : Medicine.medicinesList) {
            System.out.println(m.toString());
        }

    }

    @Override
    public String toString() {
        return "Pharmacist [ID=" + id + ", Name=" + username.toUpperCase() + ", Role=" + role.toUpperCase() + "]";
    }

}
