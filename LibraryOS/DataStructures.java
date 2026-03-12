// ============================================================
// DataStructures.java – All custom data structures in one file
// CO2: Singly Linked List, Doubly Linked List
// CO3: Stack (Undo), Queue (FIFO), Priority Queue (Min-Heap)
// CO4: Hash Table with separate chaining
// ============================================================


// ══════════════════════════════════════════════════════════
//  CO2: SINGLY LINKED LIST – Insert, Delete, Search, Traverse, Reverse
// ══════════════════════════════════════════════════════════
class SinglyLinkedList {

    private static class Node {
        Book data; Node next;
        Node(Book d) { data = d; next = null; }
    }

    private Node head;
    private int size;

    SinglyLinkedList() { head = null; size = 0; }

    /** CO2: Insert at end – O(n) */
    void insertAtEnd(Book book) {
        Node n = new Node(book);
        if (head == null) { head = n; }
        else { Node c = head; while (c.next != null) c = c.next; c.next = n; }
        size++;
    }

    /** CO2: Delete by ISBN – O(n) */
    boolean deleteByISBN(String isbn) {
        if (head == null) return false;
        if (head.data.getIsbn().equalsIgnoreCase(isbn)) { head = head.next; size--; return true; }
        Node c = head;
        while (c.next != null) {
            if (c.next.data.getIsbn().equalsIgnoreCase(isbn)) { c.next = c.next.next; size--; return true; }
            c = c.next;
        }
        return false;
    }

    /** CO2: Search by ISBN – O(n) */
    Book searchByISBN(String isbn) {
        Node c = head;
        while (c != null) { if (c.data.getIsbn().equalsIgnoreCase(isbn)) return c.data; c = c.next; }
        return null;
    }

    /** CO2: Traverse – O(n) */
    void traverse() {
        if (head == null) { System.out.println("  [List is empty]"); return; }
        int i = 1; Node c = head;
        while (c != null) { System.out.printf("  [%d] %s%n", i++, c.data.shortInfo()); c = c.next; }
    }

    /** CO2: Reverse – O(n) in-place pointer reversal */
    void reverse() {
        Node prev = null, curr = head, next;
        while (curr != null) { next = curr.next; curr.next = prev; prev = curr; curr = next; }
        head = prev;
        System.out.println("  [Singly Linked List reversed]");
    }

    int getSize() { return size; }

    /** Convert to array for sorting algorithms */
    Book[] toArray() {
        Book[] arr = new Book[size]; Node c = head; int i = 0;
        while (c != null) { arr[i++] = c.data; c = c.next; }
        return arr;
    }

    void fromArray(Book[] arr) { head = null; size = 0; for (Book b : arr) insertAtEnd(b); }
}


// ══════════════════════════════════════════════════════════
//  CO2: DOUBLY LINKED LIST – Insert, Delete, Search, Traverse (fwd/bwd), Reverse
// ══════════════════════════════════════════════════════════
class DoublyLinkedList {

    private static class DNode {
        Book data; DNode prev, next;
        DNode(Book d) { data = d; }
    }

    private DNode head, tail;
    private int size;

    DoublyLinkedList() { head = tail = null; size = 0; }

    /** CO2: Insert at end – O(1) */
    void insertAtEnd(Book book) {
        DNode n = new DNode(book);
        if (head == null) { head = tail = n; }
        else { tail.next = n; n.prev = tail; tail = n; }
        size++;
    }

    /** CO2: Delete by ISBN – O(n) */
    boolean deleteByISBN(String isbn) {
        DNode c = head;
        while (c != null) {
            if (c.data.getIsbn().equalsIgnoreCase(isbn)) {
                if (c.prev != null) c.prev.next = c.next; else head = c.next;
                if (c.next != null) c.next.prev = c.prev; else tail = c.prev;
                size--; return true;
            }
            c = c.next;
        }
        return false;
    }

    /** CO2: Forward Traverse – O(n) */
    void traverseForward() {
        if (head == null) { System.out.println("  [List is empty]"); return; }
        System.out.println("  >> Forward Traversal (HEAD -> TAIL):");
        int i = 1; DNode c = head;
        while (c != null) { System.out.printf("  [%d] %s%n", i++, c.data.shortInfo()); c = c.next; }
    }

    /** CO2: Backward Traverse – O(n) */
    void traverseBackward() {
        if (tail == null) { System.out.println("  [List is empty]"); return; }
        System.out.println("  >> Backward Traversal (TAIL -> HEAD):");
        int i = size; DNode c = tail;
        while (c != null) { System.out.printf("  [%d] %s%n", i--, c.data.shortInfo()); c = c.prev; }
    }

