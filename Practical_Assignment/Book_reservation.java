public class Book_reservation {
}

class ReservationQueue {
    private Node front;
    private Node rear;

    private static class Node {
        private final String studentName;
        private Node next;

        private Node(String studentName) {
            this.studentName = studentName;
        }
    }

    public void joinWaitlist(String studentName) {
        if (studentName == null) {
            throw new IllegalArgumentException("Student name cannot be null");
        }

        Node node = new Node(studentName);
        if (rear == null) {
            front = node;
            rear = node;
            return;
        }

        rear.next = node;
        rear = node;
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }

        String studentName = front.studentName;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return studentName;
    }

    public void displayWaitlist() {
        Node current = front;
        while (current != null) {
            System.out.println(current.studentName);
            current = current.next;
        }
    }
}
