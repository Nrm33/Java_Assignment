import java.util.*;

public class Library {
    private Map<String, LibraryItem> items = new HashMap<>();

    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
        System.out.println("Added item: " + item.title);
    }

    public LibraryItem findItemById(String id) {
        return items.get(id);
    }

    public void displayAllItems() {
        System.out.println("\n--- Library Items ---");
        for (LibraryItem item : items.values()) {
            item.displayInfo();
        }
    }
}
