# Smart Library Management System (DSA Practical)

A Java implementation of the **Smart Library Management System** covering 5 core Data Structures & Algorithms modules inside a single main class (`SmartLibraryManagementSystem`).

## Modules Implemented
1. **Singly Linked List (`BookNode`, `removeDuplicates`)** — Removes duplicate books from a sorted catalog in-place using $O(1)$ auxiliary space.
2. **Recursion (`searchByTitleRecursive`)** — Searches the catalog recursively for case-insensitive partial title matches and returns the match count.
3. **Doubly Linked List (`HistoryNode`, `ReadingHistory`)** — Tracks student browsing history with $O(1)$ append, deletion by `bookId` (head/tail/middle), and forward/backward traversal.
4. **Stack (`ReturnStack`)** — Custom Linked-List LIFO drop-box (`returnBook`, `processReturn`, `peekTopReturn`) without using `java.util.Stack`.
5. **Queue (`ReservationQueue`)** — Custom Linked-List FIFO reservation waitlist (`joinWaitlist`, `allocateBook`, `displayWaitlist`) without using `java.util.Queue`.

## Class Structure
All classes are defined inside `SmartLibraryManagementSystem`:
- `Book`
- `BookNode`
- `HistoryNode`
- `ReadingHistory`
- `ReturnStack`
- `ReservationQueue`

## How to Compile & Run

### Run Sample Test Case (Default)
```bash
javac SmartLibraryManagementSystem.java
java SmartLibraryManagementSystem
```

### Run Interactive Menu
```bash
java SmartLibraryManagementSystem --interactive
```
