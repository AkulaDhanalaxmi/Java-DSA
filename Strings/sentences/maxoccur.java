package Strings.sentences;

public class maxoccur {
  


    public static void main(String[] args) {

        String s = "banana";
        int[] freq = new int[256];

        // Count frequency
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        // Find max frequency
        int max = 0;
        char result = ' ';

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (freq[ch] > max) {
                max = freq[ch];
                result = ch;
            }
        }

        System.out.println(result);
    }
}

    

