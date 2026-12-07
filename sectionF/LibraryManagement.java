package sectionF;
class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + issued);
    }

    public void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book already issued");
        }
    }

    public void returnBook() {
        if (issued) {
            issued = false;
            System.out.println("Book returned successfully");
        } else {
            System.out.println("Book was not issued");
        }
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James");

        b1.displayBook();

        System.out.println("\nIssuing Book:");
        b1.issueBook();

        System.out.println("\nBook Details:");
        b1.displayBook();

        System.out.println("\nReturning Book:");
        b1.returnBook();

        System.out.println("\nFinal Book Details:");
        b1.displayBook();
    }
}