package Stacks.Array.arraylist;


import java.util.ArrayList;
class StackAL {
    ArrayList<Integer> st = new ArrayList<>();

    void push(int x) {
        st.add(x);
    }

    int pop() {
        return st.remove(st.size() - 1);
    }
}

public class reverse {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4};
        StackAL s = new StackAL();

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

