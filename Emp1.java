
class Emp1 {
    int employeeId;
    String name;
    double basicSalary;
    String department;

    Emp1(int id, String n, double salary, String dept) {
        employeeId = id;
        name = n;
        basicSalary = salary;
        department = dept;
    }

    double calculateHRA() {
        return basicSalary * 0.20;
    }

    double calculateDA() {
        return basicSalary * 0.10;
    }

    double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    double calculateDeductions() {
        return calculateGrossSalary() * 0.05;
    }

    double calculateNetSalary() {
        return calculateGrossSalary() - calculateDeductions();
    }

    void displaySalaryReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: Rs. " + basicSalary);
        System.out.println("HRA: Rs. " + calculateHRA());
        System.out.println("DA: Rs. " + calculateDA());
        System.out.println("Gross Salary: Rs. " + calculateGrossSalary());
        System.out.println("Deductions: Rs. " + calculateDeductions());
        System.out.println("Net Salary: Rs. " + calculateNetSalary());
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        Emp1 e1 = new Emp1(101, "Divya", 30000, "CSE");
        Emp1 e2 = new Emp1(102, "Priya", 40000, "HR");

        e1.displaySalaryReport();
        e2.displaySalaryReport();
    }
}
