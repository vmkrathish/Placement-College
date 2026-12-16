import java.util.ArrayList;
import java.util.List;

class LibraryItem {
    static int totalItemsCreated = 0;

    String id;
    String title;
    int year;

    // 1. Full details constructor
    LibraryItem(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItemsCreated++;
    }

    // 2. Quick placeholder constructor
    LibraryItem(String title) {
        this("TEMP-" + (totalItemsCreated + 1), title, 2026);
    }

    // 3. Copy constructor (duplicate existing record)
    LibraryItem(LibraryItem other) {
        this(other.id + "-COPY", other.title, other.year);
    }

    String calculateLateFee(int daysLate) {
        return "No late fee rule defined";
    }

    String details() {
        return String.format("[%s] %s (%d)", id, title, year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(String id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(String title) {
        super(title);
        this.author = "Unknown Author";
        this.pages = 0;
    }

    Book(Book other) {
        super(other);
        this.author = other.author;
        this.pages = other.pages;
    }

    @Override
    String calculateLateFee(int daysLate) {
        int safeDays = Math.max(0, daysLate);
        return "₹" + (safeDays * 2);
    }

    @Override
    String details() {
        return super.details() + String.format(" | Book by %s (%d pages)", author, pages);
    }
}

class ReferenceBook extends Book {
    String edition;
    boolean isRestricted;

    ReferenceBook(String id, String title, int year, String author, int pages,
                  String edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook(String title) {
        super(title);
        this.edition = "Standard";
        this.isRestricted = true;
    }

    ReferenceBook(ReferenceBook other) {
        super(other);
        this.edition = other.edition;
        this.isRestricted = other.isRestricted;
    }

    @Override
    String calculateLateFee(int daysLate) {
        // Reference books are non-borrowing / in-library use only
        return "Not borrowable (no late fee)";
    }

    @Override
    String details() {
        return super.details() + String.format(" | Edition: %s | Restricted: %s",
                edition, isRestricted ? "Yes" : "No");
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(String id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(String title) {
        super(title);
        this.issueNumber = 1;
        this.publisher = "Unknown Publisher";
    }

    Magazine(Magazine other) {
        super(other);
        this.issueNumber = other.issueNumber;
        this.publisher = other.publisher;
    }

    @Override
    String calculateLateFee(int daysLate) {
        int safeDays = Math.max(0, daysLate);
        return "₹" + (safeDays * 1);
    }

    @Override
    String details() {
        return super.details() + String.format(" | Magazine Issue #%d (%s)", issueNumber, publisher);
    }
}

public class LibraryManagementDemo {
    public static void main(String[] args) {
        Book book1 = new Book("B101", "Clean Code", 2008, "Robert C. Martin", 464);
        Book bookPlaceholder = new Book("Draft Algorithm Notes");
        Book bookDuplicate = new Book(book1);

        ReferenceBook refBook = new ReferenceBook(
                "R201", "Encyclopedia of Physics", 2021, "Editorial Board", 1200,
                "4th Edition", true);

        Magazine mag1 = new Magazine("M301", "Frontline", 2025, 14, "The Hindu Group");
        Magazine magDuplicate = new Magazine(mag1);

        List<LibraryItem> catalog = new ArrayList<>();
        catalog.add(book1);
        catalog.add(bookPlaceholder);
        catalog.add(bookDuplicate);
        catalog.add(refBook);
        catalog.add(mag1);
        catalog.add(magDuplicate);

        int delayDays = 5;
        System.out.println("=== LIBRARY CATALOG & " + delayDays + "-DAY LATE FEE REPORT ===");
        for (LibraryItem item : catalog) {
            System.out.println(item.details());
            System.out.println("   Late Fee (" + delayDays + " days): " + item.calculateLateFee(delayDays));
            System.out.println("------------------------------------------------------------");
        }

        System.out.println("Total Library Items Created: " + LibraryItem.totalItemsCreated);
    }
}