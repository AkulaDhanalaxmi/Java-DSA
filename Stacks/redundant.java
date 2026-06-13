package Stacks;


import java.util.Stack;

public class redundant {
    public static void main(String[] args) {

        String s = "((a+b))";
        Stack<Character> st = new Stack<>();
        boolean redundant = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // push everything except ')'
            if (ch != ')') {
                st.push(ch);
            } 
            else {
                boolean hasOperator = false;

                // pop till '('
                while (!st.isEmpty() && st.peek() != '(') {
                    char top = st.pop();
                    if (top == '+' || top == '-' || top == '*' || top == '/') {
                        hasOperator = true;
                    }
                }

                // pop '('
                st.pop();

                // if no operator inside → redundant
                if (!hasOperator) {
                    redundant = true;
                    break;
                }
            }
        }

        System.out.println(redundant ? "REDUNDANT" : "NOT REDUNDANT");
    }
}
