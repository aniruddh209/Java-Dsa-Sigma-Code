
public class p10 {

    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        // Print rotated matrix
        for (int j = 0; j < cols; j++) {

            for (int i = rows - 1; i >= 0; i--) {

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}
