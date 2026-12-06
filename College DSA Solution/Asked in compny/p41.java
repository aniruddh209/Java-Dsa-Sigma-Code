
import java.util.Scanner;

public class p41 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double P = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double R = sc.nextDouble();

        System.out.print("Enter tenure in months: ");
        int N = sc.nextInt();

        double r = R / (12 * 100);

        double power = Math.pow(1 + r, N);

        double emi = (P * r * power) / (power - 1);

        System.out.printf("EMI per month: %.2f%n", emi);

        sc.close();
    }
}
