package proj;
import java.io.*;
import java.util.*;

// Book class
class Book {
    String id;
    String title;
    String author;
    boolean isBorrowed;

    Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    @Override
    public String toString() {
        return id + " | " + title + " by " + author + (isBorrowed ? " [Borrowed]" : " [Available]");
    }
}

// Library class
class Library {
    private List<Book> books = new ArrayList<>();
    private final String FILE_NAME = "library.txt";

    public Library() {
        loadBooks();
    }

    // Add book
    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        books.forEach(System.out::println);
    }

    // Borrow book
    public void borrowBook(String id) {
        for (Book b : books) {
            if (b.id.equals(id)) {
                if (!b.isBorrowed) {
                    b.isBorrowed = true;
                    saveBooks();
                    System.out.println("You borrowed: " + b.title);
                    return;
                } else {
                    System.out.println("Book already borrowed!");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // Return book
    public void returnBook(String id) {
        for (Book b : books) {
            if (b.id.equals(id)) {
                if (b.isBorrowed) {
                    b.isBorrowed = false;
                    saveBooks();
                    System.out.println("Book returned: " + b.title);
                    return;
                } else {
                    System.out.println("That book wasn’t borrowed!");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // Save to text file
    private void saveBooks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Book b : books) {
                pw.println(b.id + "," + b.title + "," + b.author + "," + b.isBorrowed);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load from text file
    private void loadBooks() {
        books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    Book b = new Book(parts[0], parts[1], parts[2]);
                    b.isBorrowed = Boolean.parseBoolean(parts[3]);
                    books.add(b);
                }
            }
        } catch (IOException e) {
            // file may not exist on first run
        }
    }
}

// Main program
public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                }
                case "2" -> library.listBooks();
                case "3" -> {
                    System.out.print("Enter Book ID to borrow: ");
                    library.borrowBook(sc.nextLine());
                }
                case "4" -> {
                    System.out.print("Enter Book ID to return: ");
                    library.returnBook(sc.nextLine());
                }
                case "5" -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
