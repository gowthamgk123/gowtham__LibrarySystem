package library;

public class ReferenceBook extends LibraryBook {

    public ReferenceBook(String title, String bookId, String author) {
        super(title, bookId, author);
    }


    @Override
    public void issueBook() {
        System.out.println("Reference books cannot be issued, only viewed.");
    }
}
