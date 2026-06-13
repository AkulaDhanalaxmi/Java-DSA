package Arrays.prefixsum;


    import java.util.HashMap;


public class countsubarraysofk {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, -2, 5};
        int K = 3;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);   // very important

        int prefixSum = 0;
        int count = 0;

        for (int x : arr) {
            prefixSum += x;

            if (map.containsKey(prefixSum - K)) {
                count += map.get(prefixSum - K);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println(count);
    }
}

    