    /** CO2: Reverse – O(n) swap all pointers */
    void reverse() {
        DNode c = head, t;
        while (c != null) { t = c.prev; c.prev = c.next; c.next = t; c = c.prev; }
        t = head; head = tail; tail = t;
        System.out.println("  [Doubly Linked List reversed]");
    }
}


// ══════════════════════════════════════════════════════════
//  CO3: STACK – Undo operations (LIFO)
// ══════════════════════════════════════════════════════════
class BookStack {

    static class Operation {
        final String type; final Book book; final String extra;
        Operation(String type, Book book, String extra) {
            this.type = type; this.book = book; this.extra = extra;
        }
        @Override public String toString() {
            return String.format("[%s] '%s' (ISBN: %s)%s", type, book.getTitle(), book.getIsbn(),
                    extra != null ? " | Reader: " + extra : "");
        }
    }

    private static final int MAX = 50;
    private Operation[] stack = new Operation[MAX];
    private int top = -1;

    /** CO3: Push – O(1) */
    boolean push(Operation op) {
        if (top == MAX - 1) { System.out.println("  [Stack full]"); return false; }
        stack[++top] = op; return true;
    }

    /** CO3: Pop – O(1) */
    Operation pop() {
        if (isEmpty()) { System.out.println("  [No operations to undo]"); return null; }
        return stack[top--];
    }

    boolean isEmpty() { return top == -1; }

    void displayHistory() {
        if (isEmpty()) { System.out.println("  [No operation history]"); return; }
        System.out.println("  ---- Operation History (most recent first) ----");
        for (int i = top; i >= 0; i--)
            System.out.printf("  [%d] %s%n", (top - i + 1), stack[i]);
    }

    static void printComplexity() {
        System.out.println("  Stack: Push O(1), Pop O(1), Peek O(1), Space O(n)");
    }
}


// ══════════════════════════════════════════════════════════
//  CO3: QUEUE – Book Issue Requests (FIFO, Circular Array)
// ══════════════════════════════════════════════════════════
class BookQueue {

    static class IssueRequest {
        final String readerName, isbn, bookTitle, requestDate;
        IssueRequest(String r, String i, String t, String d) {
            readerName = r; isbn = i; bookTitle = t; requestDate = d;
        }
        @Override public String toString() {
            return String.format("Reader: %-15s | ISBN: %-12s | Book: %-25s | Date: %s",
                    readerName, isbn, bookTitle, requestDate);
        }
    }

    private static final int MAX = 100;
    private IssueRequest[] queue = new IssueRequest[MAX];
    private int front = 0, rear = -1, count = 0;

    /** CO3: Enqueue – O(1) */
    boolean enqueue(IssueRequest req) {
        if (count == MAX) { System.out.println("  [Queue Full]"); return false; }
        rear = (rear + 1) % MAX; queue[rear] = req; count++;
        System.out.printf("  [Queue] Request added for '%s'%n", req.bookTitle);
        return true;
    }

    /** CO3: Dequeue – O(1) */
    IssueRequest dequeue() {
        if (isEmpty()) { System.out.println("  [Queue Empty]"); return null; }
        IssueRequest r = queue[front]; front = (front + 1) % MAX; count--;
        return r;
    }

    boolean isEmpty() { return count == 0; }

    void displayQueue() {
        if (isEmpty()) { System.out.println("  [No pending issue requests]"); return; }
        System.out.println("  ---- Pending Issue Requests (FIFO) ----");
        for (int i = 0; i < count; i++)
            System.out.printf("  [%d] %s%n", i + 1, queue[(front + i) % MAX]);
    }

    static void printComplexity() {
        System.out.println("  Queue: Enqueue O(1), Dequeue O(1), Peek O(1), Space O(n)");
    }
}


// ══════════════════════════════════════════════════════════
//  CO3: PRIORITY QUEUE – Urgent requests (Min-Heap)
// ══════════════════════════════════════════════════════════
class BookPriorityQueue {

    static class PriorityRequest {
        final String readerName, isbn, bookTitle;
        final int priority; // 1=Urgent, 2=Normal, 3=Low
        PriorityRequest(String r, String i, String t, int p) {
            readerName = r; isbn = i; bookTitle = t; priority = p;
        }
        String label() { return switch (priority) { case 1->"URGENT"; case 2->"NORMAL"; default->"LOW"; }; }
        @Override public String toString() {
            return String.format("[P%d-%s] Reader: %-15s | ISBN: %-12s | Book: %s",
                    priority, label(), readerName, isbn, bookTitle);
        }
    }

    private static final int MAX = 100;
    private PriorityRequest[] heap = new PriorityRequest[MAX];
    private int size = 0;

