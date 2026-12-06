
import java.util.Scanner;

public class p42 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of both arrays: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter first sorted array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter second sorted array:");

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        // Merge both arrays
        int[] merged = new int[2 * n];

        for (int i = 0; i < n; i++) {
            merged[i] = a[i];
            merged[n + i] = b[i];
        }

        // Sort merged array using Bubble Sort
        for (int i = 0; i < merged.length - 1; i++) {

            for (int j = 0; j < merged.length - 1 - i; j++) {

                if (merged[j] > merged[j + 1]) {

                    int temp = merged[j];
                    merged[j] = merged[j + 1];
                    merged[j + 1] = temp;
                }
            }
        }

        // Find median
        double median;

        int mid = merged.length / 2;

        if (merged.length % 2 == 0) {
            median = (merged[mid - 1] + merged[mid]) / 2.0;
        } else {
            median = merged[mid];
        }

        System.out.println("Median: " + median);

        sc.close();
    }
}
