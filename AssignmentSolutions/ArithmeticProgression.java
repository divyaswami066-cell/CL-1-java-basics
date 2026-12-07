import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("First term: ");
        long first = input.nextLong();
        System.out.print("Common difference: ");
        long difference = input.nextLong();
        System.out.print("Number of terms: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Number of terms must be positive.");
        } else {
            long term = first;
            long sum = 0;
            System.out.print("Series: ");
            for (int i = 1; i <= count; i++) {
                System.out.print(term);
                sum += term;
                if (i < count) {
                    System.out.print(", ");
                }
                term += difference;
            }
            System.out.println();
            System.out.println("Sum = " + sum);
        }
        input.close();
    }
}
