
import java.util.Scanner;

public class p3{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        long n = sc.nextLong();

        n = Math.abs(n);

        int even = 0;
        int odd = 0;

        if (n == 0) {
            even = 1;
        }

        while (n > 0) {
            int digit = (int)(n % 10);

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            n = n / 10;
        }

        System.out.println("Even digits: " + even);
        System.out.println("Odd digits: " + odd);

        sc.close();
    }
}
