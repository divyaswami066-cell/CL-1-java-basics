import java.util.Scanner;

public class StudentScholarshipEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Marks percentage: ");
        double marks = input.nextDouble();
        System.out.print("Attendance percentage: ");
        double attendance = input.nextDouble();
        System.out.print("Annual family income in rupees: ");
        double income = input.nextDouble();

        // Assumptions: marks >= 85%, attendance >= 90%, income <= Rs. 250,000.
        if (marks < 0 || marks > 100 || attendance < 0 || attendance > 100 || income < 0) {
            System.out.println("Invalid input.");
        } else if (marks >= 85 && attendance >= 90 && income <= 250000) {
            System.out.println("Eligible for scholarship");
        } else {
            System.out.println("Not eligible for scholarship");
        }
        input.close();
    }
}
