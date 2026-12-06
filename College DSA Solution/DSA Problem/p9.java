
import java.util.*;

public class p9 {

    // Return operator priority
    static int priority(char ch) {

        if (ch == '+' || ch == '-') {
            return 1;
        }

        if (ch == '*' || ch == '/') {
            return 2;
        }

        return 0;
    }

    // Perform calculation
    static int calculate(int a, int b, char op) {

        switch (op) {

            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return a / b;
        }

        return 0;
    }

    // Evaluate expression
    static int evaluate(String exp) {

        Stack<Integer> numStack = new Stack<>();
        Stack<Character> opStack = new Stack<>();

        int i = 0;

        while (i < exp.length()) {

            char ch = exp.charAt(i);

            // Ignore spaces
            if (ch == ' ') {
                i++;
                continue;
            }

            // If number
            if (Character.isDigit(ch)) {

                int num = 0;

                while (i < exp.length()
                        && Character.isDigit(exp.charAt(i))) {

                    num = num * 10 + (exp.charAt(i) - '0');
                    i++;
                }

                numStack.push(num);
            }

            // If opening bracket
            else if (ch == '(') {

                opStack.push(ch);
                i++;
            }

            // If closing bracket
            else if (ch == ')') {

                while (!opStack.isEmpty()
                        && opStack.peek() != '(') {

                    int b = numStack.pop();
                    int a = numStack.pop();
                    char op = opStack.pop();

                    numStack.push(calculate(a, b, op));
                }

                opStack.pop();
                i++;
            }

            // If operator
            else {

                while (!opStack.isEmpty()
                        && opStack.peek() != '('
                        && priority(opStack.peek()) >= priority(ch)) {

                    int b = numStack.pop();
                    int a = numStack.pop();
                    char op = opStack.pop();

                    numStack.push(calculate(a, b, op));
                }

                opStack.push(ch);
                i++;
            }
        }

        // Calculate remaining operations
        while (!opStack.isEmpty()) {

            int b = numStack.pop();
            int a = numStack.pop();
            char op = opStack.pop();

            numStack.push(calculate(a, b, op));
        }

        return numStack.pop();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String exp = sc.nextLine();

        int result = evaluate(exp);

        System.out.println("Answer: " + result);

        sc.close();
    }
}
