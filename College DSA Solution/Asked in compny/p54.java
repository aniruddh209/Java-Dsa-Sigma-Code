import java.math.BigInteger;
import java.util.Scanner;

public class p54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int n = sc.nextInt();

        if (d < 0 || d > 9 || n <= 1 || n > 1000) {
            System.out.println("Invalid Input");
            return;
        }

        BigInteger sum = BigInteger.ZERO;

        for (int i = 1; i <= n; i++) {

            String number = d + "000000000"
                    + String.format("%02d", i);

            BigInteger value = new BigInteger(number);

            sum = sum.add(value);
        }

        System.out.println(sum);
    }
}