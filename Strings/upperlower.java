package Strings;

public class upperlower {
 
    public static void main(String[] args) {

        String s = "HeLLo";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Uppercase to Lowercase
            if (ch >= 'A' && ch <= 'Z') {
                result = result + (char)(ch + 32);
            }
            // Lowercase to Uppercase
            else if (ch >= 'a' && ch <= 'z') {
                result = result + (char)(ch - 32);
            }
            // Other characters remain same
            else {
                result = result + ch;
            }
        }

        System.out.println("Converted String: " + result);
    }
}

    
