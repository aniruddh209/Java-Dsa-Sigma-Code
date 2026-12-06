
import java.util.Scanner;

public class p14 {

    static boolean isPronic(int n) {

        if (n < 0) {
            return false;
        }

        for (long i = 0; i <= n; i++) {

            long result = i * (i + 1);

            if (result == n) {
                return true;
            }

            if (result > n) {
                break;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (isPronic(n)) {
            System.out.println("Pronic Number");
        } else {
            System.out.println("Not a Pronic Number");
        }

        sc.close();
    }
}
