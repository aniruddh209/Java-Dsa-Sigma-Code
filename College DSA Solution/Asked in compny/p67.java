public class p67 {
    public static void main(String[] args) {

        String str = " -42";

        int i = 0;
        int sign = 1;
        long result = 0;

        // Step 1: Ignore spaces
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check sign
        if (i < str.length() && str.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (i < str.length() && str.charAt(i) == '+') {
            i++;
        }

        // Step 3: Read digits
        while (i < str.length()) {

            char ch = str.charAt(i);

            if (ch < '0' || ch > '9') {
                break;
            }

            int digit = ch - '0';

            result = result * 10 + digit;

            if (sign * result < Integer.MIN_VALUE) {
                System.out.println(Integer.MIN_VALUE);
                return;
            }

            if (sign * result > Integer.MAX_VALUE) {
                System.out.println(Integer.MAX_VALUE);
                return;
            }

            i++;
        }

        System.out.println((int)(sign * result));
    }
}