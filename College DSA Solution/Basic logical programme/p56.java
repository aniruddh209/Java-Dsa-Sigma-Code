
import java.util.Scanner;

public class p56 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary string: ");
        String s = sc.nextLine();

        int count = 0;

        // Select first building
        for (int i = 0; i < s.length(); i++) {

            // Select second building after first
            for (int j = i + 1; j < s.length(); j++) {

                // Select third building after second
                for (int k = j + 1; k < s.length(); k++) {

                    char a = s.charAt(i);
                    char b = s.charAt(j);
                    char c = s.charAt(k);

                    // Check valid patterns: 010 or 101
                    if (a != b && b != c) {
                        count++;
                    }
                }
            }
        }

        System.out.println("Total valid ways: " + count);

        sc.close();
    }
}
