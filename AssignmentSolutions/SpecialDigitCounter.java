import java.util.Scanner;

public class SpecialDigitCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative whole number: ");
        long number = input.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            input.close();
            return;
        }

        int primeCount = 0;
        int evenCount = 0;
        int oddCount = 0;
        if (number == 0) {
            evenCount = 1;
        }
        while (number > 0) {
            int digit = (int) (number % 10);
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                primeCount++;
            }
            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
            number /= 10;
        }
        System.out.println("Prime digits = " + primeCount);
        System.out.println("Even digits = " + evenCount);
        System.out.println("Odd digits = " + oddCount);
        input.close();
    }
}
