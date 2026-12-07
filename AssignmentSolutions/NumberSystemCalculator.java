import java.util.Scanner;

public class NumberSystemCalculator {
    private static String convert(long number, int base) {
        String digits = "0123456789ABCDEF";
        if (number == 0) {
            return "0";
        }
        String result = "";
        while (number > 0) {
            int remainder = (int) (number % base);
            result = digits.charAt(remainder) + result;
            number /= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        long number = input.nextLong();
        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {
            System.out.println("Binary = " + convert(number, 2));
            System.out.println("Octal = " + convert(number, 8));
            System.out.println("Hexadecimal = " + convert(number, 16));
        }
        input.close();
    }
}
