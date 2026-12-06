// *       * * * * *
// *       *
// *       *
// *       *
// * * * * * * * * *
//         *       *
//         *       *
//         *       *
// * * * * *       *


import java.util.Scanner;

public class p38 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an odd number: ");
        int n = sc.nextInt();

        if (n < 3 || n % 2 == 0) {
            System.out.println("Please enter an odd number greater than or equal to 3.");
            return;
        }

        int mid = n / 2;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if ((i == 0 && (j == 0 || j >= mid)) ||
                    (i > 0 && i < mid && (j == 0 || j == mid)) ||
                    (i == mid) ||
                    (i > mid && i < n - 1 && (j == mid || j == n - 1)) ||
                    (i == n - 1 && (j <= mid || j == n - 1))) {

                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}

// Condition 1 – First row
// Condition 2 – Rows before the middle
//Condition 3 – Middle row
//Condition 4 – Rows after the middle
// Condition 5 – Last row