package Stacks.linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {
    Node top;   // top of stack

    Stack() {
        top = null;   // stack empty
    }

    // PUSH
    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    // POP
    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int val = top.data;
        top = top.next;
        return val;
    }

    // PEEK
    int peek() {
        if (top == null) {
            System.out.println("Stack Empty");
            return -1;
        }
        return top.data;
    }

    // DISPLAY
    void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class basic {
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();          // 30 20 10
        System.out.println(s.pop()); // 30
        s.display();          // 20 10
    }
}
