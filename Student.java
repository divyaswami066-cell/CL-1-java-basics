
class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;

    // Constructor
    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    // Calculate total marks
    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    // Calculate percentage
    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    // Check pass or fail
    String checkResult() {
        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    // Display student details
    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Total Marks: " + calculateTotal() + "/300");
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Result: " + checkResult());
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        // Create multiple student objects
        Student s1 = new Student(101, "Divya", "CSE-DS", 85, 90, 80);
        Student s2 = new Student(102, "Priya", "CSE", 70, 30, 65);
        Student s3 = new Student(103, "Rahul", "ECE", 60, 55, 75);

        // Display student results
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
