
import java.util.Scanner;

public class p40 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sort array using Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Find second smallest
        int smallest = arr[0];
        int secondSmallest = 0;
        boolean foundSmall = false;

        for (int i = 1; i < n; i++) {

            if (arr[i] != smallest) {
                secondSmallest = arr[i];
                foundSmall = true;
                break;
            }
        }

        // Find second largest
        int largest = arr[n - 1];
        int secondLargest = 0;
        boolean foundLarge = false;

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] != largest) {
                secondLargest = arr[i];
                foundLarge = true;
                break;
            }
        }

        if (foundSmall && foundLarge) {
            int difference = secondLargest - secondSmallest;
            System.out.println("Difference: " + difference);
        } else {
            System.out.println("At least two distinct elements are required.");
        }

        sc.close();
    }
}
