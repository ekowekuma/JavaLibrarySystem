import java.util.ArrayList;

public class Inventory {
    private ArrayList<Book> mainInventory;
    private ArrayList<Book> borrowedBooks;

    public Inventory() {
        mainInventory = new ArrayList<>();
        borrowedBooks = new ArrayList<>();
    }

    public void addBook(Book book) {
        if (findBookInMainInventory(book.getId()) != null || findBookInBorrowedBooks(book.getId()) != null) {
            System.out.println("A book with this ID already exists.");
            return;
        }

        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    public void preloadBook(Book book) {
        if (findBookInMainInventory(book.getId()) == null && findBookInBorrowedBooks(book.getId()) == null) {
            mainInventory.add(book);
        }
    }

    public void borrowBook(int id) {
        Book book = findBookInMainInventory(id);

        if (book != null) {
            mainInventory.remove(book);
            borrowedBooks.add(book);
            System.out.println("Book successfully borrowed.");
        } else {
            System.out.println("Book not found or already borrowed.");
        }
    }

    public void returnBook(int id) {
        Book book = findBookInBorrowedBooks(id);

        if (book != null) {
            borrowedBooks.remove(book);
            mainInventory.add(book);
            System.out.println("Book successfully returned.");
        } else {
            System.out.println("Book is not currently borrowed.");
        }
    }

    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books available in the main inventory.");
            return;
        }

        System.out.println("\nAvailable Books in Library:");
        for (Book book : mainInventory) {
            book.printBookInfo();
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;

        for (Book book : mainInventory) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                book.printBookInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    private Book findBookInMainInventory(int id) {
        for (Book book : mainInventory) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    private Book findBookInBorrowedBooks(int id) {
        for (Book book : borrowedBooks) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}