import java.util.Stack;

public class p5 {

    static int calculatePrefix(String exp) {
        Stack<Integer> st = new Stack<>();
        String arr[] = exp.split(" ");

        for (int i = arr.length - 1; i >= 0; i--) {
            String ch = arr[i];
            if (ch.matches("-?\\d+")) {
                st.push(Integer.parseInt(ch));
            } else {

                if (st.size() < 2) {
                    System.out.println("Invalid Prefix Expression");
                    return -1;

                }
                
                int a = st.pop();
                int b = st.pop();

                int result = 0;
                switch (ch) {
                    case "+":
                        result = a + b;
                        break;
                    case "-":
                        result = a - b;
                        break;
                    case "*":
                        result = a * b;
                        break;
                    case "/":
                        result = a / b;
                        break;
                        default:
                        System.out.println("Invalid Operator");
                        return -1;
                }
                st.push(result);
            }
        }
        if (st.size() != 1) {
            System.out.println("Invalid Prefix Expression");
            return -1;
        }
        return st.pop();
    }

      public static void main(String[] args) {
        String exp = "+ 5 * 3 2";
        int ans = calculatePrefix(exp);
        System.out.println("ans = " + ans);
    }

}
