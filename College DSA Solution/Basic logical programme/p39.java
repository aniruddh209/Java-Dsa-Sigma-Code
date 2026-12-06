
import java.util.Scanner;

public class p39 {

    static int digitSum(int num) {

        int sum = 0;

        while (num > 0) {
            sum = sum + num % 10;
            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = -1;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (digitSum(arr[i]) == digitSum(arr[j])) {

                    int sum = arr[i] + arr[j];

                    if (sum > max) {
                        max = sum;
                    }
                }
            }
        }

        System.out.println("Maximum sum: " + max);

        sc.close();
    }
}
