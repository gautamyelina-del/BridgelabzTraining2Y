class Book_return {
    private Node top;

    private static class Node {
        private final Book book;
        private final Node next;

        private Node(Book book, Node next) {
            this.book = book;
            this.next = next;
        }
    }

    public void returnBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        top = new Node(book, top);
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book book = top.book;
        top = top.next;
        return book;
    }

    public Book peekTopReturn() {
        return top == null ? null : top.book;
    }
}
