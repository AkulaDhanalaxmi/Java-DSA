package Stacks.Array.arraylist;


import java.util.ArrayList;

class StackAL {
    ArrayList<Integer> arr = new ArrayList<>();

    void push(int x) {
        arr.add(x);              // add at end
    }

    int pop() {
        if (arr.size() == 0) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr.remove(arr.size() - 1);  // remove last
    }

    int peek() {
        return arr.get(arr.size() - 1);
    }

    void display() {
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();
    }
}

public class basic {
    public static void main(String[] args) {
        StackAL s = new StackAL();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();        // 10 20 30
        System.out.println(s.pop()); // 30
        s.display();        // 10 20
    }
}
