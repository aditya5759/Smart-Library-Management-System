import java.util.Scanner;

/**
 * Smart Library Management System (Post-Midterm DSA Practical Assignment)
 * Implements Singly Linked List, Recursion, Doubly Linked List, Stack, and Queue.
 */
public class SmartLibraryManagementSystem {

    // ==================== Data Models ====================

    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Node for Singly Linked List (Tasks 1 & 2) and Stack (Task 4)
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node for Doubly Linked List (Task 3)
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // ==================== Task 1: Singly Linked List ====================

    /**
     * Removes duplicate books from a sorted Singly Linked List in-place (O(1) auxiliary space).
     */
    public static BookNode removeDuplicates(BookNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static void printCatalog(BookNode head) {
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // ==================== Task 2: Recursion ====================

    /**
     * Recursively searches the catalog for partial title matches (case-insensitive).
     */
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null || query == null) {
            return 0;
        }

        int matchCount = 0;
        if (head.data != null && head.data.title != null
                && head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            matchCount = 1;
        }

        return matchCount + searchByTitleRecursive(head.next, query);
    }

    // ==================== Task 3: Doubly Linked List ====================

    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        public ReadingHistory() {
            this.head = null;
            this.tail = null;
        }

        // Insert a viewed book at the end in O(1) time
        public void addHistory(Book book) {
            if (book == null) {
                return;
            }
            HistoryNode newNode = new HistoryNode(book);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Delete the first node matching bookId, handling head, tail, and middle cases
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;
            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current == head && current == tail) {
                        head = null;
                        tail = null;
                    } else if (current == head) {
                        head = head.next;
                        head.prev = null;
                    } else if (current == tail) {
                        tail = tail.prev;
                        tail.next = null;
                    } else {
                        current.prev.next = current.next;
                        current.next.prev = current.prev;
                    }
                    current.prev = null;
                    current.next = null;
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        public void displayForward() {
            System.out.print("History (Forward):  ");
            if (head == null) {
                System.out.println("Empty");
                return;
            }
            HistoryNode current = head;
            while (current != null) {
                System.out.print("[" + current.data.bookId + "] " + current.data.title);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            System.out.print("History (Backward): ");
            if (tail == null) {
                System.out.println("Empty");
                return;
            }
            HistoryNode current = tail;
            while (current != null) {
                System.out.print("[" + current.data.bookId + "] " + current.data.title);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // ==================== Task 4: Stack (Linked List) ====================

    static class ReturnStack {
        private BookNode top;

        public ReturnStack() {
            this.top = null;
        }

        // Push in O(1) time
        public void returnBook(Book book) {
            if (book == null) {
                return;
            }
            BookNode newNode = new BookNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop in O(1) time
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book removed = top.data;
            top = top.next;
            return removed;
        }

        // Peek in O(1) time
        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }

    // ==================== Task 5: Queue (Linked List) ====================

    static class ReservationQueue {
        private static class WaitlistNode {
            String studentName;
            WaitlistNode next;

            WaitlistNode(String studentName) {
                this.studentName = studentName;
                this.next = null;
            }
        }

        private WaitlistNode front;
        private WaitlistNode rear;

        public ReservationQueue() {
            this.front = null;
            this.rear = null;
        }

        // Enqueue in O(1) time
        public void joinWaitlist(String studentName) {
            if (studentName == null || studentName.trim().isEmpty()) {
                return;
            }
            WaitlistNode newNode = new WaitlistNode(studentName.trim());
            if (rear == null) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // Dequeue in O(1) time
        public String allocateBook() {
            if (front == null) {
                return null;
            }
            String student = front.studentName;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return student;
        }

        public void displayWaitlist() {
            System.out.print("Current Waitlist: ");
            if (front == null) {
                System.out.println("Empty");
                return;
            }
            WaitlistNode current = front;
            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    // ==================== Sample Test Runner & Interactive Menu ====================

    public static void runSampleTestCase() {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b1Dup = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(102, "Java Basics", "James", 300.0);
        Book b3 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b4 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b5 = new Book(105, "Computer Networks", "Andrew", 700.0);

        // Initial sorted Singly Linked List (6 books with 1 duplicate)
        BookNode head = new BookNode(b1);
        head.next = new BookNode(b1Dup);
        head.next.next = new BookNode(b2);
        head.next.next.next = new BookNode(b3);
        head.next.next.next.next = new BookNode(b4);
        head.next.next.next.next.next = new BookNode(b5);

        // Task 1: Remove Duplicates (SLL)
        System.out.println("=== Task 1: Remove Duplicates (SLL) ===");
        head = removeDuplicates(head);
        System.out.println("Unique Catalog:");
        printCatalog(head);
        System.out.println();

        // Task 2: Recursive Search for "data"
        System.out.println("=== Task 2: Recursive Partial Title Search ===");
        String query = "data";
        System.out.println("Recursive Search Results for '" + query + "':");
        int matches = searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + matches);
        System.out.println();

        // Task 3: Browsing History (DLL)
        System.out.println("=== Task 3: Browsing History Navigator (DLL) ===");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b2);
        history.addHistory(b4);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();

        // Task 4: Book Return Drop-Box (Stack)
        System.out.println("=== Task 4: Book Return Drop-Box (Stack) ===");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b1);
        dropBox.returnBook(b3);
        dropBox.returnBook(b5);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println();

        // Task 5: Reservation Waitlist (Queue)
        System.out.println("=== Task 5: Reservation Waitlist (Queue) ===");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        String allocated = waitlist.allocateBook();
        System.out.println("Allocated book to: " + allocated);
        waitlist.displayWaitlist();
    }

    public static void runInteractiveMenu() {
        Scanner sc = new Scanner(System.in);
        BookNode catalogHead = null;
        ReadingHistory history = new ReadingHistory();
        ReturnStack dropBox = new ReturnStack();
        ReservationQueue waitlist = new ReservationQueue();

        while (true) {
            System.out.println("\n--- Smart Library Management System ---");
            System.out.println("1. Add Book to Sorted Catalog (SLL)");
            System.out.println("2. Remove Duplicate Books In-Place (Task 1)");
            System.out.println("3. Search Catalog Recursively by Title (Task 2)");
            System.out.println("4. Display Catalog");
            System.out.println("5. Add Book to Reading History (Task 3)");
            System.out.println("6. Remove Book from Reading History (Task 3)");
            System.out.println("7. Display Reading History Forward & Backward (Task 3)");
            System.out.println("8. Return Book to Drop-Box (Task 4 - Push)");
            System.out.println("9. Peek / Process Top Return (Task 4 - Peek/Pop)");
            System.out.println("10. Join Waitlist (Task 5 - Enqueue)");
            System.out.println("11. Allocate Book & Display Waitlist (Task 5 - Dequeue)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                break;
            }
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    Book book = readBookInput(sc);
                    catalogHead = insertSorted(catalogHead, book);
                    System.out.println("Added: " + book);
                    break;
                }
                case 2:
                    catalogHead = removeDuplicates(catalogHead);
                    System.out.println("Unique Catalog:");
                    printCatalog(catalogHead);
                    break;
                case 3: {
                    System.out.print("Enter title keyword: ");
                    String query = sc.nextLine();
                    int count = searchByTitleRecursive(catalogHead, query);
                    System.out.println("Total Matches Found: " + count);
                    break;
                }
                case 4:
                    printCatalog(catalogHead);
                    break;
                case 5: {
                    Book book = readBookInput(sc);
                    history.addHistory(book);
                    System.out.println("Added to history: " + book);
                    break;
                }
                case 6: {
                    System.out.print("Enter Book ID to remove: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println(history.removeHistory(id) ? "Removed from history." : "Book ID not found.");
                    break;
                }
                case 7:
                    history.displayForward();
                    history.displayBackward();
                    break;
                case 8: {
                    Book book = readBookInput(sc);
                    dropBox.returnBook(book);
                    System.out.println("Returned to drop-box: " + book);
                    break;
                }
                case 9:
                    System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
                    Book processed = dropBox.processReturn();
                    if (processed != null) {
                        System.out.println("Processed Return: " + processed);
                    }
                    break;
                case 10: {
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    waitlist.joinWaitlist(name);
                    waitlist.displayWaitlist();
                    break;
                }
                case 11: {
                    String student = waitlist.allocateBook();
                    System.out.println(student != null ? "Allocated book to: " + student : "Waitlist is empty.");
                    waitlist.displayWaitlist();
                    break;
                }
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static Book readBookInput(Scanner sc) {
        System.out.print("Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        return new Book(id, title, author, price);
    }

    private static BookNode insertSorted(BookNode head, Book book) {
        BookNode node = new BookNode(book);
        if (head == null || book.bookId < head.data.bookId) {
            node.next = head;
            return node;
        }
        BookNode current = head;
        while (current.next != null && current.next.data.bookId <= book.bookId) {
            current = current.next;
        }
        node.next = current.next;
        current.next = node;
        return head;
    }

    public static void main(String[] args) {
        if (args.length > 0 && "--interactive".equals(args[0])) {
            runInteractiveMenu();
        } else {
            runSampleTestCase();
        }
    }
}
