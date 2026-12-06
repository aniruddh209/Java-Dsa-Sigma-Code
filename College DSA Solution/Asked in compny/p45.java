
import java.util.Scanner;

public class p45 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        boolean found = false;

        for (int len = 1; len <= str.length() / 2; len++) {

            if (str.length() % len == 0) {

                String sub = str.substring(0, len);
                String result = "";

                for (int i = 0; i < str.length() / len; i++) {
                    result = result + sub;
                }

                if (result.equals(str)) {
                    found = true;
                    break;
                }
            }
        }

        System.out.println(found);

        sc.close();
    }
}
