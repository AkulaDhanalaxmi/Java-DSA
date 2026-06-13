package Stacks;


import java.util.Stack;

public class validbrac {
    public static void main(String[] args) {

        String s = "{[()]}";
        Stack<Character> st = new Stack<>();
        boolean valid = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // 1️⃣ opening brackets → push
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }
            // 2️⃣ closing brackets → pop & match
            else {
                if (st.isEmpty()) {   // nothing to match
                    valid = false;
                    break;
                }

                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    valid = false;
                    break;
                }
            }
        }

        // 3️⃣ stack must be empty at end
        if (!st.isEmpty()) valid = false;

        System.out.println(valid ? "VALID" : "INVALID");
    }
}

