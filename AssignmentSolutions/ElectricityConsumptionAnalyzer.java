import java.util.Scanner;

public class ElectricityConsumptionAnalyzer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] units = new int[6];
        int total = 0;
        int highestMonth = 0;

        for (int i = 0; i < units.length; i++) {
            System.out.print("Units used in month " + (i + 1) + ": ");
            units[i] = input.nextInt();
            if (units[i] < 0) {
                System.out.println("Units cannot be negative.");
                input.close();
                return;
            }
            total += units[i];
            if (units[i] > units[highestMonth]) {
                highestMonth = i;
            }
        }

        double average = total / 6.0;
        System.out.println("Total consumption = " + total);
        System.out.println("Average consumption = " + average);
        System.out.println("Highest consumption was in month " + (highestMonth + 1)
                + " (" + units[highestMonth] + " units)");
        input.close();
    }
}
