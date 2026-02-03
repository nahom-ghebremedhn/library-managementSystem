public class Transaction {
    private String transactionId;
    private String memberId;
    private String isbn;
    private String status; // BORROWED or RETURNED

    public Transaction(String transactionId, String memberId, String isbn) {
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.status = "BORROWED";
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isActive() {
        return status.equals("BORROWED");
    }

    public void markReturned() {
        status = "RETURNED";
    }

    @Override
    public String toString() {
        return transactionId + " | Member: " + memberId +
               " | ISBN: " + isbn +
               " | Status: " + status;
    }
}
