
import java.util.Scanner;

public class p57 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        int cIndex = -1;
        int countC = 0;

        // Find the middle character c
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'c') {
                cIndex = i;
                countC++;
            }
        }

        boolean valid = true;

        // There must be exactly one c
        if (countC != 1) {
            valid = false;
        } else {

            int leftLength = cIndex;
            int rightLength = s.length() - cIndex - 1;

            // Both sides must have equal length
            if (leftLength != rightLength) {
                valid = false;
            } else {

                for (int i = 0; i < leftLength; i++) {

                    char left = s.charAt(i);
                    char right = s.charAt(s.length() - 1 - i);

                    // Left side must contain only a or b
                    if ((left != 'a' && left != 'b') || left != right) {
                        valid = false;
                        break;
                    }
                }
            }
        }

        if (valid) {
            System.out.println("Valid pattern");
        } else {
            System.out.println("Invalid pattern");
        }

        sc.close();
    }
}
