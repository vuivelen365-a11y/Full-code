public class LinkedQueue {

    // Node class
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    // Constructor
    public LinkedQueue() {
        front = null;
        rear = null;
    }

    // Enqueue
    public void enqueue(int value) {

        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    // Dequeue
    public int dequeue() {

        if (front == null) {
            System.out.println("Queue is empty.");
            return -1;
        }

        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }
    

    // Peek
    public int peek() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return -1;
        }

        return front.data;
    }
public int front() {
    if (front == null) {
        System.out.println("Queue is empty.");
        return -1;
    }
    return front.data;
}
    // Check if empty
    public boolean isEmpty() {
        return front == null;
    }
    

    // Display
    public void display() {
        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        LinkedQueue queue = new LinkedQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Queue elements:");
        queue.display();

        System.out.println("Front element: " + queue.peek());
        System.out.println("Dequeued: " + queue.dequeue());

        System.out.println("After dequeue:");
        queue.display();

        System.out.println("Is Empty: " + queue.isEmpty());
    }
}