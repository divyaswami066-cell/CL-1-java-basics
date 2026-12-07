
class EmployeeAccount {
    private int employeeId;
    private String username;
    private String password;
    private String accessLevel;

    // Parameterized constructor
    EmployeeAccount(int employeeId, String username,
                    String password, String accessLevel) {
        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    // Update password after verifying old password
    void updatePassword(String oldPassword, String newPassword) {
        if (password.equals(oldPassword)) {
            if (newPassword != null && !newPassword.isEmpty()) {
                password = newPassword;
                System.out.println("Password updated successfully");
            } else {
                System.out.println("New password cannot be empty");
            }
        } else {
            System.out.println("Incorrect old password");
        }
    }

    // Display employee details without password
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("Password: ********");
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        // Create employee objects
        EmployeeAccount e1 =
                new EmployeeAccount(101, "divya", "abc123", "Admin");

        EmployeeAccount e2 =
                new EmployeeAccount(102, "priya", "xyz456", "User");

        // Display employee details
        e1.displayDetails();
        e2.displayDetails();

        // Update password with correct old password
        e1.updatePassword("abc123", "newpass123");

        // Try updating with incorrect old password
        e2.updatePassword("wrongpass", "newpass456");

        // Display details again
        e1.displayDetails();
        e2.displayDetails();
    }
}
