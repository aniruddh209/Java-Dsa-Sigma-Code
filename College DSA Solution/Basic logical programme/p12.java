
import java.util.Scanner;

public class p12 {

    static boolean isKaprekar(int n) {

        if (n < 0) {
            return false;
        }

        long square = (long) n * n;

        long divisor = 10;
        int temp = n;

        while (temp >= 10) {
            divisor = divisor * 10;
            temp = temp / 10;
        }

        long left = square / divisor;
        long right = square % divisor;

        return left + right == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (isKaprekar(n)) {
            System.out.println("Kaprekar Number");
        } else {
            System.out.println("Not a Kaprekar Number");
        }

        sc.close();
    }
}
