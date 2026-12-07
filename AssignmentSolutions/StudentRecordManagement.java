import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class StudentRecordManagement {
    private static class Student {
        private int id;
        private String name;
        private double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        void display() {
            System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<Student>();
        HashMap<Integer, Student> studentsById = new HashMap<Integer, Student>();
        int choice;

        do {
            System.out.println("\n1. Add  2. Search  3. Update  4. Delete  5. Display all  0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Student ID: ");
                int id = input.nextInt();
                input.nextLine();
                if (studentsById.containsKey(id)) {
                    System.out.println("That ID already exists.");
                } else {
                    System.out.print("Student name: ");
                    String name = input.nextLine();
                    System.out.print("Marks: ");
                    double marks = input.nextDouble();
                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                    } else {
                        Student student = new Student(id, name, marks);
                        students.add(student);
                        studentsById.put(id, student);
                        System.out.println("Student added.");
                    }
                }
            } else if (choice == 2) {
                System.out.print("ID to search: ");
                int id = input.nextInt();
                Student student = studentsById.get(id);
                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    student.display();
                }
            } else if (choice == 3) {
                System.out.print("ID to update: ");
                int id = input.nextInt();
                input.nextLine();
                Student student = studentsById.get(id);
                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    System.out.print("New name: ");
                    String name = input.nextLine();
                    System.out.print("New marks: ");
                    double marks = input.nextDouble();
                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                    } else {
                        student.name = name;
                        student.marks = marks;
                        System.out.println("Student updated.");
                    }
                }
            } else if (choice == 4) {
                System.out.print("ID to delete: ");
                int id = input.nextInt();
                Student student = studentsById.remove(id);
                if (student == null) {
                    System.out.println("Student not found.");
                } else {
                    students.remove(student);
                    System.out.println("Student deleted.");
                }
            } else if (choice == 5) {
                if (students.isEmpty()) {
                    System.out.println("No student records.");
                } else {
                    for (Student student : students) {
                        student.display();
                    }
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        System.out.println("Goodbye.");
        input.close();
    }
}
