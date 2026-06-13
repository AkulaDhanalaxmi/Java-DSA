package Arrays.prefixsum;


    import java.util.HashMap;
public class maxlen {

    public static void main(String[] args) {

        int[] arr = {10, 5, 2, 7, 1, 9};
        int K = 15;

        HashMap<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (prefixSum == K) {
                maxLen = i + 1;
            }

            if (!map.containsKey(prefixSum)) {
                map.put(prefixSum, i);
            }

            if (map.containsKey(prefixSum - K)) {
                maxLen = Math.max(maxLen, i - map.get(prefixSum - K));
            }
        }

        System.out.println(maxLen);
    }
}

    

