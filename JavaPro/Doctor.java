import java.util.ArrayList;
import java.util.List;

public class Doctor extends User {

    String specialty;
    boolean available;
    public List<Patient> patientsListToDoc = new ArrayList<>();

    public Doctor(int id) {
        super(id);
        this.specialty = "general";
        this.available = true;

    }

    public Doctor(int id, String name, String specialty) {
        super(id, name);
        this.specialty = specialty;
        this.available = true;

    }

    public void addPatientToDoc(Patient patient) {
        if (!patientsListToDoc.contains(patient)) {
            patientsListToDoc.add(patient);
            System.out.println("Added..\n");
        } else {
            System.out.println("The patient already found\n");
        }
    }

    public void removePatientFromDoc(Patient patient) {
        if (patientsListToDoc.contains(patient)) {
            patientsListToDoc.remove(patient);
            System.out.println("Removed..\n");
        } else {
            System.out.println("Patient not found\n");
        }
    }

    public void setCallDoctor() {
        if (this.available) {
            this.available = false;
        } else {
            System.out.println("The doctor isn't available");
        }
    }

    public void setAvailable() {
        if (!this.available) {
            this.available = true;
        } else {
            System.out.println("The doctor's already available");
        }
    }

    public void viewPatients() {
        if (patientsListToDoc.isEmpty()) {
            System.out.println("No patients assigned to this doctor.");
            return;
        }

        for (Patient p : patientsListToDoc) {
            System.out.println(p);
        }
    }

    public boolean getAvailable() {
        return available;
    }

    public static void addDoctor(Doctor doctor) {
        if (!Department.doctorList.contains(doctor)) {
            Department.doctorList.add(doctor);
            System.out.println("Added..\n");
        } else {
            System.out.println("Doctor already exists.");
        }
    }

    public static void viewDoctors() {
        if (Department.doctorList.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        for (Doctor doc : Department.doctorList) {
            System.out.println(doc);
        }

    }

    public static Doctor selectDoctor(int id) {
        for (Doctor doc : Department.doctorList) {
            if (doc.getId() == id) {
                return doc;

            }
        }

        return null;
    }

    public static Doctor selectDoctor(String name) {
        for (Doctor doc : Department.doctorList) {
            if (doc.getName().equals(name.toLowerCase())) {
                return doc;

            }
        }

        return null;
    }

    public String viewDoctorInfo() {
        return "Doctor [ID=" + getId() + ", Name=" + getUsername() + ", Specialty=" + specialty + ", Available="
                + available + "]";
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.username = name.toLowerCase();
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return username.toUpperCase();
    }

    @Override
    public String toString() {
        return "Doctor [ID=" + getId() + ", Name=" + getUsername() + ", Specialty=" + specialty + ", Available="
                + available + "]";
    }

}
