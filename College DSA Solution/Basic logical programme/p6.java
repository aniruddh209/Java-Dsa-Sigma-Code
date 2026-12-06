
import java.util.Scanner;

public class p6 {

    static boolean isArmstrong(int n) {

        if (n < 0) {
            return false;
        }

        int temp = n;
        int count = 0;
        long sum = 0;

        // Count digits
        int t = n;

        do {
            count++;
            t = t / 10;
        } while (t > 0);

        // Calculate sum of powered digits
        while (temp > 0) {

            int digit = temp % 10;
            long power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (isArmstrong(n)) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
