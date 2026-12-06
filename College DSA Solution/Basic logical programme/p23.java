import java.util.Scanner;

public class p23 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int number = 1;

        while (true) {

            String str = String.valueOf(number);

            if (n > str.length()) {

                n = n - str.length();

                number++;
            }
            else {

                System.out.println(str.charAt(n - 1));

                break;
            }
        }

        sc.close();
    }
}