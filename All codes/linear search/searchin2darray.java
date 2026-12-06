
import java.util.Scanner;

public class searchin2darray {

    public static void main(String[] args) {
        int[][] arr1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        String finded = search(arr1, target);
        System.out.println(finded);
    }

    static String search(int[][] arr, int target) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] == target) {
                    return "row=" + row + "col=" + col + "";
                }
            }
        }
        return "not found";
    }
}
