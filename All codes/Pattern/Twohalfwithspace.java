//      *
//     * *
//    * * *
//   * * * *
//  * * * * *
//   * * * *
//    * * *
//     * *
//      *

// public class Twohalfwithspace {

//     public static void main(String[] args) {
//         int n = 5;
//         for (int row = 0; row < n; row++) {
//             for (int col = 0; col < n - row; col++) {
//                 System.out.print(" ");
//             }
//             for (int col = 0; col <= row; col++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//         for (int row = n-1 ; row>=0; row--) {
//             for (int col = 0; col <= n - row; col++) {
//                 System.out.print(" ");
//             }
//             for (int col = 0; col < row; col++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//     }
// }

public class Twohalfwithspace{
    public static void main(String[]args){
        int n=5;
        for(int row=0;row<2*n;row++){
            int noOfCol=row<n?row:2*n-row;
            int noOfSpaces=n-noOfCol;
            for(int i=0;i<noOfSpaces;i++){
                System.out.print(" ");
            }
            for(int i=0;i<noOfCol;i++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}