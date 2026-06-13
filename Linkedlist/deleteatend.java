package Linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class deleteatend {
    public static void main(String[] args) {

        // create linked list: 10 → 20 → 30
        Node head = new Node(10);
        Node h2 = new Node(20);
        Node h3 = new Node(30);

        head.next = h2;
        h2.next = h3;

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }

        // print list
        Node t = head;
        while (t != null) {
            System.out.println(t.data);
            t = t.next;
        }
    }
}
