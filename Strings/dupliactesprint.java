package Strings;

public class dupliactesprint {
  
    public static void main(String[] args) {

        String s = "programming";
        char[] ch = s.toCharArray();

        for (int i = 0; i < ch.length; i++) {

            if (ch[i] == '0')
                continue;

            boolean isDuplicate = false;

            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    isDuplicate = true;
                    ch[j] = '0'; // mark visited
                }
            }

            if (isDuplicate) {
                System.out.println(ch[i]);
            }
        }
    }
}

    

