
import java.util.Scanner;

public class p48 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();

        int[] a = new int[n1];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();

        int[] b = new int[n2];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        int[] result = new int[n1 + n2];

        // Copy first array
        for (int i = 0; i < n1; i++) {
            result[i] = a[i];
        }

        // Copy second array
        for (int i = 0; i < n2; i++) {
            result[n1 + i] = b[i];
        }

        // Replace duplicate occurrences with zero
        for (int i = 0; i < result.length; i++) {

            for (int j = 0; j < i; j++) {

                if (result[i] == result[j] && result[i] != 0) {
                    result[i] = 0;
                    break;
                }
            }
        }

        System.out.print("Merged array: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}
