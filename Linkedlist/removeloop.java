
    package Linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class removeloop {
    public static void main(String[] args) {

        // create list
        Node head = new Node(10);
        Node h2 = new Node(20);
        Node h3 = new Node(30);
        Node h4 = new Node(40);
        Node h5 = new Node(50);

        head.next = h2;
        h2.next = h3;
        h3.next = h4;
        h4.next = h5;

        // create loop: 50 → 20
        h5.next = h2;

        // -------- REMOVE LOOP LOGIC --------

        Node slow = head;
        Node fast = head;
        boolean hasLoop = false;

        // Step 1: detect loop
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                hasLoop = true;
                break;
            }
        }

        // Step 2: find start of loop
        if (hasLoop) {
            slow = head;
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }

            // slow (or fast) is now at loop start

            // Step 3: find last node of loop
            Node temp = slow;
            while (temp.next != slow) {
                temp = temp.next;
            }

            // Step 4: break the loop
            temp.next = null;
        }

        // -------- PRINT LIST AFTER LOOP REMOVAL --------
        Node t = head;
        while (t != null) {
            System.out.println(t.data);
            t = t.next;
        }
    }
}

    

