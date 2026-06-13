package queue.slidingwindowww;
import java.util.*;
public class firstnegative {
    

    public static void main(String[] args) {

        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        int i = 0;

        for (int j = 0; j < arr.length; j++) {

            // step 1: add negative numbers
            if (arr[j] < 0) {
                q.add(arr[j]);
            }

            // step 2: window size reached
            if (j - i + 1 == k) {

                // step 3: print answer
                if (q.isEmpty()) {
                    System.out.print("0 ");
                } else {
                    System.out.print(q.peek() + " ");
                }

                // step 4: remove outgoing element
                if (!q.isEmpty() && arr[i] == q.peek()) {
                    q.remove();
                }

                i++; // slide window
            }
        }
    }
}

