import java.util.Scanner;

public class p22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = a ^ b;
        int count = 0;

        while (result > 0) {

            if (result % 2 == 1) {
                count++;
            }

            result = result / 2;
        }

        System.out.println("Distance: " + count);

        sc.close();
    }
}