public class History {
    private HistoryNode head;
    private HistoryNode tail;

    private static class HistoryNode {
        private final Book book;
        private HistoryNode prev;
        private HistoryNode next;

        private HistoryNode(Book book) {
            this.book = book;
        }
    }

    public void addHistory(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        HistoryNode node = new HistoryNode(book);
        if (tail == null) {
            head = node;
            tail = node;
            return;
        }

        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    public boolean removeHistory(int bookId) {
        HistoryNode current = head;
        while (current != null && current.book.bookId != bookId) {
            current = current.next;
        }
        if (current == null) {
            return false;
        }

        if (current.prev == null) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current.next == null) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }
}
