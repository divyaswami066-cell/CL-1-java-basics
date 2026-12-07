import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number from 0 to 999: ");
        int number = input.nextInt();

        if (number < 0 || number > 999) {
            System.out.println("Number must be from 0 to 999.");
            input.close();
            return;
        }

        String[] ones = {"zero", "one", "two", "three", "four", "five",
                "six", "seven", "eight", "nine"};
        String[] teens = {"ten", "eleven", "twelve", "thirteen", "fourteen",
                "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        String[] tens = {"", "", "twenty", "thirty", "forty", "fifty",
                "sixty", "seventy", "eighty", "ninety"};

        if (number == 0) {
            System.out.println("zero");
        } else {
            int hundreds = number / 100;
            int remainder = number % 100;
            String words = "";

            if (hundreds > 0) {
                words = ones[hundreds] + " hundred";
                if (remainder > 0) {
                    words += " ";
                }
            }
            if (remainder >= 10 && remainder <= 19) {
                words += teens[remainder - 10];
            } else {
                if (remainder >= 20) {
                    words += tens[remainder / 10];
                    if (remainder % 10 > 0) {
                        words += "-" + ones[remainder % 10];
                    }
                } else if (remainder > 0) {
                    words += ones[remainder];
                }
            }
            System.out.println(words);
        }
        input.close();
    }
}
