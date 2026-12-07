public class NumberHourglassPattern {
    public static void main(String[] args) {
        int size = 5;

        for (int row = size; row >= 1; row--) {
            printRow(size - row, row);
        }
        for (int row = 2; row <= size; row++) {
            printRow(size - row, row);
        }
    }

    private static void printRow(int leadingSpaces, int lastNumber) {
        for (int i = 0; i < leadingSpaces; i++) {
            System.out.print(" ");
        }
        for (int number = 1; number <= lastNumber; number++) {
            System.out.print(number);
        }
        System.out.println();
    }
}
