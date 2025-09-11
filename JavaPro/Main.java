import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static Admin admin;
    private static Doctor doctor;
    private static Receptionist receptionist;
    private static Pharmacist pharmacist;
    private static FinancialStaff financialStaff;
    private static Patient patient1;
    private static Medicine med1;
    private static Department cardiology;
    private static boolean isLoggedIn = false;
    private static User currentUser = null;

    public static void main(String[] args) {
        initializeSystem();
        showMainMenu();
    }

    private static void initializeSystem() {
        System.out.println("=== Hospital Management System ===");
        System.out.println("Initializing system...\n");

        // إنشاء المستخدمين
        admin = new Admin(1, "AdminUser");
        admin.setUsername("AdminUser");
        admin.setPassword("1234");
        admin.setRole("Admin");

        doctor = new Doctor(2, "Dr. Ali", "Cardiology");
        doctor.setUsername("Dr. Ali");
        doctor.setPassword("1234");
        doctor.setRole("Doctor");

        receptionist = new Receptionist(3, "Sara");
        receptionist.setUsername("Sara");
        receptionist.setPassword("1234");
        receptionist.setRole("Receptionist");

        pharmacist = new Pharmacist(4, "Omar");
        pharmacist.setUsername("Omar");
        pharmacist.setPassword("1234");
        pharmacist.setRole("Pharmacist");

        financialStaff = new FinancialStaff(5, "Lina");
        financialStaff.setUsername("Lina");
        financialStaff.setPassword("1234");
        financialStaff.setRole("FinancialStaff");

        // إنشاء بيانات أساسية
        patient1 = new Patient(100, "Khaled", 30, "Male");
        patient1.addPatient(patient1);

        med1 = new Medicine(200, "Panadol", 5.0f, 50);
        pharmacist.addMedicine(med1);

        cardiology = new Department(1, "Cardiology");
        cardiology.addDepartment(cardiology);
        cardiology.addDoctor(doctor);

        System.out.println("System initialized successfully!\n");
    }

    private static void showMainMenu() {
        while (true) {
            if (!isLoggedIn) {
                showLoginMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("=== Login Menu ===");
        System.out.println("1. Login");
        System.out.println("2. Exit");
        System.out.print("Choose option: ");

        int choice = input.nextInt();
        input.nextLine(); // تنظيف buffer

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                System.out.println("Thank you for using Hospital Management System!");
                System.exit(0);
            default:
                System.out.println("Invalid option! Please try again.\n");
        }
    }

    private static void login() {
        System.out.println("\n=== User Login ===");
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine(); // تنظيف buffer

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Role (Admin/Doctor/Receptionist/Pharmacist/FinancialStaff): ");
        String role = input.nextLine();


        // محاولة تسجيل الدخول
        if (admin.login(id, username, password, role)) {
            currentUser = admin;
            isLoggedIn = true;
            System.out.println("Welcome, Admin " + admin.getUsername() + "!\n");
        } else if (doctor.login(id, username, password, role)) {
            currentUser = doctor;
            isLoggedIn = true;
            System.out.println("Welcome, Doctor " + doctor.getUsername() + "!\n");
        } else if (receptionist.login(id, username, password, role)) {
            currentUser = receptionist;
            isLoggedIn = true;
            System.out.println("Welcome, Receptionist " + receptionist.getUsername() + "!\n");
        } else if (pharmacist.login(id, username, password, role)) {
            currentUser = pharmacist;
            isLoggedIn = true;
            System.out.println("Welcome, Pharmacist " + pharmacist.getUsername() + "!\n");
        } else if (financialStaff.login(id, username, password, role)) {
            currentUser = financialStaff;
            isLoggedIn = true;
            System.out.println("Welcome, Financial Staff " + financialStaff.getUsername() + "!\n");
        } else {
            System.out.println("Invalid login credentials! Please try again.\n");
        }
    }

    private static void showUserMenu() {
        if (currentUser == null)
            return;

        String userRole = currentUser.getRole();
        System.out.println("=== " + userRole + " Menu ===");

        switch (userRole) {
            case "ADMIN":
                showAdminMenu();
                break;
            case "DOCTOR":
                showDoctorMenu();
                break;
            case "RECEPTIONIST":
                showReceptionistMenu();
                break;
            case "PHARMACIST":
                showPharmacistMenu();
                break;
            case "FINANCIALSTAFF":
                showFinancialStaffMenu();
                break;
        }
    }

    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. Add User");
            System.out.println("2. Remove User");
            System.out.println("3. Edit User");
            System.out.println("4. Show All Users");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // تنظيف buffer

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    removeUser();
                    break;
                case 3:
                    editUser();
                    break;
                case 4:
                    admin.showUsers();
                    break;
                case 5:
                    logout();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void showDoctorMenu() {
        while (true) {
            System.out.println("\n=== Doctor Menu ===");
            System.out.println("1. View My Patients");
            System.out.println("2. Add Patient to My List");
            System.out.println("3. Remove Patient from My List");
            System.out.println("4. Set Availability");
            System.out.println("5. View All Doctors");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // تنظيف buffer

            switch (choice) {
                case 1:
                    doctor.viewPatients();
                    break;
                case 2:
                    addPatientToDoctor();
                    break;
                case 3:
                    removePatientFromDoctor();
                    break;
                case 4:
                    setDoctorAvailability();
                    break;
                case 5:
                    Doctor.viewDoctors();
                    break;
                case 6:
                    logout();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void showReceptionistMenu() {
        while (true) {
            System.out.println("\n=== Receptionist Menu ===");
            System.out.println("1. Check Patient");
            System.out.println("2. Register New Patient");
            System.out.println("3. View All Patients");
            System.out.println("4. Logout");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // تنظيف buffer

            switch (choice) {
                case 1:
                    receptionist.check(patient1);
                    break;
                case 2:
                    registerNewPatient();
                    break;
                case 3:
                    Patient.patientList.forEach(System.out::println);
                    break;
                case 4:
                    logout();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void showPharmacistMenu() {
        while (true) {
            System.out.println("\n=== Pharmacist Menu ===");
            System.out.println("1. Add Medicine");
            System.out.println("2. Search Medicine by ID");
            System.out.println("3. Search Medicine by Name");
            System.out.println("4. Update Medicine");
            System.out.println("5. View All Medicines");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // تنظيف buffer

            switch (choice) {
                case 1:
                    addNewMedicine();
                    break;
                case 2:
                    searchMedicineById();
                    break;
                case 3:
                    searchMedicineByName();
                    break;
                case 4:
                    updateMedicine();
                    break;
                case 5:
                    pharmacist.viewMedicines();
                    break;
                case 6:
                    logout();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private static void showFinancialStaffMenu() {
        while (true) {
            System.out.println("\n=== Financial Staff Menu ===");
            System.out.println("1. Generate Bill");
            System.out.println("2. View All Bills");
            System.out.println("3. View Patient Bills by ID");
            System.out.println("4. View Patient Bills by Name");
            System.out.println("5. Clear All Records");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // تنظيف buffer

            switch (choice) {
                case 1:
                    generateBill();
                    break;
                case 2:
                    financialStaff.viewAccountingRecord();
                    break;
                case 3:
                    viewPatientBillsById();
                    break;
                case 4:
                    viewPatientBillsByName();
                    break;
                case 5:
                    financialStaff.clearList();
                    break;
                case 6:
                    logout();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    // Admin methods
    private static void addUser() {
        System.out.println("\n=== Add New User ===");
        System.out.print("Enter user ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter role: ");
        String role = input.nextLine();

        User newUser = new User(id, username, password, role);
        admin.addUser(newUser);
    }

    private static void removeUser() {
        System.out.println("\n=== Remove User ===");
        System.out.print("Enter user ID to remove: ");
        int id = input.nextInt();
        input.nextLine();

        for (User user : Admin.getUserList()) {
            if (user.getId() == id) {
                admin.delUser(user);
                return;
            }
        }
        System.out.println("User not found!");
    }

    private static void editUser() {
        System.out.println("\n=== Edit User ===");
        System.out.print("Enter user ID to edit: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter new username: ");
        String username = input.nextLine();

        System.out.print("Enter new password: ");
        String password = input.nextLine();

        System.out.print("Enter new role: ");
        String role = input.nextLine();

        for (User user : Admin.getUserList()) {
            if (user.getId() == id) {
                admin.editUser(user, id, username, password, role);
                return;
            }
        }
        System.out.println("User not found!");
    }

    // Doctor methods
    private static void addPatientToDoctor() {
        System.out.println("\n=== Add Patient to Doctor ===");
        System.out.print("Enter patient ID: ");
        int patientId = input.nextInt();
        input.nextLine();

        Patient patient = Patient.patientList.stream()
                .filter(p -> p.getId() == patientId)
                .findFirst()
                .orElse(null);

        if (patient != null) {
            doctor.addPatientToDoc(patient);
        } else {
            System.out.println("Patient not found!");
        }
    }

    private static void removePatientFromDoctor() {
        System.out.println("\n=== Remove Patient from Doctor ===");
        System.out.print("Enter patient ID: ");
        int patientId = input.nextInt();
        input.nextLine();

        Patient patient = doctor.patientsListToDoc.stream()
                .filter(p -> p.getId() == patientId)
                .findFirst()
                .orElse(null);

        if (patient != null) {
            doctor.removePatientFromDoc(patient);
        } else {
            System.out.println("Patient not found in doctor's list!");
        }
    }

    private static void setDoctorAvailability() {
        System.out.println("\n=== Set Doctor Availability ===");
        System.out.println("1. Set Available");
        System.out.println("2. Set Unavailable");
        System.out.print("Choose option: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            doctor.setAvailable();
        } else if (choice == 2) {
            doctor.setCallDoctor();
        } else {
            System.out.println("Invalid option!");
        }
    }

    // Receptionist methods
    private static void registerNewPatient() {
        System.out.println("\n=== Register New Patient ===");
        System.out.print("Enter patient ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter patient name: ");
        String name = input.nextLine();

        System.out.print("Enter patient age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter patient gender: ");
        String gender = input.nextLine();

        Patient newPatient = new Patient(id, name, age, gender);
        newPatient.addPatient(newPatient);
        System.out.println("Patient registered successfully!");
    }

    // Pharmacist methods
    private static void addNewMedicine() {
        System.out.println("\n=== Add New Medicine ===");
        System.out.print("Enter medicine ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter medicine name: ");
        String name = input.nextLine();

        System.out.print("Enter medicine price: ");
        float price = input.nextFloat();

        System.out.print("Enter medicine quantity: ");
        int quantity = input.nextInt();
        input.nextLine();

        Medicine newMedicine = new Medicine(id, name, price, quantity);
        pharmacist.addMedicine(newMedicine);
    }

    private static void searchMedicineById() {
        System.out.println("\n=== Search Medicine by ID ===");
        System.out.print("Enter medicine ID: ");
        int id = input.nextInt();
        input.nextLine();

        Medicine medicine = pharmacist.searchMed(id);
        if (medicine != null) {
            System.out.println(medicine);
        } else {
            System.out.println("Medicine not found!");
        }
    }

    private static void searchMedicineByName() {
        System.out.println("\n=== Search Medicine by Name ===");
        System.out.print("Enter medicine name: ");
        String name = input.nextLine();

        Medicine medicine = pharmacist.searchMed(name);
        if (medicine != null) {
            System.out.println(medicine);
        } else {
            System.out.println("Medicine not found!");
        }
    }

    private static void updateMedicine() {
        System.out.println("\n=== Update Medicine ===");
        System.out.print("Enter medicine ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter new price: ");
        float newPrice = input.nextFloat();

        System.out.print("Enter new quantity: ");
        int newQuantity = input.nextInt();
        input.nextLine();

        pharmacist.updateMedicine(id, newPrice, newQuantity);
    }

    // Financial Staff methods
    private static void generateBill() {
        System.out.println("\n=== Generate Bill ===");
        System.out.print("Enter patient ID: ");
        int patientId = input.nextInt();

        System.out.print("Enter medicine ID: ");
        int medicineId = input.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        input.nextLine();

        financialStaff.check(patientId, medicineId, quantity);
    }

    private static void viewPatientBillsById() {
        System.out.println("\n=== View Patient Bills by ID ===");
        System.out.print("Enter patient ID: ");
        int patientId = input.nextInt();
        input.nextLine();

        financialStaff.viewPatientBill(patientId);
    }

    private static void viewPatientBillsByName() {
        System.out.println("\n=== View Patient Bills by Name ===");
        System.out.print("Enter patient name: ");
        String patientName = input.nextLine();

        financialStaff.viewPatientBill(patientName);
    }

    private static void logout() {
        if (currentUser != null) {
            currentUser.logout();
        }
        currentUser = null;
        isLoggedIn = false;
        System.out.println("Logged out successfully!\n");
    }
}
