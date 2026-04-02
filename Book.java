/*
Name: Vrushil Panchal
Roll No: 200628377
Description: Simple Library Book Management System in Java.
*/

public class Book {
    // Private fields for encapsulation
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    // Default constructor
    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.isbn = "0000000000";
        this.available = true;
    }

    // Parameterized constructor
    public Book(String title, String author, String isbn, boolean available) {
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        this.available = available;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter with validation for title
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        } else {
            this.title = "Unknown";
        }
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Setter with validation for author
    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author.trim();
        } else {
            this.author = "Unknown";
        }
    }

    // Getter for ISBN
    public String getIsbn() {
        return isbn;
    }

    // Setter with simple ISBN validation
    public void setIsbn(String isbn) {
        if (isbn != null) {
            isbn = isbn.trim();
            if (isbn.length() == 10 || isbn.length() == 13) {
                this.isbn = isbn;
                return;
            }
        }
        this.isbn = "0000000000";
    }

    // Getter for availability
    public boolean isAvailable() {
        return available;
    }

    // Setter for availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Method to display book details
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Status: " + (available ? "Available" : "Checked Out"));
        System.out.println("----------------------------");
    }
}