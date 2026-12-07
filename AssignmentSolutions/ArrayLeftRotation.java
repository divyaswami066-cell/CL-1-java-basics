import java.util.Scanner;

public class ArrayLeftRotation {
    private static void reverse(int[] values, int left, int right) {
        while (left < right) {
            int temporary = values[left];
            values[left] = values[right];
            values[right] = temporary;
            left++;
            right--;
        }
    }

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
        System.out.print("Rotate left by K positions: ");
        int k = input.nextInt();
        k = ((k % length) + length) % length;

        // Three reversals rotate the same array in place; no second array is used.
        reverse(values, 0, k - 1);
        reverse(values, k, length - 1);
        reverse(values, 0, length - 1);

        System.out.print("Rotated array: ");
        for (int i = 0; i < length; i++) {
            System.out.print(values[i] + (i == length - 1 ? "" : " "));
        }
        System.out.println();
        input.close();
    }
}
