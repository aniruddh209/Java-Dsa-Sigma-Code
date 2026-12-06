
import java.util.Scanner;

public class p32 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to delete: ");
        int value = sc.nextInt();

        int pos = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == value) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Element is not found");
        } else {

            for (int i = pos; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }

            n--;

            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
