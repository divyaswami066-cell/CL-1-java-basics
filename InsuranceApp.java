abstract class Insurance {
    private String name;
    private double amount;

    Insurance(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    public String getName() { return name; }
    public double getAmount() { return amount; }

    abstract double calculatePremium();

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Insurance Amount: Rs." + amount);
        System.out.println("Premium: Rs." + calculatePremium());
        System.out.println();
    }
}

class CarInsurance extends Insurance {
    CarInsurance(String n, double a) { super(n, a); }

    double calculatePremium() {
        return getAmount() * 0.05;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String n, double a) { super(n, a); }

    double calculatePremium() {
        return getAmount() * 0.03;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String n, double a) { super(n, a); }

    double calculatePremium() {
        return getAmount() * 0.02;
    }
}

public class InsuranceApp {
    public static void main(String[] args) {
        Insurance i;

        i = new CarInsurance("Divya", 500000);
        System.out.println("--- Car Insurance ---");
        i.display();

        i = new BikeInsurance("Ravi", 100000);
        System.out.println("--- Bike Insurance ---");
        i.display();

        i = new HealthInsurance("Priya", 300000);
        System.out.println("--- Health Insurance ---");
        i.display();
    }
}