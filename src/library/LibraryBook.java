package library;

public class LibraryBook extends BookItem {

    private boolean isAvailable = true;
    private String issuedTo = "None";

    public LibraryBook(String title, String bookId, String author) {
        super(title, bookId, author);
    }

    public LibraryBook(String title, String bookId, String author, String description) {
        super(title, bookId, author);
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = "Student";
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book already issued");
        }
    }

    // OVERLOADING
    public void issueBook(String studentName, int days) {
        issueBook();
        if (days > MAX_ISSUE_DAYS) {
            System.out.println("Warning: Issue duration exceeds MAX days");
        }
    }

    public void returnBook() {
        isAvailable = true;
        issuedTo = "None";
        System.out.println("Book returned");
    }

    @Override
    public void displayBookDetails() {
        System.out.println(title + " | " + bookId + " | " + author +
                " | Available: " + isAvailable +
                " | Issued To: " + issuedTo);
    }
}
