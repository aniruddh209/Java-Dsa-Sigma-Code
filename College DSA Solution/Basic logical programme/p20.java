
import java.util.Scanner;

public class p20 {

    static String decimalToOctal(long n) {
        if (n == 0) return "0";

        String result = "";

        while (n > 0) {
            long remainder = n % 8;
            result = remainder + result;
            n = n / 8;
        }

        return result;
    }

    static long octalToDecimal(String octal) {
        long decimal = 0;

        for (int i = 0; i < octal.length(); i++) {
            int digit = octal.charAt(i) - '0';

            if (digit < 0 || digit > 7) {
                return -1;
            }

            decimal = decimal * 8 + digit;
        }

        return decimal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Decimal to Octal");
        System.out.println("2. Octal to Decimal");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter decimal number: ");
            long n = sc.nextLong();

            if (n < 0) {
                System.out.println("Enter a positive number");
            } else {
                System.out.println("Octal: " + decimalToOctal(n));
            }

        } else if (choice == 2) {
            System.out.print("Enter octal number: ");
            String octal = sc.next();

            long result = octalToDecimal(octal);

            if (result == -1) {
                System.out.println("Invalid octal number");
            } else {
                System.out.println("Decimal: " + result);
            }

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
