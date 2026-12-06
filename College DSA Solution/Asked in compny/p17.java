
public class p17 {

    static boolean isPerfect(int num) {

        int sum = 0;

        for (int i = 1; i <= num / i; i++) {

            if (num % i == 0) {

                sum = sum + i;

                int other = num / i;

                if (other != i && other != num) {
                    sum = sum + other;
                }
            }
        }

        return sum == num;
    }

    public static void main(String[] args) {

        int num = 28;

        System.out.println(isPerfect(num));
    }
}
