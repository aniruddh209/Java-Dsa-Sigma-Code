
import java.util.Scanner;

public class p59 {

    static boolean isValidNumber(String s) {

        int i = 0;
        int n = s.length();

        // Step 1: Check optional sign
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            i++;
        }

        // Step 2: Count digits before decimal
        int digitsBefore = 0;

        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            digitsBefore++;
            i++;
        }

        // Step 3: Check optional decimal point
        int digitsAfter = 0;

        if (i < n && s.charAt(i) == '.') {
            i++;

            while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                digitsAfter++;
                i++;
            }
        }

        // At least one digit is required
        if (digitsBefore == 0 && digitsAfter == 0) {
            return false;
        }

        // Step 4: Check optional exponent
        if (i < n && (s.charAt(i) == 'e' || s.charAt(i) == 'E')) {

            i++;

            // Optional exponent sign
            if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
                i++;
            }

            int exponentDigits = 0;

            while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                exponentDigits++;
                i++;
            }

            // Exponent must contain at least one digit
            if (exponentDigits == 0) {
                return false;
            }
        }

        // All characters must be used
        return i == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String s = sc.nextLine();

        if (isValidNumber(s)) {
            System.out.println("Valid Number");
        } else {
            System.out.println("Invalid Number");
        }

        sc.close();
    }
}
