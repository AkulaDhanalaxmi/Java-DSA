package Strings.hashmap;

import java.util.HashMap;

public class freqcount {
    public static void main(String[] args) {

        // 1️⃣ Create HashMap
        // Key = Character, Value = Integer
        HashMap<Character, Integer> map = new HashMap<>();
        String str = "abbcccddddeeeee";
    
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
         for (char key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }
    }
}
