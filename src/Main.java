import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        
        library.addBook(new Book("1984", "George Orwell", 1949, "111"));
        library.addBook(new Book("Clean Code", "Robert Martin", 2008, "222"));
        library.addBook(new Book("The Book Thief", "Markus Zusak", 2005, "333" ));
        library.addBook(new Book("The Kite Runner", "Khaled Hosseini", 2003, "444" ));
        library.addBook(new Book("The Corrections", "Jonathan Franzen", 2001, "555" ));

        library.addMember(new Member("Alice", "M001"));
        library.addMember(new Member("Alex", "N002"));
        library.addMember(new Member("Naher", "S003"));
        library.addMember(new Member("David", "X004"));

        

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Transactions");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    library.displayBooks();
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String m = scanner.nextLine();

                    System.out.print("ISBN: ");
                    String i = scanner.nextLine();

                    library.borrowBook(m, i);
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    String m2 = scanner.nextLine();

                    System.out.print("ISBN: ");
                    String i2 = scanner.nextLine();

                    library.returnBook(m2, i2);
                    break;

                case 4:
                    library.showTransactions();
                    break;

                case 5:
                    System.out.println("Thank You, Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}