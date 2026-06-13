package Stacks;



import java.util.Stack;

public class nextsmall {
    public static void main(String[] args) {

        int[] arr = {4, 5, 2, 10, 8};
        int n = arr.length;
        int[] nse = new int[n];

        Stack<Integer> st = new Stack<>();

        // Traverse from RIGHT to LEFT
        for (int i = n - 1; i >= 0; i--) {

            // Remove elements that are NOT smaller
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }

            // Assign answer
            if (st.isEmpty()) {
                nse[i] = -1;
            } else {
                nse[i] = st.peek();
            }

            // Push current element
            st.push(arr[i]);
        }

        // Print result
        for (int i = 0; i < n; i++) {
            System.out.print(nse[i] + " ");
        }
    }
}
