import java.util.HashMap;

public class Library {
    private HashMap<String, Book> books = new HashMap<>();

    public Library() {
        books.put("B001", new Book("B001", "The Alchemist", "Paulo Coelho"));
        books.put("B002", new Book("B002", "Atomic Habits", "James Clear"));
        books.put("B003", new Book("B003", "Rich Dad Poor Dad", "Robert Kiyosaki"));
        books.put("B004", new Book("B004", "The Psychology of Money", "Morgan Housel"));
        books.put("B005", new Book("B005", "Think and Grow Rich", "Napoleon Hill"));
    }
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
        System.out.println("Book added: " + book.getTitle());
    }
    public void issueBook(String bookId) throws LibraryException {
        if (!books.containsKey(bookId)) {
            throw new LibraryException("Book not found with ID: " + bookId);
        }
        Book book = books.get(bookId);
        if (!book.isAvailable()) {
            throw new LibraryException("Book is already issued: " + book.getTitle());
        }
        book.setAvailable(false);
        System.out.println("Book issued successfully: " + book.getTitle());
    }
    public void returnBook(String bookId) throws LibraryException {
        if (!books.containsKey(bookId)) {
            throw new LibraryException("Invalid return. Book not found with ID: " + bookId);
        }
        Book book = books.get(bookId);
        if (book.isAvailable()) {
            throw new LibraryException("Book was not issued, cannot return: " + book.getTitle());
        }
        book.setAvailable(true);
        System.out.println("Book returned successfully: " + book.getTitle());
    }
    public void displayAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        boolean found = false;
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available right now.");
        }
    }
}