
public class p9 {

    public static void main(String[] args) {

        String str = "{[()]}";

        char[] stack = new char[str.length()];
        int top = -1;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {

                top++;
                stack[top] = ch;

            }

            // Closing brackets
            else {

                if (top == -1) {
                    System.out.println("Not Balanced");
                    return;
                }

                if ((ch == ')' && stack[top] != '(') ||
                    (ch == '}' && stack[top] != '{') ||
                    (ch == ']' && stack[top] != '[')) {

                    System.out.println("Not Balanced");
                    return;
                }

                top--;
            }
        }

        if (top == -1) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}
