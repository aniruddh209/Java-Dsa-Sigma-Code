
import java.util.Scanner;

public class p18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter octal number: ");
        String octal = sc.next();

        int decimal = 0;

        for (int i = 0; i < octal.length(); i++) {
            char ch = octal.charAt(i);
            int digit = ch - '0';

            if (digit < 0 || digit > 7) {
                System.out.println("Invalid octal number");
                return;
            }

            decimal = decimal * 8 + digit;
        }

        String hexadecimal = Integer.toHexString(decimal).toUpperCase();

        System.out.println("Hexadecimal: " + hexadecimal);
        sc.close();
    }
}
