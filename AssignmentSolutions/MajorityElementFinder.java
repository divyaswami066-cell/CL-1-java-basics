import java.util.Scanner;

public class MajorityElementFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Array length: ");
        int length = input.nextInt();
        if (length <= 0) {
            System.out.println("Array length must be positive.");
            input.close();
            return;
        }

        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            values[i] = input.nextInt();
        }

        int candidate = 0;
        int balance = 0;
        for (int value : values) {
            if (balance == 0) {
                candidate = value;
                balance = 1;
            } else if (value == candidate) {
                balance++;
            } else {
                balance--;
            }
        }

        int occurrences = 0;
        for (int value : values) {
            if (value == candidate) {
                occurrences++;
            }
        }
        if (occurrences > length / 2) {
            System.out.println("Majority element = " + candidate);
        } else {
            System.out.println("No majority element");
        }
        input.close();
    }
}
