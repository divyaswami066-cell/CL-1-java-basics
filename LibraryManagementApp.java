class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean available;
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }public int getBookId() {
        return bookId;}
        public String getTitle() {
        return title;
    }
    public boolean isAvailable() {
        return available;
    }public void setAvailable(boolean available) {
        this.available = available;
    }public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }
}

class Member {
    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }
}

class Library {
    public void borrowBook(Book book, Member member) {
        if (book.isAvailable()) {
            book.setAvailable(false);

            System.out.println(member.getMemberName()
                    + " borrowed \"" + book.getTitle() + "\" successfully.");
        } else {
            System.out.println("Sorry, \"" + book.getTitle()
                    + "\" is already issued.");
        }
    }

    public void returnBook(Book book, Member member) {
        if (!book.isAvailable()) {
            book.setAvailable(true);

            System.out.println(member.getMemberName()
                    + " returned \"" + book.getTitle() + "\" successfully.");
        } else {
            System.out.println("\"" + book.getTitle()
                    + "\" is already available.");
        }
    }
}

public class LibraryManagementApp {
    public static void main(String[] args) {

        Book book1 = new Book(101, "Java Programming", "James Gosling");
        Member member1 = new Member(1, "Divya");
        Member member2 = new Member(2, "Ravi");

        Library library = new Library();

        System.out.println("--- Book Details ---");
        book1.displayBook();

        System.out.println("\n--- Borrow Book ---");
        library.borrowBook(book1, member1);

        System.out.println("\n--- Try Borrowing Again ---");
        library.borrowBook(book1, member2);

        System.out.println("\n--- Return Book ---");
        library.returnBook(book1, member1);

        System.out.println("\n--- Borrow After Return ---");
        library.borrowBook(book1, member2);

        System.out.println("\n--- Final Book Details ---");
        book1.displayBook();
    }
}