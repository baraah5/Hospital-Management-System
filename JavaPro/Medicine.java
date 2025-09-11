import java.util.ArrayList;
import java.util.List;

public class Medicine {

    int id;
    String name;
    float price;
    int quantity;
    public static List<Medicine> medicinesList = new ArrayList<>();

    public Medicine(int id, String name, float price, int quantity) {
        this.id = id;
        this.name = name.toLowerCase();
        this.price = price;
        this.quantity = quantity;

    }

    public void addMedicine(Medicine medicine) {
        if (searchMedicine(medicine
                .getId()) == null) {
            medicinesList.add(medicine);
            System.out.println("Added..\n");
        } else {
            System.out.println("The medication already exists");
        }
    }

    public void reduceQuantity(int amount) {
        if (this.quantity >= amount) {
            this.quantity -= amount;
        } else {
            System.out.println("The quantity isn't enough");
        }
    }

    public void updateMedicine(int id, String name, float price, int quantity) {

        boolean bol = true;
        for (Medicine med : medicinesList) {
            if (med.getId() == id) {

                med.setName(name);
                med.setPrice(price);
                med.setQuantity(quantity);
                bol = false;
                System.out.println("Medicine updated successfully.");

            }
        }

        if (bol) {
            System.out.println("Wrong ID");
        }

    }

    public Medicine searchMedicine(int id) {
        for (Medicine med : medicinesList) {
            if (med.getId() == id) {
                return med;

            }
        }
        return null;
    }

    public Medicine searchMedicine(String name) {
        for (Medicine med : medicinesList) {
            if (med.getName().equals(name.toLowerCase())) {
                return med;

            }
        }
        return null;
    }

    public void viewMedicines() {
        if (medicinesList.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }

        for (Medicine m : medicinesList) {
            System.out.println(m);
        }
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name.toLowerCase();
    }

    public String getName() {
        return name.toUpperCase();
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getPrice() {
        return price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public String printList() {
        return "Medicine ID: " + id + ", Name: " + name.toUpperCase() + ", Price: " + price + ", Quantity: " + quantity;
    }

    @Override
    public String toString() {
        return "Medicine [ID=" + id + ", Name=" + name.toUpperCase() + ", Price=" + price + ", Quantity=" + quantity
                + "]";
    }

}
