package Arrays.Slidingwindow;

public class countsubarraysofsumofxofsizek {
    
        public static void main(String[] args) {
            int[] arr = {2, 1, 5, 1, 3, 2};
            int k = 3;
            int x = 6;
    
            int windowSum = 0;
            int count = 0;
    
            // first window
            for (int i = 0; i < k; i++) {
                windowSum += arr[i];
            }
    
            if (windowSum == x) {
                count++;
            }
    
            // slide window
            for (int i = k; i < arr.length; i++) {
                windowSum = windowSum + arr[i] - arr[i - k];
                if (windowSum == x) {
                    count++;
                }
            }
    
            System.out.println(count);
        }
    
}
