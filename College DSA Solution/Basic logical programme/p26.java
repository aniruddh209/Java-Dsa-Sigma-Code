
import java.util.Scanner;

public class p26 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        // First full row
        for (int j = 1; j <= 2 * n + 1; j++) {
            System.out.print("*");
        }
        System.out.println();

        // Remaining rows
        for (int i = 1; i <= n; i++) {

            // Left stars
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("*");
            }

            // Middle spaces
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}
