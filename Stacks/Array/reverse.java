package Stacks.Array;

class mStack {
    int[] arr;
    int top;
    int size;

    mStack(int size) {
        this.size = size;
        arr = new int[size];
        top = -1;
    }

    void push(int x) {
        top++;
        arr[top] = x;
    }

    int pop() {
        int val = arr[top];
        top--;
        return val;
    }
}

public class reverse {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40};

        mStack s = new mStack(a.length);

        // push elements
        for (int i = 0; i < a.length; i++) {
            s.push(a[i]);
        }

        // pop back (reverse)
        for (int i = 0; i < a.length; i++) {
            a[i] = s.pop();
        }

        // display result
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
