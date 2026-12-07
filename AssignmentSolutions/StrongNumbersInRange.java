import java.util.Scanner;

public class StrongNumbersInRange {
    private static int digitFactorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    private static boolean isStrong(int number) {
        if (number == 0) {
            return false;
        }
        int original = number;
        int sum = 0;
        while (number > 0) {
            sum += digitFactorial(number % 10);
            number /= 10;
        }
        return sum == original;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Start of range: ");
        int start = input.nextInt();
        System.out.print("End of range: ");
        int end = input.nextInt();

        if (start < 0 || end < start) {
            System.out.println("Enter a non-negative range with start <= end.");
        } else {
            boolean found = false;
            System.out.print("Strong numbers: ");
            for (int number = start; ; number++) {
                if (isStrong(number)) {
                    System.out.print(number + " ");
                    found = true;
                }
                if (number == end) {
                    break;
                }
            }
            if (!found) {
                System.out.print("none");
            }
            System.out.println();
        }
        input.close();
    }
}
