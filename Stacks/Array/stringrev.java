class CharStack {
    char[] arr;
    int top;

    CharStack(int size) {
        arr = new char[size];
        top = -1;
    }

    void push(char c) {
        top++;
        arr[top] = c;
    }

    char pop() {
        char ch = arr[top];
        top--;
        return ch;
    }
}

public class stringrev {
    public static void main(String[] args) {

        String str = "hello";
        CharStack s = new CharStack(str.length());

        // push characters
        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        // pop back
        String rev = "";
        for (int i = 0; i < str.length(); i++) {
            rev = rev + s.pop();
        }

        System.out.println(rev);
    }
}
