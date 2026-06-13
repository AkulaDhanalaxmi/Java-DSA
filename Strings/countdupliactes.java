package Strings;

public class countdupliactes {
    
    public static void main(String[] args) {

        String s = "programming";
        char[] ch = s.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            int count = 1;

            if (ch[i] == '0')  // already counted
                continue;

            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                    ch[j] = '0'; // mark as counted
                }
            }

            if (count > 1) {
                System.out.println(ch[i] + " = " + count);
            }
        }
    }
}

    

