
import java.util.Scanner;

public class orginasticbinary {

    public static void main(String[] args) {
        // int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr = {6, 5, 4, 3, 2, 1};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a target=");
        int target = sc.nextInt();
        int finded = orginasticbinarysearch(arr, target);
        System.out.println(finded);
    }

    static int orginasticbinarysearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        boolean asc = arr[start] < arr[end];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (asc) {
                if (arr[mid] > target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (arr[mid] < target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
