// ============================================================
// Main.java – Library Engine + Menu-driven CLI
// CO5: Full LMS operations (add, issue, return, search, delete)
// CO6: Modular main program tying all data structures together
// ============================================================

import java.util.Scanner;

/**
 * Library – Core engine that wires all data structures together.
 * CO5 – Add, Issue, Return, Delete, Search books
 * CO6 – Orchestrates SLL, DLL, HashTable, Stack, Queue, PQ
 */
class Library {

    // CO2 – Primary & secondary storage
    final SinglyLinkedList bookList = new SinglyLinkedList();
    final DoublyLinkedList bookDLL = new DoublyLinkedList();

    // CO4 – O(1) ISBN lookups
    final HashTable hashTable = new HashTable();

    // CO3 – Stack (undo), Queue (FIFO), Priority Queue (urgent)
    final BookStack undoStack = new BookStack();
    final BookQueue issueQueue = new BookQueue();
    final BookPriorityQueue priorityQueue = new BookPriorityQueue();

    // ── CO5: Add Book ─────────────────────────────────────
    boolean addBook(String isbn, String title, String author, String genre) {
        if (hashTable.containsKey(isbn)) {
            System.out.println("  [ERROR] ISBN " + isbn + " already exists."); return false;
        }
        Book book = new Book(isbn, title, author, genre);
        bookList.insertAtEnd(book);  // CO2
        bookDLL.insertAtEnd(book);   // CO2
        hashTable.put(isbn, book);   // CO4
        undoStack.push(new BookStack.Operation("ADD", book, null)); // CO3
        System.out.println("  [OK] Added: '" + title + "' by " + author + " (ISBN: " + isbn + ")");
        return true;
    }

    // ── CO5: Delete Book ──────────────────────────────────
    boolean deleteBook(String isbn) {
        Book book = hashTable.get(isbn);
        if (book == null) { System.out.println("  [ERROR] ISBN " + isbn + " not found."); return false; }
        if (book.isIssued()) { System.out.println("  [ERROR] Return book first."); return false; }
        bookList.deleteByISBN(isbn); bookDLL.deleteByISBN(isbn); hashTable.remove(isbn);
        undoStack.push(new BookStack.Operation("DELETE", book, null));
        System.out.println("  [OK] Deleted: '" + book.getTitle() + "'"); return true;
    }

    // ── CO5: Issue Book ───────────────────────────────────
    boolean issueBook(String isbn, String reader, String issueDate, String returnDate) {
        Book book = hashTable.get(isbn);
        if (book == null) { System.out.println("  [ERROR] ISBN " + isbn + " not found."); return false; }
        if (book.isIssued()) {
            System.out.printf("  [ERROR] Already issued to %s.%n", book.getIssuedTo()); return false;
        }
        book.issue(reader, issueDate, returnDate);
        undoStack.push(new BookStack.Operation("ISSUE", book, reader));
        System.out.printf("  [OK] '%s' issued to %s (return by: %s)%n", book.getTitle(), reader, returnDate);
        return true;
    }

    // ── CO5: Return Book ──────────────────────────────────
    boolean returnBook(String isbn) {
        Book book = hashTable.get(isbn);
        if (book == null) { System.out.println("  [ERROR] ISBN " + isbn + " not found."); return false; }
        if (!book.isIssued()) { System.out.println("  [ERROR] Book not issued."); return false; }
        String prev = book.getIssuedTo(); book.returnBook();
        undoStack.push(new BookStack.Operation("RETURN", book, prev));
        System.out.printf("  [OK] '%s' returned from %s.%n", book.getTitle(), prev); return true;
    }

    // ── Display ───────────────────────────────────────────
    void viewAll() {
        System.out.println("\n  ---- All Books (SLL Traversal - CO2) ----");
        System.out.printf("  Total: %d%n%n", bookList.getSize());
        bookList.traverse();
    }

    void viewIssued() {
        System.out.println("\n  ---- Issued Books ----");
        Book[] all = bookList.toArray(); int c = 0;
        for (Book b : all) if (b.isIssued()) { b.printDetailed(); c++; }
        if (c == 0) System.out.println("  No books issued.");
        else System.out.printf("  Total issued: %d%n", c);
    }

    // ── Search wrappers ───────────────────────────────────
    void searchByISBN(String isbn) {
        System.out.println("  [CO4] Hash Table Lookup - O(1) avg");
        Book b = hashTable.get(isbn);
        if (b == null) System.out.println("  Not found: " + isbn); else b.printDetailed();
    }

    void searchByTitle(String title) {
        Book[] a = bookList.toArray();
        int i = Algorithms.linearSearchByTitle(a, title);
        if (i >= 0) a[i].printDetailed(); else System.out.println("  Not found: " + title);
    }

    void searchByAuthor(String author) {
        Book[] a = bookList.toArray();
        int count = 0;
        System.out.println("\n  ---- Results for author: " + author + " ----");
        for (Book b : a) {
            if (b.getAuthor().equalsIgnoreCase(author)) { b.printDetailed(); count++; }
        }
        if (count == 0) System.out.println("  No books found by: " + author);
        else System.out.printf("  Found %d book(s).%n", count);
    }

