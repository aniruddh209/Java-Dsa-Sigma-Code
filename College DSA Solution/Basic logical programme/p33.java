
import java.util.Scanner;

public class p33 {

    static int isInArray(int a[], int m, int index) {

        if (index == a.length) {
            return 0;
        }

        if (a[index] == m) {
            return 1;
        }

        return isInArray(a, m, index + 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50};

        System.out.print("Enter element to search: ");
        int m = sc.nextInt();

        int result = isInArray(arr, m, 0);

        if (result == 1) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
