
import java.util.Scanner;

public class findininfinitearray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 20};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a target=");
        int target = sc.nextInt();
        int finded = findans(arr, target);
        System.out.println(finded);
    }

    static int findans(int[] arr, int target) {
        int start = 0;
        int end = 1;
        while (target > arr[end]) {
            int newstart = end+1;
            end = end+(end-start+1)*2;
            start=newstart;
        }
        int ans = binarysearch(arr, target,start, end);
        return ans;
    }

    static int binarysearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
