
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char[] arr = str.toCharArray();

        int i = arr.length - 2;

        // Step 1: Find the first decreasing position from right
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // No greater arrangement exists
        if (i == -1) {
            System.out.println("No next permutation exists");
        } 
        else {

            // Step 2: Find the smallest character greater than arr[i]
            int j = arr.length - 1;

            while (arr[j] <= arr[i]) {
                j--;
            }

            // Step 3: Swap arr[i] and arr[j]
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            // Step 4: Reverse the remaining part
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                char t = arr[left];
                arr[left] = arr[right];
                arr[right] = t;

                left++;
                right--;
            }

            System.out.println("Next permutation: " + new String(arr));
        }

        sc.close();
    }
}
