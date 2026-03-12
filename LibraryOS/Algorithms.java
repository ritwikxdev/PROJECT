// ============================================================
// Algorithms.java – All Searching & Sorting Algorithms
// CO1: Linear Search, Binary Search, Bubble Sort, Selection Sort,
//      Insertion Sort, Merge Sort, Quick Sort
// Each method displays Big-O time complexity after execution
// ============================================================


/**
 * CO1 – All searching and sorting algorithms with Big-O analysis.
 */
class Algorithms {

    // ────────────── SEARCHING ──────────────

    /** CO1: Linear Search by Title – O(n) */
    static int linearSearchByTitle(Book[] books, String title) {
        System.out.println("\n  [CO1] Linear Search -> Time: O(n) | Space: O(1)");
        long t = System.nanoTime();
        for (int i = 0; i < books.length; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                System.out.printf("  Found at index %d | Time: %d ns%n", i, System.nanoTime() - t);
                return i;
            }
        }
        System.out.printf("  Not found | Time: %d ns%n", System.nanoTime() - t);
        return -1;
    }

    /** CO1: Linear Search by ISBN – O(n) */
    static int linearSearchByISBN(Book[] books, String isbn) {
        System.out.println("\n  [CO1] Linear Search by ISBN -> Time: O(n) | Space: O(1)");
        long t = System.nanoTime();
        for (int i = 0; i < books.length; i++) {
            if (books[i].getIsbn().equalsIgnoreCase(isbn)) {
                System.out.printf("  Found at index %d | Time: %d ns%n", i, System.nanoTime() - t);
                return i;
            }
        }
        System.out.printf("  Not found | Time: %d ns%n", System.nanoTime() - t);
        return -1;
    }

    /** CO1: Binary Search by Title – O(log n) – requires sorted array */
    static int binarySearchByTitle(Book[] books, String title) {
        System.out.println("\n  [CO1] Binary Search -> Time: O(log n) | Space: O(1)");
        System.out.println("  NOTE: Array sorted by title first.");
        long t = System.nanoTime();
        int lo = 0, hi = books.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = books[mid].getTitle().compareToIgnoreCase(title);
            if (cmp == 0) {
                System.out.printf("  Found at index %d | Time: %d ns%n", mid, System.nanoTime() - t);
                return mid;
            } else if (cmp < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        System.out.printf("  Not found | Time: %d ns%n", System.nanoTime() - t);
        return -1;
    }

    // ────────────── SORTING ──────────────

    /** CO1: Bubble Sort – O(n^2) worst/avg | O(n) best | Stable */
    static Book[] bubbleSort(Book[] books) {
        System.out.println("\n  [CO1] Bubble Sort -> Time: O(n^2) | Space: O(1) | Stable: YES");
        long t = System.nanoTime();
        Book[] a = books.clone(); int n = a.length; boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j].compareTo(a[j + 1]) > 0) {
                    Book tmp = a[j]; a[j] = a[j + 1]; a[j + 1] = tmp; swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.printf("  Sorted %d books in %d ns%n", n, System.nanoTime() - t);
        return a;
    }

    /** CO1: Selection Sort – O(n^2) all cases | Unstable */
    static Book[] selectionSort(Book[] books) {
        System.out.println("\n  [CO1] Selection Sort -> Time: O(n^2) | Space: O(1) | Stable: NO");
        long t = System.nanoTime();
        Book[] a = books.clone(); int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) if (a[j].compareTo(a[min]) < 0) min = j;
            if (min != i) { Book tmp = a[i]; a[i] = a[min]; a[min] = tmp; }
        }
        System.out.printf("  Sorted %d books in %d ns%n", n, System.nanoTime() - t);
        return a;
    }

    /** CO1: Insertion Sort – O(n^2) worst | O(n) best | Stable */
    static Book[] insertionSort(Book[] books) {
        System.out.println("\n  [CO1] Insertion Sort -> Time: O(n^2) | Space: O(1) | Stable: YES");
        long t = System.nanoTime();
        Book[] a = books.clone(); int n = a.length;
        for (int i = 1; i < n; i++) {
            Book key = a[i]; int j = i - 1;
            while (j >= 0 && a[j].compareTo(key) > 0) { a[j + 1] = a[j]; j--; }
            a[j + 1] = key;
        }
        System.out.printf("  Sorted %d books in %d ns%n", n, System.nanoTime() - t);
        return a;
    }

    /** CO1: Merge Sort – O(n log n) all cases | Stable */
    static Book[] mergeSort(Book[] books) {
        System.out.println("\n  [CO1] Merge Sort -> Time: O(n log n) | Space: O(n) | Stable: YES");
        long t = System.nanoTime();
        Book[] a = books.clone();
        mergeSortHelper(a, 0, a.length - 1);
        System.out.printf("  Sorted %d books in %d ns%n", a.length, System.nanoTime() - t);
        return a;
    }

    private static void mergeSortHelper(Book[] a, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        mergeSortHelper(a, lo, mid);
        mergeSortHelper(a, mid + 1, hi);
        merge(a, lo, mid, hi);
    }

    private static void merge(Book[] a, int lo, int mid, int hi) {
        int n1 = mid - lo + 1, n2 = hi - mid;
        Book[] L = new Book[n1], R = new Book[n2];
        System.arraycopy(a, lo, L, 0, n1);
        System.arraycopy(a, mid + 1, R, 0, n2);
        int i = 0, j = 0, k = lo;
        while (i < n1 && j < n2) a[k++] = L[i].compareTo(R[j]) <= 0 ? L[i++] : R[j++];
        while (i < n1) a[k++] = L[i++];
        while (j < n2) a[k++] = R[j++];
    }

    /** CO1: Quick Sort – O(n log n) avg | O(n^2) worst | Unstable */
    static Book[] quickSort(Book[] books) {
        System.out.println("\n  [CO1] Quick Sort -> Time: O(n log n) avg | Space: O(log n) | Stable: NO");
        long t = System.nanoTime();
        Book[] a = books.clone();
        qsHelper(a, 0, a.length - 1);
        System.out.printf("  Sorted %d books in %d ns%n", a.length, System.nanoTime() - t);
        return a;
    }

    private static void qsHelper(Book[] a, int lo, int hi) {
        if (lo < hi) { int p = partition(a, lo, hi); qsHelper(a, lo, p - 1); qsHelper(a, p + 1, hi); }
    }

    private static int partition(Book[] a, int lo, int hi) {
        Book pivot = a[hi]; int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            if (a[j].compareTo(pivot) <= 0) { i++; Book t = a[i]; a[i] = a[j]; a[j] = t; }
        }
        Book t = a[i + 1]; a[i + 1] = a[hi]; a[hi] = t;
        return i + 1;
    }

    // ────────────── COMPLEXITY TABLE ──────────────

    static void printComplexityTable() {
        System.out.println();
        System.out.println("  +-------------------+----------+----------+-----------+--------+");
        System.out.println("  | Algorithm         | Best     | Average  | Worst     | Space  |");
        System.out.println("  +-------------------+----------+----------+-----------+--------+");
        System.out.println("  | Linear Search     | O(1)     | O(n)     | O(n)      | O(1)   |");
        System.out.println("  | Binary Search     | O(1)     | O(log n) | O(log n)  | O(1)   |");
        System.out.println("  | Bubble Sort       | O(n)     | O(n^2)   | O(n^2)    | O(1)   |");
        System.out.println("  | Selection Sort    | O(n^2)   | O(n^2)   | O(n^2)    | O(1)   |");
        System.out.println("  | Insertion Sort    | O(n)     | O(n^2)   | O(n^2)    | O(1)   |");
        System.out.println("  | Merge Sort        | O(nlogn) | O(nlogn) | O(n logn) | O(n)   |");
        System.out.println("  | Quick Sort        | O(nlogn) | O(nlogn) | O(n^2)    | O(lgn) |");
        System.out.println("  +-------------------+----------+----------+-----------+--------+");
        System.out.println();
    }

    static void printBooks(Book[] books) {
        if (books == null || books.length == 0) { System.out.println("  [No books]"); return; }
        for (int i = 0; i < books.length; i++)
            System.out.printf("  [%2d] %s%n", i + 1, books[i].shortInfo());
    }
}
