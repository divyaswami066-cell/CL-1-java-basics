public class InvertedFloydTriangle {
    public static void main(String[] args) {
        int rows = 5;
        int number = 1;

        for (int row = rows; row >= 1; row--) {
            for (int column = 1; column <= row; column++) {
                System.out.print(number);
                if (column < row) {
                    System.out.print(" ");
                }
                number++;
            }
            System.out.println();
        }
    }
}
