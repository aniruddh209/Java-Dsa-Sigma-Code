
import java.util.Scanner;

public class p19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hexadecimal number: ");
        String hex = sc.next().toUpperCase();

        long decimal = 0;

        for (int i = 0; i < hex.length(); i++) {
            char ch = hex.charAt(i);
            int digit;

            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else if (ch >= 'A' && ch <= 'F') {
                digit = ch - 'A' + 10;
            } else {
                System.out.println("Invalid hexadecimal number");
                return;
            }

            decimal = decimal * 16 + digit;
        }

        String octal = Long.toOctalString(decimal);

        System.out.println("Octal: " + octal);
        sc.close();
    }
}
