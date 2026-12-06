
import java.util.Arrays;

public class sortedmatrix {

    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 8;
        System.out.println(Arrays.toString(search(arr, target)));

    }

    public static int[] binary(int[][] matrix, int target, int row, int colStart, int colEnd) {
        while (colStart <= colEnd) {
            int mid = colStart + (colEnd - colStart) / 2;
            if (matrix[row][mid] == target) {
                return new int[]{row, mid};
            }
            if (matrix[row][mid] > target) {
                colEnd = mid - 1;
            } else {
                colStart = mid + 1;
            }
        }
        return new int[]{-1, -1};
    }

    public static int[] search(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        if (row == 1) {
            return binary(matrix, target, 0, 0, col - 1);
        }
        //midle column
        int rowStart = 0;
        int rowEnd = row - 1;
        int midCol = col / 2;
        //grater than two row do need to eliminate by find middle column and middle row 
        while (rowStart < (rowEnd - 1)) {
            int mid = rowStart + (rowEnd - rowStart) / 2;//middle row
            if (matrix[mid][midCol] == target) {
                return new int[]{mid, midCol};
            }
            if (matrix[mid][midCol] < target) {
                rowStart = mid;
            } else {
                rowEnd = mid;
            }
        }

        //only two row left 
        //if fount at 2 rows middle column we directly return if not we goes half by half
        if (matrix[rowStart][midCol] == target) {
            return new int[]{rowStart, midCol};
        }
        if (matrix[rowStart + 1][midCol] == target) {
            return new int[]{rowStart + 1, midCol};
        }
        //1st half
        if (matrix[rowStart][midCol - 1] >= target) {
            return binary(matrix, target, rowStart, 0, midCol - 1);
        }
        //2ndhalf
        if (matrix[rowStart][midCol + 1] <= target && matrix[rowStart][col - 1] >= target) {
            return binary(matrix, target, rowStart, midCol + 1, col - 1);
        }
        //3rd half
        if (matrix[rowStart + 1][midCol - 1] >= target) {
            return binary(matrix, target, rowStart + 1, 0, midCol - 1);
        } else { //4th half
            return binary(matrix, target, rowStart + 1, midCol + 1, col - 1);
        }
    }
}




// http://leetcode.com/submissions/detail/2006360130/
//leetcode

// class Solution {

//     public static int[] binary(int[][] matrix, int target, int row, int colStart, int colEnd) {

//         while (colStart <= colEnd) {

//             int mid = colStart + (colEnd - colStart) / 2;

//             if (matrix[row][mid] == target) {
//                 return new int[]{row, mid};
//             }

//             if (matrix[row][mid] > target) {
//                 colEnd = mid - 1;
//             } else {
//                 colStart = mid + 1;
//             }
//         }

//         return new int[]{-1, -1};
//     }

//     public boolean searchMatrix(int[][] matrix, int target) {

//         int row = matrix.length;
//         int col = matrix[0].length;

//         // single row
//         if (row == 1) {
//             int[] ans = binary(matrix, target, 0, 0, col - 1);
//             return ans[0] != -1;
//         }

//         // single column
//         if (col == 1) {

//             int rStart = 0;
//             int rEnd = row - 1;

//             while (rStart <= rEnd) {

//                 int mid = rStart + (rEnd - rStart) / 2;

//                 if (matrix[mid][0] == target) {
//                     return true;
//                 }

//                 if (matrix[mid][0] > target) {
//                     rEnd = mid - 1;
//                 } else {
//                     rStart = mid + 1;
//                 }
//             }

//             return false;
//         }

//         // two columns
//         if (col == 2) {

//             for (int i = 0; i < row; i++) {

//                 if (matrix[i][0] == target || matrix[i][1] == target) {
//                     return true;
//                 }
//             }

//             return false;
//         }

//         int rowStart = 0;
//         int rowEnd = row - 1;
//         int midCol = col / 2;

//         while (rowStart < (rowEnd - 1)) {

//             int mid = rowStart + (rowEnd - rowStart) / 2;

//             if (matrix[mid][midCol] == target) {
//                 return true;
//             }

//             if (matrix[mid][midCol] < target) {
//                 rowStart = mid;
//             } else {
//                 rowEnd = mid;
//             }
//         }

//         // check middle column
//         if (matrix[rowStart][midCol] == target) {
//             return true;
//         }

//         if (matrix[rowStart + 1][midCol] == target) {
//             return true;
//         }

//         // 1st half
//         if (target <= matrix[rowStart][midCol - 1]) {

//             int[] ans = binary(matrix, target, rowStart, 0, midCol - 1);
//             return ans[0] != -1;
//         }

//         // 2nd half
//         if (target >= matrix[rowStart][midCol + 1] &&
//             target <= matrix[rowStart][col - 1]) {

//             int[] ans = binary(matrix, target, rowStart, midCol + 1, col - 1);
//             return ans[0] != -1;
//         }

//         // 3rd half
//         if (target <= matrix[rowStart + 1][midCol - 1]) {

//             int[] ans = binary(matrix, target, rowStart + 1, 0, midCol - 1);
//             return ans[0] != -1;
//         }

//         // 4th half
//         int[] ans = binary(matrix, target, rowStart + 1, midCol + 1, col - 1);

//         return ans[0] != -1;
//     }
// }