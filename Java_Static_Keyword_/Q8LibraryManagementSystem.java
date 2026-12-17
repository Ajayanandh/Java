import java.util.Scanner;
class Book {
    private String isbn, title, author;
    private static int totalBooks = 0;
    static { System.out.println("Library book management system is ready."); }
    Book(String isbn, String title, String author) {
        this.isbn = isbn; this.title = title; this.author = author; totalBooks++;
    }
    void display() { System.out.println("ISBN: " + isbn + ", Title: " + title + ", Author: " + author); }
    static int getTotalBooks() { return totalBooks; }
}
public class Q8LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Book[] books = new Book[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter ISBN, title and author (use _ for spaces): ");
            books[i] = new Book(sc.next(), sc.next().replace('_', ' '), sc.next().replace('_', ' '));
        }
        for (Book b : books) b.display();
        System.out.println("Total books: " + Book.getTotalBooks()); sc.close();
    }
}
