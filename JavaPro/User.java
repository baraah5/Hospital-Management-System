import java.util.Scanner;

public class User {

    protected int id;
    protected String username;
    protected String password;
    protected String role;
    private static Scanner input = new Scanner(System.in);

    public User(int id) {
        this.id = id;
    }

    public User(int id, String username) {
        this.id = id;
        this.username = username;
    }

    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username.toLowerCase();
        this.password = password;
        // this.role = role.toLowerCase();
        while(!role.equals("admin") && !role.equals("doctor") && !role.equals("receptionist") && !role.equals("pharmacist") && !role.equals("financialstaff")){
            System.out.print("Enter Role (Admin/Doctor/Receptionist/Pharmacist/FinancialStaff): ");
            role = input.nextLine();
            role = role.toLowerCase();
        }
        this.role = role.toLowerCase();
    }


    public boolean authenticate(String inputUsername, String inputPassword) {
        return username != null && username.equals(inputUsername.toLowerCase()) && password != null
                && password.equals(inputPassword);
    }

    public boolean login(int inputId, String inputUsername, String inputPassword, String inputRole) {
        return this.id == inputId && this.username != null && this.username.equals(inputUsername.toLowerCase())
                && this.password != null && this.password.equals(inputPassword) && this.role != null
                && this.role.equalsIgnoreCase(inputRole.toLowerCase());

    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username.toUpperCase();
    }

    public void setUsername(String username) {
        this.username = username.toLowerCase();

    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role.toUpperCase();
    }

    public void setRole(String role) {
        this.role = role.toLowerCase();
    }

    public void logout() {
        System.out.println("Logged Out .");
    }

    public String viewUsers() {
        return "ID: " + id + ", Username: " + username.toUpperCase() + ", Role: " + role.toUpperCase();
    }

    @Override
    public String toString() {
        return "User [ID=" + id + ", Username=" + username.toUpperCase() + ", Role=" + role.toUpperCase() + "]";
    }

}
