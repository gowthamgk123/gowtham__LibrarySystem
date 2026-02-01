package library;

import java.util.ArrayList;

public class LibraryUtility {

    // STATIC METHOD
    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    // STATIC METHOD
    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        ArrayList<LibraryBook> books = new ArrayList<>();

        LibraryBook lb = new LibraryBook("Java", "101", "Gowtham");
        ReferenceBook rb = new ReferenceBook("c++", "202", "Chandu");

        books.add(lb);
        books.add(rb);

        lb.issueBook("Aki", 10);
        rb.issueBook();

        lb.displayBookDetails();
        rb.displayBookDetails();

        System.out.println("Total Books: " + countTotalBooks(books));
    }
}
