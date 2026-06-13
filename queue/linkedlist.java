package queue;


class QueueLL {

    // Node structure
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null; // front
    Node tail = null; // rear

    // ENQUEUE (add at tail)
    void enqueue(int data) {
        Node newNode = new Node(data);

        if (head == null) {   // empty queue
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        System.out.println(data + " inserted");
    }

    // DEQUEUE (remove from head)
    void dequeue() {
        if (head == null) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(head.data + " removed");
        head = head.next;

        // if queue becomes empty
        if (head == null) {
            tail = null;
        }
    }

    // PEEK
    void peek() {
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Front element: " + head.data);
    }

    // DISPLAY
    void display() {
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = head;
        System.out.print("Queue elements: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

// MAIN CLASS
public class linkedlist {
    public static void main(String[] args) {

        QueueLL q = new QueueLL();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();
        q.display();

        q.peek();

        q.dequeue();
        q.dequeue();
        q.dequeue(); // underflow case
    }
}
