public class hashmappsyntax {
    import java.util.HashMap;

public class HashMapBasics {
    public static void main(String[] args) {

        // 1️⃣ Create HashMap
        // Key = Character, Value = Integer
        HashMap<Character, Integer> map = new HashMap<>();


        // 2️⃣ put(key, value)
        // Adds a key-value pair
        map.put('a', 1);
        map.put('b', 2);


        // 3️⃣ get(key)
        // Gets value of a key
        System.out.println(map.get('a'));   // output: 1


        // 4️⃣ containsKey(key)
        // Checks if key exists
        if (map.containsKey('a')) {
            System.out.println("a exists");
        }


        // 5️⃣ Updating value (VERY IMPORTANT)
        // Used in frequency counting
        map.put('a', map.get('a') + 1);   // a becomes 2


        // 6️⃣ getOrDefault(key, defaultValue)
        // If key exists → returns value
        // If not → returns defaultValue
        int count = map.getOrDefault('c', 0);
        System.out.println(count);  // output: 0


        // 7️⃣ Frequency counting pattern (CORE DSA LOGIC)
        String s = "banana";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        // freq → {b=1, a=3, n=2}


        // 8️⃣ Loop through keys
        for (char key : freq.keySet()) {
            System.out.println(key + " = " + freq.get(key));
        }


        // 9️⃣ Loop through values
        for (int value : freq.values()) {
            System.out.println(value);
        }


        // 🔟 Loop through both key & value
        for (var entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // 1️⃣1️⃣ remove(key)
        freq.remove('a');


        // 1️⃣2️⃣ size()
        System.out.println(freq.size());


        // 1️⃣3️⃣ clear()
        freq.clear();
    }
}

    
}