    /** CO3: Insert – O(log n) bubble up */
    boolean insert(PriorityRequest req) {
        if (size == MAX) { System.out.println("  [Priority Queue Full]"); return false; }
        heap[size] = req; int i = size++;
        while (i > 0 && heap[i].priority < heap[(i - 1) / 2].priority) {
            PriorityRequest t = heap[i]; heap[i] = heap[(i - 1) / 2]; heap[(i - 1) / 2] = t;
            i = (i - 1) / 2;
        }
        System.out.printf("  [PQ] %s request added for '%s'%n", req.label(), req.bookTitle);
        return true;
    }

    /** CO3: Extract min – O(log n) */
    PriorityRequest extractMin() {
        if (isEmpty()) { System.out.println("  [Priority Queue Empty]"); return null; }
        PriorityRequest min = heap[0]; heap[0] = heap[--size]; heapify(0);
        return min;
    }

    private void heapify(int i) {
        int s = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < size && heap[l].priority < heap[s].priority) s = l;
        if (r < size && heap[r].priority < heap[s].priority) s = r;
        if (s != i) { PriorityRequest t = heap[i]; heap[i] = heap[s]; heap[s] = t; heapify(s); }
    }

    boolean isEmpty() { return size == 0; }

    void displayQueue() {
        if (isEmpty()) { System.out.println("  [No urgent requests]"); return; }
        System.out.println("  ---- Priority Queue (by urgency) ----");
        PriorityRequest[] copy = java.util.Arrays.copyOf(heap, size);
        java.util.Arrays.sort(copy, (a, b) -> a.priority - b.priority);
        for (int i = 0; i < size; i++) System.out.printf("  [%d] %s%n", i + 1, copy[i]);
    }

    static void printComplexity() {
        System.out.println("  Priority Queue (Min-Heap): Insert O(log n), Extract O(log n), Peek O(1)");
    }
}


// ══════════════════════════════════════════════════════════
//  CO4: HASH TABLE – ISBN lookup with separate chaining
// ══════════════════════════════════════════════════════════
class HashTable {

    private static class Entry {
        String key; Book value; Entry next;
        Entry(String k, Book v) { key = k; value = v; }
    }

    private static final int BUCKETS = 53; // prime for fewer collisions
    private Entry[] table = new Entry[BUCKETS];
    private int size = 0;

    /** Hash function: polynomial rolling hash */
    private int hash(String key) {
        int h = 0;
        for (char c : key.toCharArray()) h = (h * 31 + c) % BUCKETS;
        return Math.abs(h);
    }

    /** CO4: Insert/Update – O(1) avg */
    void put(String isbn, Book book) {
        int idx = hash(isbn);
        Entry c = table[idx];
        while (c != null) {
            if (c.key.equalsIgnoreCase(isbn)) { c.value = book; return; }
            c = c.next;
        }
        Entry n = new Entry(isbn, book); n.next = table[idx]; table[idx] = n; size++;
    }

    /** CO4: Lookup – O(1) avg */
    Book get(String isbn) {
        Entry c = table[hash(isbn)];
        while (c != null) { if (c.key.equalsIgnoreCase(isbn)) return c.value; c = c.next; }
        return null;
    }

    /** CO4: Delete – O(1) avg */
    boolean remove(String isbn) {
        int idx = hash(isbn);
        Entry c = table[idx], prev = null;
        while (c != null) {
            if (c.key.equalsIgnoreCase(isbn)) {
                if (prev == null) table[idx] = c.next; else prev.next = c.next;
                size--; return true;
            }
            prev = c; c = c.next;
        }
        return false;
    }

    boolean containsKey(String isbn) { return get(isbn) != null; }
    int size() { return size; }

    void displayTable() {
        System.out.println("  ---- Hash Table Structure ----");
        System.out.printf("  Buckets: %d | Books: %d | Load: %.2f%n%n", BUCKETS, size, (double) size / BUCKETS);
        int used = 0;
        for (int i = 0; i < BUCKETS; i++) {
            if (table[i] != null) {
                used++;
                System.out.printf("  Bucket[%2d]: ", i);
                Entry c = table[i];
                while (c != null) { System.out.printf("-> [%s: %s] ", c.key, c.value.getTitle()); c = c.next; }
                System.out.println();
            }
        }
        System.out.printf("%n  Used Buckets: %d / %d%n", used, BUCKETS);
    }

    static void printComplexity() {
        System.out.println("  Hash Table: Insert O(1) avg, Lookup O(1) avg, Delete O(1) avg");
        System.out.println("  Collision handling: Separate Chaining | Hash: Polynomial Rolling");
    }
}
