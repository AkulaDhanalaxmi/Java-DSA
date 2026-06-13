package Arrays.Slidingwindow;

public class avgofsubarrayofk {
   
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k = 5;

        double windowSum = 0;

        // first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        System.out.println(windowSum / k);

        // slide window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            System.out.println(windowSum / k);
        }
    }
}

    

