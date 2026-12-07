import java.util.Scanner;

public class RepeatedNumberPattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative whole number: ");
        long number = input.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            input.close();
            return;
        }

        String digits = Long.toString(number);
        for (int i = 0; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            for (int count = 0; count <= i; count++) {
                System.out.print(digit);
            }
            if (i < digits.length() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        input.close();
    }
}
