import java.util.Scanner;

public class p60 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter pattern: ");
        String s = sc.nextLine();

        String result = "";
        int i = 0;

        while (i < s.length()) {

            int count = 0;

            // Step 1: Read the number
            while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {

                count = count * 10 + (s.charAt(i) - '0');
                i++;
            }

            // Step 2: If there is no number, count = 1
            if (count == 0) {
                count = 1;
            }

            // Step 3: Read the character
            if (i < s.length()) {

                char ch = s.charAt(i);

                // Step 4: Repeat the character
                for (int j = 0; j < count; j++) {
                    result = result + ch;
                }

                i++;
            }
        }

        System.out.println("Output: " + result);

        sc.close();
    }
}