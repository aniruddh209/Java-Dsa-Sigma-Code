
import java.util.Scanner;

public class p27 {
    public static void main(String[] args) {
        System.out.print("Enter size=");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int size = n * 2 - 1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int top = i;
                int left = j;
                int bottom = size - 1 - i;
                int right = size - 1 - j;

                int dis = Math.min(Math.min(top, bottom), Math.min(left, right));
                System.out.print(n - dis + " ");
            }
            System.out.println();
        }
    }
}
