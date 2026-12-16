import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class LibraryItem {
    protected int id;
    protected String title;
    protected int year;
    private static int itemCount = 0;

    LibraryItem() {
        this(0, "Untitled", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        itemCount++;
    }

    LibraryItem(LibraryItem other) {
        this(other.id, other.title, other.year);
    }

    static int getItemCount() { return itemCount; }

    abstract double lateFee(int days);
    abstract void display();
}

class Book extends LibraryItem {
    protected String author;
    protected int pages;

    Book() {
        super();
        this.author = "Unknown";
        this.pages = 0;
    }

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book other) {
        super(other);
        this.author = other.author;
        this.pages = other.pages;
    }

    @Override
    double lateFee(int days) { return days * 2.0; }

    @Override
    void display() {
        System.out.println("Book: " + id + " | " + title + " | " + year +
                " | Author: " + author + " | Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    private int edition;
    private boolean restricted;

    ReferenceBook(int id, String title, int year, String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }

    ReferenceBook(ReferenceBook other) {
        this(other.id, other.title, other.year, other.author, other.pages,
                other.edition, other.restricted);
    }

    @Override
    double lateFee(int days) {
        return restricted ? 0.0 : super.lateFee(days);
    }

    boolean canBeBorrowed() { return !restricted; }

    @Override
    void display() {
        super.display();
        System.out.println("Reference edition: " + edition +
                " | Restricted: " + restricted);
    }
}

class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    Magazine() {
        super();
        this.issueNumber = 0;
        this.publisher = "Unknown";
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine other) {
        this(other.id, other.title, other.year, other.issueNumber, other.publisher);
    }

    @Override
    double lateFee(int days) { return days * 1.0; }

    @Override
    void display() {
        System.out.println("Magazine: " + id + " | " + title + " | " + year +
                " | Issue: " + issueNumber + " | Publisher: " + publisher);
    }
}

public class Q10LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<LibraryItem> items = new ArrayList<>();

        System.out.println("Enter Book: id title year author pages");
        items.add(new Book(sc.nextInt(), sc.next(), sc.nextInt(), sc.next(), sc.nextInt()));

        System.out.println("Enter ReferenceBook: id title year author pages edition restricted(true/false)");
        items.add(new ReferenceBook(sc.nextInt(), sc.next(), sc.nextInt(), sc.next(),
                sc.nextInt(), sc.nextInt(), sc.nextBoolean()));

        System.out.println("Enter Magazine: id title year issueNumber publisher");
        items.add(new Magazine(sc.nextInt(), sc.next(), sc.nextInt(), sc.nextInt(), sc.next()));

        System.out.println("\\nCreate a placeholder magazine? Enter true or false:");
        if (sc.nextBoolean()) items.add(new Magazine());

        System.out.println("\\n--- Library catalogue (late fee for 5 days) ---");
        for (LibraryItem item : items) {
            item.display();
            if (item instanceof ReferenceBook && !((ReferenceBook) item).canBeBorrowed()) {
                System.out.println("Late fee: Not applicable (restricted reference item)");
            } else {
                System.out.println("Late fee: Rs. " + item.lateFee(5));
            }
            System.out.println();
        }

        System.out.println("Total library items created: " + LibraryItem.getItemCount());
        sc.close();
    }
}

/*
LibraryItem is abstract because a generic item has no defined late-fee rule.
Each constructor increments the shared count exactly once for that object.
Reference books marked restricted cannot be borrowed, so no late fee applies.
*/