    void binarySearchByTitle(String title) {
        Book[] sorted = Algorithms.mergeSort(bookList.toArray());
        int i = Algorithms.binarySearchByTitle(sorted, title);
        if (i >= 0) sorted[i].printDetailed(); else System.out.println("  Not found: " + title);
    }

    // ── Sort wrapper ──────────────────────────────────────
    void sortAndDisplay(int ch) {
        Book[] a = bookList.toArray();
        if (a.length == 0) { System.out.println("  [No books]"); return; }
        Book[] s = switch (ch) {
            case 1 -> Algorithms.bubbleSort(a);    case 2 -> Algorithms.selectionSort(a);
            case 3 -> Algorithms.insertionSort(a); case 4 -> Algorithms.mergeSort(a);
            case 5 -> Algorithms.quickSort(a);     default -> a;
        };
        System.out.println("\n  ---- Sorted Result ----");
        Algorithms.printBooks(s);
    }

    // ── CO3: Undo ─────────────────────────────────────────
    void undo() {
        BookStack.Operation op = undoStack.pop();
        if (op == null) return;
        System.out.printf("%n  [UNDO] Reversing: %s%n", op);
        switch (op.type) {
            case "ADD" -> {
                bookList.deleteByISBN(op.book.getIsbn()); bookDLL.deleteByISBN(op.book.getIsbn());
                hashTable.remove(op.book.getIsbn());
                System.out.println("  [UNDO] Removed: " + op.book.getTitle());
            }
            case "DELETE" -> {
                bookList.insertAtEnd(op.book); bookDLL.insertAtEnd(op.book);
                hashTable.put(op.book.getIsbn(), op.book);
                System.out.println("  [UNDO] Restored: " + op.book.getTitle());
            }
            case "ISSUE" -> { op.book.returnBook(); System.out.println("  [UNDO] Issue reversed."); }
            case "RETURN" -> { op.book.issue(op.extra, "Restored", "Restored"); System.out.println("  [UNDO] Return reversed."); }
        }
    }

    Book[] getBooksArray() { return bookList.toArray(); }
    int totalBooks() { return bookList.getSize(); }
    int issuedCount() {
        int c = 0; for (Book b : bookList.toArray()) if (b.isIssued()) c++;
        return c;
    }

