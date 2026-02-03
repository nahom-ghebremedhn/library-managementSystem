import java.util.LinkedList;
public class Member extends Person {
    private LinkedList<Book> borrowedBooks;

    public Member(String name, String id) {
        super(name, id);
        borrowedBooks = new LinkedList<>();
    }

    @Override
    public String getRole() {
        return "MEMBER";
    }

    public LinkedList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
}
