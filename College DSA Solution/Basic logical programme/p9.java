
import java.util.Scanner;

public class p9 {

    // Multiplication using repeated addition
    static long multiply(long a, long b) {

        long result = 0;

        for (long i = 1; i <= b; i++) {
            result = result + a;
        }

        return result;
    }

    // Power calculation
    static long power(long a, int b) {

        long result = 1;

        for (int i = 1; i <= b; i++) {
            result = multiply(result, a);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        long a = sc.nextLong();

        System.out.print("Enter exponent: ");
        int b = sc.nextInt();

        if (b < 0) {
            System.out.println("Enter a non-negative exponent");
        } else {
            System.out.println("Result: " + power(a, b));
        }

        sc.close();
    }
}
