import java.util.Scanner;

public class OnlineDeliveryCharge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Order amount in rupees: ");
        double amount = input.nextDouble();
        System.out.print("Delivery distance in km: ");
        double distance = input.nextDouble();
        System.out.print("Membership (yes/no): ");
        String member = input.next();

        // Assumptions: free for orders >= Rs. 1,000; otherwise Rs. 50 for first 5 km,
        // plus Rs. 10 for each additional km. Members get 10% off the delivery charge.
        if (amount < 0 || distance < 0
                || !(member.equalsIgnoreCase("yes") || member.equalsIgnoreCase("no"))) {
            System.out.println("Invalid input.");
        } else {
            double charge = 0;
            if (amount < 1000) {
                charge = 50;
                if (distance > 5) {
                    charge += (distance - 5) * 10;
                }
                if (member.equalsIgnoreCase("yes")) {
                    charge *= 0.90;
                }
            }
            System.out.println("Delivery charge = Rs. " + charge);
        }
        input.close();
    }
}
