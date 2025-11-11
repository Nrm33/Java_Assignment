public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String borrowedBy;

    public Book(String id, String title, String author) {
        super(id, title, true);
        this.author = author;
    }

    @Override
    public void borrowItem(String userId) throws BookNotAvailableException {
        if (!isAvailable) {
            throw new BookNotAvailableException("Book '" + title + "' is already borrowed.");
        }
        this.isAvailable = false;
        this.borrowedBy = userId;
        System.out.println(userId + " borrowed book: " + title);
    }

    @Override
    public void returnItem(String userId) throws InvalidReturnException {
        if (isAvailable) {
            throw new InvalidReturnException("Book '" + title + "' was not borrowed.");
        }
        if (!userId.equals(this.borrowedBy)) {
            throw new InvalidReturnException("Book '" + title + "' was borrowed by another user!");
        }
        this.isAvailable = true;
        this.borrowedBy = null;
        System.out.println(userId + " returned book: " + title);
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id + ", Title: " + title + ", Author: " + author
                + ", Available: " + (isAvailable ? "Yes" : "No"));
    }

}
