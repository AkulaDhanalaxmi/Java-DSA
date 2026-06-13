package queue.slidingwindowww;


import java.util.*;
public class maxelement {
    



    public static void main(String[] args) {

        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        Deque<Integer> dq = new ArrayDeque<>();
        int i = 0;

        for (int j = 0; j < arr.length; j++) {

            // 1️⃣ remove smaller elements from back
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[j]) {
                dq.removeLast();
            }

            // 2️⃣ add current index
            dq.addLast(j);

            // 3️⃣ remove out-of-window index
            if (dq.peekFirst() < i) {
                dq.removeFirst();
            }

            // 4️⃣ window ready
            if (j - i + 1 == k) {
                System.out.print(arr[dq.peekFirst()] + " ");
                i++; // slide window
            }
        }
    }
}