    // ── Sample data – 30 famous books ────────────────────
    void loadSampleData() {
        addBook("978-0-06-112008-4", "To Kill a Mockingbird", "Harper Lee", "Fiction");
        addBook("978-0-7432-7356-5", "1984", "George Orwell", "Dystopian");
        addBook("978-0-14-028329-7", "The Great Gatsby", "F. Scott Fitzgerald", "Fiction");
        addBook("978-0-06-093546-9", "The Alchemist", "Paulo Coelho", "Philosophy");
        addBook("978-0-316-76948-0", "The Catcher in the Rye", "J.D. Salinger", "Fiction");
        addBook("978-0-14-303943-3", "Brave New World", "Aldous Huxley", "Sci-Fi");
        addBook("978-0-7432-7357-2", "Animal Farm", "George Orwell", "Satire");
        addBook("978-0-14-028330-3", "Lord of the Flies", "William Golding", "Fiction");
        addBook("978-0-06-112241-5", "Fahrenheit 451", "Ray Bradbury", "Sci-Fi");
        addBook("978-0-14-118776-1", "Of Mice and Men", "John Steinbeck", "Fiction");
        addBook("978-0-06-093546-7", "To Kill a Kingdom", "Alexandra Christo", "Fantasy");
        addBook("978-0-452-28423-4", "The Outsiders", "S.E. Hinton", "Fiction");
        addBook("978-0-06-025492-6", "Charlotte's Web", "E.B. White", "Children");
        addBook("978-0-553-21311-7", "A Tale of Two Cities", "Charles Dickens", "Classic");
        addBook("978-0-14-028334-1", "Crime and Punishment", "Fyodor Dostoevsky", "Classic");
        addBook("978-0-7432-7350-3", "The Da Vinci Code", "Dan Brown", "Thriller");
        addBook("978-0-06-093456-1", "Don Quixote", "Miguel de Cervantes", "Classic");
        addBook("978-0-14-044913-6", "War and Peace", "Leo Tolstoy", "Historical");
        addBook("978-0-19-953556-9", "Pride and Prejudice", "Jane Austen", "Romance");
        addBook("978-0-14-243723-0", "Dracula", "Bram Stoker", "Horror");
        addBook("978-0-06-085052-4", "Hamlet", "William Shakespeare", "Drama");
        addBook("978-0-55-338256-5", "The Shining", "Stephen King", "Horror");
        addBook("978-0-06-112008-6", "Gone with the Wind", "Margaret Mitchell", "Historical");
        addBook("978-0-14-028327-3", "The Hobbit", "J.R.R. Tolkien", "Fantasy");
        addBook("978-0-54-792822-7", "The Hunger Games", "Suzanne Collins", "Sci-Fi");
        addBook("978-0-43-913838-3", "Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "Fantasy");
        addBook("978-0-06-093456-3", "The Book Thief", "Markus Zusak", "Historical");
        addBook("978-0-74-327356-8", "Angels and Demons", "Dan Brown", "Thriller");
        addBook("978-0-38-549081-4", "The Kite Runner", "Khaled Hosseini", "Fiction");
        addBook("978-0-31-676948-4", "Sapiens", "Yuval Noah Harari", "Non-Fiction");
        System.out.println("  [INFO] 30 sample books loaded.\n");
    }
}


// ══════════════════════════════════════════════════════════
//  MAIN – Menu-Driven CLI
// ══════════════════════════════════════════════════════════

/**
 * LibraryOS – Smart Library Management System (Java CLI)
 * CO1: Searching & Sorting    | CO2: Linked Lists
 * CO3: Stack / Queue / PQ     | CO4: Hashing
 * CO5: LMS Operations         | CO6: OOP Modular Design
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Library lib = new Library();

    public static void main(String[] args) {
        printBanner();
        lib.loadSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int ch = readInt("  Enter choice: ");
            switch (ch) {
                case 1  -> addBook();
                case 2  -> lib.viewAll();
                case 3  -> searchBook();
                case 4  -> issueBook();
                case 5  -> returnBook();
                case 6  -> deleteBook();
                case 7  -> lib.viewIssued();
                case 8  -> sortMenu();
                case 9  -> { printBanner(); System.out.println("  Goodbye! Thank you for using LibraryOS!\n"); running = false; }
                default -> System.out.println("  [!] Invalid choice.");
            }
        }
        sc.close();
    }

    // ── Menu ──────────────────────────────────────────────
    static void printMenu() {
        System.out.println();
        System.out.println("  LIBRARYOS - Books: " + lib.totalBooks() + " | Issued: " + lib.issuedCount());
        System.out.println("  --------------------------------------------------");
        System.out.println("  [1] Add Book          [5] Return Book");
        System.out.println("  [2] View All Books    [6] Delete Book");
        System.out.println("  [3] Search Book       [7] View Issued Books");
        System.out.println("  [4] Issue Book        [8] Sort Books");
        System.out.println("  [9] Exit");
        System.out.println("  --------------------------------------------------");
    }

    // ── [1] Add Book ──────────────────────────────────────
    static void addBook() {
        header("Add New Book");
        lib.addBook(readStr("  ISBN  : "), readStr("  Title : "), readStr("  Author: "), readStr("  Genre : "));
    }

    // ── [3] Search ────────────────────────────────────────
    static void searchBook() {
        header("Search Book");
        System.out.println("  [1] Search by ISBN   [2] Search by Title   [3] Search by Author   [4] Back");
        int ch = readInt("  Choice: ");
        switch (ch) {
            case 1 -> lib.searchByISBN(readStr("  Enter ISBN: "));
            case 2 -> lib.searchByTitle(readStr("  Enter Title: "));
            case 3 -> lib.searchByAuthor(readStr("  Enter Author: "));
        }
    }

    // ── [4] Issue ─────────────────────────────────────────
    static void issueBook() {
        header("Issue Book");
        String isbn   = readStr("  ISBN  : ");
        String reader = readStr("  Reader: ");
        String iDate  = readStr("  Issue Date  (DD-MM-YYYY): ");
        String rDate  = readStr("  Return Date (DD-MM-YYYY): ");
        lib.issueBook(isbn, reader, iDate, rDate);
    }

    // ── [5] Return ────────────────────────────────────────
    static void returnBook() {
        header("Return Book");
        lib.returnBook(readStr("  ISBN to return: "));
    }

    // ── [6] Delete ────────────────────────────────────────
    static void deleteBook() {
        header("Delete Book");
        lib.deleteBook(readStr("  ISBN to delete: "));
    }

    // ── [8] Sort ──────────────────────────────────────────
    static void sortMenu() {
        header("Sort Books");
        System.out.println("  [1] Bubble Sort   [2] Selection Sort   [3] Insertion Sort");
        System.out.println("  [4] Merge Sort    [5] Quick Sort       [6] Back");
        int ch = readInt("  Algorithm: ");
        if (ch >= 1 && ch <= 5) lib.sortAndDisplay(ch);
    }

    // ── Helpers ───────────────────────────────────────────
    static void printBanner() {
        System.out.println("\n  ========================================================");
        System.out.println("      LIBRARYOS - Smart Library Management System (Java)");
        System.out.println("  ========================================================\n");
    }

    static void header(String t) {
        System.out.println("\n  --- " + t + " ---");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  [!] Enter a valid number."); }
        }
    }

    static String readStr(String prompt) { System.out.print(prompt); return sc.nextLine().trim(); }
}
