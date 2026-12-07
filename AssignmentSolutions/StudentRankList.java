import java.util.Scanner;

public class StudentRankList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of students: ");
        int count = input.nextInt();
        if (count <= 0) {
            System.out.println("Number of students must be positive.");
            input.close();
            return;
        }

        int[] marks = new int[count];
        int[] ranks = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Marks for student " + (i + 1) + " (0-100): ");
            marks[i] = input.nextInt();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Marks must be between 0 and 100.");
                input.close();
                return;
            }
        }

        // Rank is one plus the number of students with strictly higher marks.
        for (int i = 0; i < count; i++) {
            ranks[i] = 1;
            for (int j = 0; j < count; j++) {
                if (marks[j] > marks[i]) {
                    ranks[i]++;
                }
            }
        }

        System.out.println("Student marks and ranks:");
        for (int i = 0; i < count; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i] + " marks, rank " + ranks[i]);
        }
        System.out.println("Top three ranks (ties may show more than three students):");
        int displayed = 0;
        for (int rank = 1; rank <= 3; rank++) {
            for (int i = 0; i < count; i++) {
                if (ranks[i] == rank) {
                    System.out.println("Student " + (i + 1) + ": " + marks[i] + " marks (rank " + rank + ")");
                    displayed++;
                }
            }
        }
        if (displayed == 0) {
            System.out.println("No students to display.");
        }
        input.close();
    }
}
