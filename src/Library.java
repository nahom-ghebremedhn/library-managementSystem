import java.util.LinkedList;

public class Library {

    // Fixed-size array (books)
    private Book[] books = new Book[50];
    private int bookCount = 0;

    // Dynamic collections
    private LinkedList<Member> members = new LinkedList<>();
    private LinkedList<Transaction> transactions = new LinkedList<>();

    private int transactionCounter = 1;

    // ---------- Book Methods ----------
    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount++] = book;
        }
    }

    public void displayBooks() {
        for (int i = 0; i < bookCount; i++) {
            System.out.println(books[i]);
        }
    }

    private Book findBook(String isbn) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null;
    }

    // ---------- Member Methods ----------
    public void addMember(Member member) {
        members.add(member);
    }

    private Member findMember(String id) {
    for (int i = 0; i < members.size(); i++) {
        Member m = members.get(i);

        if (m.getId().equals(id)) {
            return m;
        }
    }
    return null;
    }

    // ---------- Borrow ----------
    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid member or book.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book already borrowed. Not Avilable.");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Borrow limit reached.");
            return;
        }

        book.borrowBook();
        member.borrowBook(book);

        transactions.add(new Transaction(
                "T" + transactionCounter++, memberId, isbn));

        System.out.println("Book borrowed successfully.");
    }

    // ---------- Return ----------
    public void returnBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid return.");
            return;
        }

        if (book.isAvailable()){
            System.out.println("This book was not borrowed.");
            return;
        }

        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println("This member did not borrow this book.");
            return;
        }

        book.returnBook();
        member.returnBook(book);

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);

            if (t.getIsbn().equals(isbn) && t.isActive()) {
                t.markReturned();
                break;
            }
        }

        System.out.println("Book returned successfully.");
        }

    public void showTransactions() {
        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            System.out.println(t);
        }
    }
}