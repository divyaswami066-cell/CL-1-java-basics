public class AlphabetIncreasingPattern {
    public static void main(String[] args) {
        int rows = 5;
        for (int row = 1; row <= rows; row++) {
            for (int column = 0; column < row; column++) {
                System.out.print((char) ('A' + column));
            }
            System.out.println();
        }
    }
}
