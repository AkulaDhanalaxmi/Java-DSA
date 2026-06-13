package Strings.hashmap;



import java.util.HashMap;

public class anagrm {
    public static void main(String[] args) {

        String a = "listen";
        String b = "silent";

        // Step 1: length check
        if (a.length() != b.length()) {
            System.out.println("not anagram");
            return;
        }

        // Step 2: create two hashmaps
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        // Step 3: count frequency of first string
        for (char ch : a.toCharArray()) {
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        // Step 4: count frequency of second string
        for (char ch : b.toCharArray()) {
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        // Step 5: compare both maps
        if (map1.equals(map2)) {
            System.out.println("anagram");
        } else {
            System.out.println("not anagram");
        }
    }
}

    

