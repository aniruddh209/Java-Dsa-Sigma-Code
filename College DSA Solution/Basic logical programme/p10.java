
import java.util.Scanner;

public class p10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a <= 0 || b <= 0) {
            System.out.println("Enter positive numbers only");
            return;
        }

        int dividend = Math.max(a, b);
        int divisor = Math.min(a, b);

        int quotient = 0;
        int remainder = dividend;

        while (remainder >= divisor) {

            remainder = remainder - divisor;
            quotient++;
        }

        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);

        sc.close();
    }
}
