public class HollowDiamondPattern {
    public static void main(String[] args) {
        int halfHeight = 5;

        for (int row = 1; row <= halfHeight; row++) {
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }
            System.out.print("*");
            if (row > 1) {
                for (int space = 1; space <= 2 * row - 3; space++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }

        for (int row = halfHeight - 1; row >= 1; row--) {
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }
            System.out.print("*");
            if (row > 1) {
                for (int space = 1; space <= 2 * row - 3; space++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
