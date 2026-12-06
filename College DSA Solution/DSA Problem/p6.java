import java.util.Stack;

public class p6 {

    static int priority(char ch) {
        if (ch == '^') {
            return 3;
        } else if (ch == '*' || ch == '/') {
            return 2;
        } else if (ch == '+' || ch == '-') {
            return 1;
        }
        return -1;
    }

    static String infixtoprefix(String exp) {

        Stack<Character> st = new Stack<>();

        String result = "";

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);
            
            if (Character.isLetterOrDigit(ch)) {
                result = result + ch;
            } else if (ch == '(') {
                st.push('(');
            } else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    result = result + st.pop();
                }

                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                while (!st.isEmpty()
                        && st.peek() != '('
                        && priority(st.peek()) >= priority(ch)) {
                    result = result + st.pop();

                }
                st.push(ch);
            }
        }
        while (!st.isEmpty()) {
            result = result + st.pop();
        }
        return result;
    }

    public static void main(String[] args) {

        String exp = "A+B*C";

        System.out.println(infixtoprefix(exp));
    }

}