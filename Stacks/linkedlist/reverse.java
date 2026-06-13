package Stacks.linkedlist;


class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackLL {
    Node top;

    void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
    }

    int pop() {
        int val = top.data;
        top = top.next;
        return val;
    }
}

public class reverse{
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4};
        StackLL s = new StackLL();

        // push
        for (int i = 0; i < a.length; i++) {
            s.push(a[i]);
        }

        // pop
        for (int i = 0; i < a.length; i++) {
            a[i] = s.pop();
        }

        // print
        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}

