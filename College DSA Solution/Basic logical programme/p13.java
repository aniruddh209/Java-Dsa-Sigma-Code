
import java.util.Scanner;

public class p13 {

    static boolean isAutomorphic(int n) {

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

        return square % divisor == n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (isAutomorphic(n)) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not an Automorphic Number");
        }

        sc.close();
    }
}
