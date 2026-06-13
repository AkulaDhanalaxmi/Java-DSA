package queue;

    

class QueueArray{
    int[] q;
    int front, rear, size;

    // Constructor
    QueueArray(int size) {
        this.size = size;
        q = new int[size];
        front = -1;
        rear = -1;
    }

    // Enqueue operation
    void enqueue(int x) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow");
            return;
        }

        if (front == -1) {   // first insertion
            front = 0;
        }

        rear++;
        q[rear] = x;
        System.out.println(x + " inserted");
    }

    // Dequeue operation
    void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(q[front] + " removed");
        front++;
    }

    // Peek operation
    void peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Front element: " + q[front]);
    }

    // Display queue
    void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(q[i] + " ");
        }
        System.out.println();
    }
}

// Main class
public class array {
    public static void main(String[] args) {

        QueueArray q = new QueueArray(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();
        q.display();

        q.peek();

        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60); // Overflow case

        q.display();
    }
}
