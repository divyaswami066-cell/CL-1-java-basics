import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        long number = input.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else if (number == 0) {
            System.out.println("Binary = 0");
        } else {
            long value = number;
            String binary = "";
            while (value > 0) {
                int remainder = (int) (value % 2);
                binary = remainder + binary;
                value /= 2;
            }
            System.out.println("Binary = " + binary);
        }
        input.close();
    }
}
