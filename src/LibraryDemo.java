public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();
        // Create books
        Book b1 = new Book("B001", "The Alchemist", "Paulo Coelho");
        Book b2 = new Book("B002", "Rich Dad Poor Dad", "Robert Kiyosaki");
        Book b3 = new Book("B003", "Wings of Fire", "A.P.J. Abdul Kalam");

        // Add books to library
        library.addItem(b1);
        library.addItem(b2);
        library.addItem(b3);
        // Display all books initially
        library.displayAllItems();
        System.out.println("\n--- Borrowing Operations ---");
        try {
            b1.borrowItem("User1");
            b2.borrowItem("User2");

            // Trying to borrow same book again (throws exception)
            b1.borrowItem("User3");
        } catch (BookNotAvailableException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n--- Returning Operations ---");
        try {
            // Wrong user returning
            b1.returnItem("User3");
        } catch (InvalidReturnException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        try {
            // Correct user returning
            b1.returnItem("User1");
        } catch (InvalidReturnException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // Display final status of library
        library.displayAllItems();

    }
}