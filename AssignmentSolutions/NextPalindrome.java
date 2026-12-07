import java.util.Scanner;

public class NextPalindrome {
    private static boolean isPalindrome(long number) {
        long original = number;
        long reversed = 0;
        while (number > 0) {
            long digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long number = input.nextLong();
        if (number < 0 || number > 1000000000L) {
            System.out.println("Enter a number from 0 to 1,000,000,000.");
        } else {
            long candidate = number + 1;
            while (!isPalindrome(candidate)) {
                candidate++;
            }
            System.out.println("Next palindrome = " + candidate);
        }
        input.close();
    }
}
