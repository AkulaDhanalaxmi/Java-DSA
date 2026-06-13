

package Stacks.Array;

class Stack {
    char[] arr;
    int top;

    Stack(int size) {
        arr = new char[size];
        top = -1;
    }

    void push(char c) {
        top++;
        arr[top] = c;
    }

    char pop() {
        return arr[top--];
    }

    boolean isEmpty() {
        return top == -1;
    }
}

public class validbrac{
    public static void main(String[] args) {

        String s = "{[()]}";
        Stack st = new Stack(s.length());

        boolean valid = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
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

        if (!st.isEmpty()) valid = false;

        System.out.println(valid ? "VALID" : "INVALID");
    }
}
