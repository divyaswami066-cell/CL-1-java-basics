import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double subtotal = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter price and quantity: ");
            double price = sc.nextDouble();
            int quantity = sc.nextInt();
            subtotal += price * quantity;
        }

        double discount = 0;
        if (subtotal > 3000)
            discount = subtotal * 0.05;

        double gst = (subtotal - discount) * 0.18;
        double total = subtotal - discount + gst;

        System.out.println("Subtotal = " + subtotal);
        System.out.println("Discount = " + discount);
        System.out.println("GST = " + gst);
        System.out.println("Final Bill = " + total);
        sc.close();
    }
}