import java.util.ArrayList;
import java.util.List;

public class Department {

    int id;
    String name;
    public static List<Doctor> doctorList = new ArrayList<>();
    public static List<Department> depList = new ArrayList<>();

    public Department(String name) {
        this.name = name.toLowerCase();
    }

    public Department(int id, String name) {
        this.id = id;
        this.name = name.toLowerCase();
    }

    public void addDoctor(Doctor doctor) {
        if (!doctorList.contains(doctor)) {
            doctorList.add(doctor);
            System.out.println("Added..\n");
        } else {
            System.out.println("The doctor Already exists \n");
        }
    }

    public void addDepartment(Department department) {
        if (!depList.contains(department)) {
            depList.add(department);
            System.out.println("Added..\n");
        } else {
            System.out.println("The department Already exists \n");
        }
    }

    public void removeDoctor(Doctor doctor) {
        if (doctorList.contains(doctor)) {
            doctorList.remove(doctor);
            System.out.println("Removed.\n");
        } else {
            System.out.println("Doctor not found\n");
        }
    }

    public void removeDepartment(Department department) {
        if (depList.contains(department)) {
            depList.remove(department);
            System.out.println("Removed.\n");
        } else {
            System.out.println("Doctor not found\n");
        }
    }

    public List<Doctor> getDoctors() {
        return doctorList;
    }

    public void showDoctors() {
        if (doctorList.isEmpty()) {
            System.out.println("No doctors in this department.");
            return;
        }

        for (Doctor d : doctorList) {
            System.out.println(d.toString());
        }
    }

    public boolean check(int id) {
        for (Doctor doc : doctorList) {
            if (doc.getId() == id && doc.getAvailable()) {
                return true;

            }

        }
        return false;
    }

    public void setID(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name.toLowerCase();
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name.toUpperCase();
    }

    @Override
    public String toString() {
        return "Department [ID=" + id + ", Name=" + name.toUpperCase() + ", Doctors Count=" + doctorList.size() + "]";
    }
}
