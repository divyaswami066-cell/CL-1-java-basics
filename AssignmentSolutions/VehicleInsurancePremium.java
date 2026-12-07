import java.util.Scanner;

public class VehicleInsurancePremium {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Vehicle type (1-bike, 2-car): ");
        int type = input.nextInt();
        System.out.print("Vehicle age in years: ");
        int age = input.nextInt();
        System.out.print("Engine capacity in cc: ");
        int capacity = input.nextInt();

        // Assumptions: bike base Rs. 1,500; car base Rs. 5,000.
        // Add Rs. 500 for a bike over 150 cc or Rs. 1,000 for a car over 1,500 cc.
        // Vehicles older than 10 years add 20%; those under 5 years get 10% off.
        if (age < 0 || capacity <= 0 || (type != 1 && type != 2)) {
            System.out.println("Invalid input.");
        } else {
            double premium;
            if (type == 1) {
                premium = 1500;
                if (capacity > 150) {
                    premium += 500;
                }
            } else {
                premium = 5000;
                if (capacity > 1500) {
                    premium += 1000;
                }
            }

            if (age > 10) {
                premium *= 1.20;
            } else if (age < 5) {
                premium *= 0.90;
            }
            System.out.println("Estimated insurance premium = Rs. " + premium);
        }
        input.close();
    }
}
