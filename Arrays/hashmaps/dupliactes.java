package Arrays.hashmaps;


    import java.util.HashMap;

public class dupliactes {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 3, 6, 6};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: count frequency
        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Step 2: print duplicates
        for (int key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.print(key + " ");
            }
        }
    }
}

    

