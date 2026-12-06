
import java.util.Arrays;

public class rowcolsorted {

    public static void main(String[] args) {
        int[][] arr = {
            {1, 5, 6},
            {9, 11, 12},
            {15, 19, 20}
        };
        int target = 9;
        System.err.println(Arrays.toString(findelement(arr, target)));
    }

    static int[] findelement(int[][] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start < arr.length && end >= 0) {
            if (arr[start][end] == target) {
                return new int[]{start, end};
            } else if (arr[start][end] > target) {
                end--;
            } else if (arr[start][end] < target) {
                start++;
            }
        }
        return new int[]{-1, -1};
    }
}
