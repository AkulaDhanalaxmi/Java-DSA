package Strings.hashmap;
import java.util.HashMap;
public class freqofwordinsenten {




    public static void main(String[] args) {

        String s = "java is java easy";

        // split sentence into words
        String[] words = s.split(" ");

        HashMap<String, Integer> map = new HashMap<>();

        // count frequency
        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        // print result
        for (String key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }
    }
}

    

