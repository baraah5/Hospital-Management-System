import java.util.Scanner;

public class Receptionist extends User {

    Scanner input = new Scanner(System.in);

    public Receptionist(int id, String name) {
        super(id, name);
    }

    public void check(Patient patient) {
        if (Patient.patientList.contains(patient)) {

            Department dept = chooseDepartment();
            if (assignDoctorToPatient(patient, dept)) {
                System.out.println("Patient assigned successfully.\n");

            }
        } else {
            System.out.println("Patient not registered\n");
            System.out.println("Registering patient now...\n");
            registerPatient(patient);
        }

    }

    public Department chooseDepartment() {

        System.out.println("Enter department name: ");
        String deptName = input.nextLine();
        for (Department dept : Department.depList) {
            if (dept.getName().equalsIgnoreCase(deptName)) {
                return dept;
            }
        }
        return null;
    }

    public boolean assignDoctorToPatient(Patient patient, Department department) {

        for (Doctor doc : department.getDoctors()) {
            if (doc.getAvailable()) {
                doc.addPatientToDoc(patient);
                return true;
            }
        }
        return false;

    }

    public void registerPatient(Patient patient) {
        patient.addPatient(patient);
        System.out.println("Patient registered: " + patient.getName());
    }

    @Override
    public String toString() {
        return "Receptionist [ID=" + id + ", Name=" + username.toUpperCase() + ", Role=" + role.toUpperCase() + "]";
    }

}
