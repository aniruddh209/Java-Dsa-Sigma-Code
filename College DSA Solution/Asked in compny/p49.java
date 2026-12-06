
import java.util.Scanner;

public class p49 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        System.out.println("Enter matrix rows:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int principal = 0;
        int secondary = 0;

        for (int i = 0; i < n; i++) {

            principal = principal + arr[i][i];

            secondary = secondary + arr[i][n - 1 - i];
        }

        System.out.println("Principal Diagonal: " + principal);
        System.out.println("Secondary Diagonal: " + secondary);

        sc.close();
    }
}
