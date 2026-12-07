import java.util.Scanner;

public class MatrixDiagonalAnalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Matrix size N (for an N x N matrix): ");
        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Matrix size must be positive.");
            input.close();
            return;
        }

        int[][] matrix = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                System.out.print("Value at row " + (row + 1) + ", column " + (column + 1) + ": ");
                matrix[row][column] = input.nextInt();
            }
        }

        int primarySum = 0;
        int secondarySum = 0;
        for (int i = 0; i < size; i++) {
            primarySum += matrix[i][i];
            secondarySum += matrix[i][size - 1 - i];
        }

        System.out.println("Primary diagonal sum = " + primarySum);
        System.out.println("Secondary diagonal sum = " + secondarySum);
        if (primarySum > secondarySum) {
            System.out.println("Primary diagonal has the larger sum.");
        } else if (secondarySum > primarySum) {
            System.out.println("Secondary diagonal has the larger sum.");
        } else {
            System.out.println("The diagonal sums are equal.");
        }
        input.close();
    }
}
