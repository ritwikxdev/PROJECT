// ============================================================
// Models.java – Book & Reader entity classes
// CO5: Practical Application entities
// CO6: OOP Encapsulation – private fields, public getters
// ============================================================

import java.util.ArrayList;
import java.util.List;

/**
 * Book – Core entity for the Library Management System.
 * CO5 – Used in add, issue, return, search, delete operations.
 * CO1 – Implements Comparable for sorting algorithms.
 */
class Book implements Comparable<Book> {

    private String isbn, title, author, genre;
    private boolean isIssued;
    private String issuedTo, issueDate, returnDate;

    Book(String isbn, String title, String author, String genre) {
        this.isbn = isbn;   this.title = title;
        this.author = author; this.genre = genre;
        this.isIssued = false;
    }

    // Getters
    String getIsbn()       { return isbn; }
    String getTitle()      { return title; }
    String getAuthor()     { return author; }
    String getGenre()      { return genre; }
    boolean isIssued()     { return isIssued; }
    String getIssuedTo()   { return issuedTo; }
    String getIssueDate()  { return issueDate; }
    String getReturnDate() { return returnDate; }

    /** CO5 – Issue book to a reader */
    void issue(String readerName, String issueDate, String returnDate) {
        this.isIssued = true;  this.issuedTo = readerName;
        this.issueDate = issueDate; this.returnDate = returnDate;
    }

    /** CO5 – Return book */
    void returnBook() {
        this.isIssued = false; this.issuedTo = null;
        this.issueDate = null; this.returnDate = null;
    }

    // CO1 – Comparable: used by all sorting algorithms
    @Override
    public int compareTo(Book o) { return this.title.compareToIgnoreCase(o.title); }

    String shortInfo() {
        return String.format("ISBN: %-15s | %-30s | %-20s | %s",
                isbn, title, author, isIssued ? "ISSUED" : "Available");
    }

    void printDetailed() {
        System.out.println("  +---------------------------------------------+");
        System.out.printf("  |  Title   : %-34s|%n", title);
        System.out.printf("  |  Author  : %-34s|%n", author);
        System.out.printf("  |  ISBN    : %-34s|%n", isbn);
        System.out.printf("  |  Genre   : %-34s|%n", genre);
        System.out.printf("  |  Status  : %-34s|%n", isIssued ? "ISSUED" : "Available");
        if (isIssued) {
            System.out.printf("  |  Issued To  : %-31s|%n", issuedTo);
            System.out.printf("  |  Issue Date : %-31s|%n", issueDate);
            System.out.printf("  |  Return Date: %-31s|%n", returnDate);
        }
        System.out.println("  +---------------------------------------------+");
    }

    @Override
    public String toString() { return "Book{ISBN='" + isbn + "', Title='" + title + "'}"; }
}


/**
 * Reader – Library borrower entity.
 * CO5 – Tracks which books a reader has borrowed.
 * CO6 – Encapsulated class with clear responsibilities.
 */
class Reader {

    private String readerId, name, email, phone;
    private List<String> borrowedISBNs = new ArrayList<>();

    Reader(String readerId, String name, String email, String phone) {
        this.readerId = readerId; this.name = name;
        this.email = email;      this.phone = phone;
    }

    String getReaderId()           { return readerId; }
    String getName()               { return name; }
    List<String> getBorrowedISBNs() { return borrowedISBNs; }

    void borrowBook(String isbn) { borrowedISBNs.add(isbn); }
    void returnBook(String isbn) { borrowedISBNs.remove(isbn); }

    void print() {
        System.out.printf("  Reader: %s | ID: %s | Books: %d%n",
                name, readerId, borrowedISBNs.size());
    }
}
