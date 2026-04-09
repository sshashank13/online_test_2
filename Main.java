public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.displayAvailableBooks();
        
        try {
            library.issueBook("B003");
            library.issueBook("B003");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            library.returnBook("B003");
            library.returnBook("B003");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            library.issueBook("B999");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
        library.addBook(new Book("B006", "The 48 Laws of Power", "Robert Greene"));
        library.displayAvailableBooks();
    }
}