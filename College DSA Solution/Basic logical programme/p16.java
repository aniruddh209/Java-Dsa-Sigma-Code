
import java.util.Scanner;

public class p16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a positive number");
            return;
        }

        String result = "";

        if (n == 0) {
            result = "0000";
        }

        while (n > 0) {
            int digit = n % 10;

            String binary = "";

            for (int i = 0; i < 4; i++) {
                binary = (digit % 2) + binary;
                digit = digit / 2;
            }

            result = binary + " " + result;
            n = n / 10;
        }

        System.out.println("BCD: " + result.trim());
        sc.close();
    }
}
