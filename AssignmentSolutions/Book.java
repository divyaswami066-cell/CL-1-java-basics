import java.util.Scanner;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        if (issued) {
            System.out.println("This book is already issued.");
        } else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

    public void returnBook() {
        if (!issued) {
            System.out.println("This book was not issued.");
        } else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    public void displayDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Book ID: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Book title: ");
        String title = input.nextLine();
        System.out.print("Author: ");
        String author = input.nextLine();
        Book book = new Book(id, title, author);

        int choice;
        do {
            System.out.println("\n1. Display book  2. Issue book  3. Return book  0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    book.displayDetails();
                    break;
                case 2:
                    book.issueBook();
                    break;
                case 3:
                    book.returnBook();
                    break;
                case 0:
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        input.close();
    }
}
