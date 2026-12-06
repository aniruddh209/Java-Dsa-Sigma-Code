
import java.util.Scanner;

public class p31 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n + 1];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter position (0 to " + n + "): ");
        int pos = sc.nextInt();

        System.out.print("Enter element: ");
        int value = sc.nextInt();

        if (pos < 0 || pos > n) {
            System.out.println("Invalid position");
        } else {

            for (int i = n; i > pos; i--) {
                arr[i] = arr[i - 1];
            }

            arr[pos] = value;

            for (int i = 0; i <= n; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
