
public class p22 {

    public static void main(String[] args) {

        int n = 12;
        int k = 3;

        int count = 0;
        int answer = -1;

        for (int i = 1; i <= n; i++) {

            if (n % i == 0) {

                count++;

                if (count == k) {
                    answer = i;
                    break;
                }
            }
        }

        System.out.println(answer);
    }
}
