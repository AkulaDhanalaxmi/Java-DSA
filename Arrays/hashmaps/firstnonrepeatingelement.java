package Arrays.hashmaps;


    import java.util.HashMap;
public class firstnonrepeatingelement {

    public static void main(String[] args) {

        int[] arr = {4, 5, 1, 2, 1, 4, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: count frequency
        for (int x : arr) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Step 2: find first non-repeating
        for (int x : arr) {
            if (map.get(x) == 1) {
                System.out.println(x);
                return;
            }
        }

        System.out.println("No non-repeating element");
    }
}

    

