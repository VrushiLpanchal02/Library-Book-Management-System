/*
Name: Vrushil Panchal
Roll No: 200628377
Description: Simple Library Book Management System in Java.
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class LibraryManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== Library Book Management System =====");
            System.out.println("1. Add a new book");
            System.out.println("2. Display all books");
            System.out.println("3. Display all available books");
            System.out.println("4. Search books by author");
            System.out.println("5. Check out a book");
            System.out.println("6. Return a book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number between 1 and 7: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook(sc, books);
                    break;
                case 2:
                    displayAllBooks(books);
                    break;
                case 3:
                    displayAvailableBooks(books);
                    break;
                case 4:
                    searchByAuthor(sc, books);
                    break;
                case 5:
                    checkOutBook(sc, books);
                    break;
                case 6:
                    returnBook(sc, books);
                    break;
                case 7:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Please enter a valid option (1-7).");
            }
        } while (choice != 7);

        sc.close();
    }

    // Add a new book
    public static void addBook(Scanner sc, ArrayList<Book> books) {
        String title, author, isbn;

        do {
            System.out.print("Enter title: ");
            title = sc.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
            }
        } while (title.isEmpty());

        do {
            System.out.print("Enter author: ");
            author = sc.nextLine().trim();
            if (author.isEmpty()) {
                System.out.println("Author cannot be empty.");
            }
        } while (author.isEmpty());

        do {
            System.out.print("Enter ISBN (10 or 13 digits): ");
            isbn = sc.nextLine().trim();
            if (!((isbn.length() == 10 || isbn.length() == 13) && isbn.matches("\\d+"))) {
                System.out.println("Invalid ISBN. Enter exactly 10 or 13 digits.");
            }
        } while (!((isbn.length() == 10 || isbn.length() == 13) && isbn.matches("\\d+")));

        books.add(new Book(title, author, isbn, true));
        System.out.println("Book added successfully.");
    }

    // Display all books
    public static void displayAllBooks(ArrayList<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        Collections.sort(books, Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));

        int availableCount = 0;
        int checkedOutCount = 0;

        for (Book book : books) {
            book.displayInfo();
            if (book.isAvailable()) {
                availableCount++;
            } else {
                checkedOutCount++;
            }
        }

        System.out.println("Available books: " + availableCount);
        System.out.println("Checked-out books: " + checkedOutCount);
    }

    // Display available books only
    public static void displayAvailableBooks(ArrayList<Book> books) {
        boolean found = false;

        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books found.");
        }
    }

    // Search books by author
    public static void searchByAuthor(Scanner sc, ArrayList<Book> books) {
        System.out.print("Enter author name to search: ");
        String searchAuthor = sc.nextLine().trim().toLowerCase();
        boolean found = false;

        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(searchAuthor)) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by that author.");
        }
    }

    // Check out a book
    public static void checkOutBook(Scanner sc, ArrayList<Book> books) {
        System.out.print("Enter ISBN of the book to check out: ");
        String isbn = sc.nextLine().trim();

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Book checked out successfully.");
                } else {
                    System.out.println("Book is already checked out.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return a book
    public static void returnBook(Scanner sc, ArrayList<Book> books) {
        System.out.print("Enter ISBN of the book to return: ");
        String isbn = sc.nextLine().trim();

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book is already available.");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }
}