package Arrays.prefixsum;


    import java.util.HashMap;

public class subarraysum {
    public static void main(String[] args) {

        int[] arr = {10, 2, -2, -20, 10};
        int K = -10;

        HashMap<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            // Case 1: subarray from index 0 to i
            if (prefixSum == K) {
                System.out.println("Subarray found from 0 to " + i);
                return;
            }

            // Case 2: subarray from some index+1 to i
            if (map.containsKey(prefixSum - K)) {
                System.out.println("Subarray found");
                return;
            }

            // store prefix sum
            map.put(prefixSum, i);
        }

        System.out.println("No subarray found");
    }
}

    

