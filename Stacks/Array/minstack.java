package Stacks.Array;


import java.util.Stack;

class MinStack {

    Stack<Integer> mainStack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    // push
    void push(int x) {
        mainStack.push(x);

        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    // pop
    int pop() {
        int removed = mainStack.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }

        return removed;
    }

    // get minimum
    int getMin() {
        return minStack.peek();
    }
}

public class minstack{
        public static void main(String[] args) {

        MinStack s = new MinStack();

        s.push(5);
        s.push(3);
        s.push(7);
        s.push(3);

        System.out.println(s.getMin()); // 3

        s.pop(); // removes 3
        System.out.println(s.getMin()); // 3

        s.pop(); // removes 7
        System.out.println(s.getMin()); // 3

        s.pop(); // removes 3
        System.out.println(s.getMin()); // 5
    }
}

