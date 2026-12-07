import java.util.Scanner;

public class MatrixTransposeInPlace {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int rows = input.nextInt();
        System.out.print("Number of columns: ");
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0 || rows != columns) {
            System.out.println("In-place transpose without another matrix requires a square matrix.");
            input.close();
            return;
        }

        int[][] matrix = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print("Value at row " + (row + 1) + ", column " + (column + 1) + ": ");
                matrix[row][column] = input.nextInt();
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int column = row + 1; column < columns; column++) {
                int temporary = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = temporary;
            }
        }

        System.out.println("Transposed matrix:");
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }
        input.close();
    }
}
