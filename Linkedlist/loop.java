package Linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class loop {
    
    public static void main(String[] args) {

        // create nodes
        Node head = new Node(10);
        Node h2 = new Node(20);
        Node h3 = new Node(30);
        Node h4 = new Node(40);
        Node h5 = new Node(50);

        // link nodes
        head.next = h2;
        h2.next = h3;
        h3.next = h4;
        h4.next = h5;

        // create loop: 50 → 20
        h5.next = h2;

        // step 1: detect loop
        Node slow = head;
        Node fast = head;
        boolean hasLoop = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                hasLoop = true;
                break;
            }
        }

        // step 2: find starting point
        if (hasLoop) {
            slow = head;
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }
            System.out.println("Loop starts at node: " + slow.data);
        } else {
            System.out.println("No loop present");
        }
    }
}

    

