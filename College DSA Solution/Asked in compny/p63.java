public class p63 {
    public static void main(String[] args) {

        int n = 7;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i == 0 || i == n - 1) {
                    System.out.print((i + 1) + " ");
                }

                else if (j == 0 || j == n - 1) {
                    System.out.print((i + 1) + " ");
                }

                else {
                    int layer = Math.min(
                        Math.min(i, j),
                        Math.min(n - 1 - i, n - 1 - j)
                    );

                    char ch = (char) ('A' + layer - 1);

                    System.out.print(ch + " ");
                }
            }

            System.out.println();
        }
    }
}



// public class p63 {
//     public static void main(String[] args) {

//         int n = 7;

//         for (int i = 0; i < n; i++) {

//             for (int j = 0; j < n; j++) {

//                 // First and last row
//                 if (i == 0 || i == n - 1) {
//                     System.out.print((i + 1) + " ");
//                 }

//                 // First and last column
//                 else if (j == 0 || j == n - 1) {
//                     System.out.print((i + 1) + " ");
//                 }

//                 // Inner alphabet pattern
//                 else if (i == 1 || j == 1 || i == n - 2 || j == n - 2) {
//                     System.out.print("A ");
//                 }

//                 else if (i == 2 || j == 2 || i == n - 3 || j == n - 3) {
//                     System.out.print("B ");
//                 }

//                 else {
//                     System.out.print("C ");
//                 }
//             }

//             System.out.println();
//         }
//     }
// }
