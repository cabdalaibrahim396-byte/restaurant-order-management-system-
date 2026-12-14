package Assignment;

class EmptyQueueException extends RuntimeException {

    public EmptyQueueException() {
        super("Queue is Empty");
    }
}

public class LinkedQueue<E> {

    Node front;
    Node rear;
    int size;

    LinkedQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    class Node {

        E data;
        Node next;

        Node(E value) {
            data = value;
            next = null;
        }
    }

    // Add order
    public void Add(E value) {

        Node newNode = new Node(value);

        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }

        rear = newNode;
        size++;
    }

    // Remove first order
    public E dequeue() {

        if (isEmpty()) {
            throw new EmptyQueueException();
        }

        E value = front.data;
        front = front.next;
        size--;

        if (isEmpty()) {
            rear = null;
        }

        return value;
    }

    // Get first order
    public E First() {

        if (isEmpty()) {
            throw new EmptyQueueException();
        }

        return front.data;
    }

    // Get last order
    public E Last() {

        if (isEmpty()) {
            throw new EmptyQueueException();
        }

        return rear.data;
    }

    // Check empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Count orders
    public int Size() {
        return size;
    }

    // Display all orders
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }

        Node current = front;

        while (current != null) {

            RestaurantOrder order =
                    (RestaurantOrder) current.data;

            order.displayOrder();

            current = current.next;
        }
    }

    // Search order
    public void Search(int id) {

        Node current = front;

        while (current != null) {

            RestaurantOrder order =
                    (RestaurantOrder) current.data;

            if (order.orderId == id) {
                System.out.println("Order Found:");
                order.displayOrder();
                return;
            }

            current = current.next;
        }

        System.out.println("Order Not Found.");
    }

    // Clear queue
    public void Clear() {

        front = null;
        rear = null;
        size = 0;

        System.out.println("All orders cleared.");
    }
}
