abstract class LeaveManagement {
    String employeeName;
    int leaveTaken;

    LeaveManagement(String employeeName, int leaveTaken) {
        this.employeeName = employeeName;
        this.leaveTaken = leaveTaken;
    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Taken: " + leaveTaken + " days");
        System.out.println("Remaining Leave: " + calculateLeaveBalance() + " days");
    }
}

class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(String employeeName, int leaveTaken) {
        super(employeeName, leaveTaken);
    }

    int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }
}

class ContractEmployee extends LeaveManagement {

    ContractEmployee(String employeeName, int leaveTaken) {
        super(employeeName, leaveTaken);
    }

    int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }
}

public class LeaveManagementApp {
    public static void main(String[] args) {

        LeaveManagement employee1 = new PermanentEmployee("Divya", 5);
        LeaveManagement employee2 = new ContractEmployee("Ravi", 3);

        System.out.println("--- Permanent Employee ---");
        employee1.displayLeaveDetails();

        System.out.println("\n--- Contract Employee ---");
        employee2.displayLeaveDetails();
    }
}