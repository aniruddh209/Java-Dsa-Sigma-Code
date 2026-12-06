
import java.util.Scanner;

public class P42 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        int a = 0;
        int b = 1;

        for (int i = 0; i < n; i++) {

            arr[i] = a;

            int c = a + b;
            a = b;
            b = c;
        }

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
