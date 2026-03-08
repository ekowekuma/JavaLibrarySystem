import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();
        int choice = 0;

        inventory.preloadBook(new Book(101, "Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "9780590353427", 309));
        inventory.preloadBook(new Book(102, "Harry Potter and the Chamber of Secrets", "J.K. Rowling", "9780439064873", 341));
        inventory.preloadBook(new Book(103, "Fifty Shades of Grey", "E.L. James", "9780345803481", 514));
        inventory.preloadBook(new Book(104, "The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 180));
        inventory.preloadBook(new Book(105, "To Kill a Mockingbird", "Harper Lee", "9780061120084", 336));
        inventory.preloadBook(new Book(106, "1984", "George Orwell", "9780451524935", 328));
        inventory.preloadBook(new Book(107, "The Hobbit", "J.R.R. Tolkien", "9780547928227", 310));
        inventory.preloadBook(new Book(108, "Pride and Prejudice", "Jane Austen", "9781503290563", 279));
        inventory.preloadBook(new Book(109, "The Catcher in the Rye", "J.D. Salinger", "9780316769488", 277));
        inventory.preloadBook(new Book(110, "The Alchemist", "Paulo Coelho", "9780061122415", 208));

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addBook(scanner, inventory);
                        break;
                    case 2:
                        borrowBook(scanner, inventory);
                        break;
                    case 3:
                        returnBook(scanner, inventory);
                        break;
                    case 4:
                        searchByTitle(scanner, inventory);
                        break;
                    case 5:
                        inventory.printAll();
                        break;
                    case 6:
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please select a number from 1 to 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        } while (choice != 6);

        scanner.close();
    }

    private static void addBook(Scanner scanner, Inventory inventory) {
        try {
            System.out.print("Enter book ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter book title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author name: ");
            String author = scanner.nextLine();

            System.out.print("Enter ISBN number: ");
            String isbn = scanner.nextLine();

            System.out.print("Enter number of pages: ");
            int pages = Integer.parseInt(scanner.nextLine());

            Book book = new Book(id, title, author, isbn, pages);
            inventory.addBook(book);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. ID and number of pages must be numbers.");
        }
    }

    private static void borrowBook(Scanner scanner, Inventory inventory) {
        try {
            System.out.print("Enter the ID of the book to borrow: ");
            int id = Integer.parseInt(scanner.nextLine());
            inventory.borrowBook(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Book ID must be a number.");
        }
    }

    private static void returnBook(Scanner scanner, Inventory inventory) {
        try {
            System.out.print("Enter the ID of the book to return: ");
            int id = Integer.parseInt(scanner.nextLine());
            inventory.returnBook(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Book ID must be a number.");
        }
    }

    private static void searchByTitle(Scanner scanner, Inventory inventory) {
        System.out.print("Enter full or partial title to search: ");
        String title = scanner.nextLine();
        inventory.searchByTitle(title);
    }
}