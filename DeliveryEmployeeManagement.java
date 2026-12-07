
class DeliveryEmployee {
    int employeeId;
    String name;
    double baseSalary;

    // Parent class constructor
    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displaySalaryReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: Rs." + baseSalary);
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {
    double allowance;

    FullTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, double allowance) {
        super(employeeId, name, baseSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\n--- Full-Time Employee Salary Report ---");
        super.displaySalaryReport();
        System.out.println("Fixed Allowance: Rs." + allowance);
        System.out.println("Total Salary: Rs." + calculateSalary());
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {
    int deliveriesCompleted;
    double paymentPerDelivery;

    PartTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, int deliveriesCompleted,
                             double paymentPerDelivery) {
        super(employeeId, name, baseSalary);
        this.deliveriesCompleted = deliveriesCompleted;
        this.paymentPerDelivery = paymentPerDelivery;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (deliveriesCompleted * paymentPerDelivery);
    }

    @Override
    void displaySalaryReport() {
        System.out.println("\n--- Part-Time Employee Salary Report ---");
        super.displaySalaryReport();
        System.out.println("Deliveries Completed: " + deliveriesCompleted);
        System.out.println("Payment Per Delivery: Rs." + paymentPerDelivery);
        System.out.println("Delivery Earnings: Rs."
                + (deliveriesCompleted * paymentPerDelivery));
        System.out.println("Total Salary: Rs." + calculateSalary());
    }
}

public class DeliveryEmployeeManagement {
    public static void main(String[] args) {
        FullTimeDeliveryEmployee f1 =
            new FullTimeDeliveryEmployee(101, "Ravi", 15000, 3000);

        PartTimeDeliveryEmployee p1 =
            new PartTimeDeliveryEmployee(102, "Sita", 5000, 100, 40);

        f1.displaySalaryReport();
        p1.displaySalaryReport();
    }
}
