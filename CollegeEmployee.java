
class Employee {
    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int teachingHours;

    TeachingStaff(int employeeId, String name, String department,
                  String subject, int teachingHours) {
        super(employeeId, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    double calculateSalary() {
        return teachingHours * 500;
    }

    void displayDetails() {
        System.out.println("\n--- Teaching Staff Details ---");
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {
    String jobRole;
    int workingHours;

    NonTeachingStaff(int employeeId, String name, String department,
                     String jobRole, int workingHours) {
        super(employeeId, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    double calculateSalary() {
        return workingHours * 300;
    }

    void displayDetails() {
        System.out.println("\n--- Non-Teaching Staff Details ---");
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

public class CollegeEmployee {
    public static void main(String[] args) {
        TeachingStaff t1 = new TeachingStaff(
            101, "Ravi", "CSE", "Java", 20
        );

        NonTeachingStaff n1 = new NonTeachingStaff(
            201, "Sita", "Administration", "Clerk", 20
        );

        t1.displayDetails();
        n1.displayDetails();
    }
}
