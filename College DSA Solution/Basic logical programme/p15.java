
import java.util.Scanner;

public class p15 {

    static int totalChocolates(int n, int m, int k) {

        if (n < 0 || m <= 0 || k <= 1) {
            return -1;
        }

        int chocolates = n / m;
        int wrappers = chocolates;

        int total = chocolates;

        while (wrappers >= k) {

            int newChocolates = wrappers / k;

            total = total + newChocolates;

            int remainingWrappers = wrappers % k;

            wrappers = remainingWrappers + newChocolates;
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total money: ");
        int n = sc.nextInt();

        System.out.print("Enter chocolate price: ");
        int m = sc.nextInt();

        System.out.print("Enter wrappers required: ");
        int k = sc.nextInt();

        int result = totalChocolates(n, m, k);

        if (result == -1) {
            System.out.println("Invalid input");
        } else {
            System.out.println("Total chocolates: " + result);
        }

        sc.close();
    }
}
