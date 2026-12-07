import java.util.Scanner;

public class EmployeePerformanceRating {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Performance score (0-100): ");
        double score = input.nextDouble();

        // Assumptions: 90+ Excellent, 75-89.99 Good, 60-74.99 Average, below 60 Needs Improvement.
        if (score < 0 || score > 100) {
            System.out.println("Score must be between 0 and 100.");
        } else if (score >= 90) {
            System.out.println("Rating: Excellent");
        } else if (score >= 75) {
            System.out.println("Rating: Good");
        } else if (score >= 60) {
            System.out.println("Rating: Average");
        } else {
            System.out.println("Rating: Needs Improvement");
        }
        input.close();
    }
}
