package Strings;

public class anagram {
    public static void main(String[] args) {

        String a = "care";
        String b = "race";

        // Step 1: Length check
        if (a.length() != b.length()) {
            System.out.println("not anagram");
            return;
        }

        // Step 2: Convert to char arrays
        char[] a1 = a.toCharArray();
        char[] b1 = b.toCharArray();

        // Step 3: Sort first string
        for (int i = 0; i < a1.length; i++) {
            for (int j = i + 1; j < a1.length; j++) {
                if (a1[i] > a1[j]) {
                    char temp = a1[i];
                    a1[i] = a1[j];
                    a1[j] = temp;
                }
            }
        }

        // Step 4: Sort second string
        for (int i = 0; i < b1.length; i++) {
            for (int j = i + 1; j < b1.length; j++) {
                if (b1[i] > b1[j]) {
                    char temp = b1[i];
                    b1[i] = b1[j];
                    b1[j] = temp;
                }
            }
        }

        // Step 5: Compare sorted strings
        boolean isAnagram = true;

        for (int i = 0; i < a1.length; i++) {
            if (a1[i] != b1[i]) {
                isAnagram = false;
                break;
            }
        }

        if (isAnagram) {
            System.out.println("anagram");
        } else {
            System.out.println("not anagram");
        }
    }
}
