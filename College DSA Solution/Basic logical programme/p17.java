
import java.util.Scanner;

public class p17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        long binary = sc.nextLong();

        int decimal = 0;
        int power = 1;

        while (binary > 0) {
            int digit = (int)(binary % 10);

            if (digit != 0 && digit != 1) {
                System.out.println("Invalid binary number");
                return;
            }

            decimal = decimal + digit * power;

            power = power * 2;
            binary = binary / 10;
        }

        System.out.println("Decimal: " + decimal);
        sc.close();
    }
}
