import java.util.*;

public class Admin extends User {

    public static List<User> userList = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public Admin(int id, String name) {
        super(id, name);
    }

    public void addUser(User user) {
        if (!userList.contains(user)) {
            userList.add(user);
            System.out.println("Added..\n");
        } else {
            System.out.println("The user already found\n");
        }
    }

    public void delUser(User user) {
        if (userList.contains(user)) {
            userList.remove(user);
            System.out.println("Removed..\n");
        } else {
            System.out.println("User not found\n");
        }
    }

    public void editUser(User user, int id, String username, String password, String role) {
        user.setId(id);
        user.setUsername(username.toLowerCase());
        user.setPassword(password);
        // user.setRole(role.toLowerCase());
        while(!role.equals("admin") && !role.equals("doctor") && !role.equals("receptionist") && !role.equals("pharmacist") && !role.equals("financialstaff")){
            System.out.print("Enter Role (Admin/Doctor/Receptionist/Pharmacist/FinancialStaff): ");
            role = input.nextLine();
            role = role.toLowerCase();
        }
        user.role = role.toLowerCase();
        System.out.println("User updated successfully.");
    }

    public void showUsers() {
        if (userList.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        for (User use : userList) {
            System.out.println(use.toString());
        }
    }

    public static List<User> getUserList() {
        return userList;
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

    public String viewUserInfo() {
        return "Admin : ID=" + getId() + ", Name=" + getName() + "\n";
    }

    @Override
    public String toString() {
        return "Admin [ID=" + id + ", Name=" + username.toUpperCase() + ", Role=" + role.toUpperCase() + "]";
    }

}
